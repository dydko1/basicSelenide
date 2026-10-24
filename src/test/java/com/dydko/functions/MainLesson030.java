package com.dydko.functions;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class MainLesson030 {
    public static void main(String[] args) {
        TestResultProcessor processor = new TestResultProcessor();


        TestResult result = new TestResult("Checkout", 850, true);
        Function<TestResult, String> getName = TestResult::testName;
        System.out.println(processor.getTestName(result, getName));

        Consumer<TestResult> printSummary = t -> System.out.println(t.testName() + " | " +
                (t.passed() ? "Passed" : "Failed"));

        processor.process(result, printSummary);

        Supplier<TestResult> createTestResult =
                () -> new TestResult("Login", 120, true);

        TestResult generated =
                processor.createTestResult(createTestResult);

        System.out.println("GENERATED: " + generated);

    }
}
