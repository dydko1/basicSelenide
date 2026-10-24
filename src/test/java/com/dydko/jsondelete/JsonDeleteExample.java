package com.dydko.jsondelete;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jayway.jsonpath.DocumentContext;
import com.jayway.jsonpath.JsonPath;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class JsonDeleteExample {
    public static void main(String[] args) throws IOException {
        DocumentContext body = JsonPath.parse(getFilePath());

        prettyPrint(body.jsonString());
        System.out.println("--------------------");
        // Usuwamy wybrane pola
        //body.delete("$.user.skills[?(@.ccc == '333')]");


// Usuwamy wybrane pola
        pathTables()
                .forEach(body::delete);

        System.out.println("--------------------");

// Wyświetlamy zmodyfikowany JSON
        prettyPrint(body.jsonString());
    }

    private static File getFilePath() {
        return new File(
                "src/test/resources/json_tutorial_01.json"
        );
    }

    private static void prettyPrint(String json) throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        String prettyJson = mapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(mapper.readTree(json));

        System.out.println(prettyJson);
    }

    private static List<String> pathTables() {


        /// wazna kolejnosc usuwania od konca napierw [1] a potem [0]
        return List.of(
                "$.address.street",
                "$.user.email",
                "$.phone",
                "$.user.skills[1]",
                "$.user.skills[0]",
                "$.name"
        );
    }
}
