

public class better {
    public static void main(String[] args) {


        int[] arr = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };

        int n = arr.length;

        int Max =  Integer.MIN_VALUE;

        for(int i = 0 ; i<n;i++){

            int sum = 0 ;
            for(int j = i ;j<n;j++){

                sum = sum +arr[i];
            }

            Max = Math.max(Max,sum);
        }
        System.out.println(Max);
    }
}