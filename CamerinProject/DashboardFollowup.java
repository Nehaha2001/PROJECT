package CamerinProject;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DashboardFollowup {

	public static void main(String[] args) throws InterruptedException {
	    WebDriver driver=new ChromeDriver();
		driver.get("http://cameringroup.com/camerin_jobportal");
		driver.manage().window().maximize();
	    Thread.sleep(3000);
	    
	    
	    //63
	    driver.findElement(By.className("btn-outline")).click();
		Thread.sleep(3000);
		driver.findElement(By.name("email")).sendKeys("88@gmail.com");
		Thread.sleep(3000);
		driver.findElement(By.name("password")).sendKeys("NehaMurali2001");
		Thread.sleep(3000);
		driver.findElement(By.name("login")).click();
		Thread.sleep(3000);
		driver.findElement(By.linkText("Followups")).click();
		driver.findElement(By.id("status_31")).click();
		driver.findElement(By.id("next_date_31")).sendKeys("10-7-2026");                 
		Thread.sleep(3000);
		driver.findElement(By.className("save-btn")).click();                         
	
		
		
		
		
	}

}
