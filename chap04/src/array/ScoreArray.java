package array;

public class ScoreArray {

	public static void main(String[] args) {
		
		double[][] scores = 
		{
			{3.3, 3.4},
			{3.5, 3.6, 4.5},
			{3.7, 4.0},
			{4.1, 4.2}
		};
		
		for (int year = 0; year < scores.length; year++)
		{
			for (int term = 0; term < scores[year].length; term++)
			{
				System.out.print(scores[year][term] + " ");
			}
		}
		System.out.println(scores.length);
		System.out.println(scores[0].length);
		System.out.println(scores[1].length);

	}

}
