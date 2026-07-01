package CamerinProject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class EmpLogLogPage {

	public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
		driver.get("http://cameringroup.com/camerin_jobportal");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		//39
//		driver.findElement(By.className("btn-outline")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.name("email")).sendKeys("88@gmail.com");
//		Thread.sleep(3000);
//		driver.findElement(By.name("password")).sendKeys("NehaMurali2001");
//		Thread.sleep(3000);
//		driver.findElement(By.name("login")).click();
		
		
		//40
//		driver.findElement(By.className("btn-outline")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.linkText("Create New Account")).click();
		
		//41
//		driver.findElement(By.className("btn-outline")).click();
//		Thread.sleep(3000);
//		JavascriptExecutor js=(JavascriptExecutor) driver;
//		js.executeScript("window.scrollBy(0,4000)");          
//		Thread.sleep(5000);
//		driver.findElement(By.linkText("Back to Home")).click();
				
		
		
	}

}
