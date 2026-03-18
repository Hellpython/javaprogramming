package week11;

public class BookManager {

	public static void main(String[] args) {
		
		Book[] book = new Book[3];
		
		book[0] = new Book("시간을 달리는 소녀", "가람", "희찬", "소설", 10000 );
		book[1] = new Book("시간을 달리는 소녀", "가람", "희찬", 10000 );
		book[2] = new Book("시간을 달리는 소녀", "가람");
		
		
		book[1].print();
		System.out.println(book[1].toString());
//		book[1].getPrice()
	}
}
