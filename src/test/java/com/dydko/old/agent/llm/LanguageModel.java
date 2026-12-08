package com.dydko.old.agent.llm;

import com.dydko.old.agent.model.AgentDecision;

public interface LanguageModel {

    AgentDecision decide(String instruction);
}