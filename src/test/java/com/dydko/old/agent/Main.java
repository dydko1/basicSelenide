package com.dydko.old.agent;

import com.dydko.old.agent.llm.FakeLanguageModel;
import com.dydko.old.agent.tools.AgentTool;
import com.dydko.old.agent.tools.TestReportTool;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        AgentTool reportTool = new TestReportTool();
        QaAgent agent = new QaAgent(new FakeLanguageModel(), List.of(reportTool));

        String result = agent.execute(
                "Analyze the test report"
        );

        System.out.println();
        System.out.println("AGENT RESULT:");
        System.out.println(result);
    }
}
