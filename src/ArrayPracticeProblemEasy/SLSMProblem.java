package ArrayPracticeProblemEasy;

//optimal approach

public class SLSMProblem {

    static private int secondSmallest(int[] arr, int n){
        int small = Integer.MAX_VALUE;
        int second_small = Integer.MAX_VALUE;
        for(int i=0; i<n; i++){
            if(arr[i]<small){
                second_small = small;
                small = arr[i];
            }
            else if(arr[i]<second_small && arr[i] != small) {
                second_small = arr[i];
            }
        }

    return second_small;
    }

    static private int secondLargest(int[] arr, int n){
        int large = Integer.MIN_VALUE;
        int second_large = Integer.MIN_VALUE;
        for(int i=0; i<n; i++){
            if(arr[i]>large){
                second_large = large;
                large = arr[i];
            }
            else if(arr[i]>second_large && arr[i] != large) {
                second_large = arr[i];
            }
        }

        return second_large;
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 7, 7, 5};
        int n = arr.length;
        int sS = secondSmallest(arr, n);
        int sL = secondLargest(arr, n);
        System.out.println(sS);
        System.out.println(sL);
    }
}


//Brute Force Approach
//import java.util.*;
//public class SLSMProblem {
//    public static void getElements(int[] arr, int n){
//
//        Arrays.sort(arr);
//        int small = arr[1];
//        int large = arr[n-2];
//        System.out.println(small);
//        System.out.println(large);
//    }
//    public static void main(String[] args) {
//        int[] arr = {1, 2, 4, 6, 7, 5};
//        int n = arr.length;
//        getElements(arr, n);
//    }
//}

// better approach
//public class SLSMProblem {
//    public static void getElements(int[] arr, int n){
//
//        int small = Integer.MAX_VALUE;
//        int Ssmall = Integer.MAX_VALUE;
//        int largest = Integer.MIN_VALUE;
//        int Slargest = Integer.MIN_VALUE;
//        for(int i=0; i<n; i++){
//            small = Math.min(small, arr[i]);
//            largest = Math.max(largest, arr[i]);
//        }
//        for(int i=0; i<n; i++){
//           if(arr[i]<Ssmall && arr[i]!=small){
//               Ssmall=arr[i];
//           }
//
//           if(arr[i]>Slargest && arr[i]!=largest){
//               Slargest = arr[i];
//           }
//        }
//        System.out.println(Ssmall);
//        System.out.println(Slargest);
//
//    }
//    public static void main(String[] args) {
//        int[] arr = {1, 2, 4, 6, 7, 5};
//        int n = arr.length;
//        getElements(arr, n);
//    }
//}

//public class SLSMProblem {
//    public static int findmaxIndex(int[] arr, int n){
//        int maxIndex = 0;
//        for(int i=0; i<n; i++) {
//            if(arr[maxIndex]<arr[i]){
//                maxIndex=i;
//            }
//        }
//        return maxIndex;
//    }
//    public static void SecondLargest(int[] arr, int n){
//        int maxIndex = findmaxIndex(arr, n);
//        arr[maxIndex] = Integer.MIN_VALUE;
//        int secondmaxIndex=findmaxIndex(arr, n);
//        System.out.println(arr[secondmaxIndex]);
//    }
//    public static void main(String[] args) {
//        int[] arr = {1, 2, 4, 6, 7, 5};
//        int n = arr.length;
//        SecondLargest(arr, n);
//    }
//}
