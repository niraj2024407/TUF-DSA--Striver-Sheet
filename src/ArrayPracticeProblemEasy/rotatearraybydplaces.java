package ArrayPracticeProblemEasy;

//public class rotatearraybydplaces {
//    public static void rotatetoright(int[] arr, int n, int k){
//
//        k = k%n;
//
//        int[] temp = new int[k];
//
//        for(int i=n-k; i<n; i++){
//            temp[i-n+k] = arr[i];
//        }
//
//        for(int i=n-k-1; i>=0; i--){
//            arr[i+k] = arr[i];
//        }
//
//        for(int i=0; i<k; i++){
//            arr[i]=temp[i];
//        }
//    }
//
//    public static void main(String[] args) {
//        int n = 7;
//        int[] arr = {1,2,3,4,5,6,7};   // output = 6 7 1 2 3 4 5
//        int k=2;
//        rotatetoright(arr, n, k);
//        for(int i=0; i<n; i++){
//            System.out.print(arr[i]+ " ");
//        }
//
//    }
//}

//public class rotatearraybydplaces {
//    public static void rotatetoleft(int[] arr, int n, int k){
//
//        k = k%n;
//
//        int[] temp = new int[k];
//
//        for(int i=0; i<k; i++){
//            temp[i] = arr[i];
//        }
//
//        for(int i=0; i<n-k; i++){
//            arr[i] = arr[i+k];
//        }
//
//        for(int i=n-k; i<n; i++){
//            arr[i] = temp[i-n+k];
//        }
//
//
//    }
//
//    public static void main(String[] args) {
//        int n = 7;
//        int[] arr = {1,2,3,4,5,6,7}; //output = 3 4 5 6 7 1 2
//        int k=2;
//        rotatetoleft(arr, n, k);
//        for(int i=0; i<n; i++){
//            System.out.print(arr[i]+ " ");
//        }
//
//    }
//}

//Reversal Algorithm

//public class rotatearraybydplaces {
//    public static void Reverse(int[] arr, int start, int end){
//        while(start<=end){
//            int temp = arr[start];
//            arr[start]= arr[end];
//            arr[end] = temp;
//            start++;
//            end--;
//        }
//
//    }
//
//    public static void rotatetoright(int[] arr, int n, int k){
//        Reverse(arr, 0, n-k-1);
//        Reverse(arr, n-k, n-1);
//        Reverse(arr, 0, n-1);
//    }
//
//    public static void main(String[] args) {
//        int n = 7;
//        int[] arr = {1,2,3,4,5,6,7}; //output =  6 7 1 2 3 4 5
//        int k=2;
//        rotatetoright(arr, n, k);
//        for(int i=0; i<n; i++){
//            System.out.print(arr[i]+ " ");
//        }
//
//    }
//}

public class rotatearraybydplaces {
    public static void Reverse(int[] arr, int start, int end){
        while(start<=end){
            int temp = arr[start];
            arr[start]= arr[end];
            arr[end] = temp;
            start++;
            end--;
        }

    }

    public static void rotatetoleft(int[] arr, int n, int k){
        Reverse(arr, 0, k-1);
        Reverse(arr, k, n-1);
        Reverse(arr, 0, n-1 );
    }

    public static void main(String[] args) {
        int n = 7;
        int[] arr = {1,2,3,4,5,6,7}; //output = 3 4 5 6 7 1 2
        int k=3;
        rotatetoleft(arr, n, k);
        for(int i=0; i<n; i++){
            System.out.print(arr[i]+ " ");
        }

    }
}



