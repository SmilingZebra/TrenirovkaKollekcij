import java.io.File;
import java.util.*;
import java.util.stream.Collectors;

public class SecondLVL {
    void task16() {
        int count = 0;
        String text = "солнце туча солнце дождь солнце";
        String[] wordsArray = text.split(" ");
        ArrayList<String> words = new ArrayList<>();
        words.addAll(List.of(wordsArray));
        for (String ar : words) {
            if (ar.equals("солнце")) {
                count++;
            }
        }
        System.out.println("Количество солнц:" + count);
        print(words);
    }

    void task17() {
        String[] spisok = {"Анна", "Петр", "Анна", "Иван", "Петр"};
        System.out.println("Количество студентов: " + spisok.length);
        HashSet<String> namesUnic = new HashSet<>();
        namesUnic.addAll(List.of(spisok));
        System.out.println("Количество уникальных имен: " + namesUnic.size());
        print(namesUnic);
    }

    void task18() {
        HashMap<String, String> telephone = new HashMap<>();
        telephone.put("Boris", "567687");
        telephone.put("Angela", "876464");
        printKeyMap(telephone);
        int input = 2;//Это я просто делала имитацию выбора
        switch (input) {
            case 1: {
                System.out.println(telephone.get("Boris"));
                break;
            }
            case 2: {
                System.out.println(telephone.get("Angela"));
                break;
            }
        }
    }

    void task19() {
        int middleGrade = 0;
        Student st1 = new Student("Анна", 5);
        Student st2 = new Student("Никита", 3);
        Student st3 = new Student("Лёха", 1);
        Student st4 = new Student("Конь", 2);
        Student st5 = new Student("Крыса", 4);
        Student[] spisok = {st1, st2, st3, st4, st5};
        ArrayList<Student> students = new ArrayList<>(Arrays.asList(spisok));
        print(students);
        for (Student k : students) {
            if (k.grade > 4) {
                System.out.println(k);
            }
        }
        for (Student k : students) {
            middleGrade += k.grade;
        }
        System.out.println("Средний балл = " + (middleGrade / students.size()));
        Student max = students.get(0);
        for (Student k : students) {
            if (k.grade > max.grade) {
                max = k;
            }
        }
        System.out.println("Лучший ученик " + max);//исправила по твоим рекомендациям, спасибо
    }

    void task20() {
        HashMap<Integer, Product> products = new HashMap<>();
        products.put(456, new Product("Сгущёнка", 100));
        products.put(784, new Product("Сметана", 50));
        products.put(684, new Product("Молоко", 87));
        products.put(248, new Product("Сыр", 400));
        products.put(248, new Product("Вино", 1010));
        printMap(products);
        int find = 784;
        for (Integer articul : products.keySet()) {
            if (articul.equals(find)) {
                System.out.println(products.get(articul));//обратиться к элементу коллекции напрямую через атикул, я бы не додумалась
            }
        }
        for (Map.Entry<Integer, Product> expencive : products.entrySet()) {
            if (expencive.getValue().price > 1000) {//Я действительно тут запуталась, спасибо за подсказку
                System.out.println("Продукты дороже 1000 рублей " + expencive.getValue());
            }
        }
        for (Product product : products.values()) {
            product.price *= 1.1;
        }
    }

    void task21() {
        List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> list2 = Arrays.asList(4, 5, 6, 7, 8);
        Set<Integer> list3 = new TreeSet<Integer>();
        list3.addAll(list1);
        list3.retainAll(list2);
        print(list3);
    }

    void task22() {
        ArrayList <String> text = new ArrayList<>(List.of("яблоко", "банан", "яблоко", "апельсин", "банан", "банан"));
        Map<String, Integer> wordCounts = new HashMap<>();
        for (String word : text) {
            wordCounts.put(word, wordCounts.getOrDefault(word, 0) + 1);
        }
        printMap(wordCounts);
    }
/*
Дан список слов: [].
Сгруппируй их по первой букве в Map<Character, List<String>>.

java
// Результат должен быть примерно таким:
// к -> [кот, корова, кенгуру]
// с -> [собака, слон, страус]
 */
    void task23() {
        ArrayList<String> text = new ArrayList<>(List.of("кот", "собака", "корова", "слон", "кенгуру", "страус"));
        Map<Character, List<String>> words = new HashMap<>();
        //как это решить
    }

    void task24() {
        List<Integer> input = Arrays.asList(1, 2, 3, 2, 1, 4, 5, 4);
        TreeSet <Integer> output = new TreeSet<>(input);
        print(output);
    }

    void task25() {
        Map<String, Integer> grades1 = new HashMap<>();
        grades1.put("Анна", 5);
        grades1.put("Петр", 4);

        Map<String, Integer> grades2 = new HashMap<>();
        grades2.put("Иван", 5);
        grades2.put("Анна", 3); // У Анны в этой карте другая оценка!

       for (Map.Entry<String, Integer> entry : grades2.entrySet()){
           String key = entry.getKey();
           Integer value = entry.getValue();
           grades1.merge(key,value, Integer::max);
       }
    }

    void task26() {
        File file = new File("C:\\Users\\Public\\Documents\\test1.txt");
        ArrayList <String> text = new ArrayList<>(List.of(file.list()));
        text.stream().sorted().collect(Collectors.toList());
        HashSet <String> unicWords = new HashSet<>(text);
        print(unicWords);
        unicWords.stream().allMatch(a -> a.length() > a.length()+1);
    }

    void task27(){
        File file = new File("C:\\Users\\Public\\Documents\\test1");
        ArrayList <String> words = new ArrayList<>();
        words.stream().count();
        HashSet <String> words2 = new HashSet<>(words);
        words2.stream().count();
        //объясни как решить эту задачу
    }

    <T> void print(Collection<T> list) {
        for (T run : list) {
            System.out.print(run + " ");
        }
        System.out.println();
    }

    <K, V> void printKeyMap(Map<K, V> map) {
        for (K key : map.keySet()) {
            System.out.print(key + " ");
        }
        System.out.println();
    }

    <K, V> void printMap(Map<K, V> map) {
        for (Map.Entry<K, V> key : map.entrySet()) {
            System.out.print(key + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        SecondLVL lvl = new SecondLVL();
        lvl.task16();
        lvl.task17();
        lvl.task18();
        lvl.task19();
        lvl.task20();
        lvl.task21();
        lvl.task22();
        lvl.task23();
        lvl.task24();
        lvl.task25();
        lvl.task26();
        lvl.task27();
    }
    //Collections.frequency() -- я такого не знаю
    /*
    Задача про замену элемента (из твоего кода)
В first1 у тебя была конструкция:
java
if (ara1.contains("Петр")) {
    ara1.set(ara1.indexOf("Петр"), "Иван");
}
Collections.replaceAll(list, "Петр", "Иван");
     */
}

class Student {
    String name;
    int grade;

    @Override
    public String toString() {
        return "Имя " + name + " оценка " + grade;
    }

    Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }
}

class Product {
    String name;
    double price;

    @Override
    public String toString() {
        return " Название - " + name + ", price - " + price;
    }

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}