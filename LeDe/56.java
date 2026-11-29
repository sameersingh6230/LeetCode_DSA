class Solution {
    public int[][] merge(int[][] intervals) {
        quickSort(intervals, 0, intervals.length - 1);
        List<int[]> result = new ArrayList<>();
        int[] current = intervals[0];
        result.add(current);
        for(int i = 1; i < intervals.length; i++){
            if(intervals[i][0] <= current[1]){
                current[1] = Math.max(current[1], intervals[i][1]);
            } else {
                current = intervals[i];
                result.add(current);
            }
        }
        return result.toArray(new int[result.size()][]);
    }
    public void quickSort(int[][] arr, int low, int high){
        if (low >= high) return;
        int randomIndex = low + new Random().nextInt(high - low + 1);
        swap(arr, randomIndex, high);
        int pivot = arr[high][0];
        int i = low;
        int lt = low;
        int gt = high;
        int idx = low;
        while(idx <= gt){
            if(arr[idx][0] < pivot){
                swap(arr, idx++, lt++);
            } else if (arr[idx][0] > pivot){
                swap(arr, idx, gt--);
            } else {
                idx++;
            }
        }
        quickSort(arr, low, lt - 1);
        quickSort(arr, gt + 1, high);
    }
    public void swap(int[][] arr, int i, int j){
        int[] temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
