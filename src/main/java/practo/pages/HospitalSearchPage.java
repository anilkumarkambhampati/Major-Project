package practo.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HospitalSearchPage{

     By locationInput = By.xpath("//*[@placeholder='Search location']");
     By suggestionPath = By.xpath("//*[@class='c-omni-suggestion-group']/div[1]");
     By searchBox = By.xpath("//*[@placeholder='Search doctors, clinics, hospitals, etc.']");
     By hospitalSuggestion = By.xpath("//*[@class='c-omni-suggestion-item__content__title' and text()='Hospital']");
     By hospitals = By.xpath("//*[@class='line-1']");
     By hospitalsOpen24hrs = By.xpath("//span[@class='pd-right-2px-text-green']");
     By doctors = By.xpath("//div[@class='line-4']/span[@class='u-bold']/span[3]");
     By hospitalRating = By.xpath("//div[@class='c-estb-card']//div[@class='text-1']//span[@class='u-bold']");
     WebDriver driver;
    
    public HospitalSearchPage(WebDriver driver) {
        this.driver=driver;
    }

    public void searchHospital(String city) throws InterruptedException {
    	
        WebElement location = driver.findElement(locationInput);
        location.clear();
        location.sendKeys(city);
        Thread.sleep(2000);
        WebElement suggestion=driver.findElement(suggestionPath);
        suggestion.click();
        WebElement search = driver.findElement(searchBox);
        search.clear();
        search.sendKeys("Hospital");
        driver.findElement(hospitalSuggestion).click();
        Thread.sleep(5000);
    }

    public List<String> getFilteredHospitals() {
        List<WebElement> hospitalsList = driver.findElements(hospitals);
        List<WebElement> open24hrs = driver.findElements(hospitalsOpen24hrs);
        List<WebElement> doctorsList = driver.findElements(doctors);
        List<WebElement> ratings = driver.findElements(hospitalRating);

        List<String> filteredHospitals = new ArrayList<>();
        
        int m=Math.min(hospitalsList.size(), Math.min(open24hrs.size(), Math.min(doctorsList.size(), ratings.size())));
        
        
        for (int i = 0; i < m; i++) {
            int doctorsCount = Integer.parseInt(doctorsList.get(i).getText().replaceAll("[^0-9]", ""));
            double ratingValue = Double.parseDouble(ratings.get(i).getText());

            if (open24hrs.get(i).getText().equals("Open 24x7") && doctorsCount > 10 && ratingValue > 3.5) 
            {
                filteredHospitals.add(hospitalsList.get(i).getText());
            }
        }
        return filteredHospitals;
    }
}
