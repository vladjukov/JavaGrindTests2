/**
 * Страница формы
 */
package com.example.tests;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import java.io.File;
import java.util.Map;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Condition.value;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class PracticeFormPage {
    private final SelenideElement firstName = $x("//input[@type='text']");
    private final SelenideElement lastName = $x("//input[@id='lastName']");
    private final SelenideElement email = $("#userEmail");
    private final SelenideElement userNumber = $x("//input[@id='userNumber']");
    private final SelenideElement dateOfBirthInput = $x("//input[@id='dateOfBirthInput']");
    private final SelenideElement genderMale = $("label[for='gender-radio-1']");
    private final SelenideElement genderFemale = $("label[for='gender-radio-2']");
    private final SelenideElement genderOther = $("label[for='gender-radio-3']");
    private final SelenideElement subjects = $("#subjectsInput");
    private final SelenideElement hobbiesSports = $("label[for='hobbies-checkbox-1']");
    private final SelenideElement hobbiesReading = $("label[for='hobbies-checkbox-2']");
    private final SelenideElement hobbiesMusic = $("label[for='hobbies-checkbox-3']");
    private final SelenideElement filePicture = $("#uploadPicture");
    private final SelenideElement currentAddress = $("#currentAddress");
    private final SelenideElement states = $("#state");
    private final SelenideElement cities = $("#city");
    private final SelenideElement buttonSubmit = $("#submit");
    private final SelenideElement modalContent = $x("//table//tbody//td");


    /**
     * Открыть форму
     */
    public static PracticeFormPage open() {
        Selenide.open("/automation-practice-form");
        return new PracticeFormPage();
    }

    /**
     * Ввести имя
     *
     * @param firstname
     */
    public void setFirstName(String firstname) {
        firstName.setValue(firstname);
    }

    /**
     * Ввести фамилию
     *
     * @param lastname
     */
    public void setLastName(String lastname) {
        lastName.setValue(lastname);
    }

    /**
     * Ввести email
     *
     * @param userEmail
     */
    public void setUserEmail(String userEmail) {
        email.setValue(userEmail);
    }

    /**
     * Ввесли номер телефона
     *
     * @param number
     */
    public void setUserNumber(String number) {
        userNumber.setValue(number);
    }

    /**
     * Выбрать дату рождения
     *
     * @param day
     * @param month
     * @param year
     */
    public void submitDateOfBirthInput(String day, String month, String year) {
        dateOfBirthInput.click();
        SelenideElement yearSelect = $(".react-datepicker__year-select");
        yearSelect.selectOption(year);
        SelenideElement monthSelect = $(".react-datepicker__month-select");
        monthSelect.selectOption(month);
        $(".react-datepicker__day--018").click();
        dateOfBirthInput.shouldHave(value("18 Dec 1996"));
    }

    /**
     * Выбрать гендер
     *
     * @param gender
     */
    public void selectGender(String gender) {
        switch (gender) {
            case "Male":
                genderMale.click();
                break;
            case "Female":
                genderFemale.click();
                break;
            case "Other":
                genderOther.click();
                break;
            default:
                throw new IllegalArgumentException("Неизвестный гендер: " + gender);
        }
    }

    /**
     * Ввести предмет
     *
     * @param subject
     */
    public void setSubjects(String subject) {
        subjects.setValue(subject).pressEnter();
    }

    public void selectHobbies(String hobby) {
        switch (hobby) {
            case "Sports":
                hobbiesSports.click();
                break;
            case "Reading":
                hobbiesReading.click();
                break;
            case "Music":
                hobbiesMusic.click();
                break;
            default:
                throw new IllegalArgumentException("Неизвестное хобби: " + hobby);
        }
    }

    public void uploadPicture(String filePath) {
        filePicture.uploadFile(new File(filePath));
    }

    /**
     * Ввести фактический адресс
     *
     * @param address
     */
    public void setCurrentAddress(String address) {
        currentAddress.setValue(address);
    }

    /**
     * Выбрать штат
     *
     * @param state
     */
    public void selectState(String state) {
        states.scrollTo();
        states.click();
        $(byText(state)).click();
    }

    /**
     * Выбрать город
     *
     * @param city
     */
    public void selectCity(String city) {
        cities.click();
        $(byText(city)).click();
    }

    public void submitForm() {
        buttonSubmit.scrollTo();
        buttonSubmit.click();
    }

    Map<String, String> getSubmissionResults() {
        modalContent.shouldBe(visible);
        SelenideElement modalTable = $x("//table//tbody");

        ElementsCollection rows = modalTable.$$("tr");

        return rows.stream()
                .collect(Collectors.toMap(
                        row -> row.$$("td").get(0).getText().trim(),
                        row -> row.$$("td").get(1).getText().trim()
                ));
    }

}
