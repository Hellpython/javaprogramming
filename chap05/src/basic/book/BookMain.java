package basic.book;

public class BookMain {

	public static void main(String[] args) {
		
		Book java = new Book("자바프로그래밍", "한밭출판사", 30000);
		java.print();
		Book stat = new Book("확률과통계");
		stat.print();
	}

}
