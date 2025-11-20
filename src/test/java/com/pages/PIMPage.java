package com.pages;

import com.base.BasePage;
import com.base.DriverManager;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PIMPage extends BasePage {

    private WebDriverWait wait;

  
    @FindBy(xpath = "//span[text()='PIM']")
    private WebElement pimMenu;

    @FindBy(xpath = "//a[text()='Add Employee']")
    private WebElement addButton;

  
    //@FindBy(name = "employeeId")
    //private WebElement employeeIdInput; // auto-filled

    @FindBy(name = "firstName")
    private WebElement firstNameInput;

    @FindBy(name = "middleName")
    private WebElement middleNameInput;

    @FindBy(name = "lastName")
    private WebElement lastNameInput;

  
    @FindBy(css = "span.oxd-switch-input")
    private WebElement createLoginDetailsToggle;

    @FindBy(xpath = "//label[text()='Username']/following::input[1]")
    private WebElement usernameInput;

    @FindBy(xpath = "//label[text()='Password']/following::input[1]")
    private WebElement passwordInput;

    @FindBy(xpath = "//label[text()='Confirm Password']/following::input[1]")
    private WebElement confirmPasswordInput;

    @FindBy(xpath = "//input[@type='radio' and @value='1']")
    private WebElement statusEnabledRadio;

    @FindBy(xpath = "//button[@type='submit' and contains(@class,'oxd-button')]")
    private WebElement saveButton;

    public PIMPage() {
        wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(10));
        PageFactory.initElements(DriverManager.getDriver(), this);
    }

   
    public void navigateToPIM() {
        wait.until(ExpectedConditions.elementToBeClickable(pimMenu)).click();
    }

    public void clickAddEmployee() {
        wait.until(ExpectedConditions.elementToBeClickable(addButton));
        try {
            addButton.click();
        } catch (Exception e) {
            ((JavascriptExecutor) DriverManager.getDriver())
                .executeScript("arguments[0].click();", addButton);
        }
    }

    
    public void typeFirstName(String firstName) {
        wait.until(ExpectedConditions.visibilityOf(firstNameInput)).sendKeys(firstName);
    }

    public void typeMiddleName(String middleName) {
        wait.until(ExpectedConditions.visibilityOf(middleNameInput)).sendKeys(middleName);
    }

    public void typeLastName(String lastName) {
        wait.until(ExpectedConditions.visibilityOf(lastNameInput)).sendKeys(lastName);
    }

    public void clickCreateLoginDetailsToggle() {
        wait.until(ExpectedConditions.elementToBeClickable(createLoginDetailsToggle)).click();
        // Wait until username field appears
        wait.until(ExpectedConditions.visibilityOf(usernameInput));
    }

    public void typeUsername(String username) {
        wait.until(ExpectedConditions.visibilityOf(usernameInput)).sendKeys(username);
    }

    public void typePassword(String password) {
        wait.until(ExpectedConditions.visibilityOf(passwordInput)).sendKeys(password);
    }

    public void typeConfirmPassword(String confirmPassword) {
        wait.until(ExpectedConditions.visibilityOf(confirmPasswordInput)).sendKeys(confirmPassword);
    }

    public void enableStatus() {
        wait.until(ExpectedConditions.elementToBeClickable(statusEnabledRadio)).click();
    }

    
    public void clickSave() {
        wait.until(ExpectedConditions.visibilityOf(saveButton));
        try {
            wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
        } catch (Exception e) {
            ((JavascriptExecutor) DriverManager.getDriver())
                .executeScript("arguments[0].click();", saveButton);
        }
    }

 
//    public String getEmployeeId() {
//        wait.until(ExpectedConditions.visibilityOf(employeeIdInput));
//        return employeeIdInput.getAttribute("value");
//    }
}