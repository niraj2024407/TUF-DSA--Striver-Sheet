package ArrayPracticeProblemEasy;

public class Movenegativestooneside {
    public static int[] move(int[] arr){
        int index = 0;
        for(int i=0; i<arr.length; i++){
            if(arr[i]<0){
                int temp = arr[i];
                arr[i] = arr[index];
                arr[index] = temp;
                index++;
            }
        }
        return arr;


    }
    public static void main(String[] args) {
        int[] arr = {-12, 11, -13, -5, 6, -7, 5, -3, -6};
        int[] ans = move(arr);

        for(int i=0; i<ans.length; i++){
            System.out.print(ans[i] + " ");
        }
        System.out.println();
    }
}
