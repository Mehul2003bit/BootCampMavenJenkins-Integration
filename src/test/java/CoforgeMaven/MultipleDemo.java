package CoforgeMaven;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class MultipleDemo {
	WebDriver driver;
	String chromeurl="https://www.hollandandbarrett.com/";
	String edgeurl="";
	
	@Test(priority=2)
	public void test1(){
		driver=new ChromeDriver();
		System.setProperty("webdriver.chrome.driver","D:\\selenium Programmes\\TestNG launch multiple browsers\\Chrome Browser driver\\chromedriver.exe");
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(chromeurl);
		
		
		String actualtitle=driver.getTitle();
		String expectedtitle="Downloads | Selenium";
		String actualurl=driver.getCurrentUrl();
		int urllength=actualurl.length();
		System.out.println("CurrentURL: "+actualurl);
		System.out.println("URL length: "+urllength);
		
		if(actualtitle.equals(expectedtitle)) {
			System.out.println("Test Case: Passed");
		}
		else {
			System.out.println("Test Case: Failed");
		}
		
		
		String expectedurl=chromeurl;
		driver.navigate().refresh();
		System.out.println("Currenttitle: "+actualtitle);
		System.out.println("expected title: "+expectedtitle);
		
		if(actualtitle.equals(expectedtitle)) {
			System.out.println("Test Case: Passed");
		}
		else {
			System.out.println("Test Case: Failed");
		}
		
		driver.quit();
	}
	

	@Test(priority=1)
	public void test2(){
		driver=new ChromeDriver();
		System.setProperty("webdriver.chrome.driver","D:\\selenium Programmes\\TestNG launch multiple browsers\\Chrome Browser driver\\chromedriver.exe");
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(chromeurl);
		
		String ChromeURL="https://www.hollandandbarrett.com/";
		driver.navigate().to(ChromeURL);
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		driver.findElement(By.id("onetrust-accept-btn-handler")).click();
		driver.findElement(By.linkText("Vitamins & Supplements")).click();
		
		List<WebElement> links=driver.findElements(By.xpath("//a"));
		int linkcount=links.size();
		System.out.println(linkcount);
		
		for(WebElement link:links) {
			System.out.println(link.getText());
		}
	}
	
	@Test(priority=3)
	public void Chrometest() {
		System.setProperty("webdriver.chrome.driver","D:\\selenium Programmes\\TestNG launch multiple browsers\\Chrome Browser driver\\chromedriver.exe");
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(chromeurl);
		
		
		String actualtitle=driver.getTitle();
		String expectedtitle="Downloads | Selenium";
		String actualurl=driver.getCurrentUrl();
		int urllength=actualurl.length();
		System.out.println("CurrentURL: "+actualurl);
		System.out.println("URL length: "+urllength);
		
		if(actualtitle.equals(expectedtitle)) {
			System.out.println("Test Case: Passed");
		}
		else {
			System.out.println("Test Case: Failed");
		}
		
		
		String expectedurl=chromeurl;
		driver.navigate().refresh();
		System.out.println("Currenttitle: "+actualtitle);
		System.out.println("expected title: "+expectedtitle);
		
		if(actualtitle.equals(expectedtitle)) {
			System.out.println("Test Case: Passed");
		}
		else {
			System.out.println("Test Case: Failed");
		}
		
		driver.quit();
		
	}
	
	@Test(priority=4)
	public void Edgetest() {
		System.setProperty("webdriver.chrome.driver","D:\\selenium Programmes\\TestNG launch multiple browsers\\Chrome Browser driver\\chromedriver.exe");
		driver=new ChromeDriver();
		driver.get(chromeurl);
		System.out.println(driver.getTitle());
	}
	
	
	private static void validate(String actual,String expected) {
		if(actual.equals(expected)) {
			System.out.println("Test Case: Passed");
		}
		else {
			System.out.println("Test Case: Failed");
		}
	}
	
}
