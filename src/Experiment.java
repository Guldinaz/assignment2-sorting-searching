public class Experiment {
    Sorter sorter = new Sorter();
    Searcher searcher = new Searcher();
    public long measureSortTime(int[] arr, String type) {
        int[] copy = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            copy[i] = arr[i];
        }
        long startTime = System.nanoTime();
        if (type.equals("basic")) {
            sorter.basicSort(copy);
        } else {
            sorter.advancedSort(copy);
        }
        long endTime = System.nanoTime();

        return endTime - startTime;
    }
    public long measureSearchTime(int[] arr, int target) {
        sorter.advancedSort(arr);
        long startTime = System.nanoTime();
        searcher.search(arr, target);
        long endTime = System.nanoTime();
        return endTime - startTime;
    }
    public void runAllExperiments() {
        int[] sizes = {10, 100, 1000};
        for (int size : sizes) {
            System.out.println(size);
            int[] randomArr = sorter.generateRandomArray(size);
            long basicTime = measureSortTime(randomArr, "basic");
            long advTime = measureSortTime(randomArr, "advanced");
            long searchTime = measureSearchTime(randomArr, 500); // ищем любое число
            System.out.println("Random Array:");
            System.out.println("Basic Sort: " + basicTime + " ns");
            System.out.println("Advanced Sort: " + advTime + " ns");
            System.out.println("Search Time: " + searchTime + " ns");
            int[] sortedArr = new int[size];
            for(int i = 0; i < size; i++) sortedArr[i] = i;
            long basicTimeSorted = measureSortTime(sortedArr, "basic");
            long advTimeSorted = measureSortTime(sortedArr, "advanced");
            System.out.println("Sorted Array:");
            System.out.println("Basic Sort (Sorted): " + basicTimeSorted + " ns");
            System.out.println("Advanced Sort (Sorted): " + advTimeSorted + " ns");
            System.out.println();
        }
    }
}