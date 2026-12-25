package com.qa.framework.reports;

import com.aventstack.extentreports.ExtentTest;

public final class ExtentTestManager {

    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();

    private ExtentTestManager() {
    }

    public static ExtentTest start(String name, String description) {
        ExtentTest test = ExtentManager.getInstance().createTest(name, description);
        TEST.set(test);
        return test;
    }

    public static ExtentTest get() {
        return TEST.get();
    }

    public static void remove() {
        TEST.remove();
    }
}
