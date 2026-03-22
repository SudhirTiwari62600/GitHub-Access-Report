package com.example.project.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

import java.util.Map;

@Component
public class GithubApiClient {

    private final WebClient webClient;

    public GithubApiClient(WebClient webClient) {
        this.webClient = webClient;
    }

    // Fetch repos (safe)
    public Flux<Map> getOrgRepos(String org) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/orgs/{org}/repos")
                        .queryParam("per_page", 100)
                        .build(org))
                .retrieve()
                .bodyToFlux(Map.class)
                .onErrorResume(e -> {
                    System.out.println("Error fetching repos");
                    return Flux.empty();
                });
    }

    // Fetch contributors (SAFE )
    public Flux<Map> getRepoContributors(String org, String repo) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/repos/{org}/{repo}/contributors")
                        .queryParam("per_page", 100)
                        .build(org, repo))
                .retrieve()
                .bodyToFlux(Map.class)
                .doOnError(e -> System.out.println("Skipping repo: " + repo))
                .onErrorResume(e -> Flux.empty()); // skip error
    }
}