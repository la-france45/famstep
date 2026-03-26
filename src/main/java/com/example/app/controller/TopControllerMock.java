// TODO: View確認用。最終的に削除すること。
/*
package com.example.app.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.app.domain.Point;
import com.example.app.domain.User;

@Controller
@RequestMapping("/mock")
public class TopControllerMock {

    @GetMapping("/top")
    public String top(Model model) {

        // ダミーユーザー（親）
        User loginUser = new User();
        loginUser.setId(1);
        loginUser.setName("おとうさん");
        loginUser.setRole("PARENT");

        // 子ユーザー
        User child1 = new User();
        child1.setId(3);
        child1.setName("たろう");

        User child2 = new User();
        child2.setId(4);
        child2.setName("はなこ");

        List<User> childList = List.of(child1, child2);

        model.addAttribute("loginUser", loginUser);
        model.addAttribute("childList", childList);
        model.addAttribute("selectedChildId", 3);

        model.addAttribute("todoList", List.of());
        model.addAttribute("scheduleList", List.of());
        model.addAttribute("messageList", List.of());

        Point point = new Point();
        point.setTotalPoint(120);
        point.setTargetPoint(200);
        model.addAttribute("point", point);

        return "top";
    }
}
*/