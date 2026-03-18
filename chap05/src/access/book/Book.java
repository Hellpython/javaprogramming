package access.book;

public class Book {
	
	// 책 제목, 저자, 가격
	
	private String title;
	private String author;
	private int price;
	
	private boolean outOfPrint;
	
	// 게텨, getter
	
	public String getTitle()
	{
		return this.title;
	}
	public String getAuthor()
	{
		return this.author;
	}
	public int getPrice()
	{
		return this.price;
	}
	
	public boolean isOutOfPrint()
	{
		return this.outOfPrint;
	}
	
	// 세터, setter
	
	void setTitle(String title)
	{
		this.title = title;
	}
	void setAuthor(String author)
	{
		this.author = author;
	}
	void setPrice(int price)
	{
		this.price = price;
	}
	
	void setOutOfPrint(boolean outOfPrint)
	{
		this.outOfPrint = outOfPrint;
	}

	
}
