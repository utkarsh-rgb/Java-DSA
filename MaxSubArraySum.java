public class MaxSubArraySum {
    public static int kadaneAlgo(int[] arr){
        int currSum = arr[0];
        int maxSoFar = arr[0];
        for(int i = 1; i<arr.length; i++){
            currSum  = Math.max(arr[i], currSum+arr[i]);
            maxSoFar = Math.max(maxSoFar,currSum);
        }
        return maxSoFar;
    }
    public static void main(String[] args){
        int[] arr = {1};
        int result = kadaneAlgo(arr);
        System.out.println(result);
    }
}
