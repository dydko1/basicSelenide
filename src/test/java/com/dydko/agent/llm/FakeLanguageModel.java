package com.dydko.agent.llm;

import com.dydko.agent.model.AgentDecision;

public class FakeLanguageModel implements LanguageModel {

    @Override
    public AgentDecision decide(String instruction) {
        String normalized = instruction.toLowerCase();

        if (normalized.contains("report") || normalized.contains("raport")) {

            return new AgentDecision(
                    "read_test_report",
                    "User requested test report analysis."
            );
        }

        return new AgentDecision(
                "unknown",
                "No suitable tool was identified."
        );
    }
}
