package ArrayPracticeProblemEasy;

public class maximumArray {
    public static void main(String[] args) {
        int arr1[] = {2,5,1,3,0};
        System.out.println( findlargestelemrnt(arr1));
        int arr2[] =  {8,10,5,7,9};
        System.out.println( findlargestelemrnt(arr2));
    }
    public static int findlargestelemrnt(int arr[]){
        //Arrays.sort(arr);
       //return arr[arr.length-1];

      //  ---------------------------------------------------------------------------
        int max = arr[0];
        for(int i=0; i<arr.length; i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        return max;


    }

}
