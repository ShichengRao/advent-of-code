package src.solutions;

import src.meta.DayTemplate;
import src.objects.Coordinate;

import java.util.*;

public class Day07 extends DayTemplate {

    public String solve(boolean part1, Scanner in) {
        String answer = "";
        Map<String, Coordinate> map = new HashMap<>();
        Map<String, List<String>> dependents = new HashMap<>();
        Map<String, List<String[]>> midpoints = new HashMap<>();
        Map<String, List<String[]>> edges = new HashMap<>();
        Map<String, List<String>> aliases = new HashMap<>();
        while (in.hasNextLine()) {
            String[] line = in.nextLine().split(" ");
            String name = line[0];
            if(line[2].contains(",")){
                List<String> curr = dependents.getOrDefault(line[4], new ArrayList<>());
                curr.add(name+ " " + line[2]);
                dependents.put(line[4], curr);
                String inverse = "";
                inverse += (Integer.parseInt(line[2].split(",")[0]) * -1);
                inverse += ",";
                inverse += (Integer.parseInt(line[2].split(",")[1]) * -1);
                List<String> curr2 = dependents.getOrDefault(name, new ArrayList<>());
                curr2.add(line[4] + " " + inverse);
                dependents.put(name, curr2);
            }
            if(line[2].equals("between")){
                List<String[]> curr = midpoints.getOrDefault(name, new ArrayList<>());
                curr.add(new String[]{line[3], line[5]});
                midpoints.put(name, curr);
                List<String[]> edges1 = edges.getOrDefault(line[3], new ArrayList<>());
                List<String[]> edges2 = edges.getOrDefault(line[5], new ArrayList<>());
                edges1.add(new String[]{line[5], name});
                edges2.add(new String[]{line[3], name});
                edges.put(line[3], edges1);
                edges.put(line[5], edges2);

            }
            if(line[2].equals("at")){
                map.put(name, new Coordinate(Integer.parseInt(line[3].split(",")[0]), Integer.parseInt(line[3].split(",")[1])));
            }
        }
        boolean done = false;
        for(int i = 0; i < 800; i++){
            dependents = expandDependents(dependents);
        }
        addMidpointOffsets(dependents, midpoints);
        buildAliases(aliases, midpoints);
        buildAliases(aliases, edges);

        while(!done){
            int size = map.size();
            Set<String> remove = new HashSet<>();
            for(String d: dependents.keySet()){
                if(map.containsKey(d)){
                    for(String d1: dependents.get(d)){
                        String[] parts  = d1.split(" ");
                        String name = parts[0];
                        Coordinate offset = new Coordinate(Integer.parseInt(parts[1].split(",")[0]), Integer.parseInt(parts[1].split(",")[1]));
                        map.put(name, new Coordinate(map.get(d).x + offset.x, map.get(d).y + offset.y));
                    }
                    remove.add(d);
                }
            }
            for(String d: remove){
                dependents.remove(d);
            }
            remove.clear();
            for(String d: midpoints.keySet()){
                for(String[] points: midpoints.get(d)){
                    if(map.containsKey(points[0]) && map.containsKey(points[1])){
                        Coordinate midpoint = new Coordinate((map.get(points[0]).x + map.get(points[1]).x) / 2,(map.get(points[0]).y + map.get(points[1]).y) / 2);
                        map.put(d, midpoint);
                        remove.add(d);
                    }
                }
            }
            for(String d: remove){
                midpoints.remove(d);
            }
            remove.clear();
            for(String d: edges.keySet()){
                for(String[] d2: edges.get(d)){
                    if(map.containsKey(d2[0]) && map.containsKey(d2[1])){
                        Coordinate edge = new Coordinate((2 * map.get(d2[1]).x - map.get(d2[0]).x),(2 * map.get(d2[1]).y - map.get(d2[0]).y));
                        map.put(d, edge);
                        remove.add(d);
                    }
                }
            }
            for(String d: remove){
                edges.remove(d);
            }
            remove.clear();
            for(String d: aliases.keySet()){
                if (map.containsKey(d)) {
                    remove.add(d);
                    for(String alias: aliases.get(d)){
                        map.put(alias, map.get(d));
                    }
                }
            }
            for(String d: remove){
                aliases.remove(d);
            }
            if(size == map.size()){
                done = true;
            }

        }
        if(part1){
            answer+= map.get("SHOVEL").x + "," + map.get("SHOVEL").y;
        }
        else{
            answer+= map.get("X").x + "," + map.get("X").y;
        }
        return answer;
    }

