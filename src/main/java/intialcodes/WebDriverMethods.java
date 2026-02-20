package intialcodes;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverMethods {

	static WebDriverWait wait;

	public static Alert getAlert(WebDriver driver, WebElement ele) {
		Alert alert = null;
		try {
			ele.click();
			alert = wait.until(ExpectedConditions.alertIsPresent());
		} catch (Exception e) {
			e.getMessage();
			return alert;
		}
		return alert;
	}

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		String parentPage = driver.getWindowHandle();
		System.out.println(parentPage); // 260B33C67F1DA16A31CB37F66B222C0C

		
		
		
		//alert
		
//		Alert alertPrompt = getAlert(driver, driver.findElement(By.id("promptBtn")));
//		System.out.println(alertPrompt.getText());
//		
//		alertPrompt.sendKeys("Debasmita");
//		try {
//			Thread.sleep(1000);
//		} catch (InterruptedException e) {
////	// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//
//		alertPrompt.accept();

		// driver.manage().timeouts().
//				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(14));
//				driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
//		        System.out.println("Page load Timeout : "+driver.manage().timeouts().getPageLoadTimeout());
//			    System.out.println("implicitly : "+driver.manage().timeouts().getImplicitWaitTimeout());

		// manage().window()

//		driver.manage().window().fullscreen();
//		driver.manage().window().minimize();
//		driver.manage().window().maximize();
//		System.out.println(driver.manage().window().getPosition().x);
//		System.out.println(driver.manage().window().getSize().height);
//		System.out.println();

		// driver navigation and window switching driver.navigate()
		// driver.swithTo().window
//				
//				driver.switchTo().newWindow(WindowType.TAB);
//				driver.get("https://testautomationpractice.blogspot.com/");
//				Set<String> handles=driver.getWindowHandles();
//				for(String handle : handles)
//				{
//				if(!handle.equals(parentPage))
//				{
//				 driver.switchTo().window(handle);
//				 break;
//				 
//				}
//				}
//				WebElement newtabBtn = driver.findElement(By.xpath("//a[text()='Udemy Courses']"));
//				newtabBtn.click();
//				try {
//					Thread.sleep(1000);
//				} catch (InterruptedException e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
//				
//				System.out.println(driver.getTitle());
//				driver.close();
//				driver.switchTo().window(parentPage);
//				
//				driver.switchTo().newWindow(WindowType.WINDOW);
//				driver.get("https://testautomationpractice.blogspot.com/");
//				
//				handles=driver.getWindowHandles();
//				for(String handle : handles)
//				{
//				if(!handle.equals(parentPage))
//				{
//				 driver.switchTo().window(handle);
//				 break;
//				 
//				}
//				}
//				WebElement newtabBtn1 = driver.findElement(By.xpath("//a[text()='Udemy Courses']"));
//				newtabBtn1.click();
//				System.out.println(driver.getTitle());
//				driver.navigate().back();
//				System.out.println(driver.getTitle());
//				driver.navigate().forward();
//				System.out.println(driver.getTitle());
//				driver.navigate().refresh();
//				System.out.println(driver.getTitle());
//				driver.navigate().to("https://testautomationpractice.blogspot.com");
//				System.out.println(driver.getTitle());
//				driver.close();
//				driver.switchTo().window(parentPage);
//				System.out.println(driver.getTitle());

	}

}
