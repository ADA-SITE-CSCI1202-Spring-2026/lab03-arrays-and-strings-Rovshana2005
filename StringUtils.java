package week05;

import java.util.Arrays;

public class StringUtils {
    
    public static String reverse(String s){
         StringBuilder sb = new StringBuilder();
         for(int i = s.length() - 1; i >=0; i--){
            char c = s.charAt(i);
            sb.append(c);
         } 
         return sb.toString();
    }
    public static String explode(String s){
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i<s.length();i++){
            sb.append(s.substring(0, i + 1));
        }
        return sb.toString();
    }
    public static String sortString(String s){
        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }
    public static boolean Anagrams(String str1, String str2){
        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        return Arrays.equals(arr1, arr2);
    }
    public static String Swap(String s){ 
        StringBuilder sb = new StringBuilder();
        String[] s_array = s.split(" ");
        for(int i = 0;i<s_array.length;i++){
            char[] c = s_array[i].toCharArray();
            char temp = c[0];
            c[0] = c[c.length - 1];
            c[c.length - 1] = temp;
            sb.append(c);
            sb.append(" ");
        }
        return sb.toString(); 
    }
    public static void main(String[] args) {
        String s1 = "agsdv";
        System.out.println(sortString(s1));
        String s = "Baku";
        System.out.println(explode(s));
        String s = "Hello";
        System.out.println(reverse(s1)); 
        System.out.println(Anagrams("listen", "silent")); 
           
    }
    
}

