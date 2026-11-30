package com.dydko.agent.llm;

import com.dydko.agent.model.AgentDecision;

public interface LanguageModel {

    AgentDecision decide(String instruction);
}