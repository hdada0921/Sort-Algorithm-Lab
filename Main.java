import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;
//Utilized Claude and GeeksforGeeks in debugging process.
public class Main {

    public static int[] readFile(String fileName) throws FileNotFoundException {
        Scanner counter = new Scanner(new File(fileName));
        counter.useDelimiter("[,\\s]+"); //delimiter = symbol says where one data ends and next starts
        int count = 0;
        while (counter.hasNextInt()) {
            counter.nextInt();
            count++;
            
            
        }
        counter.close();

        int[] data = new int[count];
        Scanner reader = new Scanner(new File(fileName));
        reader.useDelimiter("[,\\s]+");
        for (int i = 0; i < count; i++) {
            data[i] = reader.nextInt();
        }
        reader.close();
        return data;

        
    }

    public static void main(String[] args) throws FileNotFoundException {
        System.out.println("Welcome to Sort Evaluator");

        // use data4.txt - data6.txt for testing
        String[] files = {"data1.txt", "data2.txt", "data3.txt"};
        String[] labels = {"1 (random)", "2 (ascending)", "3 (descending)"};
        String[] sortNames = {"Bubble", "Insertion", "MergeSort", "QuickSort", "Selection"};

        ArrayList<SortStats> results = new ArrayList<>();

        for (int s = 0; s < sortNames.length; s++) {
            for (int f = 0; f < files.length; f++) {
                int[] data = readFile(files[f]);

                if (s == 0) Sorts.bubbleSort(data);
                else if (s == 1) Sorts.insertionSort(data);
                else if (s == 2) Sorts.mergeSort(data);
                else if (s == 3) Sorts.quickSort(data);
                else Sorts.selectionSort(data);

                SortStats stats = Sorts.getLastStats();
                stats.sortName = sortNames[s];
                stats.filename = labels[f];
                results.add(stats);
            }
        }

        PrintWriter out = new PrintWriter("sortResults.txt");
        print(results, out);
        print(results, new PrintWriter(System.out));
        out.close();
    }

    public static void print(ArrayList<SortStats> results, PrintWriter out) {
        out.printf("%-12s%-18s%15s%18s%15s%22s%n",
                "Sort Name", "File", "Swaps", "Comparisons", "Loops", "NanoSeconds");
        for (SortStats s : results) {
            out.printf("%-12s%-18s%,15d%,18d%,15d%,19d ns%n",
                    s.sortName, s.filename, s.swaps, s.comparisons, s.loops, s.timeNano);
        }
        out.flush();

        
    }
}