package com.gyan.algorithm.datacompression;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DataCompressionAlgorithm {

    public static String runLengthEncoding(String text){
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i <text.length() ; i++) {
            int length=1;
            while (i+1<text.length() && text.charAt(i) == text.charAt(i+1)){
                length++;
                i++;
            }
            sb.append(length);
            sb.append(text.charAt(i));
        }
        return sb.toString();
    }

    public static String runLengthDecoding(String text){
        StringBuilder sb = new StringBuilder();
        Pattern pattern = Pattern.compile("[0-9]+|[aA-zZ]");
        Matcher matcher = pattern.matcher(text);
        while (matcher.find()){
            int num = Integer.parseInt(matcher.group());
            matcher.find();
            while (num-- != 0){
                sb.append(matcher.group());
            }
        }
        return sb.toString();
    }
}
