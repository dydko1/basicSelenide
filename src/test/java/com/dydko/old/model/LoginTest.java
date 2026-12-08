package com.dydko.old.model;

public class LoginTest extends ApiTest implements Executable, Reportable {

    public void shouldLogin() {
        System.out.println("LoginTest: shouldLogin");
    }

    public void shouldLogout() {
        System.out.println("LoginTest: shouldLogout");
    }

    @Override
    public void execute() {
        System.out.println("Executing tests");
    }

    @Override
    public void generateReport() {
        System.out.println("Generating report");
    }
}