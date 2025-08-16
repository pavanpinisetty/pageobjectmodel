package com.pageobjectmodel.testcases;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.pageobjectmodel.base.Testbase;

public class LoginTest extends Testbase {

	@Test
	public void loginAs() {
		
		driver.findElement(By.xpath(OR.getProperty("button"))).click();
		
		
	}
}
