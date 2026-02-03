import javax.xml.crypto.Data;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Project7 {

    // Method declarations
    public static void quickSort(ArrayList<Dataset> a, int left, int right){
        if(left>=right){
            return;
        }
        int pivot = partition(a, left, right);

        quickSort(a, left, pivot-1);
        quickSort(a, pivot+1, right);
    }

    public static int partition (ArrayList<Dataset> a, int left, int right){
        // Fix Me
        Dataset pivot = a.get(right);
        int i = left -1;

        for(int j=left; j< right; j++){
            if(a.get(j).compareTo(pivot) <= 0){
                i++;
                Dataset tempVal = a.get(i);
                a.set(i,a.get(j));
                a.set(j, tempVal);
            }
        }
        Dataset tempVal = a.get(i+1);
        a.set(i+1,pivot);
        a.set(right,tempVal);
        return(i+1);
    }

    public static int bubbleSort(ArrayList<Dataset> a, int size){
        int count = 0;

        for(int i=0; i< size-1; i++){
            for(int j=0; j<size -i-1;j++){
                if(PopularityComparator.compare(a.get(j), a.get(j+1))==1){
                    PopularityComparator.swap(a,j,j+1);
                    count++;
                }
            }
        }
        return count;
    }

    public static int transpositionSort(ArrayList<Dataset> a, int size){
        boolean sorted = false;
        int count = 0;

        while(!sorted){
            sorted=true;
            int passes = 0;

            for(int i=1; i<=size-2;i=i+2){
                if(PopularityComparator.compare(a.get(i),a.get(i+1))==1){
                    PopularityComparator.swap(a,i,i+1);
                    sorted=false;
                    passes++;
                }
            }
            for(int i=0; i<=size-2;i=i+2){
                if(PopularityComparator.compare(a.get(i),a.get(i+1))==1){
                    PopularityComparator.swap(a,i,i+1);
                    sorted=false;
                    passes++;
                }
            }
            if(passes>0){
                count++;
            }
        }
        return count;
    }

    public static void main(String [] args) throws FileNotFoundException {

        Scanner scnr = new Scanner(System.in);
        String filePath = args[0];
        System.out.println(filePath);
        String sortType = args[1];
        int linesToStore = Integer.parseInt(args[2]);

        FileInputStream inputFileNameStream = null;
        inputFileNameStream = new FileInputStream(filePath);
        Scanner inputFileScanner = null;
        inputFileScanner = new Scanner(inputFileNameStream);
        inputFileScanner.nextLine();
        System.out.println();

        //...
        // Fix Me
        //...
        ArrayList<Dataset> origList=new ArrayList<Dataset>();   // original list
        ArrayList<Dataset> quickList=new ArrayList<Dataset>();   // list to be sorted via quick sort
        ArrayList<Dataset> bubbleList=new ArrayList<Dataset>();   // list to be sorted via bubble sort
        ArrayList<Dataset> transpositionList=new ArrayList<Dataset>();   // list to be sorted via transposition sort

        ArrayList<Dataset> quickListExt=new ArrayList<Dataset>();
        ArrayList<Dataset> bubbleListExt=new ArrayList<Dataset>();
        ArrayList<Dataset> transpositionListExt=new ArrayList<Dataset>();

        // Fill list
        //...
        // Fix Me
        //...
        boolean isFirstLine = true; //see if first line

        while(inputFileScanner.hasNextLine() && origList.size()<linesToStore){
            String line = inputFileScanner.nextLine();
            if(isFirstLine){
                isFirstLine=false;
                continue;
            }
            String[] parts = line.split(",");
            Dataset songPopularity = new Dataset(parts[1], Integer.parseInt(parts[6]));

            origList.add(songPopularity);
            quickList.add(songPopularity);
            bubbleList.add(songPopularity);
            transpositionList.add(songPopularity);
            quickListExt.add(songPopularity);
            bubbleListExt.add(songPopularity);
            transpositionListExt.add(songPopularity);
        }

        //adds the data into the list
        for(int i=0;i<100;i++){
            for(int j=0; j<origList.size();j++){
                Dataset pop = origList.get(j);
                quickListExt.add(pop);
                bubbleListExt.add(pop);
                transpositionListExt.add(pop);
            }
        }

        long timeDifference = 0;
        long timeDifference2 = 0;
        long timeDifference3 = 0;
        int transSwaps = 0;
        int quickSwaps = 0;
        int bubSwaps = 0;

        System.out.println(args[1]);

        if(args[1].equals("transpositionSort")){
            long time1 = System.currentTimeMillis();
            transSwaps=transpositionSort(transpositionList,transpositionList.size());
            long time2 = System.currentTimeMillis();
            timeDifference= time2-time1;
            System.out.println(timeDifference);
        }
        else if(args[1].equals("quickSort")){
            long time1 = System.currentTimeMillis();
            quickSort(quickList,0,quickList.size()-1);
            long time2 = System.currentTimeMillis();
            timeDifference2 = time2-time1;
            System.out.println(timeDifference2);
        }
        else if(args[1].equals("bubbleSort")){
            long time1 = System.currentTimeMillis();
            bubSwaps = transpositionSort(transpositionList,transpositionList.size());
            long time2 = System.currentTimeMillis();
            timeDifference3 = time2-time1;
            System.out.println(timeDifference3);
        }

        try{
            FileWriter output = null;
            output = new FileWriter("swapNumber.txt", true);

            if("bubbleSort".equalsIgnoreCase(sortType)) {
                int bubbleSortSwaps = bubbleSort(bubbleList, bubbleList.size());
                System.out.println("Bubble Sort Swaps Number: " + bubbleSortSwaps);
                System.out.println(bubbleList);
                output.write("Bubble Sort Swaps: " + bubbleSortSwaps + ", bubble sort time: " + timeDifference3 + "\n");
            }
            else if("transpositionSort".equalsIgnoreCase(sortType)){
                System.out.println("Transposition Sort Swaps: " + transSwaps);
                System.out.println(transpositionList);
                System.out.println();
                output.write("Transposition Sort Swaps: " + transSwaps + ", transposition sort time: " + timeDifference + "\n");
            }
            else if("quickSort".equalsIgnoreCase(sortType)){
                //System.out.println("Quick Sort Swaps: " + quickSwaps);
                System.out.println(quickList);
                System.out.println();
                //output.write("Quick Sort Swaps: " + quickSwaps + ", quick sort time: " + timeDifference2 + "\n");
            }
            else{
                System.out.println("Invalid sort method! Only use bubble, transposition, or quick sort please!");
            }
            output.close();
        }
        catch(FileNotFoundException e){
            e.printStackTrace();
        }
        catch (IOException e){
            throw new RuntimeException(e);
        }

        try{
            FileWriter output = null;
            output = new FileWriter("runtime.txt" , true);

            if(args[1].equals("transpositionSort")){
                output.write("Number of objects passed: " + args[2] + ", transpositionSort time: " + timeDifference + "\n");
            }
            else if(args[1].equals("quickSort")){
                output.write("Number of objects passed: " + args[2] + ", quickSort time: " + timeDifference2 + "\n");
            }
            else if(args[1].equals("bubbleSort")){
                output.write("Number of objects passed: " + args[2] + ", bubbleSort time: " + timeDifference3 + "\n");
            }
            else{
                System.out.println("Invalid sort method! Only use bubble, transposition, or quick sort please!");
            }
            output.close();
        }
        catch (IOException e){
            e.printStackTrace();
            System.out.println("e");
        }

    }
}