    private Map<String, List<String>> expandDependents(Map<String, List<String>> dependents){
        Map<String, List<String>> copy = new HashMap<>();
        for(String key: dependents.keySet()){
            List<String> arrayCopy = new ArrayList<>();
            for(String s: dependents.get(key)){
                arrayCopy.add(s);
            }
            copy.put(key, arrayCopy);
        }
        for(String key: dependents.keySet()){
            if(dependents.get(key).size() > 1){
                List<String> values = dependents.get(key);
                for(int i = 0; i < values.size(); i++){
                    String[] pieces1 = values.get(i).split(" ");
                    String key2 = pieces1[0];
                    Coordinate offset1 = new Coordinate(Integer.parseInt(pieces1[1].split(",")[0]), Integer.parseInt(pieces1[1].split(",")[1]));
                    for(int j = i + 1; j < values.size(); j++){
                        String[] pieces2 = values.get(j).split(" ");
                        String key3 = pieces2[0];
                        Coordinate offset2 = new Coordinate(Integer.parseInt(pieces2[1].split(",")[0]), Integer.parseInt(pieces2[1].split(",")[1]));
                        //key 1 has offset 1 with key 2
                        //key 1 has offset 2 with key 3
                        //key 2 has offset (2-1) with key 3
                        //key 3 has offset (1-2) with key 2
                        Coordinate twominusone = new Coordinate(offset2.x - offset1.x, offset2.y - offset1.y);
                        Coordinate oneminustwo = new Coordinate(offset1.x - offset2.x, offset1.y - offset2.y);
                        List<String> currDep1 = copy.getOrDefault(key2, new ArrayList<>());
                        List<String> currDep2 = copy.getOrDefault(key3, new ArrayList<>());
                        String newVal1 = key3+ " " + twominusone.x + "," + twominusone.y;
                        String newVal2 = key2+ " " + oneminustwo.x + "," + oneminustwo.y;
                        if(!currDep1.contains(newVal1)){
                            currDep1.add(newVal1);
                        }
                        if(!currDep2.contains(newVal2)){
                            currDep2.add(newVal2);
                        }
                        copy.put(key2, currDep1);
                        copy.put(key3, currDep2);
                    }
                }
            }
        }
        return copy;
    }


    private void buildAliases(Map<String, List<String>> aliases, Map<String, List<String[]>> midpoints){
        for(String key1: midpoints.keySet()){
            List<String[]> one = midpoints.get(key1);
            for(String key2: midpoints.keySet()){
                List<String[]> two = midpoints.get(key2);
                if(!key1.equals(key2)){
                    for(String[] a: one){
                        for(String[] b: two){
                            if(sameContents(a,b)){
                                List<String> key1val = aliases.getOrDefault(key1, new ArrayList<>());
                                List<String> key2val = aliases.getOrDefault(key2, new ArrayList<>());
                                key1val.add(key2);
                                key2val.add(key1);
                                aliases.put(key1, key1val);
                                aliases.put(key2, key2val);
                            }
                        }
                    }
                }

            }
        }
    }
    private void addMidpointOffsets(Map<String, List<String>> dependents, Map<String, List<String[]>> midpoints){
        //key 1 is midpoint of key 2 and key 3
        //key 4 is midpoint of key 5 and key 6
        //key 5 has offset 1 from key 2, key 6 has offset 2 from key 3
        //key 4 has offset (1+2)/2 from key 1
        Map<String, List<String>> midpointsOfPair = new HashMap<>();

        for(String key: midpoints.keySet()){
            for(String[] points: midpoints.get(key)){
                String key1 = points[0] + " " + points[1];
                List<String> curr1 = midpointsOfPair.getOrDefault(key1, new ArrayList<>());
                curr1.add(key);
                midpointsOfPair.put(key1, curr1);
                String key2 = points[1] + " " + points[0];
                List<String> curr2 = midpointsOfPair.getOrDefault(key2, new ArrayList<>());
                curr2.add(key);
                midpointsOfPair.put(key2, curr2);
            }
        }
        for(String key1: midpoints.keySet()){
            for(String[] points: midpoints.get(key1)){
                List<String> group2 = new ArrayList<>(dependents.getOrDefault(points[0], new ArrayList<>()));
                List<String> group3 = new ArrayList<>(dependents.getOrDefault(points[1], new ArrayList<>()));
                for(String s2: group2){
                    String[] pieces1 = s2.split(" ");
                    String key5 = pieces1[0];
                    Coordinate offset1 = new Coordinate(Integer.parseInt(pieces1[1].split(",")[0]), Integer.parseInt(pieces1[1].split(",")[1]));
                    for(String s3: group3){
                        String[] pieces2 = s3.split(" ");
                        String key6 = pieces2[0];
                        Coordinate offset2 = new Coordinate(Integer.parseInt(pieces2[1].split(",")[0]), Integer.parseInt(pieces2[1].split(",")[1]));
                        for(String key4: midpointsOfPair.getOrDefault(key5 + " " + key6, new ArrayList<>())){
                            if(!key4.equals(key1)){
                                Coordinate offset = new Coordinate((offset1.x + offset2.x) / 2, (offset1.y + offset2.y) / 2);
                                List<String> currDep1 = dependents.getOrDefault(key1, new ArrayList<>());
                                List<String> currDep4 = dependents.getOrDefault(key4, new ArrayList<>());
                                String newVal1 = key4 + " " + offset.x + "," + offset.y;
                                String newVal4 = key1 + " " + (-offset.x) + "," + (-offset.y);
                                if(!currDep1.contains(newVal1)){
                                    currDep1.add(newVal1);
                                }
                                if(!currDep4.contains(newVal4)){
                                    currDep4.add(newVal4);
                                }
                                dependents.put(key1, currDep1);
                                dependents.put(key4, currDep4);
                            }
                        }
                    }
                }
            }
        }

    }

    private boolean sameContents(String[] a, String[] b){
        return (a[0].equals(b[0]) && a[1].equals(b[1])) || (a[0].equals(b[1]) && a[1].equals(b[0]));
    }
}


