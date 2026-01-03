package com.library;

 class Book {
	private String title;
	private int bookId;
	private int availableCopies;
	
	public Book( String title, int bookId, int availableCopies ) {
		this.title=title;
		this.bookId=bookId;
		this.availableCopies=availableCopies;
		
	}
	public String getTitle() {
		return title;
	}
	public int getbookId() {
		return bookId;
	}
	public int getavailableCopies() {
		return availableCopies;
	}
	
    public void borrowBook() {
		if(availableCopies > 0) {
			availableCopies--;
			System.out.println(" Book copies are available ");
		}
		else {
			System.out.println("sorry, no book copies are available");
		}
	}
    public void returnBook() {
    	availableCopies++;
    	System.out.println(" Book returned successfully");
    }

}
