package com.dydko.tests;

import com.dydko.models.Employee;
import com.dydko.pages.WebTablesPage;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.util.function.Predicate;

import static org.assertj.core.api.Assertions.assertThat;

public class WebTablesTest {

    private final WebTablesPage page =
            new WebTablesPage();

    @Test
    void shouldFindEmployeeByFirstName() {
        page.open();
        Employee employee =
                page.employeeTable()
                        .findByFirstName("Cierra")
                        .orElseThrow();
        assertThat(employee.getLastName())
                .isEqualTo("Vega");
        assertThat(employee.getAge())
                .isEqualTo(39);
        assertThat(employee.getDepartment())
                .isEqualTo("Insurance");
    }

    @Test
    void shouldNotFindEmployee() {
        page.open();
        Optional<Employee> employee =
                page.employeeTable()
                        .findByFirstName("Mirek");
        Optional<Employee> employee1 =
                page.employeeTable()
                        .findByFirstName("Cierra1");
        assertThat(employee)
                .isEmpty();
        assertThat(employee1)
                .isEmpty();
    }

    @Test
    void shouldFindEmployeesByDepartment() {
        page.open();
        List<Employee> employees =
                page.employeeTable()
                        .findByDepartment("Insurance");
        assertThat(employees)
                .isNotEmpty()
                .allMatch(employee ->
                        employee.getDepartment()
                                .equals("Insurance"));
    }

    @Test
    void shouldFindEmployeesOlderThan30() {
        page.open();
        List<Employee> employees = page.employeeTable()
                .findEmployees(employee ->
                        employee.getAge() > 30);
        assertThat(employees).isNotEmpty()
                .allMatch(employee ->
                        employee.getAge() > 30);
    }

    @Test
    void shouldFindHighlyPaidEmployeesOver30() {
        page.open();
        List<Employee> employees = page.employeeTable()
                .findEmployees(e -> e.getAge() > 30
                        && e.getSalary() > 5000);
        assertThat(employees)
                .allMatch(e -> e.getAge() > 30
                        && e.getSalary() > 5000);
    }

    @Test
    void shouldFindEmployeesByCondition() {
        page.open();
        Predicate<Employee> isFromInsurance =
                employee ->
                        employee.getDepartment()
                                .equals("Insurance");
        List<Employee> employees =
                page.employeeTable()
                        .findEmployees(isFromInsurance);
        assertThat(employees)
                .allMatch(isFromInsurance);
    }

    @Test
    void shouldFindEmployeesOlderThan30FromInsurance() {
        page.open();
        Predicate<Employee> isOlderThan30 =
                employee -> employee.getAge() > 30;
        Predicate<Employee> worksInInsurance =
                employee ->
                        employee.getDepartment()
                                .equals("Insurance");
        Predicate<Employee> condition =
                isOlderThan30
                        .and(worksInInsurance);
        List<Employee> employees =
                page.employeeTable()
                        .findEmployees(condition);
        assertThat(employees)
                .isNotEmpty()
                .allMatch(condition);
    }

    @Test
    void shouldSortEmployeesByAge() {
        page.open();
        List<Employee> employees =
                page.employeeTable()
                        .getEmployeesSortedByAge();
        assertThat(employees)
                .extracting(Employee::getAge)
                .isSorted();
    }

    @Test
    void shouldSortEmployeesBySalaryDescending() {
        page.open();
        List<Employee> employees =
                page.employeeTable()
                        .getEmployeesSortedBySalaryDescending();
        assertThat(employees)
                .extracting(Employee::getSalary)
                .isSortedAccordingTo(
                        Comparator.reverseOrder()
                );
    }

    @Test
    void shouldFindHighestPaidEmployee() {
        page.open();
        Employee employee =
                page.employeeTable()
                        .findHighestPaidEmployee()
                        .orElseThrow();
        assertThat(employee.getSalary())
                .isEqualTo(10000);
    }

    @Test
    void shouldGetEmployeeEmails() {
        page.open();
        List<String> emails =
                page.employeeTable()
                        .getValues(Employee::getEmail);
        assertThat(emails)
                .contains(
                        "cierra@example.com",
                        "alden@example.com",
                        "kierra@example.com");
    }

    @Test
    void shouldGetEmployeeAges() {
        page.open();
        List<Integer> ages = page.employeeTable()
                .getValues(Employee::getAge);
        assertThat(ages)
                .containsExactlyInAnyOrder(
                        39,
                        45,
                        29);
    }

