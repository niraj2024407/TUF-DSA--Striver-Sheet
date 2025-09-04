package ArrayPracticeProblemEasy;

// Hashset using
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

//public class twoarrayunionsorted {
//    public static ArrayList<Integer> FindUnion(int[] arr1, int[] arr2, int n, int m){
//        HashSet<Integer> set =  new HashSet<>();
//        ArrayList<Integer> union = new ArrayList<>();
//
//        for(int i=0; i<n; i++){
//            set.add(arr1[i]);
//        }
//        for(int i=0; i<m; i++){
//            set.add(arr2[i]);
//        }
//
//        for(int ans : set){ // for each loop
//           union.add(ans);
//        }
//
//        Collections.sort(union);
//        return union;

//    }
//    public static void main(String[] args) {
//        int n = 10, m = 7;
//        int[] arr1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
//        int[] arr2 = {2, 3, 4, 4, 5, 11, 12};
//        ArrayList<Integer> Union = FindUnion(arr1, arr2, n, m);
//        for (int val : Union) {
//            System.out.print(val + " ");
//        }
//
//    }
//}


// Hashmap using
//public class twoarrayunionsorted {
//    public static ArrayList<Integer> FindUnion(int[] arr1, int[] arr2, int n, int m){
//        HashMap <Integer,Integer > freq=new HashMap<>();
//        ArrayList<Integer> Union=new ArrayList<>();
//        for (int i = 0; i < n; i++)
//            freq.put(arr1[i],freq.getOrDefault(arr1[i],0)+1);
//
//        for (int i = 0; i < m; i++)
//            freq.put(arr2[i],freq.getOrDefault(arr2[i],0)+1);
//
//        for (int ans: freq.keySet())
//            Union.add(ans);
//
//        Collections.sort(Union);
//        return Union;
//
//    }
//    public static void main(String[] args) {
//        int n = 10, m = 7;
//        int[] arr1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
//        int[] arr2 = {2, 3, 4, 4, 5, 11, 12};
//        ArrayList<Integer> Union = FindUnion(arr1, arr2, n, m);
//        for (int val : Union) {
//            System.out.print(val + " ");
//        }
//
//    }
//}

// two pointers

//public class twoarrayunionsorted {
//    public static ArrayList<Integer> FindUnion(int[] arr1, int[] arr2, int n, int m){
//        int i = 0, j = 0;
//        ArrayList<Integer > Union=new ArrayList<>();
//        while (i < n && j < m) {
//            if (arr1[i] <= arr2[j])
//            {
//                if (Union.size() == 0 || Union.get(Union.size()-1) != arr1[i])
//                    Union.add(arr1[i]);
//                i++;
//            } else
//            {
//                if (Union.size() == 0 || Union.get(Union.size()-1) != arr2[j])
//                    Union.add(arr2[j]);
//                j++;
//            }
//        }
//        while (i<n)
//        {
//            if (Union.get(Union.size()-1) != arr1[i])
//                Union.add(arr1[i]);
//            i++;
//        }
//        while (j<m)
//        {
//            if (Union.get(Union.size()-1) != arr2[j])
//                Union.add(arr2[j]);
//            j++;
//        }
//        Collections.sort(Union);
//        return Union;
//
//    }
//    public static void main(String[] args) {
//        int n = 10, m = 7;
//        int[] arr1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
//        int[] arr2 = {2, 3, 4, 4, 5, 11, 12};
//        ArrayList<Integer> Union = FindUnion(arr1, arr2, n, m);
//        for (int val : Union) {
//            System.out.print(val + " ");
//        }
//
//    }
//}

public class twoarrayunionsorted {
    public static int[] FindUnion(int[] nums1, int[] nums2){
        int n = nums1.length;
        int m = nums2.length;

        HashSet<Integer> set = new HashSet<>();
        ArrayList<Integer> union = new ArrayList<>();

        for(int i=0; i<n; i++){
            set.add(nums1[i]);
        }

        for(int i=0; i<m; i++){
            set.add(nums2[i]);
        }

        for(int ans : set){
            union.add(ans);
        }

        Collections.sort(union);

        //convert Integer to ArrayList

        int[] result = new int[union.size()];
        for(int i=0; i<union.size(); i++){
            result[i] = union.get(i);
        }

        return result;


    }
    public static void main(String[] args) {
        int n = 10, m = 7;
        int[] arr1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] arr2 = {2, 3, 4, 4, 5, 11, 12};
        int[] Union = FindUnion(arr1, arr2);
        for (int val : Union) {
            System.out.print(val + " ");
        }

    }
}



