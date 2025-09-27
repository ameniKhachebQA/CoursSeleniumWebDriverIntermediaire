package com.firstpart;


import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.Reporter;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestNGAssertions {

	WebDriver driver;

	@BeforeSuite
	public void setUp() {

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}

//	@Test(priority = 2)
//	public void CloseBrowser() {
//		driver.close();
//		Reporter.log("Driver Closed After Testing");
//	}
	

	// Soft Assert in TestNG
	


	@Test(priority = 1)
	public void OpenBrowser() {
		
		Reporter.log(
				"This test verifies the current selenium compatibility with TestNG by launching the chrome driver");
		Reporter.log("Launching Google Chrome Driver version 81 for this test");
		driver.get("https://demoqa.com/");
		
		SoftAssert softassert = new SoftAssert();
		
		Reporter.log("The website used was DemoQA for this test", true);
		String expectedTitle = "DEMOQA";
		String originalTitle = driver.getTitle();
		System.out.println(originalTitle);
		// Okay
		softassert.assertEquals(originalTitle, expectedTitle);
		System.out.println("*** Checking For The Second Title ***");
		// Checking title for ToolsQA – Demo Website to Practice Automation – Demo
		// Website to Practice Automation
		//provoquer une erreur 
		softassert.assertEquals(originalTitle,
				"ToolsQA – Demo Website to Practice Automation – Demo Website to Practice Automation");

		softassert.assertSame(originalTitle, expectedTitle, "L'élément n'est pas visible");
		softassert.assertTrue(originalTitle.contains("asma"), "Le titre de la page ne contient pas le texte attendu");
//softassert.assertTrue(originalTitle.contains("Ramy el haramy"), "Ramy mahouch hARMY");
		softassert.assertAll();
	}
	
	@Test

	public void testAssertFunctions() {
	
		driver.navigate().to("https://www.browserstack.com/");
		String ActualTitle = driver.getTitle();
		String verifyAssertNull=null;
		String ExpectedTitle = "Most Reliable App & Cross Browser Testing Platform | BrowserStack";
		
	
		Boolean verifyTitleIsPresent=driver.getTitle().equalsIgnoreCase("Most Reliable App & Cross Browser Testing Platform | BrowserStack");
		
		
	
		
		Boolean verifyTitleIsChanged = driver.getTitle().equalsIgnoreCase("Testing Platform | BrowserStack"); 
		
		
		
		
		System.out.println(verifyTitleIsPresent );
		System.out.println(verifyTitleIsChanged );
		assertEquals(ExpectedTitle, ActualTitle);

		assertNotEquals(ExpectedTitle, "browserstack");
		
		assertTrue(verifyTitleIsPresent);
		assertFalse(verifyTitleIsChanged);
		assertNotNull(verifyTitleIsPresent);
		assertNull(verifyAssertNull);
	}
	}