    @Test
    void shouldGetEmployeeDepartments() {
        page.open();
        List<String> departments =
                page.employeeTable()
                        .getValues(Employee::getDepartment);
        assertThat(departments)
                .containsExactlyInAnyOrder(
                        "Insurance",
                        "Compliance",
                        "Legal"
                );
    }

    @Test
    void shouldGetFullNames() {
        page.open();
        List<String> fullNames =
                page.employeeTable()
                        .getValues(employee ->
                                employee.getFirstName()
                                        + " "
                                        + employee.getLastName()
                        );
        assertThat(fullNames)
                .contains(
                        "Cierra Vega",
                        "Alden Cantrell",
                        "Kierra Gentry"
                );
    }

    @Test
    void shouldGroupEmployeesByDepartment() {
        page.open();
        Map<String, List<Employee>> employeesByDepartment =
                page.employeeTable()
                        .groupByDepartment();
        assertThat(employeesByDepartment)
                .containsKeys(
                        "Insurance",
                        "Compliance",
                        "Legal"
                );
    }

    @Test
    void shouldGroupEmployeesAndFindInsuranceEmployees() {
        page.open();
        Map<String, List<Employee>> employeesByDepartment =
                page.employeeTable()
                        .groupByDepartment();
        List<Employee> insuranceEmployees =
                employeesByDepartment
                        .get("Insurance");
        assertThat(insuranceEmployees)
                .isNotEmpty()
                .allMatch(employee ->
                        employee.getDepartment()
                                .equals("Insurance"));
    }

    @Test
    void shouldGroupEmployeesByDepartmentUsingFunction() {
        page.open();
        Map<String, List<Employee>> employeesByDepartment =
                page.employeeTable()
                        .groupBy(Employee::getDepartment);
        assertThat(employeesByDepartment)
                .containsKeys(
                        "Insurance",
                        "Compliance",
                        "Legal"
                );
    }

    @Test
    void shouldPartitionEmployeesByAge() {
        page.open();

        Map<Boolean, List<Employee>> employees =
                page.employeeTable()
                        .partitionByAge(30);

        assertThat(employees.get(true))
                .isNotEmpty()
                .allMatch(employee ->
                        employee.getAge() > 30);

        assertThat(employees.get(false))
                .isNotEmpty()
                .allMatch(employee ->
                        employee.getAge() <= 30);
    }

    @Test
    void shouldGetEmployeeNamesByDepartment() {
        page.open();
        Map<String, List<String>> namesByDepartment =
                page.employeeTable()
                        .getNamesByDepartment();
        assertThat(namesByDepartment)
                .containsEntry(
                        "Insurance",
                        List.of("Cierra Vega")
                );
    }

    @Test
    void shouldCalculateAgeStatistics() {
        page.open();
        IntSummaryStatistics statistics =
                page.employeeTable()
                        .getAgeStatistics();
        assertThat(statistics.getCount())
                .isEqualTo(3);
        assertThat(statistics.getMin())
                .isEqualTo(29);
        assertThat(statistics.getMax())
                .isEqualTo(45);
        assertThat(statistics.getSum())
                .isEqualTo(113);
        assertThat(statistics.getAverage())
                .isEqualTo(113.0 / 3);
    }

    @Test
    void shouldCalculateAverageAge() {
        page.open();
        double averageAge =
                page.employeeTable()
                        .getAverageAge();
        assertThat(averageAge)
                .isEqualTo(113.0 / 3);
    }

    @Test
    void shouldCalculateSalaryStatistics() {
        page.open();
        assertThat(page.employeeTable().getHighestSalary())
                .isEqualTo(12000);
        assertThat(page.employeeTable().getLowestSalary())
                .isEqualTo(2000);
        assertThat(page.employeeTable().getAverageSalary())
                .isEqualTo(8000);
    }

    @Test
    void shouldCalculateTotalSalaryForEmployeesAbove5000() {
        page.open();
        int totalSalary =
                page.employeeTable()
                        .getTotalSalaryForEmployeesAbove(5000);
        assertThat(totalSalary)
                .isEqualTo(22000);
    }

    @Test
    void shouldFlattenEmployeeNames() {
        page.open();

        List<String> names =
                page.employeeTable()
                        .getFirstNamesAndLastNames();

        assertThat(names)
                .containsExactly(
                        "Cierra",
                        "Vega",
                        "Alden",
                        "Cantrell",
                        "Kierra",
                        "Gentry"
                );
    }
}
