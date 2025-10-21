package com.example.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class PracticeFormTest {
    private final static String BASE_URL = "https://demoqa.com";
    private final static String FIRST_NAME = "Валентин";
    private final static String LAST_NAME = "Сидоров";
    private final static String USER_EMAIL = "userEmail@mail.ru";
    private final static String NUMBER_PHONE = "8998712346";
    private final static String GENDER_MALE = "Male";
    private final static String GENDER_FEMALE = "Female";
    private final static String GENDER_OTHER = "Other";
    private final static String BIRTHDAY = "18";
    private final static String BIRTHMONTH = "December";
    private final static String BIRTHYEAR = "1996";
    private final static String SUBJECT = "Maths";
    private final static String HOBBIES_SPORTS = "Sports";
    private final static String HOBBIES_READING = "Reading";
    private final static String HOBBIES_MUSIC = "Music";
    private final static String CURRENT_ADDRESS = "Krasnodar";
    private final static String STATE = "NCR";
    private final static String CITY = "Delhi";
    private final static String FILE_NAME = "testimg.jpg";


    public static void setup() {
        Configuration.browser = "chrome";
        Configuration.webdriverLogsEnabled = true;
        Configuration.browserSize = "1920x1080";
        Configuration.headless = false;
        Configuration.baseUrl = BASE_URL;
        Configuration.pageLoadStrategy = "eager";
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
        PracticeFormPage practiceFormPage = new PracticeFormPage();
        PracticeFormPage.open();
        practiceFormPage.setFirstName(FIRST_NAME);
        practiceFormPage.setLastName(LAST_NAME);
        practiceFormPage.setUserEmail(USER_EMAIL);
        practiceFormPage.setUserNumber(NUMBER_PHONE);
        practiceFormPage.selectGender(GENDER_MALE);
        practiceFormPage.submitDateOfBirthInput(BIRTHDAY, BIRTHMONTH, BIRTHYEAR);
        practiceFormPage.setSubjects(SUBJECT);
        practiceFormPage.selectHobbies(HOBBIES_SPORTS);
        practiceFormPage.uploadPicture("src/test/resources/testimg.jpg");
        practiceFormPage.setCurrentAddress(CURRENT_ADDRESS);
        practiceFormPage.selectState(STATE);
        practiceFormPage.selectCity(CITY);
        practiceFormPage.submitForm();

        Map<String, String> actualResult = practiceFormPage.getSubmissionResults();

        Map<String, String> expectedResults = Map.of(
                "Student Name", FIRST_NAME + " " + LAST_NAME,
                "Student Email", USER_EMAIL,
                "Mobile", NUMBER_PHONE,
                "Gender", GENDER_MALE,
                "Date of Birth", BIRTHDAY + " " + BIRTHMONTH + "," + BIRTHYEAR,
                "Subjects", SUBJECT,
                "Hobbies", HOBBIES_SPORTS,
                "Picture", FILE_NAME,
                "Address", CURRENT_ADDRESS,
                "State and City", STATE + " " + CITY
        );

        assertThat(actualResult).containsAllEntriesOf(expectedResults);


    }


}
