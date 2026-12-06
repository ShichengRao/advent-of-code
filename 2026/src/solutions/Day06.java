package src.solutions;

import src.meta.DayTemplate;

import java.util.*;

public class Day06 extends DayTemplate {

    public String solve(boolean part1, Scanner in) {
        String answer = "";
        Map<Integer, List<Integer>> connections = new HashMap<>();
        Set<Integer> ids = new HashSet<>();
        while (in.hasNextLine()) {
            String[] p1 = in.nextLine().split("-");
            int key = Integer.parseInt(p1[0]);
            ids.add(key);
            String[] values = p1[1].split(",");
            List<Integer> currConnections = connections.getOrDefault(key, new ArrayList<>());
            for(String value: values){
                currConnections.add(Integer.parseInt(value));
                List<Integer> symmetric = connections.getOrDefault(Integer.parseInt(value), new ArrayList<>());
                symmetric.add(key);
                connections.put(Integer.parseInt(value), symmetric);
                ids.add(Integer.parseInt(value));
            }
            connections.put(key, currConnections);
        }

        if(part1){
            Set<Integer> seen = new HashSet<>();
            for(int key: connections.keySet()){
                if(connections.get(key).size() == 2){
                    seen.add(key);
                }
            }
            ids.removeAll(seen);
            while(ids.size() > 1){
                Set<Integer> nextSeen = new HashSet<>();
                for(int s: seen){
                    nextSeen.addAll(connections.get(s));
                }
                seen = nextSeen;
                ids.removeAll(nextSeen);
            }

            answer = ids.iterator().next() + "";
        }

        else{
            //The light with ID 1 goes at coordinates 47,30.
            //The light with ID 2 goes at coordinates 29,59.
            //The light with ID 3 goes at coordinates 56,35.
            List<Integer> seen = new ArrayList<>();
            for(int key: connections.keySet()){
                if(connections.get(key).size() == 2){
                    seen.add(key);
                }
            }
            List<Integer> onesDistFromCorners = helper(connections, 1, seen);
            List<Integer> threesDistFromCorners = helper(connections, 3, seen);
            List<Integer> targetDistFromCorners = helper(connections, 2026, seen);
            //only three corners needed since 3 corners necessarily contains at least one corner from each diagonal pair
            int diffFromCorner1 = onesDistFromCorners.get(0) - threesDistFromCorners.get(0);
            int diffFromCorner2 = onesDistFromCorners.get(1) - threesDistFromCorners.get(1);
            int diffFromCorner3 = onesDistFromCorners.get(2) - threesDistFromCorners.get(2);
            int sum = 0;
            int diff = 0;
            if(diffFromCorner1 == 9 + 5){ //pos, pos corner
                sum = 47 + 30 + onesDistFromCorners.get(0) - targetDistFromCorners.get(0);
            }
            if(diffFromCorner1 == 9 - 5){ //pos, neg corner
                diff = 47 - 30 + onesDistFromCorners.get(0) - targetDistFromCorners.get(0);
            }
            if(diffFromCorner1 == -9 + 5){ //neg, pos corner
                diff = 47 - 30 + targetDistFromCorners.get(0) - onesDistFromCorners.get(0);
            }
            if(diffFromCorner1 == -9 - 5){ //neg, neg corner
                sum = 47 + 30 - onesDistFromCorners.get(0) + targetDistFromCorners.get(0);
            }

            if(diffFromCorner2 == 9 + 5){ //pos, pos corner
                sum = 47 + 30 + onesDistFromCorners.get(1) - targetDistFromCorners.get(1);
            }
            if(diffFromCorner2 == 9 - 5){ //pos, neg corner
                diff = 47 - 30 + onesDistFromCorners.get(1) - targetDistFromCorners.get(1);
            }
            if(diffFromCorner2 == -9 + 5){ //neg, pos corner
                diff = 47 - 30 + targetDistFromCorners.get(1) - onesDistFromCorners.get(1);
            }
            if(diffFromCorner2 == -9 - 5){ //neg, neg corner
                sum = 47 + 30 - onesDistFromCorners.get(1) + targetDistFromCorners.get(1);
            }

            if(diffFromCorner3 == 9 + 5){ //pos, pos corner
                sum = 47 + 30 + onesDistFromCorners.get(2) - targetDistFromCorners.get(2);
            }
            if(diffFromCorner3 == 9 - 5){ //pos, neg corner
                diff = 47 - 30 + onesDistFromCorners.get(2) - targetDistFromCorners.get(2);
            }
            if(diffFromCorner3 == -9 + 5){ //neg, pos corner
                diff = 47 - 30 + targetDistFromCorners.get(2) - onesDistFromCorners.get(2);
            }
            if(diffFromCorner3 == -9 - 5){ //neg, neg corner
                sum = 47 + 30 - onesDistFromCorners.get(2) + targetDistFromCorners.get(2);
            }

            int x = (sum + diff)/2;
            int y = (sum - diff)/2;
            answer = x + "," + y;
        }
        return answer;
    }

    public List<Integer> helper(Map<Integer, List<Integer>> connections, int start, List<Integer> corners){
        List<Integer> result = new ArrayList<>();
        for(int i = 0; i < corners.size(); i++){
            Set<Integer> bfs = new HashSet<>();
            bfs.add(corners.get(i));
            int dist = 0;
            while(!bfs.contains(start)){
                dist++;
                Set<Integer> nextSeen = new HashSet<>();
                for(int s: bfs){
                    nextSeen.addAll(connections.get(s));
                }
                bfs = nextSeen;
            }
            result.add(dist);
        }
        return result;
    }
}


