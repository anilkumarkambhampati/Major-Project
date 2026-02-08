package practo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class CorporateWellnessPage{
	
	private WebDriver driver;
	public CorporateWellnessPage(WebDriver driver) {
        this.driver=driver;
    }
	
     By forCorporate = By.xpath("//*[text()='For Corporates' and @class='nav-interact']");
     By healthWellness = By.xpath("//*[@class='nav-interact' and text()='Health & Wellness Plans']");
     By name = By.id("name");
     By organizationName = By.id("organizationName");
     By organizationSize = By.id("organizationSize");
     By interestedIn = By.id("interestedIn");
     By contactNumber = By.id("contactNumber");
     By officialEmailId = By.id("officialEmailId");
     Actions action;
    
    public void openCorporateWellness() {
    	action=new Actions(driver);
        WebElement for_corporate=driver.findElement(forCorporate);
        WebElement health_wellness=driver.findElement(healthWellness);
        action.click(for_corporate).click(health_wellness).build().perform();
    }
    
    public void fillInvalidForm(String name, String orgName, String orgSize,String interest, String phone, String email) {
    	driver.findElement(this.name).sendKeys(name);
    	driver.findElement(this.organizationName).sendKeys(orgName);
    	Select orgsize=new Select(driver.findElement(this.organizationSize));
    	orgsize.selectByVisibleText(orgSize);
    	Select intrest=new Select(driver.findElement(this.interestedIn));
    	intrest.selectByVisibleText(interest);
    	driver.findElement(contactNumber).sendKeys(phone);
    	driver.findElement(officialEmailId).sendKeys(email);
    }

}
