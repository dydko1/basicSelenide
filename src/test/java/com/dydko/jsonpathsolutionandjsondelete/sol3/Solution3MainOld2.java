package com.dydko.jsonpathsolutionandjsondelete.sol3;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.jayway.jsonpath.DocumentContext;
import com.jayway.jsonpath.JsonPath;

public class Solution3MainOld2 {

    public static void main(String[] args) throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        DocumentContext json = JsonPath.parse("{}");

        // Tworzymy strukturę obiektu
        ObjectNode address = mapper.createObjectNode();

        address.put("city", "Krakow");
        address.put("street", "Dluga");

        address.putObject("details")
                .put("building", "10A")
                .put("floor", 3);

        // Podajemy JSONPath i dodajemy obiekt
        json.put("$", "customer", mapper.convertValue(
                address, java.util.Map.class));

        System.out.println(
                mapper.writerWithDefaultPrettyPrinter()
                        .writeValueAsString(json.json())
        );
    }
}
