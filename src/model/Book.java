package model;

public class Book {

	private int id;
	private String title;
	private String autor;
	private int yearPub;
	
	

	public Book(String title, String autor, int yearPub) {
		super();
		this.title = title;
		this.autor = autor;
		this.yearPub = yearPub;
	}

	public Book(int id, String title, String autor, int yearPub) {
		super();
		this.id = id;
		this.title = title;
		this.autor = autor;
		this.yearPub = yearPub;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public int getYearPub() {
		return yearPub;
	}

	public void setYearPub(int yearPub) {
		this.yearPub = yearPub;
	}

	@Override
	public String toString() {
		return "Book [id=" + id + ", title=" + title + ", autor=" + autor + ", yearPub=" + yearPub + "]";
	}
	
	
	
	
	
	
}
