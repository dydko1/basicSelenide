package com.dydko.jsonpathsolutionandjsondelete.sol2;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jayway.jsonpath.DocumentContext;
import com.jayway.jsonpath.JsonPath;

import java.io.File;
import java.io.IOException;

public class JsonPathExample01 {

    public static void main(String[] args) throws Exception {

        // Wczytujemy plik JSON.
        DocumentContext json = JsonPath.parse(getFilePath());
        json.add("$.user.skills",
                java.util.Map.of(
                        "Python", "beginner",
                        "SQL", "advanced"
                ));

        // Wyświetlamy zmodyfikowany JSON
        prettyPrint(json.jsonString());

    }

    private static File getFilePath() {
        return new File(
                "src/test/resources/json_tutorial_02.json"
        );
    }

    private static void prettyPrint(String json) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        String prettyJson = mapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(mapper.readTree(json));
        System.out.println(prettyJson);
    }
}
