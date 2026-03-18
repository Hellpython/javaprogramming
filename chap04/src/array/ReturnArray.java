package array;

public class ReturnArray {
	
	static int[] makeArray() 
	{
		int[] temp = new int[4];
		for (int i = 0; i < temp.length; i++)
		{
			temp[i] = i;
		}
		return temp;
	}

	public static void main(String[] args) {
		
		int[] intArray;// 배열에 대한 참조 변수 선언
			  intArray = makeArray();
		for (int value: intArray)
		{
			System.out.println(value);
		}
			 
	}

}
