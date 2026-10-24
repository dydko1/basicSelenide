package com.dydko.functions;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class TestResultProcessor {

    public String getTestName(TestResult result, Function<TestResult, String> mapper) {
        return mapper.apply(result);
    }

    public void process(TestResult result, Consumer<TestResult> action) {
        action.accept(result);
    }

    public TestResult createTestResult(Supplier<TestResult> supplier) {
        return supplier.get();
    }
}
