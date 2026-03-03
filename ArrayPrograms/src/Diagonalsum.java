import java.util.Scanner;

public class Diagonalsum {

	public static void main(String[] args) {
		int arr[][]= {
				     {2, 3, 4},
				     {6, 7, 8}
		};
		finddiagonalsum(arr);
	}

	private static void finddiagonalsum(int[][] arr) {
		int rows=arr.length;
		int cols=arr[0].length;
		if(rows!=cols) {
			System.out.println("its a rectangulat matrix Diagonals can not exist");
		}
		else {
		int left=0,right=0;
		for(int i=0;i<rows;i++) {
			for(int j=0;j<cols;j++) {
				if(i==j)
					left+=arr[i][j];
				if(i+j==rows-1)
					right+=arr[i][j];
			}
		}
		System.out.println("left diagonal sum="+left);
		System.out.println("right diagonal sum="+right);
		
		
		
	}

}
}
