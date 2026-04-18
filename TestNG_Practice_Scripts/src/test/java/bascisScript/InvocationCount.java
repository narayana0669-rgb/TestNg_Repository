package bascisScript;

import org.slf4j.helpers.Reporter;
import org.testng.annotations.Test;

public class InvocationCount {
@Test(priority = 0,invocationCount = 3)
public void signUp() {
	System.out.println("signUp test case");
}
@Test(priority = 1)
public void login() {
	System.out.println("login testcase");
}
@Test(priority = 2)
public void homePage() {
	System.out.println("homePage testcase");
}

}
