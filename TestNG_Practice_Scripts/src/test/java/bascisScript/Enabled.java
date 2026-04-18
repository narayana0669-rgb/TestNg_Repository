package bascisScript;

import org.testng.annotations.Test;

public class Enabled {
@Test(enabled = true,priority = 0)
public void signUp() {
	System.out.println("signUp testcase");
	
}
@Test(enabled = false,priority = 1)
public void login() {
	
	System.out.println("login testcase");
}
@Test(priority = 2)
public void homePage() {
	System.out.println("homePage testCase");
}
}