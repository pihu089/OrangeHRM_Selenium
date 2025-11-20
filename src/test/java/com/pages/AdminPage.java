package com.pages;

import com.base.BasePage;
import com.base.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class AdminPage extends BasePage {

    private WebDriverWait wait;

    // Username field in Admin search form
    @FindBy(xpath="//input[@class='oxd-input oxd-input--active']")
    private WebElement usernameField;
    private By firstSuggestion = By.xpath("//div[@role='listbox']//div[contains(@class, 'oxd-autocomplete-option')]");
    private By employeeNameField = By.xpath("//label[text()='Employee Name']/following::input[1]");
    
    // Employee Name field
//    @FindBy(xpath="//input[contains(@class,'oxd-autocomplete-text-input')]")
//    @FindBy(xpath="//input[@placeholder='Type for hints...']")
//    private WebElement employeeNameField;


    // User Role dropdown (first select)
    @FindBy(xpath="(//div[@class='oxd-select-text-input'])[1]")
    private WebElement userRoleDropdown;

    // Status dropdown (second select)
    @FindBy(xpath="(//div[@class='oxd-select-text-input'])[2]")
    private WebElement statusDropdown;


    // Search and Reset buttons
    @FindBy(xpath="//button[normalize-space()='Search']")
    private WebElement searchButton;

    @FindBy(xpath="//button[@type='reset']")
    private WebElement resetButton;

    public AdminPage() {
        super();
        wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(10));
        PageFactory.initElements(DriverManager.getDriver(), this);
    }

    public void enterUsername(String username) {
        wait.until(ExpectedConditions.elementToBeClickable(usernameField)).click();
        usernameField.clear();
        usernameField.sendKeys(username);
        System.out.println("Typing username: " + username);
    }


    public void selectUserRole(String role) {
        wait.until(ExpectedConditions.elementToBeClickable(userRoleDropdown)).click();
        // Ensure dropdown options are visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='option']")));

        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//div[@role='option' and contains(.,'" + role + "')]")));
        option.click();
    }


  
//    public void enterEmployeeName(String empName) throws InterruptedException {
//        
//    	WebElement field = DriverManager.getDriver().findElement(employeeNameField);
//        wait.until(ExpectedConditions.elementToBeClickable(field)).click();
//        field.clear();
//        field.sendKeys(empName);
//        Thread.sleep(2000);
//        // Wait for autocomplete suggestions
//        WebElement firstSuggestionElement = wait.until(
//            ExpectedConditions.elementToBeClickable(firstSuggestion)
//        );
//        firstSuggestionElement.click();
//
//        System.out.println("Selected first employee suggestion: " + firstSuggestionElement.getText());
//    }
    
    
    public void enterEmployeeName(String empName) throws InterruptedException {
        WebElement field = DriverManager.getDriver().findElement(employeeNameField);
        wait.until(ExpectedConditions.elementToBeClickable(field)).click();
        field.clear();
        field.sendKeys(empName);

        // Wait for autocomplete suggestions
        WebElement firstSuggestionElement = wait.until(
            ExpectedConditions.elementToBeClickable(firstSuggestion)
        );

        // Capture text BEFORE clicking to avoid stale element
        String suggestionText = firstSuggestionElement.getText();
        firstSuggestionElement.click();

        System.out.println("Selected first employee suggestion: " + suggestionText);
    }



//    public void selectStatus(String status) {
//        // Click the dropdown (locator points to <i>, so click its parent)
//        wait.until(ExpectedConditions.elementToBeClickable(statusDropdown)).click();
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='option']")));
//        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
//            By.xpath("//div[@role='option']//span[normalize-space()='" + status + "']")));
//        option.click();
//        System.out.println("Selected status: " + status);
//    }

    public void selectStatus(String status) {
        WebDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String normalizedStatus = status.trim();

        // Open dropdown
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("(//div[@class='oxd-select-text-input'])[2]")
        ));
        dropdown.click();
        System.out.println("Dropdown opened for status selection.");

        // Wait for options to be visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='listbox']")));

        // Select option
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//div[@role='option']//span[normalize-space()='" + normalizedStatus + "']")
        ));
        option.click();
        System.out.println("Selected status: " + normalizedStatus);

        // Verify dropdown value updated
        String selectedValue = dropdown.getText();
        System.out.println("Dropdown now shows: " + selectedValue);
    }
    
    

    public void clickSearch() {
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
        System.out.println("Search button clicked");

        // Wait for results table
        WebElement resultsTable = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".oxd-table"))
        );
        System.out.println("Results table displayed: " + resultsTable.isDisplayed());
    }
    
    
//    List<WebElement> tables = DriverManager.getDriver().findElements(By.xpath("//div[contains(@class,'oxd-table')]"));
//    System.out.println("Tables found: " + tables.size());
//    for (WebElement t : tables) {
//        System.out.println("Table HTML: " + t.getAttribute("outerHTML"));
//    }
    
    
    public void clickReset() {
        wait.until(ExpectedConditions.elementToBeClickable(resetButton)).click();
    }

    public void searchEmployee(String username, String role, String empName, String status) throws InterruptedException {
        enterUsername(username);
        selectUserRole(role);
        enterEmployeeName(empName);
        selectStatus(status);
        clickSearch();
    }
}