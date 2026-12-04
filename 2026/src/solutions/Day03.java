package src.solutions;

import src.meta.DayTemplate;
import src.objects.Coordinate;

import java.util.*;

public class Day03 extends DayTemplate {

    public String solve(boolean part1, Scanner in) {
        long answer = 0;
        List<String> lines = new ArrayList<>();
        while (in.hasNextLine()) {
            lines.add(in.nextLine());
        }
        List<Coordinate> trees = new ArrayList<>();
        for(int i = 0; i < lines.size(); i++){
            for(int j = 0; j < lines.get(i).length(); j++){
                if(lines.get(i).charAt(j) == '#'){
                    trees.add(new Coordinate(i,j));
                }
            }
        }
        if (part1){
            for(int i1 = 0; i1 < lines.size(); i1++){
                for(int j1 = 0; j1 < lines.get(0).length(); j1++){
                    if(trees.contains(new Coordinate(i1,j1))){
                        for(int i2 = i1 + 1; i2 < lines.size(); i2++){
                            if(trees.contains(new Coordinate(i2,j1))) {
                                for(int j2 = j1 + 1; j2 < lines.get(0).length(); j2++){
                                    if(trees.contains(new Coordinate(i1,j2)) && trees.contains(new Coordinate(i2,j2))){
                                        if(i2 - i1 == j2 - j1){
                                            answer ++;
                                        }

                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        else{
            Map<Integer, List<CoordPair>> map = new HashMap<>();
            for(int i = 0; i < trees.size(); i++){
                Coordinate tree1 = trees.get(i);
                for(int j = i + 1; j < trees.size(); j++){
                    Coordinate tree2 = trees.get(j);
                    int dist = tree1.dist(tree2);
                    List<CoordPair> curr =  map.getOrDefault(dist, new ArrayList<>());
                    curr.add(new CoordPair(tree1, tree2));
                    map.put(dist,curr);
                }
            }
            for(Integer a: map.keySet()){
                List<CoordPair> pairs = new ArrayList<>(new HashSet<>(map.get(a)));
                if (pairs.size() < 4){
                    continue;
                }
                for(int i = 0; i < pairs.size(); i++){
                    CoordPair first = pairs.get(i);
                    for(int j = i + 1; j < pairs.size(); j++){
                        CoordPair second = pairs.get(j);
                        Set<Coordinate> coords = new HashSet<>();
                        coords.add(first.a);
                        coords.add(first.b);
                        coords.add(second.a);
                        coords.add(second.b);
                        if(coords.size() == 4){
                            for(int k = 0; k < pairs.size(); k++) {
                                CoordPair third = pairs.get(k);
                                if(!coords.contains(third.a) || !coords.contains(third.b) || third.equals(first) || third.equals(second)) {
                                    continue;
                                }
                                else {
                                    for(int l = k + 1; l < pairs.size(); l++) {
                                        CoordPair fourth = pairs.get(l);
                                        if(fourth.equals(first) || fourth.equals(second)){
                                            continue;
                                        }
                                        if(coords.contains(fourth.a) && coords.contains(fourth.b)) {
                                            boolean flag = true;
                                            for (Coordinate c1 : coords) {
                                                for (Coordinate c2 : coords) {
                                                    int dist = c1.dist(c2);
                                                    if (dist != a && dist != 2 * a && dist != 0) {
                                                        flag = false;
                                                        break;
                                                    }
                                                }
                                            }
                                            if (flag) {
                                                answer++;
                                                System.out.println(first + " " + second + " " + third + " " + fourth);
                                            }
                                        }
                                        else {
                                            continue;
                                        }
                                    }
                                }
                            }
                        }

                    }
                }
            }
        }
        return answer + "";
    }
}

class CoordPair{
    Coordinate a;
    Coordinate b;

    public CoordPair(Coordinate a, Coordinate b){
        this.a = a;
        this.b = b;
    }

    public boolean adjacent(CoordPair other){
        if(other.a.equals(a) && other.b.equals(b)){
            return false;
        }
        if(other.a.equals(a) || other.b.equals(a)){
            return true;
        }
        if(other.a.equals(b) || other.b.equals(b)){
            return true;
        }
        return false;
    }

    public CoordPair fakeUnion(CoordPair other){
        if(other.a.equals(a)){
            return new CoordPair(b, other.b);
        }
        if(other.a.equals(b)){
            return new CoordPair(a, other.b);
        }
        if(other.b.equals(a)){
            return new CoordPair(b, other.a);
        }
        if(other.b.equals(b)){
            return new CoordPair(a, other.a);
        }
        return null;


    }
    @Override
    public boolean equals(Object other){
        if(other instanceof CoordPair coordPair){
            if(coordPair.a.equals(a) && coordPair.b.equals(b)){
                return true;
            }
            if(coordPair.a.equals(b) && coordPair.b.equals(a)){
                return true;
            }
        }
        return false;
    }

    public String toString(){
        return a.toString() + " " + b.toString();
    }
}