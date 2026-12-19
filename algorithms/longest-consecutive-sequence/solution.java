import java.util.HashSet;
import java.util.Set;

class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length == 0){
            return 0;
        }
        Set<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }

        int longest = 0;
         
        for(int num : set){
            if(!set.contains(num -1)){
                int currentnum = num;
                int currentStreak = 1;
            
            while (set.contains(currentnum + 1)) {
                    currentnum++;
                    currentStreak++;
            }

                longest = Math.max(longest, currentStreak);
            }
        
        }
            return longest;
        
    }
}