package practo.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DiagnosticsPage {

     WebDriver driver;
	 By labTestsLink = By.linkText("Lab Tests");
     By cityNames = By.xpath("//div[@class='u-bg--white u-marginb--std']/ul/li/div[2]");
    
    
    public DiagnosticsPage(WebDriver driver) {
        this.driver=driver;
    }

    public void openLabTests() {
        driver.findElement(labTestsLink).click();
    }

    public List<String> getCityNames() {
        List<WebElement> cities=driver.findElements(cityNames);
        List<String> citynames=new ArrayList<String>();
        for(WebElement city:cities) {
        	citynames.add(city.getText());
        }
    	return citynames;
    }
}
