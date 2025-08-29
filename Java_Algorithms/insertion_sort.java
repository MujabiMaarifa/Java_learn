public class insertion_sort {
    // insertion algorithm = compare elements to the left 
    // shift the elements to the right to create room for insertion


    public static void main(String[] args)
    {
        int arr[] = {9, 1, 8, 2, 7, 3, 6, 5, 4};

        insertionSort(arr);

        //print the elements of the array
        for(int i: arr)
        {
            System.out.print(i + " ");
        }
    }

    private static void insertionSort(int[] arr) {
        for(int i = 1; i < arr.length; i++)
        {
            int temp = arr[i]; //temp variable to store the value at arr[i] so as to shift it to the right
            int j = i - 1; //keep track of the element to the left

            //loop to compare the elements at j and temp
            while(j >= 0 && arr[j] > temp)
            {
                arr[j+1] = arr[j]; // shift the left value to the right if the condition is satisfied
                j--;
            }

            arr[j+1] = temp;
        }
    }
}
