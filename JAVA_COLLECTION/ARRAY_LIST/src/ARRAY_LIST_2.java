import java.util.ArrayList;
import java.util.Scanner;

public class ARRAY_LIST_2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Integer>list = new ArrayList<>();
        for (int i=0;i<5;i++){
            list.add(input.nextInt());
            }
        System.out.println(list);
        System.out.println(list.size());
        System.out.println(list.getFirst());//first element
        System.out.println(list.getLast());// last element
        System.out.println(list.contains(20));
        System.out.println(list.isEmpty());//check that the list is empty or not
      list.add(1,10);
        System.out.println(list);
      list.addFirst(45);// element added at first index
      list.addLast(26);// element added at last index
      list.remove(1);
      list.remove(Integer.valueOf(13));// 13 value list se remove krr
        list.clear();







    }
}
