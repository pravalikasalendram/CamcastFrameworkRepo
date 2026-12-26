package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.WebDriverUtility;

public class AcountBalancePage {
	@FindBy(xpath = "//td[@id = 'balance']")
	private WebElement balance;
	public AcountBalancePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	
	WebDriverUtility wu = new WebDriverUtility();
	public String getBalance(WebDriver driver) {
		wu.waitForPageToLoad(driver);
		wu.waitForElementTextToBepresent(driver, balance,"$");
		String initialBalance = this.balance.getText();
//		System.out.println(this.balance.getText());
		return initialBalance;
}}
