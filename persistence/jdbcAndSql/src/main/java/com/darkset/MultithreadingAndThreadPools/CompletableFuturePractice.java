package com.darkset.MultithreadingAndThreadPools;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class CompletableFuturePractice {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executor =
                Executors.newFixedThreadPool(4);

        CompletableFuture<Integer> future = CompletableFuture.supplyAsync( () -> 100);
        int result = future.get();
        System.out.println(result);

        CompletableFuture<Void> future2 = CompletableFuture.runAsync(() -> System.out.println("task completed"));

        CompletableFuture<Integer> future3 = CompletableFuture.supplyAsync(() -> 100).thenApply(x -> x*2).thenApply(x -> x*2);
        System.out.println(future3.join());

        CompletableFuture<Void> future5 = CompletableFuture.supplyAsync( () -> 100).thenAccept(x -> System.out.println(x));
        CompletableFuture<Void> future6 = CompletableFuture.supplyAsync( () -> 100).thenRun(() -> System.out.println("completed"));

        // thenCompose() use when the next operation depends on the result of previous operation
//        CompletableFuture<User> getUser() {
//            return CompletableFuture.supplyAsync(() ->
//                    userRepository.findById(1L).orElseThrow()
//            );
//        }
//
//        CompletableFuture<List<Order>> getOrders(User user) {
//            return CompletableFuture.supplyAsync(() ->
//                    orderRepository.findByUserId(user.getId())
//            );
//        }

//        CompletableFuture<List<Order>> future =
//                getUser()
//                        .thenCompose(user -> getOrders(user));

        CompletableFuture<Integer> first = CompletableFuture.supplyAsync(() -> 10);
        CompletableFuture<Integer> second = CompletableFuture.supplyAsync(() -> 20);
        CompletableFuture<Integer> resultSum = first.thenCombine(second , Integer::sum);
        System.out.println(resultSum.join());

        CompletableFuture<Integer> f1 =
                CompletableFuture.supplyAsync(() -> 10);

        CompletableFuture<Integer> f2 =
                CompletableFuture.supplyAsync(() -> 20);

        CompletableFuture<Integer> f3 =
                CompletableFuture.supplyAsync(() -> 30);

        CompletableFuture.allOf(f1 , f2 , f3).join();

        int sum = f1.join() + f2.join() + f3.join();

        CompletableFuture<Object> resultOfAnyOne =
                CompletableFuture.anyOf(f1, f2, f3);

        System.out.println(resultOfAnyOne.join());

        CompletableFuture<Integer> futureWithEx =
                CompletableFuture.supplyAsync(() -> {
                    return 10/0;
                }).exceptionally(ex -> {
                    return 0;
                });

        CompletableFuture<Integer> futureWithGoodAndEx =
                CompletableFuture.supplyAsync(() -> 100)
                        .handle((resulting, ex) -> {

                            if (ex != null) {
                                return 0;
                            }

                            return resulting;
                        }).whenComplete((resulting, ex) -> {

                            if (ex != null) {
                                System.out.println("Error: " + ex);
                            } else {
                                System.out.println(resulting);
                            }
                        });


        CompletableFuture<Integer> futureWithExecutor =
                CompletableFuture.supplyAsync(
                        () -> 10,
                        executor
                ).thenApplyAsync(
                        x -> x * 2,
                        executor
                );

        System.out.println(future.join());

        executor.shutdown();
    }
}
