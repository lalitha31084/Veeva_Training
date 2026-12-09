
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AssertionTest {

    @Test
    public void hardAssertion() {

        // 1. assertEquals
        String actual = "Lalitha";
        String expected=actual;
        Assert.assertEquals(actual, expected);
        System.out.println("This is hard assertEquals");

        // 2. assertNotEquals
        String actual1 = "Java";
        String expected1 = "Python";
        Assert.assertNotEquals(actual1, expected1);
        System.out.println("This is hard assertNotEquals");

        // 3. assertTrue
        int age = 20;
        Assert.assertTrue(age > 18);
        System.out.println("This is hard assertTrue");

        // 4. assertFalse
        boolean res = false;
        Assert.assertFalse(res);
        System.out.println("This is hard assertFalse");

        // 5. assertNull
        String res1 = "devi";
        Assert.assertNull(res1);
        System.out.println("This is hard assertNull");

        // 6. assertNotNull
        String name = "Lalitha";
        Assert.assertNotNull(name);
        System.out.println("This is hard assertNotNull");

        // 7. assertSame
        String str1 = "Java";
        String str2 = str1;
        Assert.assertSame(str1, str2);
        System.out.println("This is hard assertSame");

        // 8. assertNotSame
        String str3 = new String("Python");
        String str4 = new String("Python");
        Assert.assertNotSame(str3, str4);
        System.out.println("This is hard assertNotSame");

        // 9. fail
        // Assert.fail("Manually failing the test");
        System.out.println("===== HARD ASSERTIONS COMPLETED =====");
    }


    @Test(priority = -1)
    public void softAssertions() {

        SoftAssert soft = new SoftAssert();

        // 1. assertEquals
        String actual = "Lalitha";
        String expected = "Devi";
        soft.assertEquals(actual, expected);
        System.out.println("This is soft assertEquals");

        // 2. assertNotEquals
        String actual1 = "Java";
        String expected1 = "Java";
        soft.assertNotEquals(actual1, expected1);
        System.out.println("This is soft assertNotEquals");

        // 3. assertTrue
        int age = 24;

        soft.assertTrue(age > 19);
        System.out.println("This is soft assertTrue");

        // 4. assertFalse
        boolean res = false;
        soft.assertFalse(res);
        System.out.println("This is soft assertFalse");

        // 5. assertNull
        String address = null;
        soft.assertNull(address);
        System.out.println("This is soft assertNull");

        // 6. assertNotNull
        String name = "Lalitha";
        soft.assertNotNull(name);
        System.out.println("This is soft assertNotNull");

        // 7. assertSame
        String str1 = "Java";
        String str2 = str1;
        soft.assertSame(str1, str2);
        System.out.println("This is soft assertSame");

        // 8. assertNotSame
        String str3 = new String("Python");
        String str4 = new String("Python");
        soft.assertNotSame(str3, str4);
        System.out.println("This is soft assertNotSame");

        // 9. fail
        // soft.fail("Manually failing the test");

        System.out.println("All Soft Assertions Executed");

        // Mandatory: Reports all collected failures
        soft.assertAll();

        System.out.println("SOFT ASSERTIONS COMPLETED ");
    }
}
