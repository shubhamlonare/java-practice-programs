package Collections.Map;

import java.util.HashMap;
import java.util.Map;

public class MapAllMethodsDemo {
    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap();

        //1.put()
        map.put(1,"Apple");
        map.put(2,"Banana");

        //2.get()
        System.out.println("Get key 2: " + map.get(2));

        //3.containsKey()
        System.out.println("Contains key 1: " + map.containsKey(1));

        //4.containsValue()
        System.out.println("Contains value Apple: " + map.containsValue("Apple"));

        //5.size()
        System.out.println("Size: " + map.size());

        //6.isEmpty()
        System.out.println("Is Empty: " + map.isEmpty());

        //7.getOrDefault()
        System.out.println("Get or Default key 3 " + map.getOrDefault(3, " Not Found"));

        //8.putIfAbsent()
        System.out.println("Put if Absent " + map.putIfAbsent(3,"mango"));

        //9. replace()
        System.out.println(map.replace(3,"Orange"));

        //10. replace(key, oldValue, newValue)
        System.out.println(map.replace(1,"Apple", "green Apple"));

        //11.keySet()
        System.out.println("keys: ");
        for(Integer key : map.keySet()){
            System.out.println(key);
        }

        // 12.values()
        System.out.println("Values:");
        for (String value : map.values()) {
            System.out.println(value);
        }

        // 13. entrySet()
        System.out.println("Entries:");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        // 14. setValue() using Entry
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            if (entry.getKey() == 3) {
                entry.setValue("Pineapple");
            }
        }

        // 15. forEach() (Java 8)
        map.forEach((k, v) -> System.out.println("forEach: " + k + "=" + v));

        // 16. compute()
        map.compute(1, (k, v) -> v + " Updated");

        // 17. computeIfAbsent()
        map.computeIfAbsent(4, k -> "Grapes");

        // 18. computeIfPresent()
        map.computeIfPresent(2, (k, v) -> v + " Fresh");

        // 19. merge()
        map.merge(3, " Juice", (oldV, newV) -> oldV + newV);

        // 20. remove()
        map.remove(4);

        // 21. equals()
        Map<Integer, String> map2 = new HashMap<>(map);
        System.out.println("Maps equal: " + map.equals(map2));

        // 22. hashCode()
        System.out.println("HashCode: " + map.hashCode());

        // 23. clear()
        map.clear();

        // 24. isEmpty() after clear
        System.out.println("Is Empty after clear: " + map.isEmpty());
    }
}
