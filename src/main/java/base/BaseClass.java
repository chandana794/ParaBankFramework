package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseClass {
//	protected WebDriver driver;//if it is public your driver object is accessble to every class which breaks encapsulation, there is a possibility of closing
	//driver by mistake, protected gives controlled access where ever it is required,
	   
	// ThreadLocal for parallel-safe driver
	    protected static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	    // Helper method to access the driver for current thread
	    protected WebDriver getDriver() {
	        return driver.get();//to get the driver object for current thread
	    }

	    @BeforeMethod
	    public void setUp() {
	        // Create a new ChromeDriver instance for the current thread
	        driver.set(new ChromeDriver());

	        // Maximize window
	        getDriver().manage().window().maximize();

	        // Open URL
	        getDriver().get("https://parabank.parasoft.com/parabank/index.htm");

	        // Implicit wait
	        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	    }

	    @AfterMethod
	    public void tearDown() {
	        if (getDriver() != null) {
	            // Close browser for this thread
	            getDriver().quit();
	            // Remove driver from ThreadLocal
	            driver.remove();
	        }
	    }
//    @BeforeMethod
//	public void setUp(){
//		driver=new ChromeDriver();
//		driver.manage().window().maximize();	
//		driver.get("https://parabank.parasoft.com/parabank/index.htm");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//		
//	}
    
//	@AfterMethod
//	public void tearDown()
//	{
//     driver.close();
//     }
}
