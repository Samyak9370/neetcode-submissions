class Solution {

    void ms(int arr[], int l, int r) {

        if (l >= r) {
            return;
        }

        int mid = (l + r) / 2;

        ms(arr, l, mid);
        ms(arr, mid + 1, r);

        meg(arr, l, mid, r);
    }

    void meg(int arr[], int l, int mid, int r) {

        int[] temp = new int[r - l + 1];

        int i = l;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= r) {

            if (arr[i] <= arr[j]) {
                temp[k] = arr[i];
                i++;
            } else {
                temp[k] = arr[j];
                j++;
            }

            k++;
        }

        while (i <= mid) {
            temp[k] = arr[i];
            i++;
            k++;
        }

        while (j <= r) {
            temp[k] = arr[j];
            j++;
            k++;
        }

        for (int x = 0; x < temp.length; x++) {
            arr[l + x] = temp[x];
        }
    }

    public int[] sortArray(int[] arr) {

        ms(arr, 0, arr.length - 1);

        return arr;
    }
}