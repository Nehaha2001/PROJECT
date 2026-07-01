package CamerinProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JobSeekRegPage {

	public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
		driver.get("http://cameringroup.com/camerin_jobportal");
		driver.manage().window().maximize();
		Thread.sleep(3000);

		
        //21
		driver.findElement(By.className("btn-primary")).click();        
		Thread.sleep(3000);
		driver.findElement(By.linkText("Create one")).click(); 
		driver.findElement(By.name("name")).sendKeys("Neha M");
		driver.findElement(By.name("email")).sendKeys("muralineha88@gmail.com");
		Thread.sleep(3000);
		driver.findElement(By.name("password")).sendKeys("Neha2001");
		Thread.sleep(3000);
		driver.findElement(By.id("department")).sendKeys("IT");
		Thread.sleep(3000);
		driver.findElement(By.name("phone")).sendKeys("1234567890");
		Thread.sleep(3000);
		driver.findElement(By.name("qualification")).sendKeys("Post Graduation");
		Thread.sleep(3000);
		driver.findElement(By.name("course")).sendKeys("MCA");
		Thread.sleep(3000);
		driver.findElement(By.className("btn-register")).click();
		
		

	}

}
