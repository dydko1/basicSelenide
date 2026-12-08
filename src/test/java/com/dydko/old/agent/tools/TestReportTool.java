package com.dydko.old.agent.tools;

public class TestReportTool implements AgentTool{

    @Override
    public String name() {
        return "read_test_report";
    }

    @Override
    public String execute() {
        return """
                TEST REPORT

                Total tests: 10
                Passed: 7
                Failed: 3

                Failed tests:
                - testLogin
                - testCreateUser
                - testDeleteUser
                """;
    }
}
