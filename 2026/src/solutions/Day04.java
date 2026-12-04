package src.solutions;

import src.meta.DayTemplate;

import java.util.*;

public class Day04 extends DayTemplate {

    public String solve(boolean part1, Scanner in) {
        long answer = 0;
        List<String> lines = new ArrayList<>();
        if(part1){
            while (in.hasNextLine()) {
                answer+= helper(in.nextLine());
            }
        }
        else{
            String giga = "";
            while (in.hasNextLine()) {
                giga+=in.nextLine();
            }
            answer = helper(giga);
        }
        return answer + "";
    }

    public int helper(String str){
        String[] parts = str.split("");
        Map<String, Integer> freqs = new HashMap<>();
        for(String s: parts){
            freqs.put(s, freqs.getOrDefault(s,0) + 1);
        }
        if(freqs.get("?") != null && str.length() == freqs.get("?")){
            return 1;
        }
        int min;
        if(freqs.get("?") == null){
            min = freqs.values().size();
        }
        else{
            min = freqs.values().size() - 1;
        }
        boolean flag = true;
        while(flag){
            String[] test = new String[min];
            flag = false;
            for(int i = 0; i < str.length(); i++){
                if(!parts[i].equals("?")){
                    int modulo = i%min;
                    if(test[modulo] != null && !test[modulo].equals(parts[i])){
                        flag = true;
                        min+=1;
                        break;
                    }
                    test[modulo] = parts[i];
                }
            }
        }
        System.out.println(str + "" + min);
        return min;


    }

    public boolean helper2(String str1, String str2){
        int numReps = str1.length()/str2.length() + 1;
        String tmp = "";
        for(int i = 0; i < numReps; i++){
            tmp += str2;
        }
        return tmp.startsWith(str1);
    }
}
