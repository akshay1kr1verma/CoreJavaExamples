package org.example.reactiveprogramming;

import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public class MySubscriber implements Subscriber<String> {
    @Override
    public void onSubscribe(Subscription s) {
        System.out.println("We are inside subscription");
        s.request(Long.MAX_VALUE);
    }

    @Override
    public void onNext(String s) {
        System.out.println("data received " + s);
    }

    @Override
    public void onError(Throwable t) {
        System.out.println("We are inside onError");
    }

    @Override
    public void onComplete() {
        System.out.println("We are inside OnComplete");
    }
}
