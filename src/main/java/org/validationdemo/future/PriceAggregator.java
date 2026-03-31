package org.validationdemo.future;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;
import java.util.concurrent.*;

@Service
public class PriceAggregator {

    public List<Integer> getTask() throws ExecutionException, InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(3);
        CompletableFuture<Integer> amazon = CompletableFuture.supplyAsync(()-> getPrice("amazon"), executorService);

        CompletableFuture<Integer> flipkart = CompletableFuture.supplyAsync(()-> getPrice("flipkart"),executorService);
        CompletableFuture<Integer> meesho = CompletableFuture.supplyAsync(()-> getPrice("meesho"), executorService);

        CompletableFuture<List<Integer>> allPrices =
                CompletableFuture.allOf(amazon, flipkart, meesho)
                        .thenApply(v -> List.of(
                                amazon.join(),
                                flipkart.join(),
                                meesho.join()
                        ));

        allPrices.thenAccept(prices-> {
            int min = prices.stream().min(Integer::compare).orElse(0);
            System.out.println(min);
        });

        return allPrices.get();

    }



    static int getPrice(String site) {
        try {
            Thread.sleep(new Random().nextInt(3000));
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        int price = new Random().nextInt(5000) + 1000;
        System.out.println(site + " price: " + price);
        return price;
    }

}
