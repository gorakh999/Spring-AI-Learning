package com.gorakhcodes.tool;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.context.i18n.LocaleContextHolder;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SimpleDateTimeTool {

    private Logger logger = LoggerFactory.getLogger(SimpleDateTimeTool.class);

    // Information Tool
    @Tool(description = "Get the current date and time in user's zone.")
    public String getCurrentDateTime(){
        logger.info("Called getCurrentDateTime Tool ");
        return LocalDateTime.now()
                .atZone(LocaleContextHolder.getTimeZone().toZoneId())
                .toString();
    }

    // Action Tool
    @Tool(description = "Set an Alarm for the given time")
    void setAlarm(@ToolParam(description = "Time in ISO-8601 format") String time){
        logger.info("Called setAlarm Tool.");
        var localDateTime = LocalDateTime.parse(time, DateTimeFormatter.ISO_DATE_TIME);
        logger.info("Set the alarm for given time {}", localDateTime);
    }

}
