package org.example.reactiveprogramming;

import reactor.core.publisher.Flux;

import java.util.Scanner;

public class ReactiveMain {
     static void main() {
        /*ReactiveStreamUtils.wordStreamReactive()
                .subscribe(word -> System.out.println(word));*/
         /*ReactiveStreamUtils.wordStreamReactive()
                 .subscribe(new MySubscriber());*/
         wordFlux(1).subscribe(new MySubscriber());
         wordFlux(2).subscribe(new MySubscriber());
         wordFlux(3).subscribe(new MySubscriber());
         wordFlux(1).subscribe(word -> System.out.println(word),
                 ex -> ex.printStackTrace(), () -> System.out.println("Completed ..."));
         Scanner scanner = new Scanner(System.in);
         System.out.println("press any key to exit the program");
         scanner.nextLine();


    }

    static Flux<String> wordFlux(int id) {
         return switch(id) {
             case 1 -> Flux.just("select", "hello", "world");
             case 2 -> Flux.error(new RuntimeException());
             default -> Flux.empty();
         };
    }
}
