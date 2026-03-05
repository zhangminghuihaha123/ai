package com.zmh.ai.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/zhipu")
public class ZhipuAiController {

    @Resource
    private ChatModel chatModel;


    @RequestMapping("/hello")
    public String hello() {
        return "hello";
    }

    @GetMapping("/getMessage")
    public String getMessage(@RequestParam(value = "message") String message) {
        String call = chatModel.call(message);
        System.out.println(call);
        return call;
    }

}
