package com.empmgmt.employee.dto;

public record LoginRequest(
        String username,
        String password
) {}
