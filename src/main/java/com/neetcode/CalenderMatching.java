package com.neetcode;

import java.util.ArrayList;
import java.util.List;

public class CalenderMatching {

    public static List<StringMeeting> calenderMatching(
            List<StringMeeting> calender1,
            StringMeeting dailyBounds1,
            List<StringMeeting> calender2,
            StringMeeting dailyBounds2,
            int duration){
        List<Meeting> updatedCalender1 = updateCalender(calender1,dailyBounds1);
        List<Meeting> updatedCalender2 = updateCalender(calender2,dailyBounds2);
       List<Meeting> mergedCalender = merge(updatedCalender1,updatedCalender2);
       List<Meeting> flattenedCalender = flattenCalendar(mergedCalender);
       return getMatchingAvailability(flattenedCalender,duration);
    }

    private static List<StringMeeting> getMatchingAvailability(List<Meeting> flattenedCalender, int duration) {
        List<StringMeeting> available = new ArrayList<>();
        for (int i=1;i<flattenedCalender.size();i++){
            Meeting previous = flattenedCalender.get(i-1);
            Meeting current = flattenedCalender.get(i);
            if(current.start- previous.end>=duration){
                available.add(new StringMeeting(minutesToTime(previous.end),minutesToTime(current.start)));
            }
        }
        return available;
    }

    private static List<Meeting> flattenCalendar(List<Meeting> mergedCalender) {
        List<Meeting> flattenedMeeting = new ArrayList<>();
        flattenedMeeting.add(mergedCalender.get(0));
        for(int i=1;i<mergedCalender.size();i++){
            Meeting previousMeeting = flattenedMeeting.get(flattenedMeeting.size()-1);
            Meeting currentMeeting = mergedCalender.get(i);
            if(previousMeeting.end>= currentMeeting.start){
                Meeting newPreviousMeeting = new Meeting(previousMeeting.start, Math.max(previousMeeting.end, currentMeeting.end));
                flattenedMeeting.set(flattenedMeeting.size()-1,newPreviousMeeting);
            }else{
                flattenedMeeting.add(currentMeeting);
            }
        }
        return flattenedMeeting;
    }

    private static List<Meeting> merge(List<Meeting> updatedCalender1, List<Meeting> updatedCalender2) {

        List<Meeting> mergedCalendar = new ArrayList<>();
        int i=0;
        int j=0;
        while (i<updatedCalender1.size() && j<updatedCalender2.size()){
            if(updatedCalender1.get(i).start<=updatedCalender2.get(j).start){
                mergedCalendar.add(updatedCalender1.get(i));
                i++;
            }else{
                mergedCalendar.add(updatedCalender2.get(j));
                j++;
            }
        }
        while (i<updatedCalender1.size()){
            mergedCalendar.add(updatedCalender1.get(i));
            i++;
        }
        while (j<updatedCalender2.size()){
            mergedCalendar.add(updatedCalender2.get(j));
            j++;
        }
        return mergedCalendar;
    }


    public static List<Meeting> updateCalender(List<StringMeeting> calender,StringMeeting dailyBounds){
        List<StringMeeting> updatedCalender = new ArrayList<>();
        updatedCalender.add(new StringMeeting("0:00", dailyBounds.start));
        updatedCalender.addAll(calender);
        updatedCalender.add(new StringMeeting(dailyBounds.end,"23:59"));
        List<Meeting> calendarInMinutes = new ArrayList<>();
        for (StringMeeting meeting:updatedCalender){
            calendarInMinutes.add(new Meeting(timeToMinutes(meeting.start),timeToMinutes(meeting.end)));
        }
        return calendarInMinutes;
    }

    public static int timeToMinutes(String time){
        int delimiterPosition = time.indexOf(":");
        int hours = Integer.parseInt(time.substring(0,delimiterPosition));
        int minutes = Integer.parseInt(time.substring(delimiterPosition+1));
        return hours*60+minutes;
    }

    public static String minutesToTime(int minutes){
        int hours = minutes / 60;
        int min = minutes % 60;
        String hoursString = String.valueOf(hours);
        String minutesString = min<10?"0"+ min :Integer.toString(min);
        return hoursString+":"+minutesString;
    }

    static class Meeting{
        int start;
        int end;

        public Meeting(int start, int end) {
            this.start = start;
            this.end = end;
        }
    }

    static class StringMeeting{
        String start;
        String end;

        public StringMeeting(String start, String end) {
            this.start = start;
            this.end = end;
        }

        @Override
        public String toString() {
            return "AvailableTime{" +
                    "start='" + start + '\'' +
                    ", end='" + end + '\'' +
                    '}';
        }
    }
}
