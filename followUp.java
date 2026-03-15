package Max_SubarraySum;

public class followUp {
    
    
    public static void main(String[] args) {


        int[] arr = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };

        int n = arr.length;

        int Max =  Integer.MIN_VALUE;

        int sum =0;

        int start = 0;

        int ansStart = -1, ansEnd = -1;

        for(int i = 0;i<n;i++){

            if(sum == 0){

                start = i;
            }

            sum = sum+ arr[i];



            if(sum>Max){

                Max = sum;
                ansStart = start;

                ansEnd = i;

            }

            if(sum <0){

                sum = 0;
            }
        }

        System.out.println(Max);

        for(int i = ansStart;i<=ansEnd;i++){

            System.out.print(arr[i] + " ");
        }
    }
}

