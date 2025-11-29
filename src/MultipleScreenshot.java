import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleScreenshot {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		//Set screenshot size to 3
		int imageLimit =3;
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(400));
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		for (int i =1;i<=imageLimit;i++) {
			FileUtils.copyFile(src, new File("C:\\Users\\amrit\\eclipse-workspace\\Assignment7\\screenshots\\screenshot"+i+".png"));
		}
		driver.quit();
	}

}
