package ArrayPracticeProblemEasy;

//brute force
public class missingnumber {
    public static int missingNumber(int[] a, int N){
        for(int i=1; i<=N; i++){
            int flag = 0;
            for(int j=0; j<N-1; j++){
                if(a[j] == i){
                    flag = 1;
                    break;
                }
            }
            if(flag==0) return i;
        }
        return -1;
    }
    public static void main(String[] args) {
        int N = 5;
        int[] a = {1, 2, 4, 5};
        int ans = missingNumber(a, N);
        System.out.println(ans);
    }
}

//better approach using hashing
//public class missingnumber {
//    public static int missingNumber(int[] a, int N){
//        int[] hash = new int[N+1];
//        for(int i=0; i<N-1; i++){
//            hash[a[i]]++;
//        }
//
//        for(int i=1; i<=N; i++){
//            if(hash[i] == 0){
//                return i;
//            }
//        }
//        return -1;
//    }
//    public static void main(String[] args) {
//        int N = 5;
//        int[] a = {1, 2, 4, 5};
//        int ans = missingNumber(a, N);
//        System.out.println(ans);
//    }
//}

//optimal approach 1

//public class missingnumber {
//    public static int missingNumber(int[] a, int N){
//        int sum = (N*(N+1))/2;
//        int s2 = 0;
//        for(int i=0; i<N-1; i++){
//            s2 += a[i];
//        }
//        int missingNum = sum-s2;
//        return missingNum;
//    }
//    public static void main(String[] args) {
//        int N = 5;
//        int[] a = {1, 2, 4, 5};
//        int ans = missingNumber(a, N);
//        System.out.println(ans);
//    }
//}

//optimal approach 2
//public class missingnumber {
//    public static int missingNumber(int[] a, int N){
//      int xor1 = 0, xor2 = 0;
//      for(int i=0; i<N-1; i++){
//          xor2 = xor2^a[i];
//          xor1 = xor1^(i+1);
//      }
//      xor1 = xor1^N;
//      return (xor1^xor2);
//    }
//    public static void main(String[] args) {
//        int N = 5;
//        int[] a = {1, 2, 4, 5};
//        int ans = missingNumber(a, N);
//        System.out.println(ans);
//    }
//}
