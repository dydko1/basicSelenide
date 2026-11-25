package com.dydko.tests;

import com.dydko.mappers.EmployeeMapper1;
import com.dydko.models.Employee1;
import com.dydko.pages.DataTablesPage1;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

public class EmployeeMapper1Test {

    private final DataTablesPage1 page = new DataTablesPage1();

    @Test
    void shouldThrowExceptionWhenRequiredColumnIsMissing() {

        Map<String, String> row = Map.of(
                "Start date", "2008-11-28",
                "Salary", "$162,700",
                "Name", "Airi Satou",
                "Position", "Accountant",
                "Age", "33"
        );

        EmployeeMapper1 mapper = new EmployeeMapper1();

        assertThatThrownBy(() -> mapper.toEmployee(row))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Brak wymaganej wartości dla kolumny: Office");
    }

    @Test
    void shouldMapAllTableRowsToEmployees() {
        page.open();

        EmployeeMapper1 mapper = new EmployeeMapper1();

        List<Employee1> employees = mapper.toEmployees(
                page.getTable().getRowsAsMaps()
        );

        assertThat(employees).isNotEmpty();

        assertThat(employees.getFirst().getName())
                .isEqualTo("Airi Satou");

        assertThat(employees.getFirst().getPosition())
                .isEqualTo("Accountant");

        assertThat(employees)
                .allSatisfy(employee ->
                        assertThat(employee.getName()).isNotBlank()
                );
    }

    @Test
    void shouldFindEmployeesFromTokyo() {
        page.open();

        EmployeeMapper1 mapper = new EmployeeMapper1();

        List<Employee1> employees = mapper.toEmployees(
                page.getTable().getRowsAsMaps()
        );

        List<Employee1> tokyoEmployees = employees.stream()
                .filter(employee -> employee.getOffice().equals("Tokyo"))
                .toList();

        assertThat(tokyoEmployees).isNotEmpty();

        assertThat(tokyoEmployees)
                .allSatisfy(employee ->
                        assertThat(employee.getOffice()).isEqualTo("Tokyo")
                );
    }
}
