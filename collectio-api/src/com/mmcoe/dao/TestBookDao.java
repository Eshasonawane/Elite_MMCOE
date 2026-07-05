package com.mmcoe.dao;

import java.util.List;

import com.mmcoe.pojo.Book;

public class TestBookDao {

	public static void main(String[] args) {
		Book b1 = new Book(101,"Moon Book","Esha",500);
		Book b2 = new Book(102,"Jungle Book","Esha",100);
		Book b3 = new Book(103,"Moon Book","Esha",400);
		Book b4 = new Book(104,"Moon Book","Esha",5000);
		 BookDaoCollectionImpl bk = new BookDaoCollectionImpl();
		 
		 bk.save(b1);
		 bk.save(b2);
		 bk.save(b3);
		 bk.save(b4);
		 
		 System.out.println(bk.find(103));
		 
		 bk.delete(101);
		 
		 System.out.println(bk.findByPrice(100, 500));
	}
}
