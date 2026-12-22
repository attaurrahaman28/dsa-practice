/*
 * Problem: Largest Element in Array
 * Platform: GeeksforGeeks
 * Source: https://www.geeksforgeeks.org/problems/largest-element-in-array4009/1
 * Language: Java
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class LargestInArray {
    static int largest(int[] arr){
        int largest = arr[0];
        for(int i = 1; i<arr.length; i++){
            if(arr[i]>largest){
                largest = arr[i];
            }
        }
        return largest;
    }

    public static void main(String[] args) {
        int[] arr = {9, 27, 99, 77, 46, -4, -27};
        System.out.print("Largest number in the array is : "+largest(arr));
    }
}
