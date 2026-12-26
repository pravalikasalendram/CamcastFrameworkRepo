package objectRepository;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.ExcelUtility;
import genericUtility.WebDriverUtility;

public class AccountOverviewPage {
	ExcelUtility eu = new ExcelUtility();
	WebDriverUtility wu = new WebDriverUtility();
//	@FindBy(xpath = "//table/tbody/tr")
//	private List<WebElement> accounttable;

	public AccountOverviewPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

//	public List<WebElement> getAccounttable() {
//		return this.accounttable;
//	}

//	public void traverse() {
//		List<WebElement> row = getAccounttable();
//		int count = row.size();
//		WebElement lastrow = row.get(count - 2);
//		
//	}

	public void clickOnAcc(WebDriver driver) throws Exception {
		String debitacc = eu.readingDataFromExcel("fund", 1, 1);

		WebElement ele = driver.findElement(By.xpath("//a[@href='activity.htm?id=" + debitacc + "']"));
		wu.waitForElementToBeClickable(driver, ele);
		ele.click();

	}
	public void clickOnAcc1(WebDriver driver) throws Exception {
		String debitacc = eu.readingDataFromExcel("fund", 2, 1);

		WebElement ele = driver.findElement(By.xpath("//a[@href='activity.htm?id=" + debitacc + "']"));
		wu.waitForElementToBeClickable(driver, ele);
		ele.click();

	}

	public void clickToAcc(WebDriver driver) throws Exception {
		String creditacc = eu.readingDataFromExcel("fund", 1, 2);

		WebElement ele = driver.findElement(By.xpath("//a[@href='activity.htm?id=" + creditacc + "']"));
		wu.waitForElementToBeClickable(driver, ele);
		ele.click();
	}
	public void clickToAcc1(WebDriver driver) throws Exception {
		String creditacc = eu.readingDataFromExcel("fund", 2, 2);

		WebElement ele = driver.findElement(By.xpath("//a[@href='activity.htm?id=" + creditacc + "']"));
		wu.waitForElementToBeClickable(driver, ele);
		ele.click();
	}
}
