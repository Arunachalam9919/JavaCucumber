package com.base;

	import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
	import java.util.ArrayList;
	import java.util.List;
import java.util.Properties;
import java.util.Set;

	import org.apache.commons.io.FileUtils;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Alert;
	import org.openqa.selenium.By;
	import org.openqa.selenium.OutputType;
	import org.openqa.selenium.TakesScreenshot;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.interactions.Actions;
	import org.openqa.selenium.support.ui.Select;

	import io.github.bonigarcia.wdm.WebDriverManager;


public class BaseClass {

		
		public static WebDriver driver;

		//1.Launch browser
		public static void launchbrowser(String url)
		{
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		driver.get(url);
		}
	    public static void closeWindow() {
			
			driver.quit();
		}
		//2.Maximize screen
		public static void maximizescreen()
		{
		driver.manage().window().maximize();
		}

		//3.input
		public void typetext(WebElement loc,String text)
		{
		loc.sendKeys(text);
		}
		
		
		public void SendText(String xp, String text) {

	WebElement element = driver.findElement(By.xpath(xp));

	element.sendKeys(text);

		}

		//4.click operation
		public void baseclick(String xp)
		{
			WebElement element = driver.findElement(By.xpath(xp));
			element.click();
		}

		//5.Gettitle
		public void printTitle(String url)
		{
		driver.get(url);
		String title=driver.getTitle();
		System.out.println(title);
		}

		//6.Print currentURL
		public void printCurrentUrl(String url)
		{
		driver.get(url);
		String curl=driver.getCurrentUrl();
		System.out.println(curl);
		}

		//7.Dropdown
		public void dropdown(WebElement loc,String select)
		{
		Select se=new Select(loc);
		se.selectByVisibleText(select);
		}

		//8.Getoptions from dropdown
		public void PrintAllOptions(WebElement loc)
		{
		Select seloption=new Select(loc);
		List<WebElement> options =seloption.getOptions();
		for(WebElement op:options)
		System.out.println(op.getText());
		}
		
		
		public String OutputText(WebElement loc) {
			
			String text = loc.getText();
			
			 return text;

		}
		
		
		public String AttText(String xp) {
			
			WebElement element = driver.findElement(By.xpath(xp));
			
            @Nullable
           String attribute = element.getAttribute("value");

return attribute;
		}
		
		public static String getPropertyFileValue(String key) throws FileNotFoundException, IOException {

			Properties properties=new Properties();
			properties.load(new FileInputStream(System.getProperty("user.dir")+"\\Config\\Config.properties"));
			String value=(String)properties.get(key);
			return value;
		}

		
		
	}

