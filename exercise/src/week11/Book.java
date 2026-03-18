package week11;

public class Book {
	
	private String title;
	private String author;
	private String publisher;
	private String category;
	private int price;
	
	private boolean outOfPrint;

	private final String ISBN;
	
	private int totalbooks;
	
	public int getTotalBooks() 
	{
		return totalbooks;
	}
	
	public Book(String title, String author, String publisher, String category, int price)
	{
		this.ISBN = "";
		this.title = title;
		this.author = author;
		this.publisher = publisher;
		this.price = price;
		this.category = category;
	}

	public Book(String title, String author, String publisher, int price)
	{
		this.title = title;
		this.author = author;
		this.publisher = publisher;
		this.price = price;
		this.category = "일반";
		this.ISBN = "미등록";
		
		totalbooks = totalbooks + 1;
	}
	public Book(String title, String author)
	{
		this.ISBN = "";
		this.title = title;
		this.author = author;
		this.publisher = "미정";
		this.price = 10000;
	}
	public String getTitle()
	{
		return this.title;
	}
	public String getAuthor()
	{
		return this.author;
	}
	public String getPublisher()
	{
		return this.publisher;
	}
	public String getCategory()
	{
		return this.category;
	}
	public int getPrice()
	{
		return this.price;
	}
	
	public void setPrice(int price)
	{
		this.price = price;
	}
	
	public void print()
	{
		System.out.println(this.title);
		System.out.println(this.author);
		System.out.println(this.publisher);
		System.out.println(this.category);
		System.out.println(this.price);
	}
	@Override
	public String toString()
	{
		return "Book(제목[" + title + "],저자[" + author + "],출판사[" + publisher + "],카테고리[" + category + "],가격[" + price + "])";
	}
}
