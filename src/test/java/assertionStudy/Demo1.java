package assertionStudy;

import static org.testng.Assert.assertEquals;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Demo1 {
  @Test
  public void a() {
	  
	  String a="Test";
	  String b="Test1";
	  
	  Assert.assertEquals(a, b,"testCase Failed");
	  
	 
	  
  }
}
