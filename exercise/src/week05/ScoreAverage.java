package week05;

public class ScoreAverage {

	public static void main(String[] args) {


        double[ ][ ] score = 
        	{ 
                { 3.5, 3.0, 4.5, 4.0, 3.5, 3.0 }, // 1학년 1학기 과목별 성적
                { 3.5, 3.5, 2.5, 4.5, 4.0 },        // 1학년 2학기 과목별 성적
                { 3.5, 4.0, 3.5, 3.0, 4.5, 4.0 }, // 2학년 1학기 과목별 성적
                { 4.0, 4.0, 4.5, 4.5, 4.5 } 
            };      // 2학년 2학기 과목별 희망 성적

        double totalSum = 0;  // 전체 과목 성적 합계
        int totalCount = 0;       // 전체 과목 수


//        for (int semester = 0; semester < score.length; semester++) 
        {  // 각 학기별로 반복
			
            double semesterSum = 0;
            
//        for (int term = 0; term < score[semester].length; term++)
//			{
//        		totalCount++;
//        		totalSum += score[semester][term];
//        		
//        	System.out.printf("%d",score[semester][term]);
////             System.out.printf("\n%d학년 %d학기 성적: %d" + "\n\t과목수: %d, 평균: %.2f",semester+1,  t, totalSum / totalCount);
//
//			}
//
//       
//		}
//        System.out.printf("\n전체 %d개 과목을 수강했고 전체 평점은 %.2f입니다.", totalCount, totalSum / totalCount);


            // 학기별 각 과목 성적과, 과목수, 학기 성적 평균을 출력하는 반복문을 완성
          
         

        
//        System.out.printf("\n1학년 2학기 성적: %d" + "\n\t과목수: %d, 평균: %.2f",  score[1].length, totalSum / totalCount);
//        System.out.printf("\n2학년 1학기 성적: %d" + "\n\t과목수: %d, 평균: %.2f",   score[2].length, totalSum / totalCount);
//        System.out.printf("\n2학년 2학기 성적: %d" + "\n\t과목수: %d, 평균: %.2f",   score[3].length, totalSum / totalCount);

        
        
    }
	}
}
