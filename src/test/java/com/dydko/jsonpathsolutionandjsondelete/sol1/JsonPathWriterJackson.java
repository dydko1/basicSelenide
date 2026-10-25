package com.dydko.jsonpathsolutionandjsondelete.sol1;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class JsonPathWriterJackson {
    private final ObjectMapper mapper;

    public JsonPathWriterJackson(ObjectMapper mapper) {
        this.mapper = mapper;
    }

    public void set(JsonNode root, String path, JsonNode value) {
        String[] parts = path
                .replaceAll("\\[(\\d+)]", ".$1")
                .split("\\.");

        set(root, parts, 0, value, path);
    }

    private void set(
            JsonNode current,
            String[] parts,
            int position,
            JsonNode value,
            String path) {

        String part = parts[position];

        if (position == parts.length - 1) {
            writeValue(current, part, value, path);
            return;
        }

        JsonNode child = getOrCreateChild(
                current, part, parts[position + 1], path);

        set(child, parts, position + 1, value, path);
    }

    private JsonNode getOrCreateChild(
            JsonNode current,
            String part,
            String next,
            String path) {

        if (current instanceof ObjectNode object) {
            JsonNode child = object.get(part);

            if (child == null || child.isNull()) {
                child = createNode(next);
                object.set(part, child);
            }

            return child;
        }

        if (current instanceof ArrayNode array) {
            int index = Integer.parseInt(part);
            ensureSize(array, index);

            JsonNode child = array.get(index);

            if (child == null || child.isNull()) {
                child = createNode(next);
                array.set(index, child);
            }

            return child;
        }

        throw new IllegalArgumentException(
                "Nieprawidłowa ścieżka: " + path);
    }

    private void writeValue(
            JsonNode current,
            String part,
            JsonNode value,
            String path) {

        if (current instanceof ObjectNode object) {
            object.set(part, value.deepCopy());
            return;
        }

        if (current instanceof ArrayNode array) {
            int index = Integer.parseInt(part);
            ensureSize(array, index);
            array.set(index, value.deepCopy());
            return;
        }

        throw new IllegalArgumentException(
                "Nie można zapisać ścieżki: " + path);
    }

    private JsonNode createNode(String next) {
        return isIndex(next)
                ? mapper.createArrayNode()
                : mapper.createObjectNode();
    }

    private boolean isIndex(String value) {
        return value.matches("\\d+");
    }

    private void ensureSize(ArrayNode array, int index) {
        while (array.size() <= index) {
            array.addNull();
        }
    }
}