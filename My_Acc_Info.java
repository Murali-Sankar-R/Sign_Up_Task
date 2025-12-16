package Sign_up_Task;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class My_Acc_Info {
	@FindBy(xpath = "(//a[@class='account'])[1]")
	private WebElement EMAIL_BUTTON;
	@FindBy(xpath = "//h1[text()='My account - Customer info']")
	private WebElement MY_ACCOUNTPAGE_HEADER;
	@FindBy(id="gender-male")
	private WebElement GENDER_TEXTBOX;
	@FindBy(id="FirstName")
	private WebElement FIRSTNAME_TEXTBOX;
	@FindBy(id="LastName")
	private WebElement LASTNAME_TEXTBOX;
	@FindBy(id="Email")
	private WebElement EMAIL_TEXTBOX;
	
	public My_Acc_Info(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public void clickEmailButtoninDashboard()
	{
		EMAIL_BUTTON.click();
	}
	public String getMyAccountPageHeading()
	{
		return MY_ACCOUNTPAGE_HEADER.getText();
	}
	public String getFirstName()
	{
		return FIRSTNAME_TEXTBOX.getAttribute("value");
	}
	public String getLastName()
	{
		return LASTNAME_TEXTBOX.getAttribute("value");
	}
	public String getEmail()
	{
		return EMAIL_TEXTBOX.getAttribute("value");
	}
	public boolean getGender()
	{
		return GENDER_TEXTBOX.isSelected();
	}
}
