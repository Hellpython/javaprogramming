package basic.book;

public class Book {
	
	// 책 체목, 저자, 가격
	
	String title;
	String author;
	int price;
	
	Book(String title, String author, int price)
	{
		System.out.println("Book 생성자 호출됨");
		this.title = title;
		this.author= author;
		this.price = 30000;
	}
	
	Book(String title)
	{
//		this.title = title;
//		this.author = "작자미상";
//		this.price = 10000;
		this(title, "작자미상", 10000);
		System.out.println("Book 생성자 호출됨");
	}
//	Book()
//	{
//		this("제목 모름", "작자 미상", 10000);
//		this("제목 모름");
//	}
	// 책 정보를 출력하는 print() 메소드
	void print()
	{
		System.out.println("책 제목 :" + this.title);
		System.out.println("저자명 :" + this.author);
		System.out.println("책가격 :" + this.price);
	}
}
