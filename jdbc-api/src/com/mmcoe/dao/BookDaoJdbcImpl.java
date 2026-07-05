package com.mmcoe.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.mmcoe.pojo.Book;
import jdbc_pro.JdbcFactory;
public class BookDaoJdbcImpl implements BookDao{

	@Override
	public boolean save(Book b) {
		String sql="insert into books values(?,?,?,?)";
		
		try {
			Connection conn=JdbcFactory.getConnection();
			PreparedStatement pre=conn.prepareStatement(sql);
			pre.setInt(1,b.getIsbn());
			pre.setString(2, b.getTitle());
			pre.setString(3, b.getAuthor());
			pre.setDouble(4, b.getPrice());
			pre.executeUpdate();
			return true;
		} catch (SQLException e) {
			
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
		
		
		
	}

	@Override
	public Optional<Book> find(int isbn) {

	    String sql = "SELECT * FROM books WHERE isbn = " + isbn;

	    try {
	        Connection conn = JdbcFactory.getConnection();
	        ResultSet rs = conn.createStatement().executeQuery(sql);

	        if (rs.next()) {

	            Book b = new Book();   
	            b.setIsbn(rs.getInt(1));
	            b.setTitle(rs.getString(2));
	            b.setAuthor(rs.getString(3));
	            b.setPrice(rs.getDouble(4));

	            return Optional.of(b);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return Optional.empty();
	}

	@Override
	public List<Book> list() {
		String sql="Select * from books";
		List<Book> b=new ArrayList<Book>();
		try {
			Connection conn=JdbcFactory.getConnection();
			
			ResultSet rs=conn.createStatement().executeQuery(sql);
			
			while(rs.next())
			{
				Book bk=new Book();
				
				bk.setIsbn(rs.getInt(1));
				bk.setTitle(rs.getString(2));
				bk.setAuthor(rs.getString(3));
				bk.setPrice(rs.getDouble(4));
				
				b.add(bk);
				
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
		}
		return b;
	}

	@Override
	public boolean delete(int isbn) {
		String sql="Delete from books where isbn="+isbn;

		   
		    try {
		        Connection conn = JdbcFactory.getConnection();

		        Statement stmt = conn.createStatement();

		        stmt.executeUpdate(sql);

		        return true;

		    } catch (SQLException e) {
		        e.printStackTrace();
		    }

		    return false;
		}
		
		
	

	@Override
	public List<Book> findByPrice(double min, double max) {
		String sql="Select * from books where price between ? and ?";
		List<Book> books=new ArrayList<Book>();
		try {
			Connection conn=JdbcFactory.getConnection();
			PreparedStatement stmt=conn.prepareStatement(sql);
			stmt.setDouble(1, min);
			stmt.setDouble(2, max);
			
			ResultSet rs=stmt.executeQuery();
			
			while(rs.next())
			{
				Book bk=new Book();
				
				bk.setIsbn(rs.getInt(1));
				bk.setTitle(rs.getString(2));
				bk.setAuthor(rs.getString(3));
				bk.setPrice(rs.getInt(4));
				
				books.add(bk);
				
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
		}
		return books;
		
	}

}
