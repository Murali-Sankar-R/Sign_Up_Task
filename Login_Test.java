package Sign_up_Task;

import static org.testng.Assert.assertEquals;

import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Login_Test {
	public WebDriver driver;
	public String email;
	@BeforeClass
	public void open() {
		driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	@Test(priority = 1)
	public void registerUserTest() {
		Register_Page r=new Register_Page(driver);
		r.clickRegisterMenu();
		r.selectMaleGender();
		r.setFirstName("MuraliSankar");
		r.setLastName("R");
		email = generateNewEmail();
		r.setEmail(email);
		r.setPassword("Muralims112@");
		r.setConfirmpassword("Muralims112@");
		r.clickRegisterbutton();
		Assert.assertEquals(r.getConfirmationMsg(),"Your registration completed");
		r.clickContinueButton();
		Assert.assertEquals(r.getMailInHomePage(),email);
	}
	@Test(priority = 2,dependsOnMethods = "registerUserTest")
	public void myAccountVerificationTest() {
		My_Acc_Info i = new My_Acc_Info(driver);
		i.clickEmailButtoninDashboard();
		Assert.assertEquals(i.getMyAccountPageHeading(),"My account - Customer info");
		Assert.assertEquals(i.getFirstName(),"MuraliSankar");
		Assert.assertEquals(i.getLastName(),"R");
		Assert.assertEquals(i.getEmail(),email);
		Assert.assertTrue(i.getGender());
	}
	public String generateNewEmail() {
		return new Date().toString().replaceAll(" ","").replaceAll(":","")+"@gmail.com";
	}
	@AfterClass
	public void close() {
		driver.quit();
	}
}
