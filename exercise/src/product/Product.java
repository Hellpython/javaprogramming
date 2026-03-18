package product;

// - 상품명(name), 제조사명(manufacturer), 출시년도(releasedYear), 판매처(shop), 판매가격(price) 멤버로 구성된다.


public class Product {
	String name;
	String manufacturer;
	int releasedYear;
	String shop;
	int price;
	
// 생성자(1) : 다음과 같이 객체를 생성한다.
	 // * new Product("무선 이어폰 X", "사운드랩", 2024, "SS전자몰", 159000);

	public Product(String name, String manufacturer, int releasedYear, String shop, int price)
	{
		this.name = name;
		this.manufacturer = manufacturer;
		this.releasedYear = releasedYear;
		this.shop = shop;
		this.price = price;
	}
	//생성자(2) : 다음과 같이 객체를 생성한다.
//	  * 생성자 매개변수에 주어지지 않은 제조사 정보와 판매처 정보는 "미상"으로 저장하고, 가격은 0원으로 한다.
//	  * new Product("무선 이어폰 X", 2024);
	public Product(String name, int releasedYear)
	{
		this.name = name;
		this.manufacturer = "미상";
		this.releasedYear = releasedYear;
		this.shop = "미상";
		this.price = 0;
	}
//	- 기본 생성자를 생성하시오.
	public Product() 
	{
		
	}
//	- print() 메소드: 멤버 정보들을 화면에 출력하기 위한 룰
	void print()
	{
		System.out.println(this.name);
		System.out.println(this.manufacturer);
		System.out.println(this.releasedYear);
		System.out.println(this.shop);
		System.out.println(this.price);

	}
}
