package com.dydko.core;

import com.dydko.model.TestResult;
import com.dydko.model.TestStatus;

import java.util.List;

public class TestReporter {

    public void report(List<TestResult> results) {

        System.out.println("\n========== TEST REPORT ==========");

        for (TestResult result : results) {

            System.out.printf(
                    "%-40s %-6s %4d ms%n",
                    result.getTestName(),
                    result.getStatus(),
                    result.getDurationMs()
            );

            if (result.getException() != null) {

                System.out.println(
                        "   Cause: " +
                        result.getException().getClass().getSimpleName()
                );

                System.out.println(
                        "   Message: " +
                        result.getException().getMessage()
                );
            }
        }

        long passed = count(results, TestStatus.PASS);
        long failed = count(results, TestStatus.FAIL);
        long errors = count(results, TestStatus.ERROR);

        System.out.println("----------------------------------");
        System.out.println("TOTAL: " + results.size());
        System.out.println("PASS:  " + passed);
        System.out.println("FAIL:  " + failed);
        System.out.println("ERROR: " + errors);
        System.out.println("==================================");
    }

    private long count(
            List<TestResult> results,
            TestStatus status) {

        return results.stream()
                .filter(result -> result.getStatus() == status)
                .count();
    }
}