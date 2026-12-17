package spotify.outh2.tests;

import org.testng.annotations.BeforeMethod;

import java.lang.reflect.Method;

public class BastTest {
    @BeforeMethod
    public void beforeMethod(Method m){
        System.out.println("STARTING TEST: " + m.getName());
        System.out.println("THREAT ID: "+ Thread.currentThread().getId());
    }
}
