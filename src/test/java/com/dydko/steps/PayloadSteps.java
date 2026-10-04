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
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

public class PayloadSteps {

    private static final String PAYLOAD = "payload";

    private final ScenarioContext scenarioContext;
    private final ObjectMapper mapper = new ObjectMapper();

    public PayloadSteps(ScenarioContext scenarioContext) {
        this.scenarioContext = scenarioContext;
    }

    @Given("I load payload from {string}")
    public void loadPayload(String filePath) throws IOException {

        JsonNode payload = mapper.readTree(
                Files.readString(
                        Path.of("src/test/resources", filePath)
                )
        );

        scenarioContext.addElement(PAYLOAD, payload);
    }

    @When("I update {string} with:")
    public void updatePayload(
            String basePath,
            DataTable table) {

        JsonNode payload = scenarioContext.get(PAYLOAD);

        for (Map<String, String> row : table.asMaps()) {

            for (Map.Entry<String, String> entry : row.entrySet()) {

                String relativePath = entry.getKey();
                String value = entry.getValue();

                /*
                 * Pusta komórka:
                 * nic nie zmieniamy.
                 */
                if (value == null || value.isBlank()) {
                    continue;
                }

                String jsonPointer =
                        toJsonPointer(basePath, relativePath);

                Object processedValue = process(value);

                JsonNode valueNode =
                        mapper.valueToTree(processedValue);

                setOrAdd(
                        payload,
                        jsonPointer,
                        valueNode
                );
            }
        }

        scenarioContext.addElement(PAYLOAD, payload);
    }

    @Then("I print payload")
    public void printPayload() {

        JsonNode payload = scenarioContext.get(PAYLOAD);

        System.out.println(
                payload.toPrettyString()
        );
    }

    /**
     * Przykłady:
     * <p>
     * $customers + customer[0].id
     * -> /customers/customer/0/id
     * <p>
     * customers + customer[0].id
     * -> /customers/customer/0/id
     * <p>
     * $customers.test + customer[0].id
     * -> /customers/test/customer/0/id
     * <p>
     * customers.test + customer[0].id
     * -> /customers/test/customer/0/id
     */
    private String toJsonPointer(
            String basePath,
            String relativePath) {

        String normalizedBase =
                basePath.startsWith("$")
                        ? basePath.substring(1)
                        : basePath;

        String fullPath =
                normalizedBase
                        + "."
                        + relativePath;

        return "/"
                + fullPath
                .replaceAll("\\[(\\d+)]", "/$1")
                .replace(".", "/");
    }

    /**
     * Ustawia wartość w istniejącej lub nowej ścieżce.
     */
    private void setOrAdd(
            JsonNode root,
            String pointerExpression,
            JsonNode value) {

        JsonPointer pointer =
                JsonPointer.compile(pointerExpression);

        JsonNode parent =
                ensureParent(
                        root,
                        pointer.head()
                );

        JsonPointer leaf =
                pointer.last();

        /*
         * Obiekt:
         *
         * /customer/name
         */
        if (parent instanceof ObjectNode object) {

            String fieldName =
                    leaf.getMatchingProperty();

            object.set(
                    fieldName,
                    value
            );

            return;
        }

        /*
         * Tablica:
         *
         * /customer/5/nip
         */
        if (parent instanceof ArrayNode array) {

            int index =
                    leaf.getMatchingIndex();

            while (array.size() <= index) {
                array.addNull();
            }

            array.set(
                    index,
                    value
            );

            return;
        }

        throw new IllegalStateException(
                "Cannot set path: "
                        + pointerExpression
        );
    }

    /**
     * Tworzy brakującą strukturę aż do rodzica pola.
     * <p>
     * Przykład:
     * <p>
     * /customers/test/customer/5/nip
     * <p>
     * utworzy:
     * <p>
     * customers
     * └── test
     * └── customer
     * ├── 0 -> {}
     * ├── 1 -> {}
     * ├── 2 -> {}
     * ├── 3 -> {}
     * ├── 4 -> {}
     * └── 5 -> {}
     */
    private JsonNode ensureParent(
            JsonNode current,
            JsonPointer pointer) {

        /*
         * Doszliśmy do rodzica pola.
         */
        if (pointer.matches()) {
            return current;
        }

        JsonPointer tail =
                pointer.tail();

        /*
         * Aktualny node jest obiektem.
         */
        if (current instanceof ObjectNode object) {

            String property =
                    pointer.getMatchingProperty();

            JsonNode child =
                    object.get(property);

            /*
             * Brak pola:
             * trzeba utworzyć właściwy typ.
             */
            if (child == null || child.isNull()) {

                child =
                        createNodeForNext(
                                tail
                        );

                object.set(
                        property,
                        child
                );
            }

            return ensureParent(
                    child,
                    tail
            );
        }

        /*
         * Aktualny node jest tablicą.
         */
        if (current instanceof ArrayNode array) {

            int index =
                    pointer.getMatchingIndex();

            /*
             * Rozszerzamy tablicę do wymaganego indeksu.
             */
            while (array.size() <= index) {

                array.add(
                        createNodeForNext(
                                tail
                        )
                );
            }

            JsonNode child =
                    array.get(index);

            /*
             * Istniał null -> zastępujemy
             * właściwym kontenerem.
             */
            if (child == null || child.isNull()) {

                child =
                        createNodeForNext(
                                tail
                        );

                array.set(
                        index,
                        child
                );
            }

            return ensureParent(
                    child,
                    tail
            );
        }

        throw new IllegalStateException(
                "Cannot traverse node "
                        + current.getNodeType()
                        + " for path "
                        + pointer
        );
    }

    /**
     * Patrzymy na następny segment JSON Pointera:
     * <p>
     * /customer  -> ObjectNode
     * /0         -> ArrayNode
     */
    private JsonNode createNodeForNext(
            JsonPointer next) {

        if (next.mayMatchElement()) {
            return mapper.createArrayNode();
        }

        return mapper.createObjectNode();
    }

    /**
     * POC:
     * <p>
     * W prawdziwym frameworku tutaj zostaje
     * istniejący process().
     */
    private Object process(String value) {

        return switch (value) {

            case "$nip.@nip" -> generateNip();

            case "$pesel.@pesel" -> generatePesel();

            default -> value;
        };
    }

    private String generateNip() {

        return String.format(
                "%010d",
                ThreadLocalRandom.current()
                        .nextLong(
                                1_000_000_000L,
                                10_000_000_000L
                        )
        );
    }

    private String generatePesel() {

        return String.format(
                "%011d",
                ThreadLocalRandom.current()
                        .nextLong(
                                0,
                                100_000_000_000L
                        )
        );
    }
}