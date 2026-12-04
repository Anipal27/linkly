//package com.myorg.linkly.cron;
//
//import org.springframework.scheduling.annotation.Scheduled;
//import org.springframework.stereotype.Component;
//
//import java.time.LocalDateTime;
//import java.time.ZoneId;
//import java.time.format.DateTimeFormatter;
//
//@Component
//public class NotificationTask {
//    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
//    @Scheduled(cron = "* * * * * ?")
//    public void method1() {
//        String time = LocalDateTime.now(ZoneId.of("Asia/Kolkata")).format(formatter);
//        System.out.println(time);
//    }
//}
