package enumeration;

import java.util.Calendar;

public class EnumWeek {
	
//	enum Week 
//	{
//		SUNDAY, MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY
//	}

	public static void main(String[] args) {
		
//		Week today = Week.WEDNESDAY;
//		System.out.println(today);
		
		Week today = Week.TUESDAY;
		
		Calendar calendar = Calendar.getInstance();
		int week = calendar.get(Calendar.DAY_OF_WEEK);
//		System.out.println(week);
		
		switch (week)
		{
		case 1:
			today = Week.SUNDAY;
			break;
		case 2:
			today = Week.MONDAY;
			break;
		case 3:
			today = Week.TUESDAY;
			break;
		case 4:
			today = Week.WEDNESDAY;
			break;
		case 5:
			today = Week.THURSDAY;
			break;
		case 6:
			today = Week.FRIDAY;
			break;
		case 7:
			today = Week.SATURDAY;
			break;
	
		}
		System.out.println(today);
		
		if (today == Week.WEDNESDAY)
		{
			System.out.println("자바 수업이 있습니다.");
		}
		else 
		{
			System.out.println("자바 공부를 합니다.");
		}
	}

}
