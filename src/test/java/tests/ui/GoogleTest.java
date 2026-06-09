package tests.ui;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;

public class GoogleTest extends BaseTest {
	@BeforeMethod
	public void start() {
		setup();
	}

	@Test(groups = { "smoke", "regression" })
	public void openGoogle() {
		driver.get("https://www.google.com");
	}

	@AfterMethod
	public void end() {
		tearDown();
	}
}