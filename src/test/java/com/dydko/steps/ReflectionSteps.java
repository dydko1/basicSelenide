package com.dydko.steps;

import com.dydko.context.ScenarioContext;
import com.dydko.models.reflection.BaseModel;
import com.dydko.models.reflection.ModelFactory;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

import java.lang.reflect.Field;

public class ReflectionSteps {

    private final ScenarioContext scenarioContext;
    private final ModelFactory modelFactory;
    private final ObjectMapper objectMapper;

    public ReflectionSteps(ScenarioContext scenarioContext, ModelFactory modelFactory) {
        this.scenarioContext = scenarioContext;
        this.modelFactory = modelFactory;
        this.objectMapper = new ObjectMapper();
    }

    @Given("I use request model {string}")
    public void useRequestModel(String modelName) {
        BaseModel requestBody =
                modelFactory.createModel(modelName);

        scenarioContext.addElement("requestBody", requestBody);
        System.out.println(
                "Created model: " + requestBody.getClass().getSimpleName()
        );
    }

    @Given("I set request field {string} to {string}")
    public void setRequestField(String fieldName, String value) {
        try {
            BaseModel requestBody =
                    scenarioContext.get("requestBody");
            Field field =
                    requestBody
                            .getClass()
                            .getDeclaredField(fieldName);
            field.setAccessible(true);
            field.set(requestBody, value);

        } catch (Exception e) {
            throw new RuntimeException(
                    "Cannot set field: " + fieldName, e);
        }
    }

    @When("I send request")
    public void sendRequest() {
        try {
            BaseModel requestBody =
                    scenarioContext.get("requestBody");
            String json =
                    objectMapper
                            .writeValueAsString(requestBody);
            System.out.println();
            System.out.println("REQUEST BODY:");
            System.out.println(json);
        } catch (Exception e) {
            throw new RuntimeException(
                    "Cannot serialize request", e
            );
        }
    }
}