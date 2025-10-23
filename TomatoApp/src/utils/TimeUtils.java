package utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class TimeUtils {
    public  static  String getCurrentTime(){
        LocalDate time = LocalDate.now();
        return  time.format(DateTimeFormatter.ofPattern("EEE MMM dd HH:mm:ss yyyy"));
    }
}
