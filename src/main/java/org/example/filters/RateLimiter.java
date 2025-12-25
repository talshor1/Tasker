package org.example.filters;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.Refill;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class RateLimiter {

    private final Map<String, Bucket> buckets = new ConcurrentHashMap<>();

    public Bucket bucketFor(URI uri) {
        String key = uri.getScheme() + "://" + uri.getHost();
        return buckets.computeIfAbsent(key, this::createBucket);
    }

    private Bucket createBucket(String baseUrl) {
        return Bucket.builder()
                .addLimit(Bandwidth.classic(
                        20, Refill.greedy(20, Duration.ofSeconds(1))
                ))
                .build();
    }
}
