package adminModule;

import static org.testng.Assert.assertTrue;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.crm.Base_Class.HomePage_Base;
import com.crm.File_Utility.ReadFrom_Excel;
import com.crm.javaUtility.Generate_Dynamic_Data;
import com.crm.pom.Admin;
import com.crm.pom.HomePage_OrangeHRM;
import com.sun.tools.javac.util.List;

public class Admin_OrangeHRM extends HomePage_Base{
	@Test
	public void tc_0020() throws IOException, InterruptedException {
		HomePage_OrangeHRM home=new HomePage_OrangeHRM(driver);
		home.admin().click();
		Admin admin = new Admin(driver);
		admin.Add_plus().click();
		
		Actions act=new Actions(driver);
		act.click(admin.UserRole()).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		act.click(admin.Status()).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		
		String password = ReadFrom_Excel.single("Sheet1", 1,2);
		admin.Password().sendKeys(password);
		
		String empName=ReadFrom_Excel.single("Sheet1", 1, 3);
		admin.Employee_Nmae().sendKeys(empName);
		Thread.sleep(2000);
		
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		String username=Generate_Dynamic_Data.dynamicName(ReadFrom_Excel.single("Sheet1", 1, 4));
		System.out.println(username);
		
		admin.UserName().sendKeys(username);
		admin.ConfirmPassword().sendKeys(password);
		admin.save().click();
		List<WebElement> adminUser = driver.findElement(By.xpath("//div[text()='"+username+"']"));
		assertTrue(adminUser.size()>0,"Admin is not created");
		Reporter.log("Admin is created Successfully....",true);
	}

}
