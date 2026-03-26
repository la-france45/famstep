package com.example.app.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.app.domain.Point;
import com.example.app.domain.User;
import com.example.app.service.LoginService;
import com.example.app.service.PointService;
import com.example.app.validation.TargetPoint;
import com.example.app.validation.TotalPoint;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/point/edit")
public class PointController {

	private final PointService pointService;
	private final LoginService loginService;

	/**
	* ポイント設定画面表示（親）
	*/
	@GetMapping
	public String showEdit(
			@SessionAttribute("loginUser") User loginUser,
			@RequestParam(required = false) Integer childId,
			Model model) {

		// 子ユーザー一覧
		List<User> childList = loginService.getAllChildren();
		model.addAttribute("childList", childList);

		// 対象子ID決定
		int targetChildId = (childId != null)
				? childId
				: childList.get(0).getId();
		model.addAttribute("selectedChildId", targetChildId);

		// ポイント情報取得
		Point point = pointService.getPointInfo(targetChildId);
		model.addAttribute("point", point);

		return "point_edit";
	}

	/**
	 * 目標ポイント更新（親）
	 */
	@PostMapping("/update")
	public String update(
			@SessionAttribute("loginUser") User loginUser,
			@Validated(TargetPoint.class) @ModelAttribute Point point,
			Errors errors,
			Model model) {
		
		if (errors.hasErrors()) {
			List<User> childList = loginService.getAllChildren();
			model.addAttribute("childList", childList);
			model.addAttribute("selectedChildId", point.getChildId());
			model.addAttribute("point", point);
			return "point_edit";
		}

		// 目標ポイント更新
		pointService.updateTarget(
				point.getChildId(),
				point.getTargetPoint());

		return "redirect:/point/edit?childId=" + point.getChildId();
	}

	/**
	* 獲得ポイントを0にリセット
	*/
	@PostMapping("/reset")
	public String reset(
			@SessionAttribute("loginUser") User loginUser,
			@RequestParam int childId,
			RedirectAttributes redirectAttributes){
		
		
		// FlashAttributeを設定
		try {
			// 獲得ポイントを0にする
			pointService.resetTotal(childId);
			redirectAttributes.addFlashAttribute(
					"successMessage", "ポイントをリセットしました"
					);
		} catch (Exception e) {
			redirectAttributes.addFlashAttribute(
					"errorMessage", "ポイントのリセットに失敗しました"
					);
		}
		
		return "redirect:/point/edit?childId=" + childId;
	}

	/**
	 * 獲得ポイントを任意値に設定
	 */
	@PostMapping("/set-total")
	public String setTotal(
	        @SessionAttribute("loginUser") User loginUser,
	        @Validated(TotalPoint.class) @ModelAttribute Point point,
	        Errors errors,
	        Model model) {

	    if (errors.hasErrors()) {
	        List<User> childList = loginService.getAllChildren();
	        model.addAttribute("childList", childList);
	        model.addAttribute("selectedChildId", point.getChildId());
	        model.addAttribute("point", point);
	        return "point_edit";
	    }

	    pointService.updateTotal(
	            point.getChildId(),
	            point.getTotalPoint());

	    return "redirect:/point/edit?childId=" + point.getChildId();
	}
}