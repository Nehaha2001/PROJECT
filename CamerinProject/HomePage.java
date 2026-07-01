package CamerinProject;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HomePage {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		
		
		//1
		driver.get("http://cameringroup.com/camerin_jobportal");
		driver.manage().window().maximize();
	    Thread.sleep(3000);
		
		//2 
		WebElement home=driver.findElement(By.xpath("//div[@class='logo']"));
		boolean display=home.isDisplayed();
		System.out.println("Logo button is displayed:"+display);
		
		
		//5 
//		driver.findElement(By.xpath("//a[text()='Find Jobs']")).click();
		
		
		//6 
//		driver.findElement(By.xpath("//a[text()='About Us']")).click();
		
		
		
		//10
//		driver.findElement(By.className("btn-outline")).click();       //employee login button
		
		
		//11
//		driver.findElement(By.className("btn-primary")).click();       //job seeker button
		

	
		
	
		
		
		
		
		
		
		
		
		
		
	
        
		
		
		
		
		

	}

}
