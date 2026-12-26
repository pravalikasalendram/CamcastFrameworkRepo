package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.ExcelUtility;
import genericUtility.FileUtility;

public class LoginPage {
	@FindBy(name = "username")
	private WebElement username;
	@FindBy(name = "password")
	private WebElement password;
	@FindBy(xpath = "//input[@value='Log In']")
	private WebElement login;
	@FindBy(xpath="//a[text()='Register']")
	private WebElement register;
	@FindBy(xpath="//p[@class='error']")
	private WebElement error;
	public LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	public WebElement getUsername()
	{
		return this.username;
	}
	public WebElement getPassword()
	{
		return this.password;
	}
	public WebElement getError()
	{
		return this.error;
	}
	public WebElement getLogin()
	{
		return this.login;
	}
	public WebElement getRegister()
	{
		return this.register;
	}
	FileUtility fu=new FileUtility();
	ExcelUtility eu=new ExcelUtility();
	
	public void navToLogin(String user,String pass)
	{
		username.sendKeys(user);
		password.sendKeys(pass);
		login.click();
	}
}
