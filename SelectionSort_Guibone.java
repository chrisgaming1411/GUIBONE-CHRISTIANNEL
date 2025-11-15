public class SelectionSort_Guibone {
    public static void selectionSort(int[] arr){
        for(int i=0;i<arr.length-1;i++){
            int min=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]<arr[min]) min=j;
            }
            int t=arr[i]; arr[i]=arr[min]; arr[min]=t;
        }
    }
    public static void main(String[] args){
        int[] arr={8,4,6,2,9};
        selectionSort(arr);
        for(int n:arr) System.out.print(n+" ");
    }
}
