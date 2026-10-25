package com.dydko.jsonpathsolutionandjsondelete.sol3;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jayway.jsonpath.DocumentContext;
import com.jayway.jsonpath.JsonPath;

import java.util.Map;

public class Solution3MainOld {

    public static void main(String[] args) throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        DocumentContext json = JsonPath.parse("{}");

        // Dodajemy cały obiekt wraz z kilkoma poziomami
        Map<String, Object> customer = Map.of(
                "address", Map.of(
                        "city", "Krakow",
                        "street", "Dluga",
                        "details", Map.of(
                                "building", "10A",
                                "floor", 3,
                                "floor2", Map.of(
                                        "as1","11",
                                        "as2","22",
                                        "as3","33"
                                )
                        )
                )
        );

        json.put("$", "customer", customer);

        System.out.println(
                mapper.writerWithDefaultPrettyPrinter()
                        .writeValueAsString(json.json())
        );

//        ObjectMapper mapper = new ObjectMapper();
//
//        // Tworzymy pusty JSON
//        DocumentContext json = JsonPath.parse("{}");
//
//        // KROK 1: dodajemy obiekt customer
//        json.put("$", "customer", new java.util.LinkedHashMap<>());
//
//        // KROK 2: dodajemy obiekt address wewnątrz customer
//        json.put("$.customer", "address", new java.util.LinkedHashMap<>());
//
//        // KROK 3: dodajemy pole city wewnątrz address
//        json.put("$.customer.address", "city", "Krakow");
//
//        // KROK 4: dodajemy pole street na tym samym poziomie
//        json.put("$.customer.address", "street", "Dluga");
//
//        // KROK 5: dodajemy kolejny obiekt contact wewnątrz customer
//        json.put("$.customer", "contact", new java.util.LinkedHashMap<>());
//
//        // KROK 6: dodajemy pole phone wewnątrz contact
////        json.put("$.customer.contact", "phone", "123456789");
////        json.put("$.customer.contact", "phone22", "123456789");
//
//        json.put("$.customer.contact", "eeee", new java.util.LinkedHashMap<>());
//        json.put("$.customer.contact.eeee", "eeee1", "123456789");
//
//        // Wyświetlamy wynik przez Jacksona
//        System.out.println(
//                mapper.writerWithDefaultPrettyPrinter()
//                        .writeValueAsString(json.json())
//        );
    }
}
