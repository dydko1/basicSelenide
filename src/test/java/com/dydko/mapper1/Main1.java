package com.dydko.mapper1;

import java.util.List;
import java.util.Map;

public class Main1 {
    public static void main(String[] args) {

        List<Map<String, String>> employees =
                EmployeeTableMapper1.mapTable(
                        EmployeeTableData.headers,
                        EmployeeTableData.rows
                );

        employees.forEach(System.out::println);

        System.out.println("---------------");
        employees.stream()
                .filter(employee ->
                        employee.get("Office").equals("London"))
                .forEach(employee ->
                        System.out.println(employee.get("Name")));
    }
}
