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
import objectRepository.RegistraationSuccessPage;

public class RegisterForParabankAcc {
	@Test
	public void register() throws Exception {
		FileUtility fu = new FileUtility();
		ExcelUtility eu = new ExcelUtility();
		JavaUtility ju = new JavaUtility();

		String firstname = eu.readingDataFromExcel("register", 1, 0);
		String lastname = eu.readingDataFromExcel("register", 1, 1);
		String addstreet = eu.readingDataFromExcel("register", 1, 2);
		String addcity = eu.readingDataFromExcel("register", 1, 3);
		String addstate = eu.readingDataFromExcel("register", 1, 4);
		String addzip = eu.readingDataFromExcel("register", 1, 5);
		String phone = eu.readingDataFromExcel("register", 1, 6);
		String ssn = eu.readingDataFromExcel("register", 1, 7);
		String username = eu.readingDataFromExcel("register", 1, 8) + "_" + ju.randomNum();
		String password = eu.readingDataFromExcel("register", 1, 9);
		String confirm = eu.readingDataFromExcel("register", 1, 10);
		String browser = fu.readingData("browser");
		String url = fu.readingData("url");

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
		RegisterPage rp = new RegisterPage(driver);
		HomePage hp = new HomePage(driver);

		WebDriverUtility wu = new WebDriverUtility();
		wu.waitForPageToLoad(driver);
		driver.get(url);
		hp.navToRegister();
		rp.register(firstname, lastname, addstreet, addcity, addstate, addzip, phone, ssn, username, password, confirm);
		System.out.println(username);
		RegistraationSuccessPage rsp = new RegistraationSuccessPage(driver);
		rsp.username();
		hp.navToLogout();

		String userName = eu.readingDataFromExcel("login1", 1, 0);
		String passWord = eu.readingDataFromExcel("login1", 1, 1);

		LoginPage lp = new LoginPage(driver);
		lp.navToLogin(userName, passWord);
		driver.quit();

	}
}
