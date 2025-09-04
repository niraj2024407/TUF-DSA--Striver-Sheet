package ArrayPracticeProblemEasy;

//brute force
//public class LongestSubarraywithsumKposneg {
//    public static int getLongestSubarray(int[] a, int k){
//        int n = a.length;
//        int len = 0;
//        for(int i=0; i<n; i++){
//            for(int j=i; j<n; j++) {
//                int s = 0;
//                for (int K = i; K <= j; K++){
//                    s+=a[K];
//                }
//                if(s==k){
//                    len = Math.max(len, j-i+1);
//                }
//            }
//        }
//        return len;
//    }
//    public static void main(String[] args) {
//        int[] a = { -1, 1, 1};
//        int k = 1;
//        int len = getLongestSubarray(a, k);
//        System.out.println(len);
//    }
//}

//better approach
//public class LongestSubarraywithsumKposneg {
//    public static int getLongestSubarray(int[] a, int k){
//        int n = a.length;
//        int len = 0;
//
//        for(int i=0; i<n; i++){
//            int s=0;
//            for(int j=i; j<n; j++){
//                s+=a[j];
//
//                if(s==k){
//                    len = Math.max(len, j-i+1);
//                }
//            }
//        }
//        return len;
//    }
//    public static void main(String[] args) {
//        int[] a = { -1, 1, 1};
//        int k = 1;
//        int len = getLongestSubarray(a, k);
//        System.out.println(len);
//    }
//}

import java.util.HashMap;

//optimal approach using hashing
public class LongestSubarraywithsumKposneg {
    public static int getLongestSubarray(int[] a, int k){
        int n = a.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        int sum = 0;
        int maxlen = 0;

        for(int i=0; i<n; i++){
            sum += a[i];

            if(sum == k){
                maxlen = Math.max(maxlen, i+1);

            }
            int rem = sum-k;

            if(map.containsKey(rem)){
                int len = i-map.get(rem);
                maxlen = Math.max(maxlen, len);
            }

            if(map.containsKey(sum)){
                map.put(sum, i);
            }
        }
        return maxlen;
    }
    public static void main(String[] args) {
        int[] a = { -1, 1, 1};
        int k = 1;
        int len = getLongestSubarray(a, k);
        System.out.println(len);
    }
}
