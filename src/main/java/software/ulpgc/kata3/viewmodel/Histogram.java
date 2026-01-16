package software.ulpgc.kata3.viewmodel;

import java.util.Iterator;
import java.util.Map;

public class Histogram implements Iterable<Integer> {
    private final Map<Integer, Integer> map;

    public Histogram(Map<Integer, Integer> map) {
        this.map = map;
    }

    public void add(int bin){
        map.put(bin, count(bin) + 1);

    }

    private Integer count(int bin) {
        return map.getOrDefault(bin, 0);
    }

    @Override
    public Iterator<Integer> iterator() {
        return map.keySet().iterator();
    }

    public int size(){
        return map.size();
    }

    public boolean isEmpty(){
        return map.isEmpty();
    }
}
