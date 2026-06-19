import java.util.Arrays;

public class ArrraysConcept {
    public static void main(String[] args) {
        /*int[] arr = {10, 20, 30, 40, 50, 60};
        int left = 0;
        int right = arr.length -1;
        while(left < right)
        {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        System.out.println(Arrays.toString(arr));*/
        String wordA = "apple";
        String wordB = "banana";

        int comparison = wordA.compareTo(wordB);
        System.out.print(comparison);
    }
}
