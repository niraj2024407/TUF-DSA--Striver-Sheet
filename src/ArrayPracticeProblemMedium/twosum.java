package ArrayPracticeProblemMedium;

public class twosum {
    public static String TwoSum(int n, int[] num, int target){
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                if(num[i]+num[j] == target){
                    return "YES";
                }
            }
        }
        return "NO";

    }
    public static void main(String[] args) {
        int n = 5;
        int[] num = {2, 6, 5, 8, 11};
        int target = 15;
        String ans = TwoSum(n, num, target);
        System.out.println(ans);
    }
}
