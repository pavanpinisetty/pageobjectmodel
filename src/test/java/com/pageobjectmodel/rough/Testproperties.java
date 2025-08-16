package com.pageobjectmodel.rough;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Testproperties {

	
	public static void main(String[] args) throws IOException {
		
		Properties Config = new Properties();
		Properties OR = new Properties();
 		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\resources\\properties\\Config.properties");
 		fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\resources\\properties\\OR.properties");
 		Config.load(fis);
 		OR.load(fis);
 		
	}
	
}
