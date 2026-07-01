package CamerinProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DashboardworkForYou {

	public static void main(String[] args) throws InterruptedException {
	    WebDriver driver=new ChromeDriver();
		driver.get("http://cameringroup.com/camerin_jobportal");
		driver.manage().window().maximize();
	    Thread.sleep(3000);
		
		
		//56 
		driver.findElement(By.className("btn-outline")).click();
		Thread.sleep(3000);
		driver.findElement(By.name("email")).sendKeys("88@gmail.com");
		Thread.sleep(3000);
		driver.findElement(By.name("password")).sendKeys("NehaMurali2001");
		Thread.sleep(3000);
		driver.findElement(By.name("login")).click();
		Thread.sleep(3000);
		driver.findElement(By.linkText("Work For You")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[@class='work-btn job']")).click();
		Thread.sleep(3000);
		driver.findElement(By.name("post_name")).sendKeys("QA");
		Thread.sleep(3000);
		driver.findElement(By.name("vacancies")).sendKeys("5");
		Thread.sleep(3000);
		driver.findElement(By.id("qualification")).sendKeys("MCA");
		Thread.sleep(3000);
		driver.findElement(By.id("experience")).sendKeys("2");
		Thread.sleep(3000);
		driver.findElement(By.id("salary")).sendKeys("20000");
		Thread.sleep(3000);
		driver.findElement(By.id("status")).sendKeys("Pending");
		Thread.sleep(3000);
		driver.findElement(By.name("apply_link")).sendKeys("http://cameringroup.com/camerin_jobportal");
		Thread.sleep(3000);
		driver.findElement(By.id("job_description")).sendKeys("This is a QA position");
		Thread.sleep(3000);
		driver.findElement(By.id("rejection_reason")).sendKeys("This is a good position");
		Thread.sleep(3000);
		driver.findElement(By.className("btn-submit")).click();
		
	
			
		//58 
//		driver.findElement(By.className("btn-outline")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.name("email")).sendKeys("88@gmail.com");
//		Thread.sleep(3000);
//		driver.findElement(By.name("password")).sendKeys("NehaMurali2001");
//		Thread.sleep(3000);
//		driver.findElement(By.name("login")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.linkText("Work For You")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.className("btn-outline")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.name("email")).sendKeys("88@gmail.com");
//		Thread.sleep(3000);
//		driver.findElement(By.name("password")).sendKeys("NehaMurali2001");
//		Thread.sleep(3000);
//		driver.findElement(By.name("login")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.linkText("Work For You")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.className("work-btn job")).click();
//		Thread.sleep(3000);
		
		
		//59 
//		driver.findElement(By.xpath("//a[@class='btn-outline']")).click();
//		driver.findElement(By.name("email")).sendKeys("88@gmail.com");
//		driver.findElement(By.name("password")).sendKeys("NehaMurali2001");
//		Thread.sleep(3000);
//		driver.findElement(By.name("login")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//a[contains(text(),'Work For You')]")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//a[@class='work-btn view']")).click();
		
		
		//60
//		driver.findElement(By.xpath("//a[@class='btn-outline']")).click();
//		driver.findElement(By.name("email")).sendKeys("88@gmail.com");
//		driver.findElement(By.name("password")).sendKeys("NehaMurali2001");
//		Thread.sleep(3000);
//		driver.findElement(By.name("login")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//a[contains(text(),'Work For You')]")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//a[@class='work-btn view']")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//a[contains(text(),'Edit')]")).click();
//	    Thread.sleep(3000);
//	    driver.findElement(By.className("btn-update")).click();
		
		
		//61
//		driver.findElement(By.xpath("//a[@class='btn-outline']")).click();
//		driver.findElement(By.name("email")).sendKeys("88@gmail.com");
//		driver.findElement(By.name("password")).sendKeys("NehaMurali2001");
//	    Thread.sleep(3000);
//		driver.findElement(By.name("login")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//a[contains(text(),'Work For You')]")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//a[@class='work-btn view']")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.linkText("Delete")).click();
		
}

}
