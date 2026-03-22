package com.example.project.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class UserAccess {
    private String username;
    private List<RepoAccess> repositories;
}