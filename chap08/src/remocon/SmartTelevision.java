package remocon;

public class SmartTelevision extends Television2 implements RemoteControl {

	public SmartTelevision(String brand)
	{
		super(brand);
	}

	private int volume;

	@Override
	public void turnOn() 
	{
		System.out.println("TV를 킵니다.");
	}

	@Override
	public void turnOff() 
	{
		System.out.println("TV를 끕니다.");
	}

//	@Override
//	public void setVolume(int volume) 
//	{
//		this.volume = volume;
//		System.out.println("");
//
//	}
	
}
