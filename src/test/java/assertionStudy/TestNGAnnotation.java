package assertionStudy;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.cucumber.java.AfterStep;

public class TestNGAnnotation {

	@Test
	public void test1() {
		System.out.println("test1");
	}

	@Test
	public void test2() {
		System.out.println("test2");
	}

	@BeforeMethod
	public void BeforeMethod() {
		System.out.println("BeforeMethod");
	}

	@AfterMethod

	public void AfterMethod() {
		System.out.println("AfterMethod");
	}

	@BeforeClass

	public void BeforeClass() {
		System.out.println("BeforeClass");
	}

	@AfterClass

	public void AfterClass() {
		Reporter.log("AfterClass", true);
	}

	@BeforeTest

	public void BeforeStep() {
		Reporter.log("Beforetest", true);
	}

	@AfterTest
	public void AfterTest() {
		Reporter.log("afterTest", true);
	}

	@BeforeSuite
	public void BeforeSuit() {
		Reporter.log("BeforeSuit", true);
	}

	@AfterSuite
	public void AfterSuit() {
		Reporter.log("afterSuit", true);
	}
}
