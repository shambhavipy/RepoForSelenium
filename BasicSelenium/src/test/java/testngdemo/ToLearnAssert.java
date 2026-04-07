package testngdemo;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class ToLearnAssert {

	@Test
	public void test() {
		
		Reporter.log("line 1", true);
		Reporter.log("line 2", true);
		
		SoftAssert sa = new SoftAssert();
		sa.assertEquals("abc", "acc");
		
		
		Reporter.log("line 3", true);
		Reporter.log("line 4", true);
		Assert.assertEquals("abc", "abc");
		
		Reporter.log("line 5", true);
		Reporter.log("line 6", true);
		
		Assert.assertEquals("abc","ab");
		
		Reporter.log("Last line", true);
	
		sa.assertAll();
		
	}
}
