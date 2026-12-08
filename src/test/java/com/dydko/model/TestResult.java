package com.dydko.model;

public class TestResult {

    private final String testName;
    private final TestStatus status;
    private final Throwable exception;
    private final long durationMs;

    public TestResult(String testName, TestStatus status, Throwable exception, long durationMs) {
        this.testName = testName;
        this.status = status;
        this.exception = exception;
        this.durationMs = durationMs;
    }

    public String getTestName() {
        return testName;
    }

    public TestStatus getStatus() {
        return status;
    }

    public Throwable getException() {
        return exception;
    }

    public long getDurationMs() {
        return durationMs;
    }
}