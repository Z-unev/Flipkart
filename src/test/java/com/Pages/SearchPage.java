package com.Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

import com.Baseclass.Library;
import com.ReusabelFunctions.SeleniumReusable;

public class SearchPage extends Library {
	SeleniumReusable se;
	
	public SearchPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	
	@FindBy(xpath= "/html/body/div[5]/div/span")
	WebElement Popup;
	
	@FindBy(xpath= "//input[@name= 'q']")
	WebElement Searchtext;
	
	@FindBy(xpath= "//html[@lang='en-IN']")
	WebElement HomePage;
	
	@FindBy(xpath= "//html[@lang='en']")
	WebElement Searchresult;
	
	
	
	public void handlepopup() {
		se = new SeleniumReusable(driver);
		se.click(Popup);
	}
	
	public void Homescreen() {
		System.out.println(HomePage.isDisplayed());
	}
	
	
	public void Search(String Text) {
		se.EnterValue(Searchtext, Text);
		
	}
	
	public void Clicksearch() {
		Searchtext.sendKeys(Keys.ENTER);
	}
	
	
	public void Result() {
		System.out.println(Searchresult.isDisplayed());
		System.out.println(driver.getTitle());
	}
	
	
}
