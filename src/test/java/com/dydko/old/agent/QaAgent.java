package com.dydko.old.agent;

import com.dydko.old.agent.llm.LanguageModel;
import com.dydko.old.agent.model.AgentDecision;
import com.dydko.old.agent.tools.AgentTool;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class QaAgent {

    private final LanguageModel languageModel;
    private final List<AgentTool> tools;

    public String execute(String instruction) {

        System.out.println("Agent received instruction:");
        System.out.println(instruction);

        // 1. Ask LLM to make a decision
        AgentDecision decision =
                languageModel.decide(instruction);

        System.out.println("LLM decision:");
        System.out.println(decision.reason());

        // 2. Find selected tool
        for (AgentTool tool : tools) {

            if (tool.name().equals(decision.toolName())) {

                // 3. Execute selected tool
                System.out.println("Executing: " + tool.name());

                return tool.execute();
            }
        }

        return "No suitable tool found.";
    }
}
