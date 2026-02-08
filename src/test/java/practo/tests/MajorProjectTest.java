package practo.tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import practo.base.DriverManager;
import practo.pages.CorporateWellnessPage;
import practo.pages.DiagnosticsPage;
import practo.pages.HospitalSearchPage;
import practo.utils.ExcelReader;
import practo.utils.ExcelWriter;
import practo.utils.ScreenshotUtil;

@Listeners(listeners.extentreport.class)

public class MajorProjectTest {
    WebDriver driver;
    HospitalSearchPage hospitalPage;
    DiagnosticsPage diagnosticsPage;
    CorporateWellnessPage corporatePage;
    ExcelWriter excelWriter;
    SoftAssert softAssert = null;
    ScreenshotUtil su=null;
    int ss=0;
   
    @BeforeClass
    public void setUp() {
        driver = DriverManager.getDriver();
        driver.get("https://practo.com");
        hospitalPage = new HospitalSearchPage(driver);
        diagnosticsPage = new DiagnosticsPage(driver);
        corporatePage = new CorporateWellnessPage(driver);
        excelWriter = new ExcelWriter();
        softAssert = new SoftAssert();
        su=new ScreenshotUtil();
        
    }
    
    
    @Test(priority = 1)
    public void testHospitalSearch() throws IOException, InterruptedException {
        hospitalPage.searchHospital("Bangalore");
        List<String> hospitals = hospitalPage.getFilteredHospitals();
        
        softAssert.assertTrue(hospitals.size() > 0, "No hospitals found for " + "Bangalore");
        
        for(String hsptl:hospitals) {
        	System.out.println(hsptl);
        }
        
        excelWriter.writeListToSheet("Bangalore", "Names of Hospitals", hospitals,"C:\\Users\\2457179\\eclipse-workspace\\Major_Project\\HospitalData.xlsx");
        driver.navigate().back();
    }

    @Test(priority = 2)
    public void testDiagnostics() throws IOException {
        diagnosticsPage.openLabTests();
        List<String> cityNames = diagnosticsPage.getCityNames();
        
        softAssert.assertTrue(cityNames.size() > 0, "No cities found!");
        
        for(String city:cityNames) {
        	System.out.println(city);
        }

        su.captureScreenshot(driver,"C:\\Users\\2457179\\eclipse-workspace\\Major_Project\\topCities.png");
        excelWriter.writeListToSheet("Top Cities", "Top Cities", cityNames,"C:\\Users\\2457179\\eclipse-workspace\\Major_Project\\HospitalData1.xlsx");
        driver.navigate().back();
    }
    

    @DataProvider(name = "corporateData")
    public Object[][] getCorporateData() throws IOException {
    	ExcelReader reader=new ExcelReader();
        return reader.getData("src/test/resources/corporateData.xlsx", "Sheet1");
    }

    @Test(dataProvider = "corporateData", priority = 3)
    public void testCorporateWellnessForm(String name, String orgName, String orgSize, String interest, String phone, String email) throws IOException {
        corporatePage.openCorporateWellness();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,150);");

        corporatePage.fillInvalidForm(name, orgName, orgSize, interest, phone, email);
        
        su.captureScreenshot(driver,"C:\\Users\\2457179\\eclipse-workspace\\Major_Project\\wellness"+(ss++)+".png");
        driver.navigate().back();
    }
    
    
    
    @AfterClass
    public void tearDown() throws IOException {
        excelWriter.closeWorkbook();
        DriverManager.quitDriver();
    }
}

