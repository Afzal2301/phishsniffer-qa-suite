package com.phishsniffer.qa.tests;

import java.util.Arrays;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.phishsniffer.qa.base.BaseTest;
import com.phishsniffer.qa.pages.HomePage;
import com.phishsniffer.qa.pages.ResultsPage;
import com.phishsniffer.qa.pages.ScanPage;
import com.phishsniffer.qa.utils.TestData;

/** Scanning works without an account, so none of these tests log in. */
public class ScanTest extends BaseTest {

    private static final List<String> VALID_VERDICTS =
            Arrays.asList("clear", "suspicious", "malicious", "unknown");

    @Test(description = "TC-00: the Start Investigating button opens the scan page")
    public void startInvestigatingOpensScanPage() {
        ScanPage scan = new HomePage(driver).open(BASE_URL).startInvestigating();

        Assert.assertEquals(scan.currentPath(), "/scan");
    }

    @Test(description = "TC-06: uploading a valid .eml file gives a threat report")
    public void validEmlFileGivesReport() {
        ResultsPage results = new ScanPage(driver)
                .open(BASE_URL)
                .chooseFile(TestData.resourcePath("sample-phish.eml"))
                .analyseAndOpenResults();

        int score = results.riskScore();
        Assert.assertTrue(score >= 0 && score <= 100, "Risk score should be 0-100 but was " + score);

        String verdict = results.verdict().toLowerCase();
        Assert.assertTrue(VALID_VERDICTS.contains(verdict), "Unexpected verdict: " + verdict);

        String narrative = results.narrative();
        Assert.assertFalse(narrative.isEmpty(), "Analyst narrative should not be empty");
        Assert.assertFalse(narrative.contains("AI engine error"),
                "AI narrative failed: " + narrative);
    }

    @Test(description = "TC-07: uploading a file that is not .eml is rejected with an error message")
    public void wrongFileTypeIsRejected() {
        ScanPage scan = new ScanPage(driver)
                .open(BASE_URL)
                .chooseFile(TestData.resourcePath("not-an-email.txt"));
        scan.clickAnalyse();

        String message = scan.errorToastText();
        Assert.assertTrue(message.toLowerCase().contains("fail")
                        || message.toLowerCase().contains(".eml"),
                "Expected an error message but saw: " + message);
        Assert.assertEquals(scan.currentPath(), "/scan");
    }
}
