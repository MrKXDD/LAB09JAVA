import java.util.ArrayList;
import java.util.Random;

public class ShuffleList {

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        list.add(14);
        list.add(18);
        list.add(15);
        list.add(26);
        list.add(99);
        shuffle(list);
        System.out.println(list);
    }

    public static <E> void shuffle(ArrayList<E> list){
        Random rng = new Random();

        for (int i = list.size()-1; i > 0; i--) {
            int j = rng.nextInt(i+1);

            E temp = list.get(i);
            list.set(i, list.get(j));
            list.set(j, temp);
        }
    }
}
