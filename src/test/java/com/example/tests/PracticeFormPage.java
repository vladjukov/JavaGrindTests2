/**
 * Страница формы
 */
package com.example.tests;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import java.util.Map;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

import java.util.stream.Collectors;

public class PracticeFormPage {
    private final SelenideElement firstName = $x("//input[@type='text']");
    private final SelenideElement lastName = $x("//input[@id='lastName']");
    private final SelenideElement email = $("#userEmail");
    private final SelenideElement userNumber = $x("//input[@id='userNumber']");
    private final SelenideElement dateOfBirthInput = $x("//input[@id='dateOfBirthInput']");
    private final SelenideElement genderMale = $("label[for='gender-radio-1']");
    private final SelenideElement genderFemale = $("label[for='gender-radio-2']");
    private final SelenideElement genderOther = $("label[for='gender-radio-3']");
    private final SelenideElement hobbiesSports = $("#hobbies-checkbox-1");
    private final SelenideElement hobbiesReading = $("#hobbies-checkbox-2");
    private final SelenideElement hobbiesMusic = $("#hobbies-checkbox-3");
    private final SelenideElement filePicture = $("#uploadPicture");
    private final SelenideElement currentAddress = $("#currentAddress");
    private final SelenideElement state = $x("//input[@id='react-select-3-input']");
    private final SelenideElement city = $x("//input[@id='react-select-4-input']");
    private final SelenideElement buttonSubmit = $("#submit");
    private final SelenideElement modalContent = $(".modal-content");


    /**
     * Открыть форму
     *
     * @param url адресс страницы с формой
     */
    public PracticeFormPage(String url) {
        Selenide.open(url);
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
     * Ввесли номер телефона
     *
     * @param number
     */
    public void setUserNumber(String number) {
        userNumber.setValue(number);
    }

    /**
     * Выбрать гендер
     *
     * @param gender
     */
    public void selectGender(String gender) {
        switch (gender.toLowerCase()) {
            case "male":
                genderMale.click();
                break;
            case "female":
                genderFemale.click();
                break;
            case "other":
                genderOther.click();
                break;
            default:
                throw new IllegalArgumentException("Неизвестный гендер: " + gender);
        }
    }

    public void submitForm() {
        buttonSubmit.click();
    }

    Map<String, String> getSubmissionResults() {
        modalContent.shouldBe(visible);
        ElementsCollection rows = modalContent.$$("tr");

        return rows.stream()
                .collect(Collectors.toMap(
                        row -> row.$("td", 0).getText(),
                        row -> row.$("td", 1).getText()
                ));
    }



}
