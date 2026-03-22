package com.example.project.dto;

import lombok.Data;

import java.util.Map;

@Data
public class UserDTO {
    private String login;
    private Map<String, Boolean> permissions;
}