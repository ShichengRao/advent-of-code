package src.solutions;

import src.meta.DayTemplate;

import java.util.*;

public class Day02 extends DayTemplate {

    public String solve(boolean part1, Scanner in) {
        long answer = 0;
        List<String> lines = new ArrayList<>();
        while (in.hasNextLine()) {
            lines.add(in.nextLine());
        }
        String roygbv = "roygbv";
        Map<Character, Integer> map = new HashMap<>();
        for(char c: lines.get(0).toCharArray()){
            map.put(c, map.getOrDefault(c, 0) + 1);
            int index = roygbv.indexOf(c);
            int delta = index - (int)(answer % 6);
            if(delta > 0){
                answer += delta;
            }
            else{
                answer += (6 + delta);
            }
        }
        if(!part1){
            answer = 0;
            List<Integer> visible = new ArrayList<>();
            for(char c: map.keySet()){
                answer+= 6 * (map.get(c) - 1);
                visible.add(roygbv.indexOf(c) == 0?6:roygbv.indexOf(c));
            }
            Collections.sort(visible);
            int prev = 0;
            for(int i = visible.size() - 1; i>=0; i--){
                int value = visible.get(i);
                System.out.println((value - prev) > 0?(value - prev): (value - prev + 6));
                answer += (value - prev) > 0?(value - prev): (value- prev + 6);
                prev = value;
            }

        }
        
        return answer + "";
    }
}
