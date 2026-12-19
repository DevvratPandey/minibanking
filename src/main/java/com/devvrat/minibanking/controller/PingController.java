package com.devvrat.minibanking.controller;

import com.devvrat.minibanking.dto.PingInfo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api")
public class PingController {
    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }

    private final String bankName;

    public PingController(@Value("${app.bank.name}") String bankName) {
        this.bankName = bankName;
    }

    @GetMapping("/ping/info")
    public PingInfo pingInfo() {
        PingInfo pingInfo = new PingInfo("UP",LocalDateTime.now(),bankName);
        return pingInfo;
    }

}
