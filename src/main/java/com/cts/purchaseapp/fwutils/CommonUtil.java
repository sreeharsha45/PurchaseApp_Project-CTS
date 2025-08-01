package com.cts.purchaseapp.fwutils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CommonUtil {

//    create a method in commonutil class that returns current data and time
    public static String getCurrentData(){
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd-HH-mm-ss"));
    }

    public static void surewait(int seconds){
        try{
            Thread.sleep(seconds+1000L);
        }
        catch (InterruptedException ie){

        }
    }
}
