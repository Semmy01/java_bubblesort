public class bubsort {

    public static void main (String[] args) {

        int[] arr = { 2, 4, 7, 1, 9, 20, 2, 80, 6, 1, 8 };

        int [] finalSortedArray = bubbleSort(arr); //Gets the final sorted array from bubbleSort()

        printArray(finalSortedArray); //Prints and formats the final sorry


    }

    public static int[] bubbleSort(int[] unSortedArray) {

        int[] Arr = unSortedArray ;

        int arrLength = unSortedArray.length;

        for (int i = 0; i <= arrLength-1; i++) {
            for (int j = 0 ; j <= arrLength - i - 2 ; j++){

                //The outer for loop helps to check each element of the array
                //The inner loop helps with swapping of elements

                if (Arr[j] > Arr[j+1]){
                    int temp = Arr[j];
                    Arr[j] = Arr[j+1];
                    Arr[j+1] = temp;
                }
            }
        }


        return Arr;
    }

    public static void printArray(int[] finalSortedArray) {

        for (int i = 0; i < finalSortedArray.length; i++) {
            System.out.print(finalSortedArray[i] + " "); //Prints each element of the array with a space
        }
    }

}
