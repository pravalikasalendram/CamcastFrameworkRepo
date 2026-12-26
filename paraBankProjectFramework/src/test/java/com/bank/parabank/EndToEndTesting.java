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
import objectRepository.AcountBalancePage;
import objectRepository.FundTransferPage;
import objectRepository.HomePage;
import objectRepository.OpenAccountPage;
import objectRepository.RegisterPage;

public class EndToEndTesting {
	@Test
	public void endToEnd() throws Exception {
		FileUtility fu = new FileUtility();
		ExcelUtility eu = new ExcelUtility();
		JavaUtility ju = new JavaUtility();
		WebDriverUtility wu = new WebDriverUtility();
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
		WebDriver driver;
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
		wu.waitForPageToLoad(driver);
		driver.get(url);
		hp.navToRegister();

		rp.register(firstname, lastname, addstreet, addcity, addstate, addzip, phone, ssn, username, password, confirm);
		hp.navToopenacc();
		OpenAccountPage oap = new OpenAccountPage(driver);
		oap.openAccount(driver);
		String resultid = oap.result(driver).trim();
		System.out.println("IdLink : " + resultid);
		System.out.println("====================================");
		oap.accountopen();
		AccountActivityPage aap = new AccountActivityPage(driver);
		String accountNum = aap.accno();
		if (accountNum.equals(resultid)) {
			System.out.println(accountNum + " : created successfull");
		} else {
			System.out.println(accountNum + " : not created");
		}
		System.out.println("customer1acc : " + accountNum);
		eu.writingBackToExcel("fund", 1, 1, accountNum);

		String acctype = aap.acctype();
		String accType = eu.readingDataFromExcel("openacc", 1, 0);

		if (accType.equals(acctype)) {
			System.out.println(acctype + " : created");
		} else {
			System.out.println(acctype + " : not created");
		}
		System.out.println("balance :" + aap.getBlnc().getText());
		System.out.println("===================================");

		hp.navToopenacc();
		wu.waitForPageToLoad(driver);
		oap.openAccount(driver);
		oap.accountopen();
		String customeraccount = aap.accno();
		System.out.println("customer2acc: " + customeraccount);
		hp.navToOverview();
		eu.writingBackToExcel("fund", 1, 2, customeraccount);
		AccountOverviewPage aop = new AccountOverviewPage(driver);
		aop.clickOnAcc1(driver);
		AcountBalancePage abp = new AcountBalancePage(driver);
		FundTransferPage ftp = new FundTransferPage(driver);
		String initialDebitedAcc = abp.getBalance(driver).replace("$", "").trim();
		int iniFromBlnc = (int) Double.parseDouble(initialDebitedAcc);
		hp.navToOverview();
		aop.clickToAcc1(driver);
		String initialCreditedAcc = abp.getBalance(driver).replace("$", "").trim();
		int iniToBlnc = (int) Double.parseDouble(initialCreditedAcc);
		System.out.println("initial blnc of debited acc : " + initialDebitedAcc);
		System.out.println("initial blnc of credited acc : " + initialCreditedAcc);
		hp.navToFund();

		String amount = eu.readingDataFromExcel("fund", 1, 0);
		String debitacc = eu.readingDataFromExcel("fund", 2, 1);
		String creditacc = eu.readingDataFromExcel("fund", 2, 2);
		ftp.fundTransfer(amount, debitacc, creditacc);
		String amountTransfered = ftp.amountget(driver).replace("$", "");
		String debitedacc = ftp.fromAcc(driver);
		String creditedacc = ftp.toAcc(driver);
		System.out.println("==========================================================");
		if (amountTransfered.contains(amount) && debitedacc.equals(debitacc) && creditacc.equals(creditedacc)) {
			System.out.println(amount + " : amount is verified");
		} else {
			System.out.println(amount + " : amount is not verified");
		}
		System.out.println("===============================================================");
		hp.navToOverview();

		aop.clickOnAcc1(driver);

		String finalDebitedAcc = abp.getBalance(driver).replace("$", "").trim();
		int finalFromBlnc = (int) Double.parseDouble(finalDebitedAcc);
		hp.navToOverview();
		aop.clickToAcc1(driver);
		String finalCreditedAcc = abp.getBalance(driver).replace("$", "").trim();
		int finalToBlnc = (int) Double.parseDouble(finalCreditedAcc);
		System.out.println("final blnc of debited acc : " + finalDebitedAcc);
		System.out.println("final blnc of credited acc : " + finalCreditedAcc);
		System.out.println("========================================================");
		int transferedAmount = iniFromBlnc - finalFromBlnc;

		int actualAmount = (int) Double.parseDouble(amountTransfered);
		System.out.println(transferedAmount + " : actual amount");
		System.out.println(amountTransfered + " : transfered amount");
		System.out.println("=============================================================");
		if (transferedAmount == actualAmount) {
			System.out.println("amount is succesfully transfered from  " + debitacc + " to " + creditacc);
		} else {
			System.out.println("amount is not transfered from " + debitacc + " to " + creditacc);
		}
		System.out.println("=============================================================");
		int finaldebitedamount = finalToBlnc - iniToBlnc;
		if (finaldebitedamount == actualAmount) {
			System.out.println("amount is succesfully transfered from  " + debitacc + " to " + creditacc);
		} else {
			System.out.println("amount is not transfered from " + debitacc + " to " + creditacc);
		}

		driver.quit();

	}
}
