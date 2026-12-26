package com.bank.parabank;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import genericUtility.ExcelUtility;
import genericUtility.FileUtility;
import genericUtility.JavaUtility;
import genericUtility.WebDriverUtility;
import objectRepository.HomePage;
import objectRepository.LoginPage;
import objectRepository.RegisterPage;

public class LoginWithInvalidInput {
	@Test
	public void login() throws Exception {
		FileUtility fu = new FileUtility();
		ExcelUtility eu = new ExcelUtility();
		JavaUtility ju = new JavaUtility();
		String browser = fu.readingData("browser");
		String url = fu.readingData("url");
		String userName = eu.readingDataFromExcel("login", 1, 0);
		String passWord = eu.readingDataFromExcel("login", 2, 1);
		WebDriver driver = null;
		if (browser.equals("chrome")) {
			driver = new ChromeDriver();

		} else if (browser.equals("edge")) {
			driver = new EdgeDriver();

		} else if (browser.equals("firefox")) {
			driver = new FirefoxDriver();

		} else {
			driver = new ChromeDriver();

		}
		WebDriverUtility wu=new WebDriverUtility ();
				wu.waitForPageToLoad(driver);
				driver.get(url);
		RegisterPage rp = new RegisterPage(driver);
		HomePage hp = new HomePage(driver);
		LoginPage lp=new LoginPage(driver);
		lp.navToLogin(userName, passWord);
		 String error=lp.getError().getText();
		 System.out.println(error);
		driver.quit();
}}
