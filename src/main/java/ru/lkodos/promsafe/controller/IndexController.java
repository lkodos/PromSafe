package ru.lkodos.promsafe.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.lkodos.promsafe.service.GroupService;

@Controller
@RequiredArgsConstructor
@RequestMapping("/")
public class IndexController {

    private final GroupService groupService;

    @GetMapping
    public String index(Model model) {
        model.addAttribute("groups", groupService.findAllGroupNameDto());
        return "index";
    }
}
