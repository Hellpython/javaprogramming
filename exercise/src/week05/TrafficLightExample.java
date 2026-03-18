package week05;


public class TrafficLightExample {
	
	 public enum TrafficLight
	 {
		 LED, GREEN, YELLOW		
	 }
	        // 코드 작성


	public static void main(String[] args) {
		
		TrafficLight currentLight = TrafficLight.GREEN;
	
		

        System.out.println("현재 신호등 색상: " + currentLight);
        System.out.print("동작 메시지: ");
        // switch-case 문 작성
        //  색상에 따라 다른 동작을 하도록 작성
        
        switch (currentLight) {
        
        
        case LED:
        	System.out.println("멈추시오.");
        	break;
        case GREEN:
        	System.out.println("건너갈 수 있습니다.");
        	break;
        case YELLOW:
    		System.out.println("곧 신호가 바뀝니다.");
        	break;

		}
        
        
	}

}
	

