package com.devvrat.minibanking.dto;

import java.time.LocalDateTime;

public record PingInfo(String status, LocalDateTime time, String bankName) {}
