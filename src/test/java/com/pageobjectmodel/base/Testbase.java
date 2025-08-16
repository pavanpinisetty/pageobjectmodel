package com.pageobjectmodel.base;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class Testbase {

	/*
	 * Web driver properties logs extent report DB Excel
	 * 
	 */
	public static WebDriver driver;
	public static Properties Config = new Properties();
	public static Properties OR = new Properties();
	public static FileInputStream fis;
	public static FileInputStream cfis;
	@BeforeSuite
    public void setUP()  {
    	if(driver == null)
    	{
     		
			try {
				cfis = new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\resources\\properties\\Config.properties");
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
     		try {
				fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\resources\\properties\\OR.properties");
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
     		try {
				Config.load(cfis);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
     		try {
				OR.load(fis);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
     		
     		if(Config.getProperty("browser").equals("firefox")) {
     			
     			System.setProperty("webdriver.gecko.driver", System.getProperty("user.dir") + "\\src\\test\\resources\\executables\\geckodriver.exe");
     			
     			driver = new FirefoxDriver();
     			
     		}
     		else if(Config.getProperty("browser").equals("chrome")) {
     			
     			System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\src\\test\\resources\\executables\\chromedriver.exe");
     			
     			driver = new ChromeDriver();
     		}
     		
else if(Config.getProperty("browser").equals("edge")) {
     			
     			System.setProperty("webdriver.edge.driver", System.getProperty("user.dir") + "\\src\\test\\resources\\executables\\msedgedriver.exe");
     			
     			driver = new EdgeDriver();
}	
     		
     		driver.get(Config.getProperty("testsiteurl"));
     		
     		driver.manage().window().maximize();
     		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	}
    		
    }

	@AfterSuite
	public void teardown() {
		if(driver!= null) {
		driver.quit();

	}
	}
}
