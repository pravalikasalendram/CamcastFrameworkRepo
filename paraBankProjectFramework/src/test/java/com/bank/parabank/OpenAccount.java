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
import objectRepository.AccountActivityPage;
import objectRepository.AccountOverviewPage;
import objectRepository.HomePage;
import objectRepository.LoginPage;
import objectRepository.OpenAccountPage;
import objectRepository.RegisterPage;

public class OpenAccount {
	@Test
	public void openingAcc() throws Exception {
		FileUtility fu = new FileUtility();
		ExcelUtility eu = new ExcelUtility();
		JavaUtility ju = new JavaUtility();
		String browser = fu.readingData("browser");
		String url = fu.readingData("url");
		String userName = eu.readingDataFromExcel("login1", 1, 0);
		String passWord = eu.readingDataFromExcel("login1", 1, 1);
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
		HomePage hp = new HomePage(driver);
		WebDriverUtility wu = new WebDriverUtility();
		wu.waitForPageToLoad(driver);
		driver.get(url);
		RegisterPage rp = new RegisterPage(driver);

		LoginPage lp = new LoginPage(driver);
		lp.navToLogin(userName, passWord);
		OpenAccountPage oap = new OpenAccountPage(driver);
		hp.navToopenacc();
		oap.openAccount(driver);
		AccountActivityPage aap = new AccountActivityPage(driver);
		oap.result(driver);
		String result = oap.result(driver).trim();
		oap.accountopen();
		String accountNum = aap.accno();

		if (accountNum.equals(result)) {
			System.out.println(accountNum + " : created succesfull");
		} else {
			System.out.println(accountNum + " : not created");
		}
		String acctype = aap.acctype();
		String accType = eu.readingDataFromExcel("openacc", 1, 0);

		if (accType.equals(acctype)) {
			System.out.println(acctype + " : created");
		} else {
			System.out.println(acctype + " : not created");
		}

		System.out.println("balance :" + aap.getBlnc().getText());

		driver.quit();
	}
}
