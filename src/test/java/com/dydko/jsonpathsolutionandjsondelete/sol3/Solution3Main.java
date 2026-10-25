package com.dydko.jsonpathsolutionandjsondelete.sol3;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.jayway.jsonpath.DocumentContext;
import com.jayway.jsonpath.JsonPath;

public class Solution3Main {

    public static void main(String[] args) throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        // Początkowy JSON
        DocumentContext json = JsonPath.parse("{}");

        // Budujemy obiekt z wieloma poziomami
        ObjectNode newObject = mapper.createObjectNode();

        newObject.put("city", "Krakow");
        newObject.put("street", "Dluga");

        newObject.putObject("details")
                .put("building", "10A")
                .put("floor", 3);

        // Dodajemy obiekt pod wskazany JSONPath
        addObject(json, "$", "customer", newObject, mapper);

        // Wyświetlamy wynik
        System.out.println(
                mapper.writerWithDefaultPrettyPrinter()
                        .writeValueAsString(json.json())
        );
    }

    private static void addObject(
            DocumentContext json,
            String parentPath,
            String fieldName,
            ObjectNode value,
            ObjectMapper mapper) {

        json.put(parentPath, fieldName,
                mapper.convertValue(value, java.util.Map.class));
    }
}
