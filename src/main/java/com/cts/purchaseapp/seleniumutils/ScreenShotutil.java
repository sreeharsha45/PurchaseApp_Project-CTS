package com.cts.purchaseapp.seleniumutils;

import com.cts.purchaseapp.fwutils.CommonUtil;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

import java.io.File;

public class ScreenShotutil {
    public static void takeScreenShot(WebElement element){
        TakesScreenshot tss = (TakesScreenshot) element;
        File src = tss.getScreenshotAs(OutputType.FILE);
        File dest=new File("screenshots/"+ CommonUtil.getCurrentData()+".png");
        try{
            FileUtils.copyFile(src,dest);
        }
        catch(Exception e){

        }
    }
    public static void takeScreenShot(WebDriver driver){
        TakesScreenshot tss = (TakesScreenshot) driver;
        File src = tss.getScreenshotAs(OutputType.FILE);
        File dest=new File("screenshots/"+ CommonUtil.getCurrentData()+".png");
        try{
            FileUtils.copyFile(src,dest);
        }
        catch(Exception e){

        }
    }
    public static void takeScreenShot(SearchContext context){

    }

}
