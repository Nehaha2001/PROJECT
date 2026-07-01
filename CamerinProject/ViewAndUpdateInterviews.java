package CamerinProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ViewAndUpdateInterviews {

	public static void main(String[] args) throws InterruptedException {
		  WebDriver driver=new ChromeDriver();
		  driver.get("http://cameringroup.com/camerin_jobportal");
		  driver.manage().window().maximize();
		  Thread.sleep(3000);
		    
		  //67
		  driver.findElement(By.xpath("//a[@class='btn-outline']")).click();
		  driver.findElement(By.name("email")).sendKeys("88@gmail.com");
		  driver.findElement(By.name("password")).sendKeys("NehaMurali2001");
		  Thread.sleep(3000);
		  driver.findElement(By.name("login")).click();
		  Thread.sleep(3000);
		  driver.findElement(By.xpath("//a[contains(text(),'View & Update Interviews')]")).click();

	}

}
