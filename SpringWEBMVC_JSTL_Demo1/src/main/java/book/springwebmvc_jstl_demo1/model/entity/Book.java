package book.springwebmvc_jstl_demo1.model.entity;

import java.util.Date;

public class Book {
    private Integer isbn;
    private String bookName;
    private String author;
    private String publisher;
    private Date publishDate;
    private Double price;

    public Book() {
    }

    public Book(String author, String bookName, Integer isbn, Double price, Date publishDate, String publisher) {
        this.author = author;
        this.bookName = bookName;
        this.isbn = isbn;
        this.price = price;
        this.publishDate = publishDate;
        this.publisher = publisher;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public Integer getIsbn() {
        return isbn;
    }

    public void setIsbn(Integer isbn) {
        this.isbn = isbn;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Date getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(Date publishDate) {
        this.publishDate = publishDate;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
}
