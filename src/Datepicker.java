import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Datepicker {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		//Add scroll
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,750)");
		//Locate date picker
		WebElement datepicker=driver.findElement(By.id("datepicker"));
		datepicker.click();
		//Locate 15th date 
		WebElement date15 = driver.findElement(By.xpath("//a[text()='15']"));
		date15.click();
		Thread.sleep(4000);
		driver.quit();

	}

}
