package org.example;

import java.util.ArrayList;
import java.util.List;

public class StringEncodeDecode {
    public static void main(String[] args) {
        List<String> input = new ArrayList<>();
        input.add("5#leet#code");
        input.add("code2#");
        input.add("love");
        input.add("java");
        input.add("hello world");
        input.add("");          // empty string test
        input.add("123,456");   // string with comma
        input.add("new\nline"); // string with newline
        StringEncodeDecode obj = new StringEncodeDecode();


        String encode = obj.encode(input);

        List<String> decode = obj.decode(encode);

        for(String str : decode){
            System.out.println(str);
        }


    }
//    private String encode(List<String> input){
//        int count = 0;
//        StringBuilder sb = new StringBuilder();
//        for(String i : input){
//            sb.insert(0, (i.length())+"-");
//            sb.append(i);
//            count++;
//        }
//        sb.insert(0,count+"-");
//        return sb.toString();
//    }
//
//    private List<String> decode(String s){
//        int n = s.length();
//
//        int index = 0;
//        for(char c : s.toCharArray()){
//            if(c == '-'){
//                break;
//            }
//            index++;
//        }
//
//        int length = Integer.parseInt(s.substring(0, index));
//
//        int start = index + 1;
//        int count = length - 1;
//        int[] sizes = new int[length];
//        int i;
//        for(i = index + 1; i < n; i++){
//            if(s.charAt(i) == '-'){
//                sizes[count] = Integer.parseInt(s.substring(start, i));
//                start = i + 1;
//                if(--count < 0){
//                    break;
//                }
//            }
//        }
//
//        List<String> decode = new ArrayList<>();
//        int stringIndex = 0;
//        int j = i + 1;
//        while (j < n){
//            decode.add(s.substring(j, j+sizes[stringIndex]));
//            j += sizes[stringIndex];
//            stringIndex++;
//        }
//
//        return decode;
//    }

    private String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String str : strs){
            sb.append(str.length()).append('#').append(str);
        }
        return sb.toString();
    }

    private List<String> decode(String s) {
        List<String> res = new ArrayList<>();

        int i = 0;
        int n = s.length();
        while (i < n){
            int j = i;
            while (s.charAt(j) != '#') j++;
            int length = Integer.parseInt(s.substring(i, j));
            j++;
            i = j + length;
            res.add(s.substring(j, i));
        }
        return res;
    }
}
