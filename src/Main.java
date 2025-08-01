public class Main {
    public static void main(String[] args) {

        Cache cache = new Cache(4);
        cache.put("abc", 1234, 5000);
        cache.put("rty", 1235, 2000);
        cache.put("abcd", 1236, 5000);
        cache.put("abc", 123, 5000);
        try {
            Thread.sleep(3000);
        }
        catch (Exception e){}
        System.out.println(cache.get("rty"));
        System.out.println(cache.get("abc"));
        System.out.println(cache);
    }
}