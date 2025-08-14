package workingWithAssertions;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class WorkingWithHardAssertion {
	@Test
	public void case1() {
		String a = "Owias";
		String b = "Owias";
		String c = "Ishfaq";
		Assert.assertEquals(a, b);
		Assert.assertNotEquals(a, c);
		Reporter.log("Equals methods done",true);
		Assert.assertTrue(a.equals(b));//pass matching get true otherwise false.
		Assert.assertTrue(a.equals(b));
		Assert.assertFalse(a.equals(c));//Pass unmatched and get true otherwise false.
		Assert.assertFalse(a.equals(c));
		Reporter.log("Bollean methods done",true);
		
		Object obj1=null;
		Object obj2 =new Object();
		Assert.assertNull(obj1);//if obj value is null then true
		Assert.assertNotNull(obj2);//if obj value is not null then true 
		Reporter.log("Null methods done",true);
		

	}

}
