package bascisScript;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class BaseTest {
@BeforeSuite
public void launchDB() {
	System.out.println("Data base is launched- @BeforeSuite");
}
@AfterSuite
public void terminateDB() {
	System.out.println("Data Base is terminated- @AfterSuite");
}
@BeforeTest
public void createTestData() {
	System.out.println("Test data is created- @BeforeTest");
}
@AfterTest
public void terminateTestData() {
	System.out.println("Test data is terminated- @AfterTest");
}
@BeforeClass
public void configureBrowserOptions() {
	System.out.println(" configureBrowserOption- @BeforeClass");
}
@AfterClass
public void termonateBrowserOptions() {
	System.out.println("termonateBrowserOptions- @AfterClass");
}
@BeforeMethod
public void m1() {
	System.out.println("execution before- @BeforeMethod");
}
@AfterMethod
public void m2() {
	System.out.println("execute After- @AfterMethod");
}













}
