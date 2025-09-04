package ArrayPracticeProblemEasy;


//brute force
import java.util.ArrayList;

public class movezero {
    public static int[] moveZeroes(int[] arr, int n){
        ArrayList<Integer> temp = new ArrayList<>();
        //step1
        //copy non-zero elements
        //from original -> temp array:
        for(int i=0; i<n; i++){
            if(arr[i] != 0){
                temp.add(arr[i]);
            }
        }
        //step 2
        // number of non-zero elements.
        int nz = temp.size();
        //copy elements from temp
        //fill first nz fields of
        //original array:
        for(int i=0; i<nz; i++){
            arr[i] = temp.get(i);
        }
        //step 3
        //fill rest of the cells with 0:
        for(int i=nz; i<n; i++){
            arr[i] = 0;
        }
        return arr;
    }
    public static void main(String[] args) {
        int[] arr = {1, 0, 2, 3, 2, 0, 0, 4, 5, 1};
        int n = 10;
        int[] ans = moveZeroes(arr, n);
        for(int i=0; i<n; i++) {
            System.out.print(ans[i] + " ");
        }
    }
}


//two pointer approach

//public class movezero {
//    public static int[] moveZeroes(int[] arr, int n){
//        int j = -1;
//        for(int i=0; i<n; i++){
//            if(arr[i] == 0){
//                j=i;
//                break;
//            }
//        }
//
//        if(j == -1) return arr;
//
//        for (int i=j+1; i<n; i++) {
//            if (arr[i] != 0) {
//                //swap arr[i] & arr[j]:
//                int tmp = arr[i];
//                arr[i] = arr[j];
//                arr[j] = tmp;
//                j++;
//            }
//        }
//        return arr;
//    }
//    public static void main(String[] args) {
//        int[] arr = {1, 0, 2, 3, 2, 0, 0, 4, 5, 1};
//        int n = 10;
//        int[] ans = moveZeroes(arr, n);
//        for(int i=0; i<n; i++) {
//            System.out.print(ans[i] + " ");
//        }
//    }
//}
