package base;

import com.aventstack.extentreports.*;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ExtentManager;
import utils.ScreenshotUtil;

import java.lang.reflect.Method;

public class BaseTest {
    protected Playwright playwright;
    protected Browser browser;
            protected Page page;
            protected ExtentReports extent;
            protected ExtentTest test;

    @BeforeMethod
    public void setup(Method method)
    {
        extent= ExtentManager.getInstance();
        test= extent.createTest(method.getName());
       playwright = Playwright.create();
       browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
       page=browser.newPage();
    }
    @AfterMethod
    public void tearDown(ITestResult result)
    {
        if(result.getStatus()==ITestResult.FAILURE){
            test.fail(result.getThrowable());
            String screenshotPath= ScreenshotUtil.takeScreenshot(page,result.getName());
            String filePath=System.getProperty("user.dir");
            String absolutePath=filePath+"/"+screenshotPath;
            test.addScreenCaptureFromPath(absolutePath);
        }
        else if(result.getStatus()==ITestResult.SUCCESS){
            test.pass("Test passed");
        }
        else{
            test.skip("Test skipped");
        }
        extent.flush();
        if(browser!=null)browser.close();
        if(playwright!=null)playwright.close();
    }
}
