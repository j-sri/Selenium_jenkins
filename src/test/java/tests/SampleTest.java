package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class SampleTest {

    @Test
    public void loginTest() {
        System.out.println("Login test executed");
        Assert.assertEquals(10, 10);
    }

    @Test
    public void searchTest() {
        System.out.println("Search test executed");
        Assert.assertTrue(true);
    }
}