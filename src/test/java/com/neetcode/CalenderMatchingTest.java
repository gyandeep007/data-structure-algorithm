package com.neetcode;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CalenderMatchingTest {

    @Test
    void calenderMatching() {
        List<CalenderMatching.StringMeeting> calender1 = Arrays.asList(

                new CalenderMatching.StringMeeting("9:00", "10:30"),
                new CalenderMatching.StringMeeting("12:00", "13:00"),
                new CalenderMatching.StringMeeting("16:00", "18:00")


        );
        CalenderMatching.StringMeeting dailyBounds1 = new CalenderMatching.StringMeeting("9:00","20:00");
        List<CalenderMatching.StringMeeting> calender2 = Arrays.asList(

                new CalenderMatching.StringMeeting("10:00", "11:30"),
                new CalenderMatching.StringMeeting("12:30", "14:30"),
                new CalenderMatching.StringMeeting("14:30", "15:00"),
                new CalenderMatching.StringMeeting("16:00", "17:00")


        );
        int duration =30;
        CalenderMatching.StringMeeting dailyBounds2 = new CalenderMatching.StringMeeting("10:00","18:30");
        System.out.println(CalenderMatching.calenderMatching(calender1,dailyBounds1,calender2,dailyBounds2,duration));

    }
}
