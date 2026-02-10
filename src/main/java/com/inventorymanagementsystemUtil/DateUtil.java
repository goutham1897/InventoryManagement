package com.inventorymanagementsystemUtil;


import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class DateUtil {

    private static final ZoneId ZONE_ID = ZoneId.of("Asia/Kolkata");
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // Get current date & time
    public static LocalDateTime now() {
        return LocalDateTime.now(ZONE_ID);
    }

    // Format LocalDateTime to String
    public static String format(LocalDateTime dateTime) {
        return dateTime.format(FORMATTER);
    }
}
