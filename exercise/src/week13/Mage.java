package week13;

public class Mage extends Character {

	private int magic;
	private int mp;
	private int maxMp;
	
	public Mage(String name, int level, int hp, int maxHp,
			int magic, int mp, int maxMp) 
	{
		super(name, level, hp, maxHp);
		this.magic = magic;
		this.mp = maxMp;
		this.maxMp = maxMp;	
	}
	@Override
	public void printlnfo()
	{
		super.printlnfo();
		System.out.println("마법력: " + magic);
		System.out.println("마나: " + mp);
		System.out.println("최대마나: " + maxMp);
	}	
	
	public void castSpell(int mpCost)
	{
		mp = mp - mpCost;
		
		if (mp <= 2)
		{
			System.out.println("마나가 부족합니다!");
		}
		System.out.println("(" + "마법시전! 남은 마나:" + mp + "/" + maxMp + ")");
	}
		
}
