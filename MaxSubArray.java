public class MaxSubArray {
    public static void main(String[] args) {
        int arr[] = {-2,-3,4,-1,-2,1,5,-3};
        int max1 = arr[0];
        int n =arr.length;
//
//        for(int i = 0;i<n;i++){
//            int sum = 0;
//            for(int j = i;j<n;j++){
//                sum+=arr[j];
//                max1 = Math.max(max1,sum);
//            }
//        }
//        System.out.println("Max Subarray is : "+max1);

//        Kadanes Algorithm
        int sum = 0;
        for(int i = 0;i<n;i++){
            sum+=arr[i];
            if(sum>max1){
                max1 = sum;
            }
            if(sum<0){
                sum = 0;
            }

        }

        System.out.println("Max Subarray is : "+max1);

    }
}
