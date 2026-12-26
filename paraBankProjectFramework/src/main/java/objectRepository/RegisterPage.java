package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.ExcelUtility;

public class RegisterPage {
	@FindBy(id = "customer.firstName")
	private WebElement firstname;
	@FindBy(id = "customer.lastName")
	private WebElement lastname;
	@FindBy(id = "customer.address.street")
	private WebElement addstreet;
	@FindBy(id = "customer.address.city")
	private WebElement addcity;
	@FindBy(id = "customer.address.state")
	private WebElement addstate;
	@FindBy(id = "customer.address.zipCode")
	private WebElement addzip;
	@FindBy(id = "customer.phoneNumber")
	private WebElement phone;
	@FindBy(id = "customer.ssn")
	private WebElement ssn;
	@FindBy(id = "customer.username")
	private WebElement username;
	@FindBy(id = "customer.password")
	private WebElement password;
	@FindBy(id = "repeatedPassword")
	private WebElement confirm;
	@FindBy(xpath = "//input[@value='Register']")
	private WebElement register;

	public RegisterPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getFirstname() {
		return this.firstname;
	}

	public WebElement getLastname() {
		return this.lastname;
	}

	public WebElement getAddstreet() {
		return this.addstreet;
	}

	public WebElement getAddcity() {
		return this.addcity;
	}

	public WebElement getAddstate() {
		return this.addstate;
	}

	public WebElement getSSn() {
		return this.ssn;
	}

	public WebElement getPhoneno() {
		return this.phone;
	}

	public WebElement getUsername() {
		return this.username;
	}

	public WebElement getPassword() {
		return this.password;
	}

	public WebElement getConfirm() {
		return this.confirm;
	}

	public WebElement getZipcode() {
		return this.addzip;
	}

	public WebElement getRegister() {
		return this.register;
	}

	ExcelUtility eu = new ExcelUtility();
	

	public void register(String fname, String lname, String addstr, String addc, String addsta, String addzi,
			String phoneno, String ssno, String user, String pw, String confirmpw) throws Exception {
		firstname.sendKeys(fname);
		lastname.sendKeys(lname);
		addstreet.sendKeys(addstr);
		addcity.sendKeys(addc);
		addstate.sendKeys(addsta);
		addzip.sendKeys(addzi);
		phone.sendKeys(phoneno);
		ssn.sendKeys(ssno);
		username.sendKeys(user);
		password.sendKeys(pw);
		confirm.sendKeys(confirmpw);
		register.click();
		
		
//		eu.writingBackToExcel("login1", 1, 0, user);
		eu.writingBackToExcel("login1", 1, 1, pw);
	}
}
