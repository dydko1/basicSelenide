package com.dydko.old.agent.model;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class AgentDecision {

    private final String toolName;
    private final String reason;

    public String toolName() {
        return toolName;
    }

    public String reason() {
        return reason;
    }
}
