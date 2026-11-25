package com.dydko.mappers;

import com.dydko.models.Employee1;

import java.util.List;
import java.util.Map;

import static com.dydko.mappers.EmployeeTableColumns1.*;

public class EmployeeMapper1  {
    public Employee1 toEmployee(Map<String, String> row) {

        return new Employee1(
                getRequiredValue(row, NAME),
                getRequiredValue(row, POSITION),
                getRequiredValue(row, OFFICE),
                getRequiredValue(row, AGE),
                getRequiredValue(row, START_DATE),
                getRequiredValue(row, SALARY)
        );
    }

    public List<Employee1> toEmployees(List<Map<String, String>> rows) {
        return rows.stream()
                .map(this::toEmployee)
                .toList();
    }

    protected String getRequiredValue(Map<String, String> row, String key) {

        String value = row.get(key);
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                    "Brak wymaganej wartości dla kolumny: " + key
            );
        }

        return value;
    }

}
