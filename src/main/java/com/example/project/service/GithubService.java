package com.example.project.service;

import com.example.project.client.GithubApiClient;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.*;

@Service
public class GithubService {

    private final GithubApiClient client;

    public GithubService(GithubApiClient client) {
        this.client = client;
    }

    public Mono<Map<String, List<String>>> getAccessReport(String org) {

        return client.getOrgRepos(org)
                .flatMap(repo -> {

                    String repoName = (String) repo.get("name");

                    return client.getRepoContributors(org, repoName)
                            .map(user -> Map.entry(
                                    (String) user.get("login"),
                                    repoName
                            ));
                })
                .collectMultimap(
                        Map.Entry::getKey,
                        Map.Entry::getValue
                )
                .map(map -> {
                    Map<String, List<String>> result = new HashMap<>();
                    map.forEach((k, v) -> result.put(k, new ArrayList<>(v)));
                    return result;
                });
    }
}