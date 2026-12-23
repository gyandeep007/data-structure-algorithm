package com.neetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ValidIPAddress {

    public static List<String> solve(String str){
        List<String> ipAddressFound = new ArrayList<>();
        for (int i=1;i<Math.min(str.length(),4);i++){
            List<String> currentIpAddressParts = Arrays.asList("","","","");
            currentIpAddressParts.set(0,str.substring(0,i));
            if(!isValidPart(currentIpAddressParts.get(0)))
                continue;
            for (int j=i+1;j<i+Math.min(str.length()-i,4);j++){
                currentIpAddressParts.set(1,str.substring(i,j));
                if(!isValidPart(currentIpAddressParts.get(1)))
                    continue;

                for (int k=j+1;k<j+Math.min(str.length()-j,4);k++) {
                    currentIpAddressParts.set(2, str.substring(j, k));
                    currentIpAddressParts.set(3, str.substring(k));
                    if (isValidPart(currentIpAddressParts.get(2))&&
                         isValidPart(currentIpAddressParts.get(3))){
                        ipAddressFound.add(String.join(".",currentIpAddressParts));
                    }

                }
            }
        }
        return ipAddressFound;
    }

    public static boolean isValidPart(String str){
        int strAsString = Integer.valueOf(str);
        if(strAsString>255)
            return false;
        return str.length() == String.valueOf(strAsString).length();
    }

}
