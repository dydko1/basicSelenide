package com.dydko.jsonpathsolutionandjsondelete.sol1;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public class JsonPathWriterJacksonSolutionMain01 {
    public static void main(String[] args) throws IOException {

        ObjectMapper mapper = new ObjectMapper();
        JsonNode json = mapper.readTree(getFilePath());

        JsonPathWriterJackson writer = new JsonPathWriterJackson(mapper);

        writer.set(json, "customers.test.customer[0].nip",
                mapper.getNodeFactory().numberNode(123456789));

        writer.set(json, "customers.test.customer[0].test1",
                mapper.getNodeFactory().textNode("efg"));

        writer.set(json, "customers.test.customer[0].phones",
                mapper.readTree("[\"111\", \"222\"]"));

        System.out.println(mapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(json));
    }

    private static File getFilePath() {
        return new File(
                "src/test/resources/json_tutorial_02.json"
        );
    }
}