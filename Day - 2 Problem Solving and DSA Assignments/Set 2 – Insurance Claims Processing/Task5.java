package com.hexaware.set2;

import java.util.Arrays;

public class Task5 {

    public static void main(String[] args) {

        int[] office1 = { 101, 105, 110, 120, 130 };
        int[] office2 = { 102, 108, 115, 125, 135 };
        int[] result = new int[ office1.length + office2.length ];

        int i = 0;
        int j = 0;
        int k = 0;
      
        while (i < office1.length && j < office2.length) {
            if (office1[i] < office2[j]) {
                result[k++] = office1[i++];
            } else {
                result[k++] = office2[j++];
            }
        }
        while (i < office1.length) {
            result[k++] = office1[i++];
        }
        while (j < office2.length) {
            result[k++] = office2[j++];
        }

        System.out.println("Office 1 Claims:");
        System.out.println(Arrays.toString(office1));

        System.out.println("\nOffice 2 Claims:");
        System.out.println(Arrays.toString(office2));

        System.out.println("\nMerged Sorted Claims:");
        System.out.println(Arrays.toString(result));
    }
}


OUTPUT:

Office 1 Claims:
[101, 105, 110, 120, 130]

Office 2 Claims:
[102, 108, 115, 125, 135]

Merged Sorted Claims:
[101, 102, 105, 108, 110, 115, 120, 125, 130, 135]

  Two sorted arrays contain claim IDs from two regional offices.
  Two pointers compare the elements.
  The smaller element is copied into the result array.  
  Remaining elements are copied after one array becomes empty

Time complexity: O(n + m)
Space complexity: O(n + m)
