package com.sa.cls;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.function.Supplier;

public class ClsMainB {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		CompletableFuture<String> compa = CompletableFuture.supplyAsync(() -> "First Future Called");
		CompletableFuture<String> compb = CompletableFuture.supplyAsync(() -> "Second Future Called");
		CompletableFuture<String> compc = CompletableFuture.supplyAsync(() -> "Third Future Called");
		CompletableFuture<String> compComb = compa.thenCombine(compb, (m1, m2) -> (m1 + " " + m2)).thenCombine(compc,
				(m1, m2) -> (m1 + " " + m2));
		System.out.println(compComb.get());
		CompletableFuture<Integer> compd = CompletableFuture
				.supplyAsync(() -> 1 / 0)
				.exceptionally(ex -> 0);
		System.out.println(compd.get());
		//Memory mapped file
	}

	private static void methA() throws InterruptedException, ExecutionException {
		Supplier<String> sup = () -> {
			try {
				Thread.sleep(5000);

			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			return "Dont wait for me I will be a little late";
		};
		CompletableFuture<String> myFuture = CompletableFuture.supplyAsync(sup);
		System.out.println(myFuture.get());
	}

}
