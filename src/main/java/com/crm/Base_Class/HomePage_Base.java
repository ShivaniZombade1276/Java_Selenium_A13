package com.crm.Base_Class;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.crm.File_Utility.ReadFrom_Property;
import com.crm.pom.HomePage_OrangeHRM;
import com.crm.pom.Login;

public class HomePage_Base {
   public static WebDriver driver;
   private long Duration;
   
   @BeforeClass
   public void preCondititon() throws IOException{
	   String browser=ReadFrom_Property.readProperty("browser");
	   String url=ReadFrom_Property.readProperty("url");
	   if(browser.equalsIgnoreCase("chrome")) {
		   driver=new ChromeDriver();
	   }
	   else if(browser.equalsIgnoreCase("Edge")) {
		   driver=new EdgeDriver();
	   }
	   else if(browser.equalsIgnoreCase("Safari")) {
		   driver=new SafariDriver();
	   }
	   else if(browser.equalsIgnoreCase("Firefox")) {
		   driver=new FirefoxDriver();
	   }
	   else {
		   driver=new ChromeDriver();
	   }
	   driver.manage().window().maximize();
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	   driver.get(url);
   }
 @BeforeMethod
 public void login() throws IOException{
	 String username=ReadFrom_Property.readProperty("username");
	 String password=ReadFrom_Property.readProperty("password");
	 Login log=new Login(driver);
	 log.username().sendKeys(username);
	 log.password().sendKeys(password);
	 log.loginButton().click();
 }
 
@AfterMethod
public void logout() {
	HomePage_OrangeHRM home =new HomePage_OrangeHRM(driver);
	home.profileIcon().click();
	home.logout().click();
}
@AfterClass
public void postCondition() {
	driver.quit();
}
}
