package CamerinProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JobSeekLogPage {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("http://cameringroup.com/camerin_jobportal");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		
//		20
		driver.findElement(By.className("btn-primary")).click();        // opens Registration page 
		Thread.sleep(3000);
		driver.findElement(By.linkText("Create one")).click();
		
		
		//23
//		driver.findElement(By.className("btn-primary")).click();
//		Thread.sleep(3000);
//		driver.findElement( By.name("email")).sendKeys("muralineha88@gmail.com");
//		Thread.sleep(3000);
//		driver.findElement( By.id("password")).sendKeys("Neha2001");
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//button[@name='login']")).click();
		
		
		//24
//		driver.findElement(By.className("btn-primary")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.linkText("Back to Home")).click();

	}

}
