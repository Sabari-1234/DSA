package org.example;

import java.util.HashMap;
import java.util.Map;

public class MInimumWindowSubstring {
    public static void main(String[] args) {
//        MInimumWindowSubstring obj = new MInimumWindowSubstring();
//        String s = "ab", t = "a";
//        System.out.println(obj.minWindow(s,t));
        String[] strs = {"eat","tea","tan","ate","nat","bat","ac","bd","aac","bbd","aacc","bbdd","acc","bdd"};
        for(String str : strs){
            int[] arr = new int[26];
            for(char c : str.toCharArray()){
                arr[c - 'a']++;
            }

            long key = 1L;
            for(int i = 0; i < 26; i++){
                key = key * 2 + arr[i];
            }

            System.out.println(str);
            System.out.println(key);
        }


    }
    public String minWindow(String s, String t) {
        Map<Character, Integer> map = new HashMap<>();

        for(char c : t.toCharArray()){
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        int left = 0;
        int right = 0;

        String minString = "";
        int minLength = Integer.MAX_VALUE;

        int length = s.length();

        while(!map.containsKey(s.charAt(left))){
            left++;
            if(left == length) return "";
        }
        while(right < length){

            if(left > right){
                right = left;
            }


            if(map.containsKey(s.charAt(right))){
                map.put(s.charAt(right), map.get(s.charAt(right)) - 1);
            }


            boolean finished = true;
            for(Character key : map.keySet()){
                if(map.get(key) > 0){
                    finished = false;
                }
            }

            while(finished ){

                int prevMin = minLength;
                minLength = Math.min(minLength, right - left + 1);
                if(prevMin != minLength){
                    minString = s.substring(left, right + 1);
                }
                map.put(s.charAt(left), map.get(s.charAt(left)) + 1);
                do {
                    left++;
                } while (left <= right && !map.containsKey(s.charAt(left)));
                for(Character key : map.keySet()){
                    if(map.get(key) > 0){
                        finished = false;
                    }
                }
            }
            right++;


        }

        return minString;
    }
}
