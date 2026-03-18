package access.book2;

public class Main {

	public static void main(String[] args) {
		
		Book book = new Book("돈의 속성", "김승호", 16020, false);
		book.print();		
			
		book.setOutOfPrint(true);
		book.print();
		
	}

}
