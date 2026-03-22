package com.example.project.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class AccessReport {
    private String organization;
    private List<UserAccess> users;
}