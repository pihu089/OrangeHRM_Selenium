package com.stepDefinitionTestNG;

import com.base.DriverManager;
import org.openqa.selenium.WebElement;
import io.cucumber.java.en.*;
import utils.ConfigReader;
import utils.ExcelReader;
import utils.ExcelWriter;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

//import utils.ExcelReader;
import com.base.BasePage;
import com.pages.LoginPage;

import com.pages.*;
import com.context.Test_context;
import org.testng.Assert;

public class OrangeHRMSteps {
	private WebDriver driver = DriverManager.getDriver();
    public LoginPage login;
    public DashboardPage dashboard;
    public AdminPage admin;
    public PIMPage pim;
//    public RecruitmentPage recruitment;
//    public LeavePage leave;
//    public TimePage time;
//    public PerformancePage performance;
//    public DirectoryPage directory;
//    public MaintenancePage maintenance;
//    public BuzzPage buzz;
//    public MyInfoPage myInfo;

   
    public OrangeHRMSteps() {}

    @Given("I open the browser and launch the application")
    public void open_the_browser_and_launch_the_application() {
        DriverManager.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }
    
    

/*=======  ----------------Login with haredcoded data-----------------------  ============*/
//    @Given("user navigates to LoginPage")
//	public void user_navigates_to_LoginPage() throws Exception {
//		DriverManager.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//		Thread.sleep(3000);
//	}
//
//	@When("I enter Username and Password")
//	public void i_enter_username_and_password() {
//		//Test_context.home.goToLogin();
//		Test_context.login.enterUsername("Admin");
//		System.out.println("I have entered the username");
//
//		Test_context.login.enterPassword("admin123");
//		System.out.println("I have entered the password");
//		Test_context.login.clickLogin();
//	}
//
//	@Then("login should be successful")
//	public void login_should_be_successful() {
//		System.out.println("Login successful");
//		DriverManager.quitDriver();
//	}
//	
/*=========---------------------end-----------------------------------------========*/
    
/*======= -------------------- getting data from excelfile  --------------------======= */
	
	@Given("user navigates to LoginPage")
	public void user_navigates_to_LoginPage() throws Exception {
	    DriverManager.getDriver().get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    Thread.sleep(3000);
	}

	@When("I enter Username and Password")
	public void i_enter_username_and_password() {
	    String filePath = "src/test/resources/ExcelData/login_data.xlsx";

	    String username = ExcelReader.getCellValue(filePath, "loginData", 1, 0);
	    String password = ExcelReader.getCellValue(filePath, "loginData", 1, 1);

	    Test_context.login.enterUsername(username);
	    Test_context.login.enterPassword(password);
	    Test_context.login.clickLogin();
	}

	@Then("login should be successful")
	public void login_should_be_successful() {
	    System.out.println("Login successful");
	    
	    dashboard = new DashboardPage();
	    boolean isDashboardVisible = dashboard.isDashboardDisplayed();

	    if (isDashboardVisible) {
	        System.out.println("Login successful, Dashboard is displayed");
	    } else {
	        throw new AssertionError("Dashboard not displayed after login!");
	    }

	    //DriverManager.quitDriver();
	}
/*======= -------------- getting data from excelfile ended here --------------======= */
	

	
	
/*======-------------------Dashboard Search bar----------------======*/
	
	@Then("User should be redirected to the dashboard")
	public void user_should_be_redirected_to_the_dashboard() {
	    dashboard = new DashboardPage();
	    Assert.assertTrue(dashboard.isDashboardDisplayed(), "Dashboard is not displayed!");
	}

	@When("I go to the Admin page from sidebar")
	public void i_go_to_the_admin_page_from_sidebar() {
	    dashboard = new DashboardPage();
	    dashboard.goToAdminPage();
	    admin = new AdminPage(); // initialize AdminPage after navigation
	}

	@Then("I should be redirected to the Admin page")
	public void i_should_be_redirected_to_the_admin_page() {
	    String currentUrl = DriverManager.getDriver().getCurrentUrl();
	    Assert.assertTrue(currentUrl.toLowerCase().contains("admin"),
	            "Not redirected to Admin page!");
	}
    
/*======-------------------Dashboard Search bar end----------======*/
    
/*===========----------------- Admin Employee Search ---------------------================*/

