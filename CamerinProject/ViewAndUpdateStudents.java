package CamerinProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ViewAndUpdateStudents {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("http://cameringroup.com/camerin_jobportal");
		driver.manage().window().maximize();
	    Thread.sleep(3000);
	    
	    
		//70 
//	    driver.findElement(By.xpath("//a[@class='btn-outline']")).click();
//		driver.findElement(By.name("email")).sendKeys("88@gmail.com");
//		driver.findElement(By.name("password")).sendKeys("NehaMurali2001");
//		Thread.sleep(3000);
//		driver.findElement(By.name("login")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//a[contains(text(),'View & Update Students')]")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.name("verification_status")).sendKeys("Verified");
//		Thread.sleep(3000);
//		driver.findElement(By.name("update_verification")).click();

		
		
	    //72
//		driver.findElement(By.xpath("//a[@class='btn-outline']")).click();
//		driver.findElement(By.name("email")).sendKeys("88@gmail.com");
//		driver.findElement(By.name("password")).sendKeys("NehaMurali2001");
//	    Thread.sleep(3000);
//		driver.findElement(By.name("login")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//a[contains(text(),'View & Update Students')]")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//a[contains(text(),'Interview Statistics')]")).click();
		
		
		
		//73
		driver.findElement(By.xpath("//a[@class='btn-outline']")).click();
		driver.findElement(By.name("email")).sendKeys("88@gmail.com");
		driver.findElement(By.name("password")).sendKeys("NehaMurali2001");
		Thread.sleep(3000);
		driver.findElement(By.name("login")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[contains(text(),'View & Update Students')]")).click();
		Thread.sleep(3000);
		driver.findElement(By.linkText("Logout")).click();
}

}
