package intialcodes;

import java.time.Duration;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebElementPractice1 {
	static WebDriverWait wait;

	public static WebDriver getFrame(WebDriver driver, String xpath) {
		WebDriver dr = driver;
		try {
			dr = wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath(xpath)));

		} catch (Exception e) {
			return dr;
		}

		return dr;
	}

	public static WebElement getJavaScriptExecutorDriver(WebDriver driver, String script) {
		WebElement ele = null;
		JavascriptExecutor js = (JavascriptExecutor) driver;
		try {
			ele = (WebElement) js.executeScript("return script");
		} catch (Exception e) {
			return ele;
		}
		return ele;
	}

	public static void main(String[] args) {
		rightClick();
	}
	
	public static void rightClick() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.w3schools.com/vue/tryit.php?filename=tryvue_modifiers_rightClick");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver.manage().window().maximize();
		 
		 
	} 
	
	public static void doubleClick() {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_ondblclick");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		Actions action = new Actions(driver);
		driver.switchTo().frame("iframeResult");
		action.doubleClick(driver.findElement(By.xpath("//h2[text()='The ondblclick Event']/following-sibling::p[@ondblclick]"))).perform();
		action.doubleClick(driver.findElement(By.xpath("//h2[text()='The ondblclick Event']/following-sibling::p[@ondblclick]"))).perform();
		
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
        JavascriptExecutor js =(JavascriptExecutor)driver;
        WebElement eventText=(WebElement)js.executeScript("return document.getElementById('demo');");
        System.out.println(eventText.getText());
	}
	
	public static void mouseHover() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		JavascriptExecutor jp = (JavascriptExecutor) driver;
		
		WebElement pointMe= driver.findElement(By.cssSelector("div.dropdown"));
		jp.executeScript("arguments[0].scrollIntoView(true);", pointMe);
		Actions action=new Actions(driver);
		
		action.moveToElement(pointMe).build().perform();
		
		WebElement laptops=driver.findElement(By.xpath("//a[text()='Laptops']"));
		action.moveToElement(laptops).click().build().perform();
		
	}

	public static void showNewDatePicker() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.tutorialspoint.com/selenium/practice/date-picker.php");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		String day = "25";
		String month = "May";
		int yearExp = 2026;

		WebElement dateTimePicker1 = driver.findElement(By.id("datetimepicker1"));
//		js.executeScript("arguments[0].value='2026-01-20 12:30';",dateTimePicker1);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		LocalDate now = LocalDate.now();
		Month monCurrent = now.getMonth();
		int yearCurrent = now.getYear();
//		System.out.print(yearCurrent);
		Month monExpected = Month.valueOf(month.toUpperCase());
		dateTimePicker1.click();
//		System.out.println(monCurrent + " " + monExpected);
//		System.out.println("yearExp < yearCurrent " + (yearExp == yearCurrent));
		List<WebElement> prevList = driver.findElements(By.xpath("//*[name()='svg'and @viewBox='0 0 17 17']"));

		if (yearExp < yearCurrent) {
			while (monCurrent.compareTo(monExpected) != 0) {
				WebElement ele = null;
				try {
					ele = wait.until(ExpectedConditions.elementToBeClickable(prevList.get(0)));

					// org.openqa.selenium.ElementClickInterceptedException
					// org.openqa.selenium.TimeoutException

					ele.click();
					WebElement monthDrp = driver.findElement(By.className("flatpickr-monthDropdown-months"));
					Select select = new Select(monthDrp);
					monCurrent = Month.valueOf(select.getFirstSelectedOption().getText().toUpperCase());
//					System.out.println(monCurrent + " " + monExpected);
//					System.out.println(monCurrent.compareTo(monExpected) == 0);
//					System.out.println(monCurrent.compareTo(monExpected) < 0);

				} catch (Exception e) {
					prevList = driver.findElements(By.xpath("//*[name()='svg'and @viewBox='0 0 17 17']"));
					ele = wait.until(ExpectedConditions.elementToBeClickable(prevList.get(0)));
					ele.click();
				}

			}
		} else {
			while (monCurrent.compareTo(monExpected) != 0) {
				WebElement ele1 = null;
				try {
					ele1 = wait.until(ExpectedConditions.elementToBeClickable(prevList.get(1)));

					// org.openqa.selenium.ElementClickInterceptedException
					// org.openqa.selenium.TimeoutException

					ele1.click();
					WebElement monthDrp = driver.findElement(By.className("flatpickr-monthDropdown-months"));
					Select select = new Select(monthDrp);
					monCurrent = Month.valueOf(select.getFirstSelectedOption().getText().toUpperCase());
//					System.out.println(monCurrent + " " + monExpected);
//					System.out.println(monCurrent.compareTo(monExpected) == 0);
//					System.out.println(monCurrent.compareTo(monExpected) < 0);

				} catch (Exception e) {
					prevList = driver.findElements(By.xpath("//*[name()='svg'and @viewBox='0 0 17 17']"));
					ele1 = wait.until(ExpectedConditions.elementToBeClickable(prevList.get(1)));
					ele1.click();
				}
			}

		}
		// span[contains(@class,'flatpickr-day') and
		// not(contains(@class,'prevMonthDay')) and
		// not(contains(@class,'nextMonthDay'))]

