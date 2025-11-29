import java.util.*;

class Sortings {

   //region bubbleSort
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
    //endregion

    //region heapSort
    public static void heapSort(int[] arr) {
        int n = arr.length;

        
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        
        for (int i = n - 1; i > 0; i--) {
            
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            
            heapify(arr, i, 0);
        }
    }

    private static void heapify(int[] arr, int n, int i) {
        int largest = i; 
        int left = 2 * i + 1; 
        int right = 2 * i + 2; 

        
        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }

        
        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }

        
        if (largest != i) {
            int swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;

            
            heapify(arr, n, largest);
        }
    }
    //endregion

    //region mergeSort
    public static void mergeSort(int[] arr) {
        if (arr.length < 2) {
            return;
        }
        int mid = arr.length / 2;
        int[] left = Arrays.copyOfRange(arr, 0, mid);
        int[] right = Arrays.copyOfRange(arr, mid, arr.length);

        mergeSort(left);
        mergeSort(right);

        merge(arr, left, right);
    }

    private static void merge(int[] arr, int[] left, int[] right) {
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                arr[k++] = left[i++];
            } else {
                arr[k++] = right[j++];
            }
        }
        while (i < left.length) {
            arr[k++] = left[i++];
        }
        while (j < right.length) {
            arr[k++] = right[j++];
        }
    }
    //endregion
    
    //region CreatingArrays
    public static int[] createRandomArray(int size) {
        Random random = new Random();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(size * 10);
        }
        return arr;
    }

    public static int[] createPartiallySortedArray(int size) {
        int[] arr = createRandomArray(size);
        Arrays.sort(arr);
        
        Random random = new Random();
        int elementsToShuffle = size / 4;
        for (int i = 0; i < elementsToShuffle; i++) {
            int idx1 = random.nextInt(size);
            int idx2 = random.nextInt(size);
            int temp = arr[idx1];
            arr[idx1] = arr[idx2];
            arr[idx2] = temp;
        }
        return arr;
    }

    public static int[] createReverseSortedArray(int size) {
        int[] arr = createRandomArray(size);
        Arrays.sort(arr);
        
        for (int i = 0; i < size / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[size - 1 - i];
            arr[size - 1 - i] = temp;
        }
        return arr;
    }

    public static int[] createArrayWithDuplicates(int size) {
        Random random = new Random();
        int[] arr = new int[size];
        int uniqueValues = Math.max(1, size / 10); 
        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(uniqueValues);
        }
        return arr;
    }

    public static int[] createAlmostSortedArray(int size) {
        int[] arr = createRandomArray(size);
        Arrays.sort(arr);
        
        Random random = new Random();
        int elementsToShuffle = size / 10;
        for (int i = 0; i < elementsToShuffle; i++) {
            int idx1 = random.nextInt(size);
            int idx2 = random.nextInt(size);
            int temp = arr[idx1];
            arr[idx1] = arr[idx2];
            arr[idx2] = temp;
        }
        return arr;
    }

    public static int[] copyArray(int[] original) {
        return Arrays.copyOf(original, original.length);
    }
    //endregion

    //region zamerVremeni
    public static long measureTime(Runnable sortingFunction) {
        long startTime = System.nanoTime();
        sortingFunction.run();
        long endTime = System.nanoTime();
        return endTime - startTime;
    }
    //endregion

    //region TestSortings
    public static void testSortingAlgorithms(Map<String, int[]> arrays, String[] sortNames) {
        for (Map.Entry<String, int[]> entry : arrays.entrySet()) {
            String arrayType = entry.getKey();
            int[] originalArray = entry.getValue();

            System.out.println("\n" + arrayType + " ");


            for (int algorithmIndex = 0; algorithmIndex < sortNames.length; algorithmIndex++) {
                long bestTime = Long.MAX_VALUE;

                for (int run = 0; run < 5; run++) {
                    int[] testArray = copyArray(originalArray);


                    final int currentAlgorithm = algorithmIndex;
                    final int[] finalTestArray = testArray;

                    long time = measureTime(() -> {
                        switch (currentAlgorithm) {
                            case 0: bubbleSort(finalTestArray); break;
                            case 1: heapSort(finalTestArray); break;
                            case 2: mergeSort(finalTestArray); break;
                        }
                    });

                    if (time < bestTime) {
                        bestTime = time;
                    }

                }


                double timeMicros = bestTime / 1000.0;
                System.out.printf("%s: %.2f мкс\n", sortNames[algorithmIndex], timeMicros);
            }
        }
    }
    //endregion

    public static void main(String[] args) {
        
        int smallSize = 100;
        int mediumSize = 1000;
        int largeSize = 10000;

        
        String[] arrayTypes = {
                "Случайный массив",
                "Частично отсортированный (75%)",
                "Обратно отсортированный",
                "Много дубликатов (10% уникальных)",
                "Почти отсортированный (90%)"
        };

        
        Map<String, int[]> smallArrays = new HashMap<>();
        Map<String, int[]> mediumArrays = new HashMap<>();
        Map<String, int[]> largeArrays = new HashMap<>();

        smallArrays.put(arrayTypes[0], createRandomArray(smallSize));
        smallArrays.put(arrayTypes[1], createPartiallySortedArray(smallSize));
        smallArrays.put(arrayTypes[2], createReverseSortedArray(smallSize));
        smallArrays.put(arrayTypes[3], createArrayWithDuplicates(smallSize));
        smallArrays.put(arrayTypes[4], createAlmostSortedArray(smallSize));

        mediumArrays.put(arrayTypes[0], createRandomArray(mediumSize));
        mediumArrays.put(arrayTypes[1], createPartiallySortedArray(mediumSize));
        mediumArrays.put(arrayTypes[2], createReverseSortedArray(mediumSize));
        mediumArrays.put(arrayTypes[3], createArrayWithDuplicates(mediumSize));
        mediumArrays.put(arrayTypes[4], createAlmostSortedArray(mediumSize));

        largeArrays.put(arrayTypes[0], createRandomArray(largeSize));
        largeArrays.put(arrayTypes[1], createPartiallySortedArray(largeSize));
        largeArrays.put(arrayTypes[2], createReverseSortedArray(largeSize));
        largeArrays.put(arrayTypes[3], createArrayWithDuplicates(largeSize));
        largeArrays.put(arrayTypes[4], createAlmostSortedArray(largeSize));

        
        String[] sortNames = {"Пузырьковая", "Пирамидальная", "Слиянием"};

        
        System.out.println("= МАЛЕНЬКИЕ МАССИВЫ (" + smallSize + " элементов) =");
        testSortingAlgorithms(smallArrays, sortNames);

        
        System.out.println("\n= СРЕДНИЕ МАССИВЫ (" + mediumSize + " элементов) =");
        testSortingAlgorithms(mediumArrays, sortNames);

        
        System.out.println("\n= БОЛЬШИЕ МАССИВЫ (" + largeSize + " элементов) =");
        testSortingAlgorithms(largeArrays, sortNames);

    }


}
