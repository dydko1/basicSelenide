package com.dydko.mapper1;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class EmployeeTableMapper1 {

    public static List<Map<String, String>> mapTable(List<String> headers, List<List<String>> rows) {

        return rows.stream()
                .map(r -> mapRow(headers, r))
                .toList();
    }

    private static Map<String, String> mapRow(List<String> headers, List<String> rows) {
        return IntStream.range(0, headers.size())
                .boxed()
                .collect(Collectors.toMap(headers::get, rows::get));
    }
}
