import java.util.Map;
import java.util.HashMap;

class Solution {
    public int majorityElement(int[] nums) {
        Map<Integer,Integer> freq = new HashMap<>();
        int threshold = nums.length/2;
        for(int num:nums){
            int count = freq.getOrDefault(num , 0) +1;
            freq.put(num,count);
            if(count> threshold){
                return num;
            }
        }
        return -1;
    }
}
