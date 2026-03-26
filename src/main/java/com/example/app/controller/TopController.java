package com.example.app.controller;

import java.util.List;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;

import com.example.app.domain.Point;
import com.example.app.domain.User;
import com.example.app.service.LoginService;
import com.example.app.service.MessageService;
import com.example.app.service.PointService;
import com.example.app.service.ScheduleService;
import com.example.app.service.TodoService;

@Controller
public class TopController {
	private final TodoService todoService;
	private final ScheduleService scheduleService;
	private final PointService pointService;
	private final MessageService messageService;
	private final LoginService loginService;

	public TopController(
			TodoService todoService,
			ScheduleService scheduleService,
			PointService pointService,
			MessageService messageService,
			LoginService loginService) {

		this.todoService = todoService;
		this.scheduleService = scheduleService;
		this.pointService = pointService;
		this.messageService = messageService;
		this.loginService = loginService;
	}

	@GetMapping("/top")
	public String top(
			@SessionAttribute("loginUser") User loginUser,
			@RequestParam(required = false) Integer childId,
			@RequestParam(required = false) String from,
			Model model,
			HttpSession session) {

		// 対象子ユーザーID決定
		int targetChildId;

		if (loginUser.isParent()) {

			// 子ユーザー一覧取得（親用）
			List<User> children = loginService.getAllChildren();
			model.addAttribute("childList", children);

			if (childId != null) {
				targetChildId = childId;
			} else {
				// デフォルトは先頭の子
				targetChildId = children.get(0).getId();
			}
			model.addAttribute("selectedChildId", targetChildId);
		} else {
			// 子ユーザー自身の場合
			targetChildId = loginUser.getId();
		}

		// =========================
		// 表示データ取得
		// =========================
		// TODO・スケジュール情報取得
		model.addAttribute("loginUser", loginUser);
		model.addAttribute("todoList",
				todoService.getTodosByChild(targetChildId));
		model.addAttribute("scheduleList",
				scheduleService.getSchedulesByChild(targetChildId));

		// ===== 演出判定 =====
		boolean isTodoComplete = "todoComplete".equals(from);
		boolean canShowEffect = loginUser.isChild() && isTodoComplete;
		model.addAttribute("canShowEffect", canShowEffect);

		// ポイント・レベル情報取得
		Point point = pointService.getPointInfo(targetChildId);
		model.addAttribute("point", point);

		// レベル（100ポイントごと）取得
		int level = (point.getTotalPoint() / 100) + 1;
		model.addAttribute("level", level);

		// 前回レベル取得（なければ0）*previous:前の
		Integer prevLevel = (Integer) session.getAttribute("prevLevel");
		session.setAttribute("prevLevel", level);

		// ===== 演出フラグ ======
		model.addAttribute("showLevelUp",
				canShowEffect && prevLevel != null && level > prevLevel);

		if (point.getTotalPoint() <= point.getTargetPoint()) {
			model.addAttribute("showTargetAchieved",
					canShowEffect && point.getTotalPoint() >= point.getTargetPoint());
		}

		model.addAttribute("showPointEffect", canShowEffect);

		// 伝言メモ（全ユーザー分）
		model.addAttribute("messageList", messageService.getAllMessages());

		return "top";
	}
}
