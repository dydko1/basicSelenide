package com.dydko.tests;

import com.dydko.mappers.EmployeeMapper1;
import com.dydko.models.Employee1;
import com.dydko.pages.DataTablesPage2;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

public class EmployeeMapper2Test {

    @Test
    void shouldMapAllTableRowsUsingGenericTableComponent() {

        DataTablesPage2 page = new DataTablesPage2();
        EmployeeMapper1 mapper = new EmployeeMapper1();

        page.open();

        List<Employee1> employees = page.getTable()
                .getRows(mapper::toEmployee);

        assertThat(employees)
                .isNotEmpty()
                .allSatisfy(employee -> {
                    assertThat(employee.getName()).isNotBlank();
                    assertThat(employee.getPosition()).isNotBlank();
                    assertThat(employee.getOffice()).isNotBlank();
                });
    }
}
