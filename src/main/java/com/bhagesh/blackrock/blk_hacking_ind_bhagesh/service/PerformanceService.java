package com.bhagesh.blackrock.blk_hacking_ind_bhagesh.service;

import com.bhagesh.blackrock.blk_hacking_ind_bhagesh.dto.PerformanceResponse;
import org.springframework.stereotype.Service;

@Service
public class PerformanceService {

    private final long startTime = System.currentTimeMillis();

    public PerformanceResponse getMetrics() {

        long now = System.currentTimeMillis();
        long duration = now - startTime;

        Runtime runtime = Runtime.getRuntime();
        long usedMemory = runtime.totalMemory() - runtime.freeMemory();

        PerformanceResponse response = new PerformanceResponse();
        response.setTime(duration + " ms");
        response.setMemory(String.format("%.2f MB",
                usedMemory / (1024.0 * 1024.0)));
        response.setThreads(Thread.activeCount());

        return response;
    }
}