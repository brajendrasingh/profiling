package com.bs.profiling.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@RestController
@RequestMapping("/cpu")
public class CpuProblemController {

    private volatile long counter;

    @GetMapping("/loop")
    public String highCpuDueToInfiniteLoops() {
        long endTime = System.currentTimeMillis() + 60_000; // 60 seconds
        while (System.currentTimeMillis() < endTime) {
            counter++;
        }
        return "CPU load generated for 60 seconds. Counter: " + counter;
    }

    @GetMapping("/toomanythread")
    public String highCpuDueToMultipleConcurrentThreads() {
        int threadCount = Math.min(Runtime.getRuntime().availableProcessors() * 2, 16);
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        for (int i = 0; i < threadCount; i++) {
            executor.submit(() -> {
                long endTime = System.nanoTime() + 60_000_000_000L;
                while (System.nanoTime() < endTime) {
                    Math.sqrt(Math.random() * 1000000);
                }
            });
        }
        executor.shutdown();
        return "Started " + threadCount + " CPU-intensive threads for 60 seconds";
    }

    @GetMapping("/processing")
    public String highCpuDueToProcessing() {
        //CPU-intensive processing
        return "Success";
    }
}