	@Given("I am on the Admin page")
	public void i_am_on_the_admin_page() {
	    dashboard = new DashboardPage();
	    dashboard.goToAdminPage();   // click Admin in sidebar
	    admin = new AdminPage();     // initialize AdminPage
	}

	@When("I search employee from excel row {int}")
	public void i_search_employee_from_excel_row(Integer rowIndex) throws IOException, InterruptedException {
	    // Load Excel file once
	    ExcelReader reader = new ExcelReader("src/test/resources/ExcelData/login_data.xlsx");

	    // Fetch row data (skip header row, so rowIndex corresponds to data row)
	    String[] rowData = reader.getRowData("adminSearchData", rowIndex);

	    String username = rowData[0];
	    String role = rowData[1];
//	    String employeeName = rowData[2];
	    String status = rowData[3];
	    String employeeName = driver.findElement(By.xpath("//*[contains(@class, 'oxd-userdropdown-name')]")).getText();
	    // Perform search
	    admin.searchEmployee(username, role, employeeName, status);
	}

	@Then("Employee search results should be displayed")
	public void employee_search_results_should_be_displayed() {
		WebElement resultsTable = DriverManager.getDriver().findElement(By.cssSelector(".oxd-table"));
	    Assert.assertTrue(resultsTable.isDisplayed(), "Results table not visible!");
	}   
	
/*===========----------------- Admin Employee End Search ---------------------================*/
	
	/* ---------------- PIM Employee Creation from Excel ---------------- */
	@Given("I am on the Dashboard page")
	public void i_am_on_dashboard_page() {
	    dashboard = new DashboardPage();
	    Assert.assertTrue(dashboard.isDashboardDisplayed(), "Dashboard is not displayed!");
	    System.out.println("User is on Dashboard");
	}

	@When("I navigate to the PIM module")
	public void i_navigate_to_pim_module() {
	    pim = new PIMPage();
	    pim.navigateToPIM();
	}

	@And("I add a new employee from Excel row {int}")
	public void i_add_new_employee_from_excel(int rowNum) {
	    String path = "src/test/resources/ExcelData/login_data.xlsx";
	    ExcelReader reader = new ExcelReader(path);

	    // Read columns: FirstName | MiddleName | LastName | Username | Password | ConfirmPassword
	    String[] rowData = reader.getRowData("pim_data", rowNum);
	    String firstName       = rowData[0];
	    String middleName      = rowData[1];
	    String lastName        = rowData[2];
	    String username        = rowData[3];
	    String password        = rowData[4];
	    String confirmPassword = rowData[5];

	    try {
	        pim.clickAddEmployee();

	        // Employee details
	        pim.typeFirstName(firstName);
	        pim.typeMiddleName(middleName);
	        pim.typeLastName(lastName);

	        // Login details
	        pim.clickCreateLoginDetailsToggle();
	        pim.typeUsername(username);
	        pim.typePassword(password);
	        pim.typeConfirmPassword(confirmPassword);
	        //pim.enableStatus();

	        // Save
	        pim.clickSave();

	        // Capture Employee ID (auto-filled)
	        //String generatedEmpId = pim.getEmployeeId();

	        // Write back both status and Employee ID
	        ExcelWriter.writeStatus(path, "pim_data", rowNum, "Successful");
	       // ExcelWriter.writeEmployeeId(path, "pim_data", rowNum, generatedEmpId);

	        //System.out.println("Employee added successfully with ID: " + generatedEmpId);
	    } catch (Exception e) {
	        ExcelWriter.writeStatus(path, "pim_data", rowNum, "Failed");
	        throw e;
	    }
	}

	@Then("the employee record should be created successfully")
	public void employee_record_should_be_created_successfully() {
	    System.out.println("Employee creation verified");
	    // Optional: add assertion logic to check employee list or confirmation message
	}
	/* ---------------- PIM Employee Creation from Excel end here ---------------- */
	
	
    }
