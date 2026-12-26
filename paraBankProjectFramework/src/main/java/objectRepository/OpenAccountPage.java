package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.ExcelUtility;
import genericUtility.WebDriverUtility;

public class OpenAccountPage {
	@FindBy(id = "type")
	private WebElement acctype;
	@FindBy(id = "fromAccountId")
	private WebElement accid;
	@FindBy(xpath = "//input[@value='Open New Account']")
	private WebElement createbtn;
	@FindBy(xpath = "//a[@id='newAccountId']")
	private WebElement resultid;

	WebDriver driver;

	public WebElement getAcctype() {
		return this.acctype;
	}

	public WebElement getAccid() {
		return this.accid;
	}

	public WebElement getCreatebtn() {
		return this.createbtn;
	}

	public WebElement getResultid() {
		return this.resultid;
	}

	public OpenAccountPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	ExcelUtility eu = new ExcelUtility();
	WebDriverUtility wu = new WebDriverUtility();

	public void openAccount(WebDriver driver) throws Exception {

		String accvalue = eu.readingDataFromExcel("openacc", 1, 0);
		wu.waitForElementToBepresent(driver, acctype);
		acctype.click();
		wu.selectByVisibleText(acctype, accvalue);
		wu.actions(driver, accid);
		accid.click();
		createbtn.click();

	}

	public String result(WebDriver driver) {

		wu.fluentWait(driver, resultid);
		String result = resultid.getText();
		return result;

	}

	public void accountopen() {
		resultid.click();
	}

}
