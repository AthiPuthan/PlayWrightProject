package test;

import base.BaseTest;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import org.testng.SkipException;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest2 extends BaseTest {
    @Test
    void test() {
        LoginPage loginpage = new LoginPage(page);
        HomePage homepage = new HomePage(page);
        test.info("Navigating to URL");
        page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        test.info("Adding username");
        loginpage.addUsername("Admin");
        test.info("Adding password");
        loginpage.addPassword("admin123");
        test.info("clicking login button");
        loginpage.clickLoginButton();
        test.info("all steps completed");
//        loginpage.login("Admin","admin123");

    }

    @Test
    void test2() {
        test.skip("skipping the test");
        throw new SkipException("Skipping the test");
    }

    @Test
    void test3() {
        LoginPage loginpage = new LoginPage(page);
        HomePage homepage = new HomePage(page);
        test.info("Navigating to URL");
        page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        test.info("Adding username");
        loginpage.addUsername("Admin");
        test.info("Adding password");
        loginpage.addPassword("admin123");
        test.info("clicking login button");
        loginpage.clickLoginButton2();
        test.info("all steps completed");
//        loginpage.login("Admin","admin123");
    }
}
