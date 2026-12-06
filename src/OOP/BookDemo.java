package OOP;

public class BookDemo {

	public static void main(String[] args) {
		
		Book book = new Book(20, "English", 100);
		book.Book_Details();

	}

}
class Book
{
	int bookId;
	String bookName;
	int bookPrice;
	
	public Book(int Id, String Name, int Price)
	{
	
		this.bookId=Id;
		this.bookName=Name;
		this.bookPrice=Price;
		
	}
	
	public void Book_Details()
	{
		System.out.println("The Book Id is: "+bookId);
		System.out.println("The Book name is: "+bookName);
		System.out.println("The Price of Book is: "+bookPrice);
	}
}