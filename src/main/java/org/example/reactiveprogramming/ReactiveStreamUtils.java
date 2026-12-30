package org.example.reactiveprogramming;

import reactor.core.publisher.Flux;

import java.time.Duration;

public class ReactiveStreamUtils {

    public static Flux<String> wordStreamReactive() {
        return Flux.just("hello", "from", "flux", "tutorial")
                .delayElements(Duration.ofMillis(2000));
    }
}
