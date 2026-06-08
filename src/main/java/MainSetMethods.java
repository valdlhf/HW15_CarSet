import java.util.LinkedHashSet;
import java.util.TreeSet;

public class MainSetMethods {
    public static void main(String[] args){
//        LinkedHashSet<String> set =
//                new LinkedHashSet<>(); // как мы занесли
        TreeSet<String> set =
                new TreeSet<>(); // по алфавиту
        set.add("banana");
        set.add("kiwi");
        set.add("grape");
        set.add("apple");
        set.add("orange");
        set.add("lemon");

        System.out.println(set);
        //[banana, kiwi, grape, apple, orange, lemon]

        boolean res = set.contains("apple");// спришивает есть ли это в списке
        System.out.println(res);

        System.out.println(set.size()); // сколько элементов

        set.remove("kiwi");
        System.out.println(set);

        Object[] ar = set.toArray();// какая-то непонятная хреновина
       // но  вероятно это помогает уже это индексировать
        for (String s: set){
            System.out.print(s+" ");
            }
        System.out.println();
        for (int i = ar.length -1; i >= 0; i--){
            System.out.print(ar[i] + " ");
        }




    }
}
