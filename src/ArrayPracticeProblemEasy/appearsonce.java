package ArrayPracticeProblemEasy;
// brute force approach
//public class appearsonce {
//    public static int getSingleElement(int[] arr){
//        int n = arr.length;
//        for(int i=0; i<n; i++){
//            int num = arr[i];
//            int cnt = 0;
//
//            for(int j=0; j<n; j++){
//                if(arr[j] == num){
//                    cnt++;
//                }
//            }
//            if(cnt == 1) return num;
//        }
//        return -1;
//    }
//    public static void main(String[] args) {
//        int[] arr = {4, 1, 2, 1, 2};
//        int ans = getSingleElement(arr);
//        System.out.println(ans);
//    }
//}
 // Better approach
//public class appearsonce {
//    public static int getSingleElement(int[] arr){
//        int n = arr.length;
//        int maxi = arr[0];
//        for(int i=0; i<n; i++){
//            maxi = Math.max(maxi, arr[i]);
//        }
//
//        int[] hash = new int[maxi+1];
//        for(int i=0; i<n; i++){
//            hash[arr[i]]++;
//        }
//
//        for(int i=0; i<n; i++){
//            if(hash[arr[i]] == 1){
//                return arr[i];
//            }
//        }
//        return -1;
//
//    }
//    public static void main(String[] args) {
//        int[] arr = {4, 1, 2, 1, 2};
//        int ans = getSingleElement(arr);
//        System.out.println(ans);
//    }
//}

import java.util.HashMap;

//Better Approach2
public class appearsonce {
    public static int getSingleElement(int[] arr){
        int n = arr.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i<n; i++){
            int num = arr[i];
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for(int i=0; i<n; i++){
            int num = arr[i];
            if(map.get(num) == 1){
                return num;
            }
        }
        return -1;

    }
    public static void main(String[] args) {
        int[] arr = {4, 1, 2, 1, 2};
        int ans = getSingleElement(arr);
        System.out.println(ans);
    }
}
// optimal approach
//public class appearsonce {
//    public static int getSingleElement(int[] arr){
//        int n = arr.length;
//        int xorr = 0;
//        for(int i=0; i<n; i++){
//            xorr = xorr^arr[i];
//        }
//        return xorr;
//
//    }
//    public static void main(String[] args) {
//        int[] arr = {4, 1, 2, 1, 2};
//        int ans = getSingleElement(arr);
//        System.out.println(ans);
//    }
//}
