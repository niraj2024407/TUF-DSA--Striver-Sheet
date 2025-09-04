package ArrayPracticeProblemEasy;

// optimal solution
//public class leftrotatebyone {
//
//    public static void solve(int[] arr, int n){
//        int temp = arr[0];
//        for(int i=0; i<n-1; i++){
//            arr[i]= arr[i+1];
//        }
//        arr[n-1] = temp;
//        for(int i=0; i<n; i++){
//            System.out.print(arr[i] + " ");
//        }
//    }
//    public static void main(String[] args) {
//        int n = 5;
//        int[] arr = {1,2,3,4,5};
//        solve(arr, n);
//    }
//}

////brute force
//public class leftrotatebyone {
//
//    public static void solve(int[] arr, int n){
//        int[] nums = new int[n];
//        for(int i=1; i<n; i++){
//            nums[i-1] = arr[i];
//        }
//        nums[n-1] = arr[0];
//        for(int i=0; i<n; i++){
//            System.out.print(nums[i] + " ");
//        }
//    }
//    public static void main(String[] args) {
//        int n = 5;
//        int[] arr = {1,2,3,4,5};
//        solve(arr, n);
//    }
//}

public class leftrotatebyone {
    public static void solve(int[] arr, int n) {
        int temp = arr[0];
        int left  = 0;
        int right = 1;

        while (right<n){
            arr[left] = arr[right];
            left++;
            right++;
        }
        arr[n-1] = temp;

        for(int i=0; i<n; i++){
            System.out.print(arr[i]+" ");
        }

    }

    public static void main(String[] args) {
        int n = 5;
        int[] arr = {1, 2, 3, 4, 5};
        solve(arr, n);


    }
}
