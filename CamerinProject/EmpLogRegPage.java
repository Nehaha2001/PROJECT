package CamerinProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class EmpLogRegPage {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("http://cameringroup.com/camerin_jobportal");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		
		//37 
//		driver.findElement(By.className("btn-outline")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.linkText("Create New Account")).click();
//		driver.findElement(By.id("role")).click();
//		driver.findElement(By.xpath("//option[text()='-- Select Role --']")).click();
//		driver.findElement(By.xpath("//option[text()='Camerin Employee']")).click();
//		Thread.sleep(3000);
//		driver.findElement(By.xpath("//option[text()='-- Select Department --']")).click();
//		driver.findElement(By.id("department")).click();
//		driver.findElement(By.xpath("//option[@value='1']")).click();
//		Thread.sleep(3000);		
//		driver.findElement(By.id("name")).sendKeys("Neha M");
//		Thread.sleep(3000);
//		driver.findElement(By.id("email")).sendKeys("88@gmail.com");
//		Thread.sleep(3000);
//		driver.findElement(By.id("phone")).sendKeys("1234567893");	
//		Thread.sleep(3000);
//		driver.findElement(By.id("password")).sendKeys("NehaMurali2001");
//		Thread.sleep(3000);
//		driver.findElement(By.id("ConfirmPassword")).sendKeys("NehaMurali2001");
//		Thread.sleep(3000);
//		driver.findElement(By.id("submitBtn")).click();
		

	    //38
	    driver.findElement(By.className("btn-outline")).click();
	    Thread.sleep(3000);
	    driver.findElement(By.linkText("Create New Account")).click();
	    Thread.sleep(3000);
	    driver.findElement(By.linkText("Login")).click();
}
}
