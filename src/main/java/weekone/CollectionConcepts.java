package weekone;


/*
* java.util
│
├── Collection (interface)
│   ├── List      → ordered, allows duplicates    → ArrayList, LinkedList, Stack
│   ├── Set       → unordered, NO duplicates      → HashSet, LinkedHashSet, TreeSet
│   └── Queue     → FIFO order                    → PriorityQueue, ArrayDeque
│
└── Map (interface) — NOT part of Collection
                    → key-value pairs, keys unique → HashMap, LinkedHashMap, TreeMap
                    *
                    * Dynamic Storage objects are collections, they have exposed methods
                    *
                    * */


import java.util.*;

public class CollectionConcepts {
    public static void main(String[] args) {

        System.out.println("ArrayList");
        List<String> arrayList = new ArrayList<>();

        //add
        arrayList.add("Java");
        arrayList.add("Python");
        arrayList.add("C++");
        arrayList.add(2,"JavaScript");

        System.out.println(arrayList);

        arrayList.remove(2);

        System.out.println(arrayList);

        System.out.println("------------------");

        System.out.println("LinkedList");
        List<String> linkedList = new LinkedList<>();

        //add
        linkedList.add("Java");
        linkedList.addFirst("Python");
        linkedList.add("C++");
        linkedList.add(2,"JavaScript");

        System.out.println(linkedList);

        linkedList.remove(2);
        linkedList.addLast("TypeScript");
        Collections.sort(linkedList);

        System.out.println(linkedList);
        System.out.println("------------------");


        System.out.println("HashSet");
        //Stores only unique elements O(1) retrieval

        Set<Integer> integerSet = new HashSet<>();

        integerSet.add(5);
        integerSet.add(8);
        integerSet.add(3);
        integerSet.add(1);
        integerSet.add(123);
        integerSet.add(456);

        Iterator<Integer> it = integerSet.iterator();

        while(it.hasNext())
        {
            System.out.println("Set value "+ it.next());
        }

        System.out.println("------------------");

        System.out.println("TreeSet");
        //Ordered in binary search tree with unique elements O(1) lookup

        Set<Integer> treeSet = new TreeSet<>(integerSet);

        treeSet.add(14);
        System.out.println("TreeSet: "+ treeSet);
        treeSet.remove(1);
        System.out.println("TreeSet: "+ treeSet);

        System.out.println("------------------");


        System.out.println("HashMap");

        //HashMap (K,V) -> stores key value pair uses array buckets to store key,value pair ,
        // initial size 16, after a threshold converts into Balanced Tree

        HashMap<Integer,String> hashMap = new HashMap<>();

        hashMap.put(100, "Alexis");
        hashMap.put(3, "Benzema");
        hashMap.put(50, "Cristiano");
        hashMap.put(2, "Dani");
        hashMap.put(90, "Enzo");

        System.out.println(hashMap);

        hashMap.putIfAbsent(11,"Neymar");

        System.out.println(hashMap.getOrDefault(11,"NotFound")+" is present :"+hashMap.containsKey(11));


        for(Map.Entry<Integer,String> entry : hashMap.entrySet()){
            //hashMap.remove(11);  -> Throws ConcurrentModificationException
            System.out.println("Player :"+ entry.getKey() +" "+ entry.getValue());
        }

        System.out.println("------------------");


        System.out.println("LinkedHashMap");

        HashMap<Integer,String> linkedMap = new LinkedHashMap<>();

        linkedMap.put(1, "Yashin");
        linkedMap.put(2, "Puyol");
        linkedMap.put(7, "Ronaldo");
        linkedMap.put(3, "Maldini");
        linkedMap.put(10, "Messi");

        for(Integer key: linkedMap.keySet()){
            System.out.println("Player :"+ key +" "+ linkedMap.get(key));
        }

        System.out.println("------------------");

        // TreeMap — key-value pairs + KEYS SORTED in natural order
        // O(log n) for put/get — backed by Red-Black Tree
        TreeMap<String, Integer> tm = new TreeMap<>();
        tm.put("Banana", 2);
        tm.put("Apple", 5);
        tm.put("Mango", 1);
        System.out.println(tm);

        System.out.println(tm.firstKey());
        System.out.println(tm.lastKey());

        System.out.println("------------------");


        System.out.println("Priority Queue");
        PriorityQueue<Integer> pq = new PriorityQueue<>(integerSet);

        pq.offer(5);

        System.out.println(pq.peek());
        while (!pq.isEmpty()) {
            System.out.print(pq.poll() + " ");
        }

        System.out.println("\n-------------------------------------");
        System.out.println("Collection Utils");

        List<Integer> nums = new ArrayList<>(Arrays.asList(3, 1, 4, 1, 5, 9, 2, 6));

        // sort
        Collections.sort(nums);
        System.out.println(nums);

        // reverse
        Collections.reverse(nums);
        System.out.println(nums);

        // shuffle — random order
        Collections.shuffle(nums);
        System.out.println(nums);

        // min and max
        System.out.println(Collections.min(nums));
        System.out.println(Collections.max(nums));

        // frequency — count occurrences
        List<String> fruits = Arrays.asList("apple", "banana", "apple", "mango","cherry","apple");
        System.out.println(Collections.frequency(fruits, "apple"));

        // unmodifiableList
        List<String> readOnly = Collections.unmodifiableList(fruits);
//         readOnly.add("cherry"); //UnsupportedOperationException

    }
}
