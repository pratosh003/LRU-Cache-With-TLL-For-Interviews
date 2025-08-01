import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class Cache {

    static class Entry{
        int value;
        long expiryTime;

        public Entry(int value, int ttl){
            this.expiryTime = ttl + System.currentTimeMillis();
            this.value = value;
        }

        public boolean isExpired(){
            return System.currentTimeMillis() > expiryTime;
        }

        @Override
        public String toString() {
            return "Entry{" +
                    "value=" + value +
                    ", expiryTime=" + expiryTime +
                    '}';
        }
    }

    LinkedHashMap<String, Entry> map;
    int capacity;

    public Cache(int capacity){
        this.map = new LinkedHashMap<>();
        this.capacity = capacity;
    }

    public void put(String key, int value, int ttl){
        removeExpired();
        if(map.containsKey(key)){
            map.remove(key);
            map.put(key, new Entry(value, ttl));
        }
        else{
            map.put(key, new Entry(value, ttl));
            if(map.size() > capacity){
                String oldestKey = map.keySet().iterator().next();
                map.remove(oldestKey);
            }
        }
    }

    int get(String key){
        removeExpired();
        if(map.containsKey(key)){
            return map.get(key).value;
        }
        return -1;
    }

    public void removeExpired(){
        Iterator<Map.Entry<String, Entry>> it = map.entrySet().iterator();
        while(it.hasNext()){
            Map.Entry<String, Entry> e = it.next();
            if(e.getValue().isExpired()){
                it.remove();
            }
        }
    }

    @Override
    public String toString() {
        return "Cache{" +
                "map=" + map +
                ", capacity=" + capacity +
                '}';
    }
}
