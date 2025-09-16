package com.example.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class PracticeFormTest {
    private final static String BASE_URL = "https://demoqa.com/automation-practice-form";
    private final static String FIRST_NAME = "Валентин";
    private final static String LAST_NAME = "Сидоров";
    private final static String NUMBER_PHONE = "8998712346";
    private final static String GENDER_MALE = "male";
    private final static String GENDER_FEMALE = "female";
    private final static String GENDER_OTHER = "other";


    public static void setup() {
        Configuration.browser = "chrome";
        Configuration.webdriverLogsEnabled = true;
        Configuration.browserSize = "1920x1080";
        Configuration.headless = false;
        Configuration.timeout = 5000;
        Configuration.pageLoadTimeout = 60000;

    }

    @BeforeAll
    public static void init() {
        setup();
    }

    @AfterAll
    public static void tearDown() {
        Selenide.closeWebDriver();
    }

    @Test
    public void validTest() {
        PracticeFormPage practiceFormPage = new PracticeFormPage(BASE_URL);
        practiceFormPage.setFirstName(FIRST_NAME);
        practiceFormPage.setLastName(LAST_NAME);
        practiceFormPage.setUserNumber(NUMBER_PHONE);
        practiceFormPage.selectGender(GENDER_MALE);
        practiceFormPage.submitForm();

        Map<String, String> actualResult = practiceFormPage.getSubmissionResults();

        Map<String, String> expectedResults = Map.of(
                "Student Name", FIRST_NAME + " " + LAST_NAME,
                "Mobile", NUMBER_PHONE,
                "Gender", GENDER_MALE
        );

        assertThat(actualResult).containsAllEntriesOf(expectedResults);


    }


}