//		List<WebElement> dateList = driver.findElements(By.xpath("span[contains(@class,'flatpickr-day') and not(contains(@class,'prevMonthDay')) and not(contains(@class,'nextMonthDay'))]"));
//		for (WebElement dateEle : dateList) {
//			System.out.println(dateEle.getDomAttribute("aria-label"));
//			break;
//		}
		
		WebElement dateEle=driver.findElement(By.xpath("//span[text()='25'][not(contains(@class,'flatpickr-day prevMonthDay'))][not(contains(@class,'flatpickr-day nextMonthDay'))]"));
		dateEle.click();
		
		WebElement hoursEle=driver.findElement(By.cssSelector("input.numInput.flatpickr-hour"));
		hoursEle.sendKeys("6");
		
		WebElement minsEle=driver.findElement(By.cssSelector("input.numInput.flatpickr-minute"));
		minsEle.sendKeys("11");
		
		List<WebElement> AMPMEle=(List<WebElement>)js.executeScript("return document.getElementsByClassName('flatpickr-am-pm');");
		for(WebElement AM:AMPMEle)
		{
			AM.click();
			break;
		}
		
		minsEle.sendKeys(Keys.ENTER);
		
		
		
		

	}

	public static void showDatePicker() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement eleThirdStartDate = (WebElement) js.executeScript("return document.getElementById('start-date');");
		js.executeScript("arguments[0].scrollIntoView(true)", eleThirdStartDate);

		Thread.sleep(1000);

		Actions actions = new Actions(driver);
		actions.moveToElement(eleThirdStartDate, eleThirdStartDate.getSize().getWidth() - 100, 0).click().perform();

		Thread.sleep(2000);

//		driver.close();

	}

	public static void datePicker() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();

		// format required
		List<WebElement> dateLabels = driver.findElements(By.cssSelector("div[id='post-body-1307673142697428135'] p"));
		for (WebElement label : dateLabels) {
			WebElement datePicker1 = label.findElement(By.xpath("./input"));
			String labelText = label.getText();
			String dateformat = labelText.substring(labelText.indexOf('(') + 1, labelText.indexOf(')'));
//			System.out.println(dateformat);
			dateformat = dateformat.contains("mm") ? dateformat.replace("mm", "MM") : dateformat;
			LocalDate now = LocalDate.now();
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern(dateformat);
			String today = now.format(formatter);
//			System.out.println(today);
//			datePicker1.sendKeys(today);

			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].value='" + today + "';", datePicker1);
		}

		WebElement datePicker3 = driver.findElement(By.cssSelector("#start-date"));
		datePicker3.click();
		LocalDate now = LocalDate.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		String startDate = now.format(formatter);
		LocalDate twoDaysLater = now.plusDays(2);
		String endDate = twoDaysLater.format(formatter);
