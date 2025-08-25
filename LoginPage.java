package org.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver drive;
    private By Email=By.name("email");
    private By Password=By.name("password");
    private By Button=By.xpath("//input[@value='Login']");

    public LoginPage(WebDriver drive) {
        this.drive = drive;}


    public void emailfied() {
        drive.findElement(Email).sendKeys("adminphepha@gmail.com");
    }
    public void PasswordField() {
        drive.findElement(Password).sendKeys("StrongPassword@123");
    }
    public void LoginBut() {
        drive.findElement(Button).click();
    }

}
