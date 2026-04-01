package jsp.springboot.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import jsp.springboot.entity.Book;
import jsp.springboot.exception.NoRecordAvailableException;
import jsp.springboot.repository.BookRepository;

@Repository
public class BookDao {

    @Autowired
    private BookRepository bookRepository;
    
    

    public Book saveBook(Book book) {
        return bookRepository.save(book);
    }
    
    public List<Book>saveAllBook(List<Book>books){
    	return bookRepository.saveAll(books);
    }
    
    public List<Book>getAllBook(){
    	return bookRepository.findAll();
    }
    
    public Optional<Book> findId(Integer id) {
    	return bookRepository.findById(id);
    }
    
    
    
    public Optional<Book> update(Integer id) {
            return bookRepository.findById(id);
    }

    public Book save(Book book) {
            return bookRepository.save(book); 
    }
    
    
  
    public Optional<Book> findById(Integer id) {
        return bookRepository.findById(id);
    }

    public void deleteById(Integer id) {
        bookRepository.deleteById(id);
    }


    // ++++++CUSTOM METHOD____+++++
  
    public List<Book> findByTitle(String title){
    	return bookRepository.findByTitle(title);
    }
    
    public List<Book>findByTitleAndGenre(String title,String genre){
    	return bookRepository.findByTitleAndGenre(title, genre);
    }
    
    public List<Book>findByPriceGreaterThan(Double price){
    	return bookRepository.findByPriceGreaterThan(price);
    }
    
    public List<Book>findByPriceBetween(Double stPrice,Double endPrice){
    	return bookRepository.findByPriceBetween(stPrice, endPrice);
    }
	
    
	@Query("select b from Book b where b.availablility=true")
	public List<Book>getBookByAvailablility(){
		return bookRepository.getBookByAvailablility();
	}
	
	@Query("select b from Book b where b.publishedYear=?1")
	public List<Book>getByPublishedYear(Integer year){
		return bookRepository.getByPublishedYear(year);
	}
	
	@Query("select b from Book b where b.genre=:genre")
	public List<Book>getBookByGenre(String genre){
		return bookRepository.getBookByGenre(genre);
	}
    
	


	
	// +++++++Pagination----------
    public Page<Book> getBookByPagination(int pageNumber, int pageSize) {
        Page<Book> pages = bookRepository.findAll(PageRequest.of(pageNumber, pageSize));
        if (pages.hasContent()) {
            return pages;
        }
        throw new NoRecordAvailableException("No books available for page number " + pageNumber);
    }
    
    
       
    //Sorting
    public List<Book> getBookBySorting(String field) {
        List<Book> books = bookRepository.findAll(Sort.by(field).ascending());
        if (books.isEmpty()) {
            throw new NoRecordAvailableException("No books available for sorting by field: " + field);
        }
        return books;
    }

    //Pagination And Sorting
    public Page<Book> getBookByPaginationAndSorting(int pageNumber, int pageSize, String field) {
        Page<Book> pages = bookRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field).descending()));
        if (pages.hasContent()) {
            return pages;
        }
        throw new NoRecordAvailableException("No books available for page number " + pageNumber + " sorted by field: " + field);
    }
    
    
    
    
    
    
    
    
    
    
    
	
	
    
}
