package org.example;

import java.awt.desktop.ScreenSleepEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class MultiThreading {
    public static void main(String[] args) {
        CompletableFuture<String> user= CompletableFuture.supplyAsync(()->{
            return "shubham rao";
        }).exceptionally(ex->{
            System.out.println("fallback trighherd:"+ ex.getMessage());
            return "error ala re bapa";
        });

        CompletableFuture<Double> amount= CompletableFuture.supplyAsync(()->{
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return 10000.00;
        }).exceptionally(ex->{
            System.out.println("account khali hai"+ ex.getMessage());
            return 0.0;
        });

        CompletableFuture<String> finalResult= amount.thenCombine(user,(a,b)->{
            return "user: "+ b +" "+"amount: "+ a;
        }).thenApply(String::toUpperCase);

        System.out.println(finalResult.join());

    }
}
