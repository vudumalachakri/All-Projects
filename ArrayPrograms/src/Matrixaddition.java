
public class Matrixaddition {

	public static void main(String[] args) {
		int [][] matrixA= {
				{1,2,3},
				{4,5,6}
		};
		int [][] matrixB= {
				{7,8,9},
				{0,1,2}
		};
		addmatrices(matrixA,matrixB);
				            
		}

	private static void addmatrices(int[][] matrixA, int[][] matrixB) {
		int r1=matrixA.length;
		int c1=matrixA[0].length;
		int r2=matrixB.length;
		int c2=matrixB[0].length;
		if(r1==r2 &&c1==c2) {
			int[][]matrixC=new int[r1][c1];
		    for(int i=0;i<r1;i++) {
		    	for(int j=0;j<c1;j++) {
		    		matrixC[i][j]=matrixA[i][j]+matrixB[i][j];
		    	}
		    }
		    for(int i=0;i<r1;i++) {
		    	for(int j=0;j<c1;j++) {
		    		System.out.println(matrixC[i][j]+" ");
		    	}
		    	System.out.println();
		    }
	}
		else {
			System.out.println("you can not add the matrices");
		}
		
	}

}
