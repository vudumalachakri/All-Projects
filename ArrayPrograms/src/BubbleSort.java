
public class BubbleSort {

	public static void main(String[] args) {
		int arr[] = {6,2,8,4,0,1};
		bubbleSort(arr);
	}
	private static void bubbleSort(int[] arr) {
		int n = arr.length;
		//System.out.println(n);
		System.out.println("Original array elements, before sorting");
		
		for (int x : arr) {
			System.out.print(x + "  ");
		}
		System.out.println();
		System.out.println("#=#".repeat(15));
		
		// outer loop 
		for (int i = 1; i < n; i++) {
			// inner loop
			for (int j = 0; j < n - i; j++) {
				
				if (arr[j] > arr[j+1]) {
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
			}
		}
		
		System.out.println("Array elements, after sorting : ");
		
		for (int x : arr) {
			System.out.print(x + "  ");
		}
		
	}


}
