/*
 Ques-1
-----------
 Merging Two Branch Sales Lists

A retail company stores the number of sales from two branches as separate arrays:
int[] branch1 = {10,20,30};
int[] branch2 = {40,50};

Management asks Amar to prepare a single combined report containing the sales from both branches.
Output expected:
{10,20,30,40,50}
 */

package lab.array;

import java.util.Arrays;

public class MergeArray {

	public static void main(String[] args) {
		
		int arr1[] = {1,2,3,4};
		int arr2[] = {5,6,7,8};
		int[] result=new int[arr1.length+arr2.length];
		int j=0;
		for (int i=0;i<arr1.length;i++){
			
			result[j]=arr1[i];
			j++;
		}
		for (int i=0;i<arr2.length;i++) {
			result[j]=arr2[i];
			j++;
		}
		System.out.println(Arrays.toString(result));
	}
}
