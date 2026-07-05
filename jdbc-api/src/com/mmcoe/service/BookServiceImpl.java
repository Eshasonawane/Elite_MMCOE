package com.mmcoe.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

import com.mmcoe.dao.BookDao;
import com.mmcoe.pojo.Book;

public class BookServiceImpl implements BookService {

	private BookDao dao;
	
	
	//Dependency Ijection
	public BookServiceImpl(BookDao dao) {//constructorinjection
		this.dao=dao;
	}
//	public void setService(BookDao dao)//setter injection
//	{
//		this.dao=dao;
//	}
	@Override
	public boolean save(Book b) {
		
		return dao.save(b);
	}

	@Override
	public Book find(int isbn) throws BookNotFoundException {
	
		Book b = dao.list().stream().filter(f->f.getIsbn()==isbn).findFirst().orElse(null);
	
		if(b==null)
		{
			throw new BookNotFoundException("Book not found with ISBN:"+isbn);
		}
		return b;
	}

	@Override
	public List<Book> list() {
		return dao.list();
	}

	@Override
	public boolean delete(int isbn)throws BookNotFoundException {
		if(dao.delete(isbn))
			return true;
		else
			throw new BookNotFoundException("Book not found with ISBN:"+isbn);
	}

	@Override
	public List<Book> findByPrice(double min, double max) {
		return dao.findByPrice(min, max);
	}
	
	
	@Override
	public List<Book> listOrderByTitle() {
		
		
		Comparator<Book> titleComp= (b1,b2)->b1.getTitle().compareTo(b2.getTitle());
		List<Book> list=dao.list();
//		list.sort(titleComp);
//		return list;
		TreeSet<Book> listBookOrder = new TreeSet<Book>(titleComp);
		listBookOrder.addAll(list);
		
		List<Book> sortedBytitle=new ArrayList<Book>(listBookOrder);
		return sortedBytitle;
		
		
	}

}
