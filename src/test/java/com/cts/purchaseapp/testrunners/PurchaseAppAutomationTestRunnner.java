package com.cts.purchaseapp.testrunners;

import com.cts.purchaseapp.browserutils.BrowserFactory;
import com.cts.purchaseapp.fwutils.PropertiesFileReader;
import com.cts.purchaseapp.fwutils.PurchaseAppDataProvider;
import com.cts.purchaseapp.pageobjects.HomePage;
import com.cts.purchaseapp.seleniumutils.ScreenShotutil;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Properties;

public class PurchaseAppAutomationTestRunnner {
    private WebDriver driver = null;
    HomePage hp=null;

    private String bn=null;
    private String url=null;
    private String wr=null;
    private String remoteip=null;

    @BeforeMethod
    public void preSetup() throws Exception{

        try{
            bn= PropertiesFileReader.getPropertyValue("config","browsername");
            wr=PropertiesFileReader.getPropertyValue("config","wheretorun");
            remoteip=PropertiesFileReader.getPropertyValue("config","hubip");
            url=PropertiesFileReader.getPropertyValue("config","url");
            System.out.println(bn + " " + wr + " "+ remoteip + " " + url);
            driver= BrowserFactory.getBrowser(bn,wr,remoteip);
            BrowserFactory.openurl(url);

        }
        catch(Exception e){
            throw e;
        }
    }
    @Test(dataProvider = "padp", dataProviderClass = PurchaseAppDataProvider.class)
    public void verifyHomePageTitle(String expectedTitle) throws Throwable{
        try{
             hp = new HomePage(driver);
            String actutalTitle=hp.getPageTitle();
            Assert.assertEquals(actutalTitle,expectedTitle,"Title is not matching");
        }
        catch (Throwable E){
            ScreenShotutil.takeScreenShot(driver);
            throw E;
        }

    }
    @AfterMethod
    public void postTest(){
        driver.close();
        driver.quit();
    }
}
