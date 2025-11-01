package arrayDemo;

public class TwoDimensional {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int array[][]= {{1,2,5,7,9},
				     {8,6,9,0,4},
				     {5,7,8},
				     {1,4},
				     {5,7,9},
				     {7,5,66}
		};
		
		int rowSize=array.length-1;
		
		System.out.println("RowSize="+rowSize);
		
		for(int i=0;i<=rowSize;i++)
		{
			int columnSize=array[i].length-1;
			System.out.println("columnSize="+columnSize);
			for(int j=0;j<=columnSize;j++)
			{
				System.out.println(array[i][j]);
			}
		}
				
	}
}
