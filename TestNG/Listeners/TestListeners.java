package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListeners implements ITestListener {

     public void onStart(){
         System.out.println("Start Test Case");

     }
     public void onTestStart(ITestResult res){
         System.out.println("Test Started "+res);

     }
     public void onTestSuccess(ITestResult res){
         System.out.println("Test Success"+res);

     }
     public void onTestFailure(ITestResult res){
         System.out.println("Test Fail"+res);

     }
     public void onTestSkipped(ITestResult res){
         System.out.println("Test Skipped"+res);

     }
     public static void onFinish(){
         System.out.println("Test finishes");

     }

}
