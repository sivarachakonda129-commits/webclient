package com.demo.webclient.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

@Service
public class GitHubService {
    public List<Map> getMyGithubRepos() {
        return WebClient.builder()
                .baseUrl("https://api.github.com")
                .defaultHeader("Authorization", "Bearer <GITHUB_TOKEN>")
                .defaultHeader("Accept", "application/vnd.github.v3+json")
                .build()
                .get()
                .uri("/user/repos")
                .retrieve()
                .bodyToFlux(Map.class)
                .collectList()
                .block();

    }
}
