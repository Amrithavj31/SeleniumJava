import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class FormAutomation {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		Actions action = new Actions(driver);
	
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		driver.findElement(By.id("name")).sendKeys("Amritha");
		driver.findElement(By.id("email")).sendKeys("amrithavj@gmail.com");
		driver.findElement(By.id("phone")).sendKeys("1234567890");
		driver.findElement(By.xpath("//*[@id=\"textarea\"]")).sendKeys("Addresslines");
		driver.findElement(By.xpath("//*[@id=\"post-body-1307673142697428135\"]/div[3]/div[1]/label")).click();
		driver.findElement(By.xpath("//*[@id=\"post-body-1307673142697428135\"]/div[4]/div[2]/label")).click();
		WebElement search = driver.findElement(By.id("Wikipedia1_wikipedia-search-input"));
		search.sendKeys("alert");
		search.click();
		driver.findElement(By.xpath("//*[@id=\"Wikipedia1_wikipedia-search-form\"]/div/span[2]/span[2]/input")).click();
		WebElement country = driver.findElement(By.id("country"));
		Select dropdown= new Select(country);
		dropdown.selectByIndex(9);
		WebElement color = driver.findElement(By.id("colors"));
		Select colours = new Select (color);
		colours.selectByVisibleText("Green");
		WebElement animal = driver.findElement(By.id("animals"));
		Select cat = new Select(animal);
		cat.selectByValue("cat");
		WebElement datepicker=driver.findElement(By.id("datepicker"));
		datepicker.click();
		WebElement date9 = driver.findElement(By.xpath("//a[text()='9']"));
		date9.click();
		WebElement secondDate= driver.findElement(By.xpath("//*[@id=\"txtDate\"]"));
		secondDate.click();
		WebElement date31 = driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/table/tbody/tr[5]/td[6]/a"));
		date31.click();
		JavascriptExecutor js = ((JavascriptExecutor)driver);
		js.executeScript("window.scrollBy(0,500)");
		driver.findElement(By.xpath("//*[@id=\"start-date\"]")).click();
		driver.findElement(By.xpath("//*[@id=\"end-date\"]")).click();
		driver.findElement(By.xpath("//*[@id=\"post-body-1307673142697428135\"]/div[8]/button")).click();
		driver.findElement(By.xpath("//*[@id=\"HTML5\"]/div[1]/button")).click();
		driver.findElement(By.xpath("//*[@id=\"alertBtn\"]")).click();
		Alert poup= driver.switchTo().alert();
		poup.accept();
		driver.findElement(By.xpath("//*[@id=\"confirmBtn\"]")).click();
		Alert pop = driver.switchTo().alert();
		pop.dismiss();
		WebElement hover = driver.findElement(By.xpath("//*[@id=\"HTML3\"]/div[1]/div/button"));
		action.moveToElement(hover).perform();
		WebElement doubleclick = driver.findElement(By.xpath("//*[@id=\"HTML10\"]/div[1]/button"));
		action.doubleClick(doubleclick).perform();
		//todo - drag and drop
		WebElement src=driver.findElement(By.xpath("//*[@id=\"draggable\"]"));
		WebElement dest = driver.findElement(By.xpath("//*[@id=\"droppable\"]"));
		action.dragAndDrop(src, dest).perform();
		Thread.sleep(3000);
		driver.quit();	

	}

}
