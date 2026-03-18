package staticex.book;

public class Main {

	public static void main(String[] args) {
		
		Book book = new Book("돈의 속성", "김승호", 16020, false);
		book.print();
		book.printBookCount();
		Book book2 = new Book("돈의 속성2", "김승호", 16020, false);
		book2.print();	
		book2.printBookCount();

		Book book3 = new Book("돈의 속성3", "김승호", 16020, false);
		book3.print();
		book3.printBookCount();

		Book.printBookCount();
			
//		book.setOutOfPrint(true);
//		book.print();
		
	}

}
