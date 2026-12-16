import java.util.*;

class Solution {
    public boolean solution(String[] phone_book) {
        Set<String> set = new HashSet<>();
        for(String numbers : phone_book) {
            set.add(numbers);
        }
        
        for(String numbers: phone_book) {
            for(int i=1; i < numbers.length(); i++) {
                String prefix = numbers.substring(0,i);
                if(set.contains(prefix)) {
                    return false;
                }
            }
        }
        
        boolean answer = true;
        return answer;
    }
}