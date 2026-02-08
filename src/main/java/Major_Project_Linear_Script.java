import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Major_Project_Linear_Script {

	public static void main(String[] args) throws IOException {
		
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://practo.com");
		TakesScreenshot ts=(TakesScreenshot) driver;
		JavascriptExecutor js=(JavascriptExecutor) driver;
		Actions action=new Actions(driver);
		Workbook workbook = new XSSFWorkbook();
		Sheet sheet=null;
        Row row=null;
		
		//===========================================================================================================
		// 1. Select Location = “Bangalore”. Search “Hospitals” → Apply Filters (Open 24×7, Parking, Rating > 3.5) → Extract Hospital     Names
        //===========================================================================================================
		WebElement searchlocation=driver.findElement(By.xpath("//*[@placeholder='Search location']"));
		searchlocation.click();
		searchlocation.clear();
		searchlocation.sendKeys("Banglore");
		
		WebElement searchbox=driver.findElement(By.xpath("//*[@placeholder='Search doctors, clinics, hospitals, etc.']"));
		searchbox.click();
		searchbox.sendKeys("Hospital");
		WebElement hospital=driver.findElement(By.xpath("//*[@data-qa-id='omni-suggestion-main' and text()='Hospital']"));
		hospital.click();
		
		WebElement hospitalinput=driver.findElement(By.xpath("//*[@class='c-omni-suggestion-item__content__title' and text()='Hospital']"));
		hospitalinput.click();
		
		List<String> hospitallistafterfilters = new ArrayList<>();
		
        List<WebElement> hospitals = driver.findElements(By.xpath("//*[@class='line-1']"));
        System.out.println(hospitals.size());
        
        // 24/7 open hospitals
        List<WebElement> hospitalsopen24hrs = driver.findElements(By.xpath("//span[@class='pd-right-2px-text-green']"));
        //doctors count
        List<WebElement> doctors = driver.findElements(By.xpath("//div[@class='line-4']/span[@class='u-bold']/span[3]"));
        //ratings
        List<WebElement> hospitalrating = driver.findElements(By.xpath("//div[@class='c-estb-card']//div[@class='text-1']//span[@class='u-bold']"));
    
        for (int i = 0; i < hospitals.size(); i++) {
            
        	String doctor = doctors.get(i).getText();
        	String doctorcount = doctor.replaceAll("[^0-9]", "");
            int doctorscount = Integer.parseInt(doctorcount);
            
            String rating = hospitalrating.get(i).getText();
            double hospitalratingvalue = Double.parseDouble(rating);

            if (hospitalsopen24hrs.get(i).getText().equals("Open 24x7")
                    && doctorscount > 20
                    && hospitalratingvalue > 3.5) {
                hospitallistafterfilters.add(hospitals.get(i).getText());
            }
        }
        
        System.out.println("-----------------------------------");
        System.out.println("Total number of hospitals: " + hospitallistafterfilters.size());
        System.out.println("-----------------------------------");
        for (String h : hospitallistafterfilters) {
            System.out.println(h);
            System.out.println("-----------------------------------");
        }
        
        sheet = workbook.createSheet("Hospitals List");
        // Create header row
        Row headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("Names of Hospitals");
 
        for (int i = 0; i < hospitallistafterfilters.size(); i++) {
            String hospitalname = hospitallistafterfilters.get(i);
            row = sheet.createRow(i + 1);
            row.createCell(0).setCellValue(hospitalname);
        }
        
		driver.navigate().back();
		
		//================================================================================================================
		// 2. Navigate to Diagnostics → Capture Top Cities into a List
		//================================================================================================================

        WebElement labTestsLink = driver.findElement(By.linkText("Lab Tests"));
        labTestsLink.click();

        List<WebElement> cityNames = driver.findElements(By.xpath("//div[@class='u-bg--white u-marginb--std']/ul/li/div[2]"));

        File srcFile=ts.getScreenshotAs(OutputType.FILE);
        File destFile=new File("C:\\Users\\2457179\\eclipse-workspace\\MiniProject\\src\\test\\java\\gadjetAutomation\\ss12.png");
        FileUtils.copyFile(srcFile, destFile);

        Sheet sheet1 = workbook.createSheet("Top cities");
        row=sheet1.createRow(0);
        row.createCell(0).setCellValue("Top Cities");
        System.out.println("Top Cities for Lab Tests on Practo:");
        int i=1;
        for (WebElement city : cityNames) {
            String str=city.getText();
            System.out.println(city.getText());
            row=sheet1.createRow(i++);
        	row.createCell(0).setCellValue(str);
        }
 
        FileOutputStream fileOut = new FileOutputStream("C:\\Users\\2457179\\eclipse-workspace\\MiniProject\\src\\test\\java\\gadjetAutomation\\cities.xlsx"); 
        workbook.write(fileOut);
        System.out.println("Cities written to Excel File");
        workbook.close();
        driver.navigate().back();
		
		//=============================================================================================================
        // 3. Go to Corporate Wellness → Fill invalid details → Schedule/Submit → Capture a Screenshot of alert/warning message
        //=============================================================================================================
		WebElement for_corporate=driver.findElement(By.xpath("//*[text()='For Corporates' and @class='nav-interact']"));
		WebElement health_wellness=driver.findElement(By.xpath("//*[@class='nav-interact' and text()='Health & Wellness Plans']"));
		
		action.click(for_corporate).click(health_wellness).perform();
		
		js.executeScript("window.scrollBy(0,150);");
		
		WebElement name=driver.findElement(By.xpath("//*[@id='name']"));
		name.sendKeys("123123");
		WebElement orgname=driver.findElement(By.xpath("//*[@id='organizationName']"));
		orgname.sendKeys("123312132");
		WebElement orgsize=driver.findElement(By.xpath("//*[@id='organizationSize']"));
		Select ors=new Select(orgsize);
		ors.selectByVisibleText("<500");
		WebElement interest=driver.findElement(By.xpath("//*[@id='interestedIn']"));
		Select intrst=new Select(interest);
		intrst.selectByVisibleText("Taking a demo");
		WebElement phone=driver.findElement(By.xpath("//*[@id='contactNumber']"));
		phone.sendKeys("1234568");
		WebElement mail=driver.findElement(By.xpath("//*[@id='officialEmailId']"));
		mail.sendKeys("asdkna@jnl");

		
		File src=ts.getScreenshotAs(OutputType.FILE);
		File dest=new File("C:\\Users\\2457179\\eclipse-workspace\\MiniProject\\src\\test\\java\\gadjetAutomation\\ss.png");
		src.renameTo(dest);
		driver.navigate().back();

		driver.quit();
		
		
	}

}
