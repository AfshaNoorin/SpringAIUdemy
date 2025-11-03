package com.eazybytes.openAI.tools;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneId;

@Component
public class TimeTools {

    private static final Logger LOGGER = LoggerFactory.getLogger(TimeTools.class);

    @Tool(name="getCurrentLocalTime",description = "Get the current time in users timezone")
    String getCurrentLocalTime() {
        LOGGER.info("Returning the current in the users timezone");
        return LocalDateTime.now().toString();
    }

    @Tool(name="getCurrentTime",description = "Get the current time in specified timezone")
    String getCurrentTime(@ToolParam(description = "Value representing the timezone") String timeZone) {
        LOGGER.info("Returning the current in the specified  timezone {}", timeZone);
        return LocalDateTime.now(ZoneId.of(timeZone)).toString();
    }
}
