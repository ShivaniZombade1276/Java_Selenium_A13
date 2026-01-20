package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Admin {
    @FindBy(xpath = "//button[@class=oxd-button oxd-button--medium oxd-button--secondary]")
    private WebElement add_plus;

    @FindBy(xpath = "//div[text()='-- Select --']")
    private WebElement userRole;

    @FindBy(xpath = "(//div[text()='-- Select --'])[2]")
    private WebElement status;
    
    @FindBy(xpath = "//input[@type='password']")
    private WebElement password;
    
    @FindBy(xpath = "//input[@placeholder='Type for hints...']")
    private WebElement employee_Name;
    
    @FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
    private WebElement userName;
    
    @FindBy(xpath = "(//input[@type='password'])[2]")
    private WebElement confirmPassword;
    
    @FindBy(xpath = "//button[text()=' Save ']")
    private WebElement saveButton;
    
    public Admin(WebDriver driver) {
    	PageFactory.initElements(driver, this);
    }
    public WebElement Add_plus() {
    	return add_plus;
     }
    public WebElement UserRole() {
    	return userRole;
    }
    
    public WebElement Status() {
    	return status;
    }
    
    public WebElement  Password() {
    	return password;
     }
    public WebElement Employee_Nmae() {
    	return employee_Name;
    }
    public WebElement UserName() {
    	return userName;
    }
    public WebElement ConfirmPassword() {
    	return confirmPassword;
    }
    public WebElement SaveButton() {
    	return saveButton;
    }
}
