package collection_basic;

import java.util.List;

import com.mmcoe.dao.BookDao;
import com.mmcoe.dao.BookDaoCollectionImpl;
import com.mmcoe.pojo.Book;
import com.mmcoe.service.BookNotFoundException;
import com.mmcoe.service.BookService;
import com.mmcoe.service.BookServiceImpl;

public class TestBookService {

	public static void main(String[] args) {
		BookDao dao = new BookDaoCollectionImpl();
		BookService service = new BookServiceImpl(dao);
		
		service.save(new Book(101,"The AlChemist","Paulo Coelho",250));
		service.save(new Book(102,"Metamorphasis","Frank Kafka",210));
		service.save(new Book(103,"C Programming","Esha Sonawane",150));
		
		for(Book b:service.list())
		{
			System.out.println(b);
		}
		
		try {
			System.out.println(service.find(102));
		}catch(BookNotFoundException e)
		{
			e.printStackTrace();
		}
		
		for(Book b:service.findByPrice(200, 300));
		
		try {
			System.out.println(service.delete(101));
		} catch (BookNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		service.listOrderByTitle().forEach(System.out::println);
			
	}
	
}
