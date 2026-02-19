import java.util.ArrayList;

public class ComparableSortin<E> {

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<Integer>();
        list.add(18);
        list.add(14);
        list.add(15);
        list.add(26);
        list.add(99);
        min(list);
        System.out.println("Arraylist min is:" + min(list));
    }

    public static <E extends Comparable<E>> E min(ArrayList<E> list){
        if (list == null || list.isEmpty()) {
            return null;
        }

        E min = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i).compareTo(min)<0) {
                min = list.get(i);
            }
        }
        return min;
    }
}
