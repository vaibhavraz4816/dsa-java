class SecondLargest {
    public static void main(String[] args) {
        // code here
        int arr[] = {12,35,1,10,7,48,34,12,35,48,43};
        int largest = arr[0];
        int slargest = -1;
        int n = arr.length;
        for(int i = 1;i<n;i++){
            if(arr[i]>largest){
                slargest = largest;
                largest = arr[i];
            }
            if(arr[i]<largest&&arr[i]>slargest){
                slargest = arr[i];
            }
        }
        System.out.println("Second Largest "+slargest);
    }


}