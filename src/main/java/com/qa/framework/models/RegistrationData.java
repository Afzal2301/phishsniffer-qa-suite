package com.qa.framework.models;

public record RegistrationData(String testName, String username, String email, String password, int status) {

    @Override
    public String toString() {
        return testName;
    }
}
