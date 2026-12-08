package com.dydko;

import com.dydko.core.TestReporter;
import com.dydko.core.TestRunner;
import com.dydko.model.TestResult;
import com.dydko.tests.LoginTests;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        TestRunner runner = new TestRunner();

        List<TestResult> results =
                runner.run(LoginTests.class);

        TestReporter reporter = new TestReporter();

        reporter.report(results);
    }
}