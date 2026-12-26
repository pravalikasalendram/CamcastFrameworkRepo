package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.ExcelUtility;

public class RegistraationSuccessPage {
	@FindBy(xpath = "//h1")
	private WebElement header;

	public RegistraationSuccessPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getHeader() {
		return this.header;
	}

	ExcelUtility eu = new ExcelUtility();

	public void username() throws Exception {
		String[] user = header.getText().split(" ");
		String data = user[1];
		eu.writingBackToExcel("login1", 1, 0, data);

	}
}
