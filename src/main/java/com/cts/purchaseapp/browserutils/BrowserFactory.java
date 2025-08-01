package com.cts.purchaseapp.browserutils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class BrowserFactory {
    private static WebDriver driver;

    public static WebDriver getBrowser(String bname, String url) {
        switch(bname.intern().toLowerCase()){
            case "chrome":
                driver=new ChromeDriver();
                break;
            case "edge":
                driver=new EdgeDriver();
                break;
            default:
                ChromeOptions co= new ChromeOptions();
                co.addArguments("__headless");
                driver=new ChromeDriver(co);
        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.get(url);
        return driver;
    }
    public static WebDriver getBrowser(String bname){
        switch(bname.intern().toLowerCase()){
            case "chrome":
                driver=new ChromeDriver();
                break;
            case "edge":
                driver=new EdgeDriver();
                break;
            default:
                ChromeOptions co= new ChromeOptions();
                co.addArguments("__headless");
                driver=new ChromeDriver(co);
        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        return driver;
    }
    public static WebDriver getBrowser() throws NullPointerException{
        return driver;
    }
    public static void openurl(String url){
        driver.get(url);
    }
    public static WebDriver getRemoteBrowser(String browsername, String url) throws MalformedURLException {


        DesiredCapabilities dc = new DesiredCapabilities();
        switch (browsername.intern().toLowerCase()) {
            case "chrome":
                dc.setBrowserName("chrome");
                driver = new RemoteWebDriver(new URL("http://10.241.160.56:4444/wd/hub"), dc);
                break;
            case "edge":
                dc.setBrowserName("edge");
                driver = new RemoteWebDriver(new URL("http://10.241.160.56:4444/wd/hub"), dc);
                break;
            default:
                ChromeOptions co = new ChromeOptions();
                co.addArguments("--headless");
                driver = new ChromeDriver(co);
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.get(url);
        return driver;

    }
    public static WebDriver runLocal(String browserName){
        switch(browserName.intern().toLowerCase()){
            case "chrome":
                driver=new ChromeDriver();
                break;
            case "edge":
                driver=new EdgeDriver();
                break;
            default:
                ChromeOptions co=new ChromeOptions();
                co.addArguments("--headless");
                driver=new ChromeDriver(co);
        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        return driver;

    }
    public static WebDriver runRemote(String browserName,String ip) throws Exception{
        DesiredCapabilities ds=new DesiredCapabilities();
        ds.setBrowserName(browserName);
        switch(browserName.intern().toLowerCase()){
            case "chrome":
                driver=new RemoteWebDriver(new URL("http://10.241.163.24:4444/wd/hub"), ds);
                break;
            case "edge":
                driver=new EdgeDriver();
                break;
            default:
                ChromeOptions co=new ChromeOptions();
                co.addArguments("--headless");
                driver=new ChromeDriver(co);
        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        //driver.get(urlapp);
        return driver;

    }

    public static WebDriver getBrowser(String browserName,String wr,String hip) throws Exception {
        switch(wr.intern().toLowerCase()){
            case "cloud":
                driver=runRemote(browserName,hip);
                break;
            default:
                driver=runLocal(browserName);
        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        return driver;
    }
    public static WebDriver getBrowser1() throws NullPointerException{
        return driver;
    }
    public static void openurl1(String url){
        driver.get(url);
    }
}

