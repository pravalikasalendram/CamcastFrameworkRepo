package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.WebDriverUtility;

public class AccountActivityPage {
	@FindBy(xpath = "//td[@id='accountId']")
	private WebElement accountid;
	@FindBy(xpath = "//td[@id='accountType']")
	private WebElement accounttype;
	@FindBy(xpath = "//td[@id='balance']")
	private WebElement blnc;
@FindBy(xpath="//h1[text()='Account Activity']")
private WebElement activity;
	public WebElement getAccid() {
		return this.accountid;
	}

	public WebElement getAcctype() {
		return this.accounttype;
	}

	public WebElement getBlnc() {
		return this.blnc;
	}

	WebDriverUtility wu = new WebDriverUtility();
	WebDriver driver;

	public AccountActivityPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public String acctype() {
		wu.waitForPageToLoad(driver);
		wu.waitForElementToBepresent(driver, activity);
		String result = accounttype.getText();
//		wu.waitForElementTextToBepresent(driver, accounttype, result);
		return result;
	}

	public String accno() {
		wu.waitForPageToLoad(driver);
		wu.waitForElementToBepresent(driver, activity);
		String result = accountid.getText();
//		wu.waitForElementTextToBepresent(driver, accountid, result);
		return result;
	}

}
