package pages;

import com.microsoft.playwright.Page;

public class LoginPage {
    private Page page;
    private final String userNameTextbox="input[name='username']";
private final String passwordTextbox="input[name='password']";
private final String loginButton="button[type='submit']";
    private final String loginButton2="button[type='submits']";
public LoginPage(Page page)
{
    this.page=page;
}
public void addUsername(String username){
    page.fill(userNameTextbox,username);
}
public void addPassword(String password)
{
    page.fill(passwordTextbox,password);
}
public void clickLoginButton()
{
    page.click(loginButton);
}
    public void clickLoginButton2()
    {
        page.click(loginButton2);
    }
public void login(String username,String password)
{
    page.fill(userNameTextbox,username);
    page.fill(passwordTextbox,password);
    page.click(loginButton);
}
}
