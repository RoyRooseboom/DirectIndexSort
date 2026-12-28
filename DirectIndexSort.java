public class DirectIndexSort {
    public static void main(String[] args) {
        // EXAMPLE VALUES
         int[] values = {12, 15, 8, 33, 4, 27, 40, 11};
        // int[] values = {40, 33, 27, 15, 12, 11, 8, 4};
        // int[] values = {4, 8, 11, 12, 15, 27, 33, 40};
        // int[] values = {20, 14, 8, 5};
        // int[] values = {9, 3, 5, 3, 9, 1, 9, 2, 5, 1, 9, 9, 6, 6,5}; 
        // int[] values = {};
        // int[] values = {0, -3, 5, -3, 8, 0, -10, 5, 2, -1};

        int n = values.length;
        int index = 0;
        int counter = 0;
        int temp = 0;

        boolean arrayIsSorted = false;
        boolean mustSwap = false;

        do{
            for (int j = index + 1; j < n; j++) {
                if(values[index] > values[j]) {
                    counter += 1;
                    mustSwap = true;
                }
            }
            if(mustSwap == true) {
                if(values[index] == values[counter]) {
                    int indexPlacesTowardsRight = 1;

                    while(values[index] == values[counter + indexPlacesTowardsRight]) {
                        indexPlacesTowardsRight += 1;
                    }

                    temp = values[counter + indexPlacesTowardsRight];
                    values[counter + indexPlacesTowardsRight] = values[index];
                    values[index] = temp;
                }
                else {
                    temp = values[counter];
                    values[counter] = values[index];
                    values[index] = temp;
                }

                counter = index;
                mustSwap = false;
            }
            else {
                index += 1;
                counter = index;
            }

            if(index == n || index > n) {
                arrayIsSorted = true;
            }
        }
        while(arrayIsSorted == false);


        for (int x = 0; x < values.length; x++) {
            System.out.print(values[x] + " ");
        }

    }
}