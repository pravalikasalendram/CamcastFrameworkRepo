package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.WebDriverUtility;

public class FundTransferPage {
	@FindBy(xpath="//input[@id='amount']")
	private WebElement amounttransfer;
	@FindBy(xpath="//select[@id='fromAccountId']")
	private WebElement debitacc;
	@FindBy(xpath = "//select[@id='toAccountId']")
	private WebElement creditacc;
	@FindBy(xpath = "//input[@value='Transfer']")
	private WebElement transfer;
	@FindBy(xpath = "//span[@id='amountResult']")
	private WebElement amountresult;
	@FindBy(xpath = "//span[@id='fromAccountIdResult']")
	private WebElement fromAcc;
	@FindBy(xpath = "//span[@id='toAccountIdResult']")
	private WebElement toAcc;
	
	

	public FundTransferPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getAmountTransfer() {
		return this.amounttransfer;
	}

	public WebElement getDebitAcc() {
		return this.debitacc;
	}
	public WebElement getToAcc() {
		return this.toAcc;
	}
	public WebElement getAmount() {
		return this.amountresult;
	}
	public WebElement getFromAcc() {
		return this.fromAcc;
	}

	public WebElement getCreditAcc() {
		return this.creditacc;
	}

	WebDriverUtility wu = new WebDriverUtility();
	
	
	public void fundTransfer(String amount, String debitAcc, String  creditAcc) {
		this.amounttransfer.sendKeys(amount);
		debitacc.click();
		wu.selectByVisibleText(debitacc, debitAcc);
		creditacc.click();
		wu.selectByVisibleText(creditacc, creditAcc);
		transfer.click();
	}public String amountget(WebDriver driver) 
	{
		wu.waitForPageToLoad(driver);
		wu.waitForElementToBepresent(driver, amountresult);
		return amountresult.getText();
	}
	public String fromAcc(WebDriver driver) 
	{
		wu.waitForPageToLoad(driver);
		wu.waitForElementToBepresent(driver, fromAcc);
		String dacc=getFromAcc().getText();
		
		return dacc;
	}
	public String toAcc(WebDriver driver) 
	{
		wu.waitForPageToLoad(driver);
		wu.waitForElementToBepresent(driver, toAcc);
		String dacc=getToAcc().getText();
		
		return dacc;
	}
	
}
