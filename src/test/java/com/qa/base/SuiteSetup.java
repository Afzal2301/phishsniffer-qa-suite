package com.qa.base;

import com.qa.framework.config.ConfigReader;
import com.qa.framework.listeners.TestListener;
import com.qa.framework.utils.ServerUtil;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;

@Listeners(TestListener.class)
public abstract class SuiteSetup {

    protected static final String BASE_URL = ConfigReader.get("baseUrl");

    @BeforeSuite(alwaysRun = true)
    public void wakeUpServer() {
        ServerUtil.waitUntilUp(BASE_URL);
    }
}
