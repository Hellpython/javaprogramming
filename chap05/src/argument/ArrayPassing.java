package argument;

public class ArrayPassing {
	
	static void increase(int[] array)
	{
		for (int i =0; i < array.length; i++)
		{
			array[i]++;
		}
	}

	public static void main(String[] args) {
		
		int[] a = 
			{ 
					1, 2, 3, 4, 5
			};	
		System.out.print("before : ");
		for (int k: a)
		{
			System.out.print(k + " ");
		}
		System.out.println();
		
		increase(a);
		System.out.print("after : ");

		for (int k: a)
		{
			System.out.print(k + " ");
		}
		System.out.println();
		
	}

}
