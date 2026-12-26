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
import objectRepository.LoginPage;
import objectRepository.OpenAccountPage;
import objectRepository.RegisterPage;

public class FundTransfer {
	@Test
	public void openingAcc() throws Exception {
		FileUtility fu = new FileUtility();
		ExcelUtility eu = new ExcelUtility();
		JavaUtility ju = new JavaUtility();
		String browser = fu.readingData("browser");
		String url = fu.readingData("url");
		String userName = eu.readingDataFromExcel("login", 3, 0);
		String passWord = eu.readingDataFromExcel("login", 3, 1);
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
		hp.navToOverview();	
		AccountOverviewPage aop=new AccountOverviewPage(driver);
		aop.clickOnAcc(driver);
		AcountBalancePage abp=new AcountBalancePage(driver);
		FundTransferPage ftp = new FundTransferPage(driver);
		String initialDebitedAcc=abp.getBalance(driver).replace("$", "").trim();
		int iniFromBlnc=(int) Double.parseDouble(initialDebitedAcc);
		hp.navToOverview();	
		aop.clickToAcc(driver);
		String initialCreditedAcc=abp.getBalance(driver).replace("$", "").trim();
		int iniToBlnc=(int) Double.parseDouble(initialCreditedAcc);
		System.out.println("initial blnc of debited acc : "+initialDebitedAcc);
		System.out.println("initial blnc of credited acc : "+initialCreditedAcc);
		System.out.println("=======================");
		hp.navToFund();
		
		String amount=eu.readingDataFromExcel("fund", 1, 0);
		String debitacc=eu.readingDataFromExcel("fund", 2, 1);
		String creditacc=eu.readingDataFromExcel("fund", 2, 2);
//		System.out.println(debitacc);
//		System.out.println(creditacc);
		ftp.fundTransfer(amount,debitacc,creditacc);
		String amountTransfered=ftp.amountget(driver).replace("$", "");
		String debitedacc=ftp.fromAcc(driver);
		String creditedacc=ftp.toAcc(driver);
		System.out.println("==========================================================");
		if(amountTransfered.contains(amount)&&debitedacc.equals(debitacc)&&creditacc.equals(creditedacc))
		{
			System.out.println(amount+" : amount is verified");
		}else
		{
			System.out.println(amount+" : amount is not verified");
		}
		System.out.println("===============================================================");
		hp.navToOverview();	
		
		aop.clickOnAcc(driver);
		
		String finalDebitedAcc=abp.getBalance(driver).replace("$", "").trim();
		int finalFromBlnc=(int) Double.parseDouble(finalDebitedAcc);
		hp.navToOverview();	
		aop.clickToAcc(driver);
		String finalCreditedAcc=abp.getBalance(driver).replace("$", "").trim();
		int finalToBlnc=(int) Double.parseDouble(finalCreditedAcc);
		System.out.println("final blnc of debited acc : "+finalDebitedAcc);
		System.out.println("final blnc of credited acc : "+finalCreditedAcc);
		System.out.println("========================================================");
		int transferedAmount=iniFromBlnc-finalFromBlnc;
		
		int actualAmount=(int) Double.parseDouble(amountTransfered);
		System.out.println(transferedAmount+" : actual amount");
		System.out.println(amountTransfered+ " : transfered amount");
		System.out.println("=============================================================");
		if(transferedAmount==actualAmount)
		{
			System.out.println("amount is succesfully transfered from  "+debitacc+" to "+creditacc);
		}
		else
		{
			System.out.println("amount is not transfered from "+debitacc+" to "+creditacc);
		}
		System.out.println("=============================================================");
		int finaldebitedamount=finalToBlnc-iniToBlnc;
		if(finaldebitedamount==actualAmount)
		{
			System.out.println("amount is succesfully transfered from  "+debitacc+" to "+creditacc);
		}
		else
		{
			System.out.println("amount is not transfered from "+debitacc+" to "+creditacc);
		}
		System.out.println("==============================================");
		driver.quit();
	}
}
