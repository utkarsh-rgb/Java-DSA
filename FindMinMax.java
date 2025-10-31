import java.util.ArrayList;
import java.util.Collections;

public class FindMinMax {

    public static ArrayList<Integer> pairWise(int arr[]){
          int min, max, i;
        int n = arr.length;
        if (n % 2 == 0) {
            min = arr[0];
            max = arr[1];
            i = 2;
        } else {
            max = arr[0];
            min = arr[1];
            i = 1;
        }
        while (i < n - 1) {
            if (arr[i] < arr[i + 1]) {
                if (arr[i] < min)
                    min = arr[i];
                if (arr[i + 1] > max)
                    max = arr[i + 1];
            } else {
                if (arr[i] > max)
                    max = arr[i];
                if (arr[i + 1] < min)
                    min = arr[i + 1];
            }
            i += 2;
        }
        ArrayList<Integer> result = new ArrayList<>();
        result.add(min);
        result.add(max);
        return result;
    }

    public static ArrayList<Integer> bfs(int[] arr){
        ArrayList<Integer> sortedArr = new ArrayList<>();
        for(int n :arr){
            sortedArr.add(n);
        }
        Collections.sort(sortedArr);
        ArrayList<Integer> result = new ArrayList<>();
        result.add(sortedArr.get(0));
        result.add(sortedArr.get(sortedArr.size()-1));
        return result;
        
    }
    public static void main(String[] args) {
        int arr[] = { 3, 6, 2, 7, 9, 10 };
      //  ArrayList<Integer> result = pairWise(arr);
        ArrayList<Integer> result_bfs = bfs(arr);
        
      
        System.out.println("Min: "+result_bfs.get(0));
        System.out.println("Min: "+result_bfs.get(1));
        

    }
}