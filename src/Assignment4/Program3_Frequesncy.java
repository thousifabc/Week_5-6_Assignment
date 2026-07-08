package Assignment4;

public class Program3_Frequesncy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[] = {4, 2, 4, 6, 2, 2, 7};
		int num=1;
		boolean visited[] = new boolean[arr.length];		
		for(int i=0;i<=arr.length-1;i++)
		{
			if ( visited[i] == true)
				continue;
			
			int count = 1;
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[i]==arr[j])
				{
					visited[j] = true;
					count++;	
					
				}
			}
			System.out.println("Number "+arr[i]+" occured--> "+count+ " times");

		}

	}

}
