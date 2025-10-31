import java.util.HashSet;

public class ContainsDuplicate {
    public static boolean bfs(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    return true;
                }
            }
        }
        return false;
    }
    public static boolean hashSet(int[] arr){
        HashSet<Integer> set = new HashSet<>();
      
        for(int n : arr){
            if(set.contains(n)){
                return true;
            }
            else{
                set.add(n);
            }
        }
          
        return false;

    }
    public static void main(String[] args){
        int[] arr = {1,3,4,444,443,444,44};
        System.out.println(hashSet(arr));
    }

}
