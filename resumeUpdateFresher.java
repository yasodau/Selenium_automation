package NaukariSetup;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class resumeUpdateFresher {
	public static void main(String[] args) throws AWTException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.naukri.com/");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		WebElement loginBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Login")));
		loginBtn.click();
		
		WebElement userName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//input[@type=\"text\"])[1]")));
		userName.sendKeys("yasoda.krishna.uppuganti@gmail.com");
		
		WebElement passWord = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type=\"password\"]")));
		passWord.sendKeys("Deamon9@");
		
		WebElement Login = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@type=\"submit\"]")));
		Login.click();
		
		WebElement profile = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@href=\"/mnjuser/profile\"]")));	
		profile.click();
		 @Nullable
			String title = driver.getTitle();
	         System.out.println(title);
		
		WebElement resumeClick = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[@type=\"button\"])[1]")));
		resumeClick.click();
	        
		
		String path = "C:\\Users\\kittu\\OneDrive\\Desktop\\Fresher\\Yasoda_Krishna_Uppuganti_Resume.pdf";
		Thread.sleep(2000);

		StringSelection ss = new StringSelection(path);
		Clipboard clip = Toolkit.getDefaultToolkit().getSystemClipboard();
		clip.setContents(ss, ss);
		Thread.sleep(2000);

		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		Thread.sleep(2000);

		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_V);
		Thread.sleep(2000);

		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
		System.out.println("resume updated successfully");
		
		Thread.sleep(2000);
	
		driver.quit();


		
	}
}
