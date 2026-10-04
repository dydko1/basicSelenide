package com.dydko.steps;
import com.dydko.context.ScenarioContext;
import com.fasterxml.jackson.core.JsonPointer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
public class PayloadV2Steps {
    private static final String PAYLOAD = "payload2";
    private final ScenarioContext scenarioContext;
    private final ObjectMapper mapper = new ObjectMapper();
    public PayloadV2Steps(ScenarioContext scenarioContext) {
        this.scenarioContext = scenarioContext;
    }
    @Given("I load payload2 from {string}")
    public void loadPayload(String filePath) throws IOException {
        JsonNode payload = mapper.readTree(Files.readString(Path.of("src/test/resources", filePath)));
        scenarioContext.addElement(PAYLOAD, payload);
    }
    @When("I update payload2 {string} with:")
    public void updatePayload(String basePath, DataTable table) {
        JsonNode payload = scenarioContext.get(PAYLOAD);
        for (Map<String, String> row : table.asMaps()) {
            for (Map.Entry<String, String> entry : row.entrySet()) {
                String value = entry.getValue();
                if (value == null || value.isBlank()) {
                    continue;
                }
                String jsonPointer = toJsonPointer(basePath, entry.getKey());
                try {
                    Method process = getClass().getDeclaredMethod("process", String.class);
                    process.setAccessible(true);
                    Object processedValue = process.invoke(this, value);
                    setValue(payload, JsonPointer.compile(jsonPointer), mapper.valueToTree(processedValue));
                } catch (ReflectiveOperationException e) {
                    throw new IllegalStateException("Cannot invoke process()", e);
                }
            }
        }
        scenarioContext.addElement(PAYLOAD, payload);
    }
    @Then("I print payload2")
    public void printPayload() {
        JsonNode payload = scenarioContext.get(PAYLOAD);
        System.out.println(payload.toPrettyString());
    }
    private String toJsonPointer(String basePath, String relativePath) {
        String normalizedBase = basePath.startsWith("$") ? basePath.substring(1) : basePath;
        return "/" + (normalizedBase + "." + relativePath).replaceAll("\\[(\\d+)]", "/$1").replace(".", "/");
    }
    private void setValue(JsonNode current, JsonPointer pointer, JsonNode value) {
        JsonPointer tail = pointer.tail();
        if (current instanceof ObjectNode object) {
            String property = pointer.getMatchingProperty();
            if (tail.matches()) {
                object.set(property, value);
                return;
            }
            JsonNode child = object.get(property);
            if (child == null || child.isNull()) {
                child = tail.mayMatchElement() ? mapper.createArrayNode() : mapper.createObjectNode();
                object.set(property, child);
            }
            setValue(child, tail, value);
            return;
        }
        if (current instanceof ArrayNode array) {
            int index = pointer.getMatchingIndex();
            if (tail.matches()) {
                while (array.size() <= index) {
                    array.addNull();
                }
                array.set(index, value);
                return;
            }
            while (array.size() <= index) {
                array.add(tail.mayMatchElement() ? mapper.createArrayNode() : mapper.createObjectNode());
            }
            JsonNode child = array.get(index);
            if (child == null || child.isNull()) {
                child = tail.mayMatchElement() ? mapper.createArrayNode() : mapper.createObjectNode();
                array.set(index, child);
            }
            setValue(child, tail, value);
            return;
        }
        throw new IllegalStateException("Cannot traverse node " + current.getNodeType() + " for path " + pointer);
    }
    private Object process(String value) {
        return switch (value) {
            case "$nip.@nip" -> generateNip();
            case "$pesel.@pesel" -> generatePesel();
            default -> value;
        };
    }
    private String generateNip() {
        return String.format("%010d", ThreadLocalRandom.current().nextLong(1_000_000_000L, 10_000_000_000L));
    }
    private String generatePesel() {
        return String.format("%011d", ThreadLocalRandom.current().nextLong(0, 100_000_000_000L));
    }
}