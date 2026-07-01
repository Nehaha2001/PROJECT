package CamerinProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class EmpLogDashboard {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("http://cameringroup.com/camerin_jobportal");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		
		
		//43
//		driver.findElement(By.className("btn-outline")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.name("email")).sendKeys("88@gmail.com");
//		Thread.sleep(3000);
//		driver.findElement(By.name("password")).sendKeys("NehaMurali2001");
//		Thread.sleep(3000);
//		driver.findElement(By.name("login")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.className("dashboard-link")).click();
		
		
		
		//44
      driver.findElement(By.xpath("//a[@class='btn-outline']")).click();
		driver.findElement(By.name("email")).sendKeys("88@gmail.com");
		driver.findElement(By.name("password")).sendKeys("NehaMurali2001");
		Thread.sleep(3000);
		driver.findElement(By.name("login")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//a[@class='dashboard-link']")).click();
		Thread.sleep(3000);
		driver.findElement(By.name("company_name")).sendKeys("TCS");
		Thread.sleep(3000);
		driver.findElement(By.name("contact_number")).sendKeys("2345678901");
		Thread.sleep(3000);
		driver.findElement(By.name("contact_person")).sendKeys("Ajay");
		Thread.sleep(3000);
		driver.findElement(By.name("designation")).sendKeys("Tester");
		Thread.sleep(3000);
		driver.findElement(By.name("person_contact_no")).sendKeys("9876543210");
		Thread.sleep(3000);
		driver.findElement(By.name("email")).sendKeys("Ajay@gmail.com");
		Thread.sleep(3000);
		driver.findElement(By.name("status")).sendKeys("Connected");
		Thread.sleep(3000);
		driver.findElement(By.name("location")).sendKeys("Palakkad");
		Thread.sleep(3000);
		driver.findElement(By.name("remark")).sendKeys("This is a good company");
		Thread.sleep(3000);
		driver.findElement(By.name("submit")).click();
		
		
		
		//46
//		driver.findElement(By.xpath("//a[@class='btn-outline']")).click();
//		driver.findElement(By.name("email")).sendKeys("88@gmail.com");
//		driver.findElement(By.name("password")).sendKeys("NehaMurali2001");
//	    Thread.sleep(3000);
//		driver.findElement(By.name("login")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//a[contains(text(),'View Companies')]")).click();
		
		
		
		//50
//		driver.findElement(By.xpath("//a[@class='btn-outline']")).click();
//		driver.findElement(By.name("email")).sendKeys("88@gmail.com");
//		driver.findElement(By.name("password")).sendKeys("NehaMurali2001");
//	    Thread.sleep(3000);
//		driver.findElement(By.name("login")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//a[contains(text(),'View Companies')]")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//a[@class='bg-blue-600 text-white px-6 py-3 rounded-lg hover:bg-blue-700 transition flex items-center gap-2']")).click();
		
		
		//52
//		driver.findElement(By.className("btn-outline")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.name("email")).sendKeys("88@gmail.com");
//		Thread.sleep(3000);
//		driver.findElement(By.name("password")).sendKeys("NehaMurali2001");
//		Thread.sleep(3000);
//		driver.findElement(By.name("login")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.className("dashboard-link")).click();
		

		
		
		//54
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
		
		
		//55 
		driver.findElement(By.className("btn-outline")).click();
		Thread.sleep(3000);
		driver.findElement(By.name("email")).sendKeys("88@gmail.com");
		Thread.sleep(3000);
		driver.findElement(By.name("password")).sendKeys("NehaMurali2001");
		Thread.sleep(3000);
		driver.findElement(By.name("login")).click();
		Thread.sleep(3000);
		driver.findElement(By.linkText("Followups")).click();
		
		
		
	
		
	}

}
