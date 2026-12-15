import java.util.*;

class Solution {
    public int solution(int[] nums) {
        // 1. 고를 수 있는 수 구하기
        int pick = nums.length / 2;
        
        // 2. 종류의 수 구하기
        Set<Integer> set = new HashSet<>();
        for(int num : nums) {
            set.add(num);
        }
        
        return Math.min(pick, set.size());
    }
}