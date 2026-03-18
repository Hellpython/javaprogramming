package staticex.book;

public class Book {

		private static int count = 0;

	
		// 책 제목, 저자, 가격

		private String title;
		private String author;
		private int price;
		
		private boolean outOfPrint;
		
		// 생성자 - 모든 속성을 초기화하는
		
		public Book(String title, String author, int price, boolean outOfPrint)
		{
			this.title = title;
			this.author = author;
			this.price = price;
			this.outOfPrint = outOfPrint;
			
			count = count + 1;
		}
		
		// 게텨, getter
		
//		public String getTitle()
//		{
//			return this.title;
//		}
//		public String getAuthor()
//		{
//			return this.author;
//		}
//		public int getPrice()
//		{
//			return this.price;
//		}
	//	
//		public boolean isOutOfPrint()
//		{
//			return this.outOfPrint;
//		}
		
		// 세터, setter
		
//		void setTitle(String title)
//		{
//			this.title = title;
//		}
//		void setAuthor(String author)
//		{
//			this.author = author;
//		}
		public void setPrice(int price)
		{
			this.price = price;
		}
		
		public void setOutOfPrint(boolean outOfPrint)
		{
			this.outOfPrint = outOfPrint;
			this.price = 0;
		}
		
		public void print()
		{
			System.out.println("제목: " + this.title);
			System.out.println("저자: " + this.author);
			
			if (this.outOfPrint)
			{
				System.out.println("절판됨");
			} else
			{
				System.out.println("가격: " + this.price);
			}

		}
		public static void printBookCount()
		{
			System.out.println("책의 개수는 " + count + " 입니다.");
		}
	
}
