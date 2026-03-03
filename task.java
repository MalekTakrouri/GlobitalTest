package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.UUID;

public class MalekTest{

    WebDriver driver;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @BeforeMethod
    public void openWebsite() {
        driver.get("https://automationexercise.com/");
    }

    @Test(priority = 1)
    public void Registration() {
        String firstName = "Malek";
        String lastName = "Tak";
        String username = "Malek01";
        String password = "TestMalek@123";
        String email = firstName + "." + lastName + "@example.com";



        driver.findElement(By.xpath("//a[@href='/login']")).click();

        driver.findElement(By.name("name")).sendKeys(username);
        driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys(email);
        driver.findElement(By.xpath("//button[@data-qa='signup-button']")).click();

        WebElement accountInfo = driver.findElement(By.xpath("//b[contains(text(),'Enter Account Information')]"));
        Assert.assertTrue(accountInfo.isDisplayed(), "Account Information page not displayed!");


        driver.findElement(By.id("id_gender1")).click();
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("days")).sendKeys("15");
        driver.findElement(By.id("months")).sendKeys("February");
        driver.findElement(By.id("years")).sendKeys("2001");

        driver.findElement(By.id("first_name")).sendKeys(firstName);
        driver.findElement(By.id("last_name")).sendKeys(lastName);
	driver.findElement(By.id("company")).sendKeys("globitel");
        driver.findElement(By.id("address1")).sendKeys("Jubaiha");
	driver.findElement(By.id("country")).sendKeys("Canada");
        driver.findElement(By.id("state")).sendKeys("Amman");
        driver.findElement(By.id("city")).sendKeys("Jordan");
        driver.findElement(By.id("zipcode")).sendKeys("90001");
        driver.findElement(By.id("mobile_number")).sendKeys("08799456");
        driver.findElement(By.xpath("//button[@data-qa='create-account']")).click();

        // Validate success message
        WebElement successMsg = driver.findElement(By.xpath("//b[contains(text(),'Account Created!')]"));
        Assert.assertTrue(successMsg.isDisplayed(), "Account did not created successfully!");

        System.out.println("Positive Scenario Test Passed");

	driver.findElement(By.xpath("//button[@data-qa='continue-button']")).click();
    }

    @Test(priority = 2)
    public void RegistrationWithError() {

        String existingEmail = "existinguser@mail.com"; // Must already exist

        driver.findElement(By.xpath("//a[@href='/login']")).click();

        driver.findElement(By.name("name")).sendKeys("Malek Test");
        driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys(existingEmail);
        driver.findElement(By.xpath("//button[@data-qa='signup-button']")).click();


        WebElement error = driver.findElement(By.xpath("//p[contains(text(),'Email Address already exist!')]"));
        Assert.assertTrue(error.isDisplayed(), "Error message for existing email not displayed!");

        System.out.println("Negative Scenario Test Passed");
    }



	@Test(priority = 3)
	public void addItemToCartAndVerify() {

    	driver.findElement(By.xpath("//a[@href='/products']")).click();


   	driver.findElement(By.xpath("(//a[contains(text(),'Add to cart')])[1]")).click();
	driver.findElement(By.xpath("(//a[contains(text(),'Add to cart')])[43]")).click();

    	driver.findElement(By.xpath("//u[contains(text(),'View Cart')]")).click();


   	 WebElement productName = driver.findElement(By.xpath("//td[@class='cart_description']//a"));
   	 Assert.assertTrue(productName.isDisplayed(), "Cart is empty!");


   	 WebElement quantity = driver.findElement(By.xpath("//button[@class='disabled']"));
   	 Assert.assertEquals(quantity.getText(), "1", "Quantity is not 1!");


   	 WebElement price = driver.findElement(By.xpath("//td[@class='cart_price']/p"));
   	 WebElement total = driver.findElement(By.xpath("//td[@class='cart_total']/p"));
	 Assert.assertEquals(total.getText(), price.getText(), "Total price does not match unit price!");

   	 System.out.println("Add to Cart Test Passed!");
   	 }
}
