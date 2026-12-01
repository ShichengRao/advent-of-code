package src.solutions;

import src.meta.DayTemplate;

import java.util.*;

public class Day01 extends DayTemplate {

    public String solve(boolean part1, Scanner in) {
        long answer = 1;
        Map<Integer, Integer> lines = new HashMap<>();
        while (in.hasNextLine()) {
            int key = Integer.parseInt(in.nextLine());
            lines.put(key, lines.getOrDefault(key, 0) + 1);
        }
        answer*= findExtreme(lines, part1);
        answer*= findExtreme(lines, part1);
        answer*= findExtreme(lines, part1);
        return answer + "";
    }
    private int findExtreme(Map<Integer, Integer> lines, boolean part){
        int extreme = 0;
        int frequency = part?-1:10000;
        for(Integer key: lines.keySet()){
            if((lines.get(key) * (part?1:-1)) > (frequency * (part?1:-1))){
                extreme = key;
                frequency = lines.get(key);
            }
        }
        lines.put(extreme, part?-1:10000);
        return extreme;
    }
}
