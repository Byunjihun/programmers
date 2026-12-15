import java.util.*;

class Solution {
    public String solution(String[] participant, String[] completion) {
        Map<String, Integer> map = new HashMap<>();
        for(String name : participant) {
            int count = map.getOrDefault(name ,0);
            map.put(name, count + 1);
        }            
    
        String answer = "";
        for(String name: completion) {
            int count = map.get(name);
            map.put(name, count - 1);
        }
        
        for(String name: map.keySet()) {
            int count = map.get(name);
            if(count > 0) {
                answer = name;
            }
        }
        return answer;
    }
}