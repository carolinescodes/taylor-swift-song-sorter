import java.util.ArrayList;

public class PopularityComparator {


    //compare method returns int based on which popularity is greater
    public static int compare(Dataset record1, Dataset record2) {

        int attribute1Value = record1.getPopularity();
        int attribute2Value = record2.getPopularity();
        if (attribute1Value > attribute2Value) {
            return 1;
        } else {
            return 2;
        }
    }

    //sway method swaps two songs if one is bigger than the other
    public static void swap(ArrayList<Dataset> list, int index1, int index2) {
        Dataset temp = list.get(index1);
        list.set(index1, list.get(index2));
        list.set(index2, temp);
    }

    //sorts the list by implementing sway through the whole ArrayList
    public ArrayList Sort1(ArrayList<Dataset> list, int n) {
        PopularityComparator comparator = new PopularityComparator();
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (comparator.compare(list.get(j), list.get(j + 1)) == 1) {
                    swap(list, j, j + 1);
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
        return list;
    }
}




