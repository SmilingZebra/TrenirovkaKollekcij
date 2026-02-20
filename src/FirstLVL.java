import java.util.*;

public class FirstLVL {
    void first1() {
        ArrayList<String> ara1 = new ArrayList<>();
        ara1.add("Вася");
        ara1.add("Федя");
        ara1.add("Коля");
        ara1.add("Ася");
        ara1.add("Алла");
        printList(ara1);
        System.out.println(ara1.getFirst() + ", " + ara1.getLast());
        ara1.remove(2);
        printList(ara1);
        ara1.remove("Вася");
        System.out.println(ara1.contains("Петр"));
        if (ara1.contains("Петр")) {
            ara1.set(ara1.indexOf("Петр"), "Иван");
        }
        for (int i = 0; i < ara1.size(); i++) {
            System.out.println(ara1);
        }
        printList(ara1);//это и есть фор ич
        ara1.clear();
        printList(ara1);
    }

    void first2() {
        HashSet<Integer> set1 = new HashSet<>();
        set1.add(1);
        set1.add(2);
        set1.add(3);
        set1.add(2);
        set1.add(1);
        //Сколько элементов получилось? Почему? -- 3, потому что дубли удалятся
        printSet(set1);
        HashSet<String> towns = new HashSet<>();
        towns.add("Таганрог");
        towns.add("Тамбов");
        towns.add("Иркутск");
        towns.add("Волгоград");
        System.out.println(towns.contains("Москва") ? "да" : "нет");
        System.out.println(towns.size());
        printSet(towns);
        towns.remove("Иркутск");
        System.out.println(towns.size());
        printSet(towns);
        ArrayList<String> fruit = new ArrayList<>();
        fruit.add("яблоко");
        fruit.add("банан");
        fruit.add("яблоко");
        fruit.add("апельсин");
        printList(fruit);
        HashSet<String> fruits = new HashSet<>();
        fruits.addAll(fruit);
        printSet(fruits);
    }

    void first3() {
        HashMap<String, Integer> spisok = new HashMap<>();
        spisok.put("Олег", 12);
        spisok.put("Юрий", 39);
        spisok.put("Владимир", 77);
        spisok.put("Джон", 46);
        spisok.put("Петя", 54);
        System.out.println(spisok.get("Олег"));
        printMap(spisok);
        spisok.replace("Петя", 54,55);
        System.out.println(spisok.containsKey("Света")?"есть":spisok.put("Света", 25));

    }

    void first4 (){
        String text = "солнце туча солнце дождь солнце";
        String [] textArray = text.split(" ");
        ArrayList <String> textAr = new ArrayList<>();
        textAr.addAll(List.of(textArray));
        int count = 0;
        for (int i = 0, j = textAr.size(); i < textAr.size(); i++,j--){
            if (textAr.get(i).equals(textAr.get(j))){
                count++;
            }
        }
        System.out.println(count);
    }
    <T> void printList(List<T> list) {
        for (T list1 : list) {
            System.out.print(list1 + " ");
        }
    }

    <T> void printSet(Set<T> set) {
        for (T spisok : set) {
            System.out.print(spisok + " ");
        }
    }

    <T, K> void printMap(Map<T, K> map) {
        for (int i = 0; i < map.size(); i++) {
            System.out.println(map);
        }
    }
    <T, K> void printMapEntry(Map<T, K> map) {
        for (Map.Entry<T, K> entry : map.entrySet()) {
            System.out.println(map);
        }
    }
}
