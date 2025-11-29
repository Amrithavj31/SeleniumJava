import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SingleScreenshot {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		//Add implicit wait command
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		//Navigate to facebook 
		driver.navigate().to("https://www.facebook.com/");
		//Maximize the window
		driver.manage().window().maximize();
		//Take screenshot
		File screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screenshot, new File("C:\\Users\\amrit\\eclipse-workspace\\Assignment7\\screenshots\\screenhot.png"));
		driver.quit();

	}

}

