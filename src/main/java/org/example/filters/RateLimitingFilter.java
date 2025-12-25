package org.example.filters;

import io.github.bucket4j.Bucket;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.*;
import reactor.core.publisher.Mono;
import reactor.util.annotation.NonNullApi;

@Component
public class RateLimitingFilter implements ExchangeFilterFunction {

    private final RateLimiter limiter;

    public RateLimitingFilter(RateLimiter limiter) {
        this.limiter = limiter;
    }

    @Override
    public Mono<ClientResponse> filter(
            ClientRequest request,
            ExchangeFunction next) {

        Bucket bucket = limiter.bucketFor(request.url());

        if (!bucket.tryConsume(1)) {
            return Mono.error(new RateLimitExceededException(
                    "Rate limit exceeded for " + request.url().getHost()
            ));
        }

        return next.exchange(request);
    }

    public static class RateLimitExceededException extends RuntimeException {
        public RateLimitExceededException(String msg) {
            super(msg);
        }
    }
}
