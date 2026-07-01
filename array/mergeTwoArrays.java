
public class mergeTwoArrays {

    public static void mergeArray(int[] a, int[] b) {
    //     int n = a.length;
    //     int m = b.length;
    //     int i = 0;
    //     int j = 0;
    //     int[] merged = new int[n + m];

    //     int k = 0;
    //     while (i < n && j < m) {
    //         if (a[i] <= b[j]) {
    //             merged[k++] = a[i++];
    //         } else {
    //             merged[k++] = b[j++];
    //         }
    //     }

    //     while (i < n) {
    //         merged[k++] = a[i++];
    //     }
    //     while (j < m) {
    //         merged[k++] = b[j++];
    //     }

    //     for (i = 0; i < n; i++) {
    //         a[i] = merged[i];
    //     }

    //     for (j = 0; j < m; j++) {
    //         b[j] = merged[n + j];
    //     }
    int i=m-1;
    int j=n-1;
    int k = m+n-1;

    while(i >=0 && j >=0){
        if(nums[i] )
    }

    }

    public static void main(String[] args) {
    //     int[] arr1 = {1, 3, 5, 7};
    //     int[] arr2 = {2, 4, 6, 8};

        mergeArray(arr1, arr2);

        for (int num : arr1) {
            System.out.print(num + " ");
        }
        System.out.println();

        for (int num : arr2) {
            System.out.print(num + " ");
        }
        System.out.println();

    }
}
