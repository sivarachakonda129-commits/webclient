package com.demo.webclient.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
public class GitHubController {
    @Autowired
    private com.demo.webclient.service.GitHubService gitHubService;

    @GetMapping("/github/repos")
    public ResponseEntity<List<Map>> getRepos() {
        return ResponseEntity.ok(gitHubService.getMyGithubRepos());
    }

}
