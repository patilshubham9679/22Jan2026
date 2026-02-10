package com.coverFox.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.Timestamp;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Utility {

	// ScreenShot
	// Wait
	// Parameterization
	// ScrollIntoview

	public static void getscreenshot(WebDriver driver, String ScreenhotName) throws IOException {

		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		String Timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
		String path = System.getProperty("user.dir");
		File Dest = new File(path + "\\TestScreenshots\\" + ScreenhotName + Timestamp + ".png");
		System.out.println("ScreenhotName Name" + ScreenhotName);

		System.out.println("taking Screenhot at location>>>>>>>" + Dest);
		FileHandler.copy(src, Dest);
		driver.quit();

	}

	public static void ScrollIntoView(WebDriver driver, WebElement webelmet) throws InterruptedException {

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].scrollIntoView(true)", webelmet);

		js.executeScript("window.scrollBy(0,-300)"); // scrollup
		System.out.println("Scroll into view at>>>>>" + webelmet.getText());
	}

	public static void explicitwait(WebDriver driver, long waittime, WebElement webelment) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(waittime));

		wait.until(ExpectedConditions.visibilityOf(webelment));

		System.out.println("waitinf for element visible>>>>" + waittime);
	}

	public static String readDataFromExcel(String Sheet, int row, int cell)
			throws EncryptedDocumentException, IOException {
		FileInputStream file = new FileInputStream("C:\\Users\\HP\\Downloads\\31StMay\\Paytm_2025_10.xlsx");

		String data = WorkbookFactory.create(file).getSheet(Sheet).getRow(row).getCell(cell).getStringCellValue();

		System.out.println("Data from Excell sheet" + data);
		return data;
	}

	public static String readDataFromPropertiesFiles(String Key) throws IOException {
		Properties property = new Properties();
		FileInputStream file = new FileInputStream("F:\\22Jan\\src\\main\\resources\\config\\config.properties");
		property.load(file);
		String Value = property.getProperty(Key);
		System.out.println("Reading " + Key + " and Value Is " + Value);
		return Value;
	}

	public static void handleDropDownUsingByVisibleText(WebElement element, String visibleText) {
		Select s = new Select(element);
		s.selectByVisibleText(visibleText);
		System.out.println("Handling DropDown, value is " + visibleText);

	}

}
