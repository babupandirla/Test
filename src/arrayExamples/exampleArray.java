package arrayExamples;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class exampleArray {
    public static void main(String[] args) {

        String s= "banana";
        String longestDup = IntStream.range(0,s.length())
                .boxed()
                .flatMap(i->IntStream.rangeClosed(i+1,s.length()).mapToObj(j->s.substring(i,j)))
                        .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                        .entrySet().stream().filter(e->e.getValue()>1)
                        .map(Map.Entry::getKey)
                        .max(Comparator.comparingInt(String::length))
                        .orElse("");
        System.out.println(longestDup);

    }
    public static void rotate(int[] nums, int k) {
        int n= nums.length;
        k%=n;
        reverse(nums,0,n-1);
        reverse(nums,0,k-1);
        reverse(nums,k,n-1);

    }

    public static  void reverse(int[] nums, int k, int n){
        while(k<n){
            int tmp= nums[k];
            nums[k++]=nums[n];
            nums[n--]=tmp;
        }
    }

    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(a->a[0]));
        List<int[]> res= new ArrayList<>();
        for(int[] curr: intervals){
            //first element direct add/ if curr[0] is greater than res last entry which is res.size-1
            if(res.isEmpty() || res.get(res.size()-1)[1]<curr[0]){
                res.add(curr);
            }
            //equals or greater
            else{
                res.get(res.size()-1)[1]= Math.max(res.get(res.size()-1)[0],curr[1]);
            }
        }
        return res.toArray(new int[0][]);
    }
}
