package com.gg.middleware.utils;

import lombok.Data;

import java.time.format.DateTimeFormatter;

@Data
public class DateTimeFormatterUtil{
    private String partter;
    private DateTimeFormatter dateTimeFormatter;

    DateTimeFormatterUtil(String partter){
        this.partter = partter;
        this.dateTimeFormatter = DateTimeFormatter.ofPattern(partter);
    }
}
