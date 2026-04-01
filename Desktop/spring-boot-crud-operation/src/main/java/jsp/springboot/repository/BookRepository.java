package jsp.springboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import jsp.springboot.entity.Book;

public interface BookRepository extends JpaRepository<Book,Integer>{
	
	List<Book>findByTitle(String title);
	List<Book>findByTitleAndGenre(String title,String genre);
	List<Book>findByPriceGreaterThan(Double price);
	List<Book>findByPriceBetween(Double stPrice,Double endPrice);
	
	
	
	
	@Query("select b from Book b where b.availablility=true")
	List<Book>getBookByAvailablility();
	
	@Query("select b from Book b where b.publishedYear=?1")
	List<Book>getByPublishedYear(Integer year);
	
	@Query("select b from Book b where b.genre=:genre")
	List<Book>getBookByGenre(String genre);

}
