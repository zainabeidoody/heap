/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication53;

public class JavaApplication53 {  
    
      static void heapify(int arr[], int n, int i) {

        int largest = i; // smallest
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] > arr[largest]) { //<
            largest = left;
        }

        if (right < n && arr[right] > arr[largest]) { //<
            largest = right;
        }

        if (largest != i) { // smallest

            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            heapify(arr, n, largest); //smallest
        }
    }

    //Heap Sort
    static void heapSort(int arr[]) {

        int n = arr.length;

      // بناء Max Heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        //  ترتيب العناصر
        for (int i = n - 1; i > 0; i--) {

            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, i, 0);
        }
    }
    public static void main(String[] args) {
        int arr[] = {12, 11, 13, 5, 6, 7};

        System.out.println("Before Sorting:");

        for (int x : arr) {
            System.out.print(x + " ");
        }

        heapSort(arr);

        System.out.println("\nAfter Heap Sort:");

        for (int x : arr) {
            System.out.print(x + " ");
    }
}
}

    
  