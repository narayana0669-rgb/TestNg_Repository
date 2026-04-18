package bascisScript;

import org.testng.annotations.Test;

public class Priority{
@Test(priority = 0)
public void signUp() {
	System.out.println("signup testcase");
  }
@Test(priority = 1)
public void login() {
	System.out.println("login testcase");
}
@Test(priority = 2)
public void homePage() {
	System.out.println("homepage testcase");
	}
}





