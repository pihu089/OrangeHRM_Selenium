package com.pages;

import com.base.BasePage;
import com.base.DriverManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DashboardPage extends BasePage {

    // Dashboard header
    @FindBy(xpath = "//h6[text()='Dashboard']")
    private WebElement dashboardHeader;

    // Sidebar Admin menu
    @FindBy(xpath = "//span[text()='Admin']")
    private WebElement adminMenu;

    public DashboardPage() {
        super();
    }

    
    public boolean isDashboardDisplayed() {
        return dashboardHeader.isDisplayed();
    }

    
    public void goToAdminPage() {
        click(adminMenu);
    }
}