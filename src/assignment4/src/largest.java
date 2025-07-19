public class largest {
    public static void main(String[] args) {
        int []arr={ 23,2,7,9,76,98,24,40,12};
        int largest=arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]>largest){
                largest=arr[i];
            }
        }
        System.out.println(largest);
    }
}
