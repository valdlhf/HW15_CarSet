import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class MainSetUse {
    public static void main(String[] args){
        String s = "performance";//задаем наше слово
        printOriginalChars(s);// что это?????
        String s2 = "apple kiwi banana melon grape apple lemon cherry melon";
        printWordsReverseOrder(s2);
    }

    public static void printWordsReverseOrder(String s){
        ComparatorStringsReverse comp = new ComparatorStringsReverse();//для еще варианта это не нужно
      TreeSet<String> set = new TreeSet<>();// для еще варианта и второго варианта b 4 не нужно comp
      String[] ar = s.split(" ");
      for (String st: ar){
          set.add(st);
      }
      // вариант 4
      Set<String> rset = set.descendingSet();//descending это в обратном порядке
      for (String str: rset){
          System.out.println(str);
      }



      //////// вариант три вообще не поняла
//      Iterator<String> iter
//              = set.descendingIterator();
//        while (iter.hasNext() == true){
//            System.out.println(iter.next());
//        }
////////////////////
//      for (String str: set) {//для еще варианта и второго варината b 4  это не нужно
//          System.out.println(str);
//      }



      /////////// еще вариант
//      Object[] arr = set.toArray();
//      for (int i = arr.length-1; i>=0; i--){
//            System.out.println(arr[i]);
//        }

    }

    /*
    s = " apple kiwi banana melon grape apple lemon cherry melon"
    мы хотим слова выводить в обратном алфавитном порядке
    исключив повторные слова
    s.split("  ")
        0     1       ....   8
    [apple][kiwi][...][..][melon]
    melon
    lemon
    kiwi
    grape
    cherry
    banana
    apple


     */

    public static void printOriginalChars(String s){
        TreeSet<Character> set = new TreeSet<>();// уже в алфавитном порядке
        for (int i = 0; i<s.length(); i++){//проходимся цинком по слову
          char sym = s.charAt(i);// вычленяем буквы и даем им индексы как я понимаю
          set.add(sym); // хрен пойми что это и зачем
        }
        for (char c: set){
            System.out.println(c); // опять не понияла что это и зачем
        }

    }
}
/*
TreeSet<Character> set
     i++
     012345678910
s = "performance"
мы хотим распечатать в столбик буквы в алфавитном порядке без повторов
a
c
e
f
m
n
o
p
r
 */
