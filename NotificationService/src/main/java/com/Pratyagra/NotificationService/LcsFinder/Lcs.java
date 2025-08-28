package com.Pratyagra.NotificationService.LcsFinder;

import org.springframework.stereotype.Component;

@Component
public class Lcs {
    public static String helper(String a, String b){
        if(a.equals("")||b.equals("")){
            return "";
        }

        if(a.charAt(0)==b.charAt(0)){
            String ans = helper(a.substring(1),b.substring(1));
            return a.charAt(0)+ans;
        }
        String s1 = helper(a,b.substring(1));
        String s2 = helper(a.substring(1),b);
        String s3 = helper(a.substring(1),b.substring(1));
        int len1 = s1.length();
        int len2 = s2.length();
        int len3 = s3.length();
        if(len1>len2){
            if(len1>len3){
                return s1;
            }
            else if(len3>len1){
                return s3;
            }
        }
        else if(len2>len1){
            if(len3>len2)return s3;
            else if(len2>len3)return s2;
        }
        return s1;
    }
    public static void main(String[] args) {
        String a = "saurabh";
        String b = "ff";
        String help = helper(a,b);
        System.out.println(help);
    }
}
