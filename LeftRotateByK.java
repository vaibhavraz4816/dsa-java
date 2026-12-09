public class LeftRotateByK {
    //        Without using temp array
    private static void reverse(int[] arr,int start,int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6,7,8};
        int n = arr.length;
        int k = 4;
        k = k%n;
        reverse(arr,0,k-1);
        reverse(arr,k,n-1);
        reverse(arr,0,n-1);

//        With temp array

//        int temp[] =  new int[k];
//        for(int i=0;i<k;i++){
//            temp[i] = arr[i];
//        }
//
//        for(int i = 0;i<n-k;i++){
//            arr[i] = arr[i+k];
//        }
//        int j = 0;
//        for(int i=n-k;i<n;i++){
//            arr[i] = temp[j++];
//        }
        for(int num:arr){
            System.out.print(num +" ");
        }
//





        }
}

