package com.crm.listeners;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.crm.Base_Class.HomePage_Base;

public class With_Screenshot extends HomePage_Base implements ITestListener {
	
	@Override
	public void onTestSatrt(ITestResult result) {
		String name = result.getMethod().getMethodName();
		// printing statement in advanced Selenium
		Reporter.log(name +"is onTestStart",true);
		}
	
	@Override
	public void onTestSuccess(ITestResult result) {
		String name = result.getMethod().getMethodName();
		// printing statement in advanced Selenium
		Reporter.log(name +"is onTestSuccess",true);
	}
	
	
	@Override
	public void OnTestFailure(ITestResult result) {
		String name = result.getMethod().getMethodName();
		Reporter.log(name +"isOnTestFailuure",true);
		String dynamicName=GenerateDynamicData.nameWithDateAndTime(name);
		TakesScreenshot ts=(TakesScreenshot) driver;
		File from = ts.getScreenshotAs(OutputType.FILE);
		File to = new File(""));
		try {
			FileHandler.copy(from, to);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		}
		
@Override
public void OnTestSkipped(ITestResult result) {
	String name = result.getMethod().getMethodName();
	// printing statement in advanced Selenium
	Reporter.log(name +"is onTestSkipped",true);
	}
@Override
public void OnStart(ITestResult context) {
	//String name = result.getMethod().getMethodName();
	// printing statement in advanced Selenium
	Reporter.log("is onStart",true);
}

@Override
public void OnFinish(ITestContext context) {
	//String name = result.getMethod().getMethodName();
	// printing statement in advanced Selenium
	Reporter.log("is onTestSkipped",true);
}
