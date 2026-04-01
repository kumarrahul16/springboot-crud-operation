package jsp.springboot.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jsp.springboot.dto.ResponseStructure;
import jsp.springboot.entity.Book;
import jsp.springboot.service.BookService;


@RestController
@RequestMapping("/library/book")
public class BookController {

	
	
	@Autowired
	private BookService bookService;
	

	
	
	// 1. Save A Single Record
	@PostMapping
	public ResponseEntity<ResponseStructure<Book>>saveBook(@RequestBody Book book){
		return bookService.saveBook(book);
	
	}
	
	// 2. Save Multiple Record
	@PostMapping("/all")
	public ResponseEntity<ResponseStructure <List<Book>>>saveAllBook(@RequestBody List<Book> books){
		return bookService.saveAllBook(books);
	}
	
	// 3. Get All Record
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Book>>>getAllBook(){
		return bookService.getAllBook();

	}
	
	// 4. Get Record By Id
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Book>> findId(@PathVariable Integer id) {
	    return bookService.findId(id);
	}
	
	// 5. Update a Record Based On Id
	@PutMapping
	public ResponseEntity<ResponseStructure<Book>>update(@RequestBody Book book){
		return bookService.update(book);
		
	}
	
	// 6. Delete a Particular Record
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<Book>>delete(@PathVariable Integer id){
		return bookService.delete(id);
	}
	
	
	
	
	// ===========+===== CUSTOM METHOD  -------------
	// 1. Fetch All The records based on The Title
	@GetMapping("/title/{title}")
	public ResponseEntity<ResponseStructure<List<Book>>>fetchTitle(@PathVariable String title){
		return bookService.findByTitle(title);
		
	}
	
	// 2. Fetch All The records based on The Title And Genre
	@GetMapping("/{title}/{genre}")
	public ResponseEntity<ResponseStructure<List<Book>>>fetchTitleAndGenre(@PathVariable String title,@PathVariable String genre){
		return bookService.fetchTitleAndGenre(title, genre);
		
	}
	
	
	//3. Fetch All The records based on The Price GreaterThan
	@GetMapping("/price/gre/{price}")
	public ResponseEntity<ResponseStructure<List<Book>>>fetchPrice(@PathVariable Double price){
		return bookService.fetchPrice(price);

		
	}

	// 4. Fetch All The records based on The Price Between specific Range
	@GetMapping("/between/{stPrice}/{endPrice}")
	public ResponseEntity<ResponseStructure<List<Book>>>fetchPriceBetween(@PathVariable Double stPrice,@PathVariable Double endPrice){
		return bookService.fetchPriceBetween(stPrice, endPrice);
		
	}
	
	// 5. Fetch All The records based on The AVALIBILITY
	@GetMapping("/avi")
	public ResponseEntity<ResponseStructure<List<Book>>>fetchByAvailablility(){
		return bookService.fetchByAvailablility();
		
	}
	
	
	//6. Fetch All The records based on The Year
	@GetMapping("/year/{year}")
	public ResponseEntity<ResponseStructure<List<Book>>>fetchByYear(@PathVariable Integer year){
		return bookService.fetchByYear(year);	
	}
	
	// 7. Fetch All The records based on The GENRE
	@GetMapping("/genre/{genre}")
	public ResponseEntity<ResponseStructure<List<Book>>>fetchByGenre(@PathVariable String genre){
		return bookService.fetchByGenre(genre);

		
	}
	

	
	@GetMapping("/pageNumber/{pageNumber}/{pageSize}")
    public ResponseEntity<ResponseStructure<Page<Book>>> getBookByPaginations(
            @PathVariable int pageNumber, @PathVariable int pageSize) {
        return bookService.getBookByPagination(pageNumber, pageSize);
    }
	
	
	
	
	
	
	   @GetMapping("/sort/{field}")
	    public ResponseEntity<ResponseStructure<List<Book>>> getBookBySorting(@PathVariable String field){
	        return bookService.getBookBySorting(field);
	    }
	    
	    @GetMapping("/paginationandsorting/pageNumber/{pageNumber}/pageSize/{pageSize}")
	    public  ResponseEntity<ResponseStructure<Page<Book>>> getBookByPaginationAndSorting(@PathVariable int pageNumber, @PathVariable int pageSize, @PathVariable String field){
	    	return bookService.getBookByPaginationAndSorting(pageNumber, pageSize, field);
	    }
	
	
	
	
	
	

	
	


}