//		datePicker1.sendKeys("");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement eleThirdStartDate = (WebElement) js.executeScript("return document.getElementById('start-date');");
		js.executeScript("arguments[0].value='" + startDate + "';", eleThirdStartDate);
		// eleThirdStartDate.sendKeys(Keys.TAB);
		WebElement eleThirdEndDate = (WebElement) js.executeScript("return document.getElementById('end-date');");
		js.executeScript("arguments[0].value='" + endDate + "';", eleThirdEndDate);
		driver.findElement(By.className("submit-btn")).click();
		System.out.println(driver.findElement(By.id("result")).getText());

	}

	public static void dropDownElement() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		WebElement selectEle = driver.findElement(By.id("country"));
		Select select = new Select(selectEle);
		select.selectByContainsVisibleText("India");

		System.out.println(select.getFirstSelectedOption().getDomAttribute("value"));
		System.out.println(select.getOptions().size());

	}

	public static void checkBoxes() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		List<WebElement> listDays = driver
				.findElements(By.cssSelector("input[type='checkbox'][class='form-check-input']"));
		for (WebElement day : listDays) {
			if (day.getDomAttribute("id").equalsIgnoreCase("sunday")
					|| day.getDomAttribute("id").equalsIgnoreCase("saturday")) {
				day.click();
				System.out.println(day.getDomAttribute("id") + " - " + day.isSelected());
			}
		}
	}

	public static void radioButton() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		List<WebElement> radioButtons = driver
				.findElements(By.xpath("//div[@class='form-group']//input[@name='gender']"));
		for (WebElement ele : radioButtons) {
			if (ele.getDomAttribute("id").equalsIgnoreCase("female")) {
				ele.click();
				System.out.println(ele.isSelected());
				break;
			}
		}

	}

	public static void dynamicButton() {

		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		WebElement ele = driver.findElement(By.cssSelector("button[name='start']"));
		System.out.println(ele.getAttribute("name"));

		ele.click();
		System.out.println(ele.getAttribute("name"));

	}

	public static void autoSuggest() {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		WebElement ele = driver.findElement(By.cssSelector("textarea[class='gLFyf']"));
		ele.sendKeys("Sele");

		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		JavascriptExecutor js = (JavascriptExecutor) driver;

		List<WebElement> autoSuggestions = (List<WebElement>) js
				.executeScript("return document.getElementsByClassName('wM6W7d');");

		// wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("li[class*='sbct
		// PZPZlf']")));
		System.out.println(autoSuggestions.size());

		for (int i = 0; i < autoSuggestions.size(); i++) {
			String autoSuggestion = autoSuggestions.get(i).getText();
			System.out.println(autoSuggestion);
			if (autoSuggestion.equalsIgnoreCase("Selenium")) {
				try {
					autoSuggestions.get(i).click();
					break;
				} catch (Exception e) {
					autoSuggestions = (List<WebElement>) js
							.executeScript("return document.getElementsByClassName('wM6W7d'));");
					autoSuggestions.get(i).getText();
					break;
				}
			}
		}

		/*
		 * List<WebElement> listAutoSuggestions =
		 * driver.findElements(By.xpath("//div[@class='wM6W7d']/span"));
		 * System.out.println(listAutoSuggestions.size()); for(WebElement suggestion:
		 * listAutoSuggestions) { System.out.println(suggestion.getText()); }
		 */

	}

	public static void testFrames() {

		WebDriver driver = new ChromeDriver();
		driver.get("https://ui.vision/demo/webtest/frames/");
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver = getFrame(driver, "//frame[@src='frame_3.html']");//
		driver.findElement(By.cssSelector("input[name='mytext3']")).sendKeys("Debasmita");
		driver = getFrame(driver,
				"//iframe[@src='https://docs.google.com/forms/d/1yfUq-GO9BEssafd6TvHhf0D6QLDVG3q5InwNE2FFFFQ/viewform?embedded=true']");
		driver.findElement(By.cssSelector("input.Hvn9fb.zHQkBf")).sendKeys("Debasmita");

		WebElement ele = getJavaScriptExecutorDriver(driver,
				"[...document.querySelectorAll('*')].find(e1 => e1.textContent.trim() === 'Other')");
		System.out.print("ele " + ele);

		driver.switchTo().defaultContent();
		driver = getFrame(driver, "//frame[@src='frame_4.html']");
		driver.findElement(By.cssSelector("input[name='mytext4']")).sendKeys("Biswas");
	}

	public static void testAuthenticationPopUp() {

		WebDriver driver = new ChromeDriver();
		// Authentication pop up
		driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
		WebElement textPresent = driver.findElement(By.cssSelector("div[id='content'] p"));
		System.out.println(textPresent.getText());
		driver.close();

	}

}
