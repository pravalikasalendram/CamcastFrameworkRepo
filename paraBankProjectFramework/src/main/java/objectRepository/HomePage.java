package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.WebDriverUtility;

public class HomePage {
	@FindBy(xpath = "//a[text()='Register']")
	private WebElement register;
	@FindBy(xpath = "//a[text()='Open New Account']")
	private WebElement openacc;
	@FindBy(xpath = "//a[text()='Accounts Overview']")
	private WebElement accountoverview;
	@FindBy(xpath = "//a[@href='logout.htm']")
	private WebElement logout;
	@FindBy(xpath = "//a[text()='Transfer Funds']")
	private WebElement fundCreate;
	@FindBy(xpath = "//a[text()='Withdraw Funds']")
	private WebElement withdrawLink;
	@FindBy(xpath = "//a[text()='Withdraw Funds']")
	private WebElement withdrawLink1;

	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getLogout() {
		return this.logout;
	}

	public WebElement getRegister() {
		return this.register;
	}

	public WebElement getFund() {
		return this.fundCreate;
	}

	public WebElement getOverview() {
		return this.accountoverview;
	}

	public WebElement getOpenacc() {
		return this.openacc;
	}

	public void navToRegister() {
		register.click();
	}

	WebDriverUtility wu = new WebDriverUtility();

	public void navToopenacc() {

		openacc.click();
	}

	public void navToOverview() {
		accountoverview.click();
	}

	public void navToLogout() {
		logout.click();
	}

	public void navToFund() {
		fundCreate.click();
	}
}
