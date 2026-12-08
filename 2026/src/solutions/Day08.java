package src.solutions;

import src.meta.DayTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Day08 extends DayTemplate {

    public String solve(boolean part1, Scanner in) {
        String seed = in.nextLine().split(" ")[1];
        long start = Long.parseLong(in.nextLine().split(" ")[2]) + (part1?0L:100000000000000L);
        int length = Integer.parseInt(in.nextLine().split(" ")[2]);
        String answer = "";
        for(long i = start - 1; i < start + length - 1; i++){
            answer += getChar(i, seed);
        }
        return answer;
    }

    private long reduce(long index, long seedLength){
        long k = 0;
        while (seedLength + k + 1 <= index) {
            seedLength += k + 1;
            k++;
        }
        return 2 * k - (index - seedLength);
    }

    private char getChar(long index, String seed){
        if(index < seed.length()){
            return seed.charAt((int)index);
        }
        else{
            return getChar(reduce(index, seed.length()), seed);
        }
    }
}
