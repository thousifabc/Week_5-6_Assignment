package Assignment4;

public class Program1_UniqueElementsInAnarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {5, 3, 8, 5, 2, 3, 9, 8};
		for(int i=0;i<=arr.length-1;i++)
		{
			boolean duplicate=false;
			for(int j=0;j<i;j++) 
			{
				if(arr[i]==arr[j]) 
				{
			    duplicate=true;
			    break;
			    }
			}
			if(!duplicate)
			{
				System.out.println(arr[i]);
			}
		}
		

	}

}
