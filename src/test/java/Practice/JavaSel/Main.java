package Practice.JavaSel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
//import org.openqa.selenium.htmlunit.HtmlUnitDriver;

public class Main {

	public Main() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		 WebDriver driver = new ChromeDriver();
		
		// Headless browser 
//		HtmlUnitDriver driver = new HtmlUnitDriver();
//		WebDriver driver = new FirefoxDriver();
	        driver.get("https://www.google.com");
	      
	       List<WebElement>listOfWebEl= driver.findElements(By.xpath("//a"));
	       System.out.println(listOfWebEl);
	       System.out.println(listOfWebEl.size());
	       
	       for(WebElement el:listOfWebEl) {
	    	   System.out.println(el.getText());
	       }
//	        driver.findElement(By.xpath("//*[@id=\"APjFqb\"]")).sendKeys("Hare Krishna");
	     
	      
//	        Thread.sleep(1000);
//	        driver.navigate().to("https://www.google.com");
//	        driver.navigate().back();
	        driver.manage().window().maximize();
//	        Thread.sleep(1000);
//	        driver.manage().window().fullscreen();
	        System.out.println("Title: " + driver.getTitle());
	      
//	        driver.quit();

	}

}


