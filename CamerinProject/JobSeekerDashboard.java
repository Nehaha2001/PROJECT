package CamerinProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JobSeekerDashboard {

	public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
		driver.get("http://cameringroup.com/camerin_jobportal");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		//26
//		driver.findElement(By.className("btn-primary")).click();
//		Thread.sleep(3000);
//		driver.findElement( By.name("email")).sendKeys("muralineha88@gmail.com");
//		Thread.sleep(3000);
//		driver.findElement( By.id("password")).sendKeys("Neha2001");
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//button[@name='login']")).click();
//		driver.findElement(By.linkText("Jobs")).click();
		
		
		//27 
		driver.findElement(By.className("btn-primary")).click();
		Thread.sleep(3000);
		driver.findElement( By.name("email")).sendKeys("muralineha88@gmail.com");
		Thread.sleep(3000);
		driver.findElement( By.id("password")).sendKeys("Neha2001");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[@name='login']")).click();
		Thread.sleep(3000);
		driver.findElement(By.linkText("Jobs")).click();
		Thread.sleep(3000);
	    driver.findElement(By.xpath("//button[@class='btn-view']")).click();

		
		//29  apply button 
//		driver.findElement(By.className("btn-primary")).click();
//		Thread.sleep(3000);
//		driver.findElement( By.name("email")).sendKeys("muralineha88@gmail.com");
//		Thread.sleep(3000);
//		driver.findElement( By.id("password")).sendKeys("Neha2001");
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//button[@name='login']")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.linkText("Jobs")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.className("text-blue-600 hover:underline font-medium")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.tagName("button")).click();
//		driver.findElement(By.xpath("(//button[@class='btn-apply'])[2]")).click();
//		Thread.sleep(3000);
		
		
		
		//30 
//		driver.findElement(By.className("btn-primary")).click();
//		Thread.sleep(3000);
//		driver.findElement( By.name("email")).sendKeys("muralineha88@gmail.com");
//		Thread.sleep(3000);
//		driver.findElement( By.id("password")).sendKeys("Neha2001");
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//button[@name='login']")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.linkText("Jobs")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.className("text-blue-600 hover:underline font-medium")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//button[@class='px-3 py-1 bg-green-600 text-white rounded hover:bg-green-700']")).click();
		
		
	
		//35
//		driver.findElement(By.className("btn-primary")).click();
//		Thread.sleep(3000);
//		driver.findElement( By.name("email")).sendKeys("muralineha88@gmail.com");
//		Thread.sleep(3000);
//		driver.findElement( By.id("password")).sendKeys("Neha2001");
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//button[@name='login']")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.linkText("Application List")).click();
		
		
		//36
//		driver.findElement(By.className("btn-primary")).click();
//		Thread.sleep(3000);
//		driver.findElement( By.name("email")).sendKeys("muralineha88@gmail.com");
//		Thread.sleep(3000);
//		driver.findElement( By.id("password")).sendKeys("Neha2001");
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//button[@name='login']")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.linkText("Logout")).click();
				
		
		
	   
	}

}
