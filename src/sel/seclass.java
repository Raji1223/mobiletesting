package sel;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.apache.commons.io.FileUtils;


public class seclass {

	public static void main(String[] args) throws InterruptedException, java.io.IOException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\driver\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File dest=new File("C:\\Users\\hp\\Pictures\\screenshot.png");
		FileUtils.copyFile(src,dest);
		System.out.println("sucess");
		
		
	
		Thread.sleep(2000);
		driver.close();

	}

}