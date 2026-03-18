package remocon;

// 인터페이스 - 추상메소드와 상수만 가질 수 있다. 
public interface RemoteControl {
	
	// 상수는 대문자로
	int MAX_VOLUME = 100;
	int MIN_VOLUME = 0;

	
	void turnOn();
	
	
	void turnOff();
	
	
//	void setVolume(int volume)
//	{
//	if (volume > MAX_VOLUME)
//	{
//		this.volume = MAX_VOLUME;
//	}
//	else if (volume < MIN_VOLUME)
//	{
//		this.volume = MIN_VOLUME;
//	}
//	this.volume = volume;
//	}
}
