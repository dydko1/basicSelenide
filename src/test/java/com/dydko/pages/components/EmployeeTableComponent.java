package com.dydko.pages.components;

import com.codeborne.selenide.SelenideElement;
import com.dydko.models.Employee;

import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class EmployeeTableComponent extends TableComponent {

    public EmployeeTableComponent(SelenideElement root) {
        super(root);
    }

    public List<Employee> getRows() {
        return root.$$("tbody tr")
                .stream()
                .map(this::extractRow)
                .toList();
    }

    public Optional<Employee> findByFirstName(String firstName) {
        return getRows()
                .stream()
                .filter(e -> e.getFirstName()
                        .equals(firstName))
                .findFirst();
    }

    public List<Employee> findByDepartment(String department) {
        return getRows()
                .stream()
                .filter(e ->
                        e.getDepartment()
                                .equals(department))
                .toList();
    }

    public List<Employee> findEmployees(Predicate<Employee> condition) {
        return getRows()
                .stream()
                .filter(condition)
                .toList();
    }

    public List<Employee> getEmployeesSortedByAge() {
        return getRows()
                .stream()
                .sorted(Comparator.comparing(Employee::getAge))
                .toList();
    }

    public List<Employee> getEmployeesSortedBySalaryDescending() {
        return getRows()
                .stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .toList();
    }

    public Optional<Employee> findHighestPaidEmployee() {
        return getRows()
                .stream()
                .max(Comparator.comparing(Employee::getSalary));
    }

    public List<Employee> getEmployeesSortedByDepartmentAndAge() {
        return getRows()
                .stream()
                .sorted(Comparator.comparing(Employee::getDepartment).thenComparing(Employee::getAge))
                .toList();
    }

    public <R> List<R> getValues(Function<Employee, R> mapper) {
        return getRows()
                .stream()
                .map(mapper)
                .toList();
    }

    public Map<String, List<Employee>> groupByDepartment() {
        return getRows()
                .stream()
                .collect(
                        Collectors.groupingBy(
                                Employee::getDepartment
                        )
                );
    }

    public <R> Map<R, List<Employee>> groupBy(Function<Employee, R> classifier) {
        return getRows()
                .stream()
                .collect(Collectors.groupingBy(classifier));
    }

    public Map<String, Long> countEmployeesByDepartment() {
        return getRows()
                .stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
    }

    public Map<String, Employee> getEmployeesByEmail() {
        return getRows()
                .stream()
                .collect(Collectors.toMap(Employee::getEmail, Function.identity()));
    }

    public Map<Boolean, List<Employee>> partitionByAge(int age) {
        return getRows()
                .stream()
                .collect(Collectors.partitioningBy(employee -> employee.getAge() > age));
    }

    public Map<String, List<String>> getNamesByDepartment() {
        return getRows()
                .stream()
                .collect(
                        Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.mapping(
                                        employee -> employee.getFirstName()
                                                + " "
                                                + employee.getLastName(),
                                        Collectors.toList()
                                )
                        )
                );
    }

    public String getEmployeeNames() {
        return getRows()
                .stream()
                .map(employee ->
                        employee.getFirstName()
                                + " "
                                + employee.getLastName()
                )
                .collect(Collectors.joining(", "));
    }

    public IntSummaryStatistics getAgeStatistics() {
        return getRows()
                .stream()
                .collect(
                        Collectors.summarizingInt(
                                Employee::getAge
                        )
                );
    }

    public double getAverageAge() {
        return getRows()
                .stream()
                .collect(Collectors.averagingInt(Employee::getAge));
    }

    public int getTotalSalary() {
        return getRows()
                .stream().mapToInt(Employee::getSalary).sum();
    }

    public int getHighestSalary() {
        return getRows()
                .stream()
                .mapToInt(Employee::getSalary)
                .max()
                .orElseThrow();
    }

    public int getLowestSalary() {
        return getRows()
                .stream()
                .mapToInt(Employee::getSalary)
                .min()
                .orElseThrow();
    }

    public double getAverageSalary() {
        return getRows()
                .stream()
                .mapToInt(Employee::getSalary)
                .average()
                .orElseThrow();
    }

    public int getTotalSalaryForEmployeesAbove(int salary) {
        return getRows()
                .stream()
                .filter(employee -> employee.getSalary() > salary)
                .mapToInt(Employee::getSalary)
                .sum();
    }

    public List<String> getFirstNamesAndLastNames() {
        return getRows()
                .stream()
                .flatMap(employee ->
                        java.util.stream.Stream.of(
                                employee.getFirstName(),
                                employee.getLastName()
                        )
                )
                .toList();
    }

    private Employee extractRow(SelenideElement row) {
        List<String> values = row.$$("td")
                .texts();
        return Employee.builder()
                .firstName(values.get(0))
                .lastName(values.get(1))
                .age(Integer.parseInt(values.get(2)))
                .email(values.get(3))
                .salary(Integer.parseInt(values.get(4)))
                .department(values.get(5))
                .build();
    }
}