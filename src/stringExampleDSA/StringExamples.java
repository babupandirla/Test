package stringExampleDSA;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class StringExamples     {
    public static void main(String[] args) {
        String[] strs = new String[]{"flower", "flow", "flowing"};
//        System.out.println(longestCommonPrefix(strs));
        String s = "a2B3cgdf4";
//        System.out.println(expandString(s));
        String s1= "A man, a plan, a canal: Panama";
//        System.out.println(isPalindrome(s1));
        String[] tests = {
                "A man, a plan, a canal: Panama", // true
                "Madam, in Eden, I'm Adam.",      // true
                "Was it a car or a cat I saw?",   // true
                "No 'x' in Nixon",                // true
                "12, 343, 21!",                   // true
                "   .,!@   ",                     // true
                "race a car",                     // false
                "0P"                              // false
        };

        for (String t : tests) {
            System.out.printf("%-35s -> %b%n", "\"" + t + "\"", isPalindrome(t));
        }
        int[][] testCases = {
                {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}, // 6
                {4, 2, 0, 3, 2, 5},                   // 9
                {3, 0, 2, 0, 4},                      // 7
                {5, 1, 1, 1, 5},                      // 12
                {2, 0, 2, 0, 3, 0, 3},                // 7
                {1, 2, 3, 4, 5},                      // 0
                {5, 4, 3, 2, 1},                      // 0
                {1, 3, 5, 3, 1},                      // 0
                {4, 2},                               // 0
                {}                                    // 0
        };

//        for (int[] tc : testCases) {
//            System.out.println(Arrays.toString(tc) + " -> " + getTrappedWater(tc));
//        }
        int[][] testCases1 = {
                {0, 1, 0, 3, 12},        // [1, 3, 12, 0, 0]
                {4, 0, 0, 5, 0, 6},      // [4, 5, 6, 0, 0, 0]
                {-1, 0, -5, 3, 0, -2},   // [-1, -5, 3, -2, 0, 0]
                {0, 0, 0, 7, 8},         // [7, 8, 0, 0, 0]
                {1, 2, 0, 0, 0},         // [1, 2, 0, 0, 0]
                {1, 2, 3, 4},            // [1, 2, 3, 4]
                {0, 0, 0, 0},            // [0, 0, 0, 0]
                {0},                     // [0]
                {9},                     // [9]
                {}                       // []
        };

//        for (int[] tc : testCases1) {
//            String before = Arrays.toString(tc);
//            moveZeroes(tc);
//            System.out.println(before + " -> " + Arrays.toString(tc));
//        }
    }
    public static String longestCommonPrefix(String[] strs) {
        if(strs==null || strs.length==0) return "";
        String prefix= strs[0];
        for(int i =1 ; i<strs.length;i++){
            while(!strs[i].startsWith(prefix)){
                prefix=prefix.substring(0,prefix.length()-1);
                if(prefix.isEmpty()) return "";
            }
        }
        return prefix;
    }

    public static  String expandString(String s) {
        StringBuilder res = new StringBuilder();
        int i = 0, n = s.length();
        while(i<n){
            StringBuilder word= new StringBuilder();
            while(i<n && !Character.isDigit(s.charAt(i))){
                word.append(s.charAt(i++));
            }
            int count= 0;
            while(i<n && Character.isDigit(s.charAt(i))){
                count= count*10+ (s.charAt(i++)-'0');
            }
            res.append(word.toString().repeat(Math.max(1,count)));
        }
        return res.toString();
    }

    public static  boolean isPalindrome(String s) {
        int l = 0, r = s.length() - 1;
        while(l<r){
            while(l<r && !Character.isLetterOrDigit(s.charAt(r))) r--;
            while(l<r && !Character.isLetterOrDigit(s.charAt(l))) l++;
            if(Character.toLowerCase(s.charAt(l++))!= Character.toLowerCase(s.charAt(r--))){
                return false;

            }
        }
        return true;
    }
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
       for(int i=0;i<nums.length;i++){
           int comp= target-nums[i];
           if(map.containsKey(comp)){
               return new int[]{map.get(comp),i};
           }
           map.put(nums[i],i);
       }
        return new int[]{};
    }

    public static  int getTrappedWater(int[] nums){
        int lmax=0,rmax=0,water=0;
        int l=0, r= nums.length-1;
        while(l<r){
          if(nums[l]<nums[r]){
              lmax= Math.max(lmax,nums[l]);
              water+=lmax-nums[l++];

          }else{
              rmax= Math.max(rmax,nums[r]);
              water+=rmax-nums[r--];
          }
        }
        return water;
    }

    public static void moveZeroes(int[] nums) {
        int pos=0;
        for(int num:nums){
            if(num!=0) nums[pos++]=num;
        }
        while(pos<nums.length){
            nums[pos++]=0;
        }
    }
}
