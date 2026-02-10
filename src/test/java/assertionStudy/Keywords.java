package assertionStudy;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Keywords {
//	@Test(invocationCount = 2)
//	public void f() {
//
//		WebDriver driver = new ChromeDriver();
//		driver.get("https://www.coverfox.com/");
//
//	}

	@Test (dependsOnMethods = {"c"})
	public void a() {
		System.out.println("a");
	}

	@Test
	public void b() {
		System.out.println("b");
	}

	@Test
	public void c(){

		System.out.println("c");

		
	}

	@Test
	public void d() {
		System.out.println("d");
	}
}
