package Sign_up_Task;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Register_Page {
	@FindBy(xpath = "//a[text()='Register']")
	private WebElement REGISTRATION_MENU;
	@FindBy(id="gender-male")
	private WebElement MALE_GENDER_BUTTON;
	@FindBy(id="FirstName")
	private WebElement FIRST_NAME_TEXTBOX;
	@FindBy(id="LastName")
	private WebElement LAST_NAME_TEXTBOX;
	@FindBy(id="Email")
	private WebElement EMAIL_TEXTBOX;
	@FindBy(id="Password")
	private WebElement PASSWORD_TEXTBOX;
	@FindBy(id="ConfirmPassword")
	private WebElement CONFIRMPASSWORD_TEXTBOX;
	@FindBy(id="register-button")
	private WebElement REGISTER_BUTTON;
	@FindBy(xpath = "//div[@class='result']")
	private WebElement CONFIRMATION_MESSAGE;
	@FindBy(xpath = "//input[@class='button-1 register-continue-button']")
	private WebElement CONTINUE_BUTTON;
	@FindBy(xpath = "(//a[@class='account'])[1]")
	private WebElement MAIL_LINK;
	
	public Register_Page(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public void clickRegisterMenu()
	{
		REGISTRATION_MENU.click();
	}
	public void selectMaleGender()
	{
		MALE_GENDER_BUTTON.click();
	}
	public void setFirstName(String str)
	{
		FIRST_NAME_TEXTBOX.sendKeys(str);
	}
	public void setLastName(String str)
	{
		LAST_NAME_TEXTBOX.sendKeys(str);
	}
	public void setEmail(String str)
	{
		EMAIL_TEXTBOX.sendKeys(str);
	}
	public void setPassword(String str)
	{
		PASSWORD_TEXTBOX.sendKeys(str);
	}
	public void setConfirmpassword(String str)
	{
		CONFIRMPASSWORD_TEXTBOX.sendKeys(str);
	}
	public void clickRegisterbutton()
	{
		REGISTER_BUTTON.click();
	}
	public String getConfirmationMsg()
	{
		return CONFIRMATION_MESSAGE.getText();
	}
	public void clickContinueButton()
	{
		CONTINUE_BUTTON.click();
	}
	public String getMailInHomePage()
	{
		return MAIL_LINK.getText();
	}
}
