package com.mmcoe.dao;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Vector;

import com.mmcoe.pojo.Book;

public class BookDaoCollectionImpl implements BookDao {

	
	 
	Book b = new Book();
	private List<Book> books;
	public BookDaoCollectionImpl() {
		books=new Vector<Book>();
	}
	@Override
	public boolean save(Book b) {
     	books.add(b);
		return true;
	}

	@Override
	public Optional<Book> find(int isbn) {
		
//		return books.stream().filter(b->b.getIsbn()==isbn).findFirst().orElse(null);
		
		for(Book b:books )
		{
			if(b.getIsbn()==isbn)
			{
				System.out.println("found book");
				return Optional.of(b);
			}
		}
		return Optional.empty();
	}

	@Override
	public List<Book> list() {
		
		return books;
	}

	@Override
	public boolean delete(int isbn) {
		
		return books.removeIf(b->b.getIsbn()==isbn);
//		for(Book b:books)
//		{
//			if(b.getIsbn()==isbn)
//			{
//				books.remove(b);
//				System.out.println("book deleted successfully");
//				return true;
//			}
//		}
//		return false;
	}
	@Override
	public List<Book> findByPrice(double min, double max) {
		
//		return books.stream().filter(p->p.getPrice()>=min && p.getPrice()<=max).toList();
		List<Book> bkList= new ArrayList<Book>();
		for(Book b:books)
		{
			if(b.getPrice()>=min && b.getPrice()<=max)
			{
				bkList.add(b);
			}
		}
		
		return bkList;
	}

}
