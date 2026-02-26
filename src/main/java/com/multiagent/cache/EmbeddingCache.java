package com.example.multiagent.cache;

import java.util.*;

public class EmbeddingCache {

    private final Map<String, String> cache = new HashMap<>();

    public void put(String hash, String answer) {
        cache.put(hash, answer);
    }

    public String get(String hash) {
        return cache.get(hash);
    }
}
