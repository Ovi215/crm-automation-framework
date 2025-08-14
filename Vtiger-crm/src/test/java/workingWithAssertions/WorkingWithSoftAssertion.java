package workingWithAssertions;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class WorkingWithSoftAssertion {
	@Test
	public void case1() {
		String a = "Owias";
		String b = "Owias";
		String c = "Ishfaq";
		
		SoftAssert sa= new SoftAssert();
		sa.assertEquals(a, b);
		sa.assertNotEquals(a, c);
		Reporter.log("Equals methods done",true);
		sa.assertTrue(a.equals(b));//pass matching get true otherwise false.
		sa.assertTrue(a.equals(c));
		sa.assertFalse(a.equals(c));//Pass unmatched and get true otherwise false.
		sa.assertFalse(a.equals(c));
		Reporter.log("Bollean methods done",true);
		
		Object obj1=null;
		Object obj2 =new Object();
		sa.assertNull(obj2);//if obj value is null then true
		sa.assertNotNull(obj1);//if obj value is not null then true 
		Reporter.log("Null methods done",true);
		
		//sa.assertAll();   //(Use it to convert soft assertion into hard assertion)
		                    //if it is used should be the last line of code 
							//other wise execution will stop when ever it will read any error.
		

	}

}


