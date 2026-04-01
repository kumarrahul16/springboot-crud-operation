package jsp.springboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import jsp.springboot.dao.BookDao;
import jsp.springboot.dto.ResponseStructure;
import jsp.springboot.entity.Book;
import jsp.springboot.exception.IdNotFoundException;
import jsp.springboot.exception.NoRecordAvailableException;

@Service
public class BookService {

    @Autowired
    private BookDao bookDao;
    
    
	// 1. Save A Single Record
    public ResponseEntity<ResponseStructure<Book>> saveBook(Book book) {
        ResponseStructure<Book> res = new ResponseStructure<>();
        res.setStatusCode(201);
        res.setMessage("Saved");
        res.setData(bookDao.saveBook(book));
        return new ResponseEntity<>(res, HttpStatus.CREATED);
    }
    
	// 2. Save Multi Record
    public ResponseEntity<ResponseStructure<List<Book>>>saveAllBook(List<Book>books){
    	ResponseStructure<List<Book>>res=new ResponseStructure<List<Book>>();
		List<Book> b=bookDao.saveAllBook(books);
		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("Saved");
		res.setData(b);
		return new ResponseEntity<ResponseStructure<List<Book>>>(res,HttpStatus.CREATED);
    }
    
	// 3. Get All Record
    public ResponseEntity<ResponseStructure<List<Book>>>getAllBook(){
    	ResponseStructure<List<Book>>res=new ResponseStructure<List<Book>>();
		List<Book> b=bookDao.getAllBook();
		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("Saved");
		res.setData(b);
		return new ResponseEntity<ResponseStructure<List<Book>>>(res,HttpStatus.CREATED);
    }
    
 // 4. Get All Record Based On Id
    public ResponseEntity<ResponseStructure<Book>>findId(Integer id){
		ResponseStructure<Book>res=new ResponseStructure<Book>();
		Optional<Book>opt=bookDao.findId(id);

		if(opt.isPresent()) {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Saved");
			res.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Book>>(res,HttpStatus.FOUND);
		}
		else
			throw new IdNotFoundException("id not exist");
    
    } 
    
    // 5. Update  Record Based On Id
    public ResponseEntity<ResponseStructure<Book>>update(Book book){
		ResponseStructure<Book>res=new ResponseStructure<Book>();
		if(book.getId()==null) {
	        res.setStatusCode(HttpStatus.OK.value());
	        res.setMessage("Id must be Passed To update the record");
	        res.setData(book);
	        return new ResponseEntity<ResponseStructure<Book>>(res,HttpStatus.FAILED_DEPENDENCY);
		}
		Optional<Book>opt=bookDao.update(book.getId());
		if(opt.isPresent()) {
			bookDao.save(book);
	        res.setStatusCode(HttpStatus.CREATED.value());
	        res.setMessage("Saved");
	        res.setData(book);
	        return new ResponseEntity<ResponseStructure<Book>>(res,HttpStatus.OK);
		}
		throw new IdNotFoundException("Id must be passed");
    
    } 
    
    // 5. Delete  Record Based On Id
	public ResponseEntity<ResponseStructure<Book>>delete(@PathVariable Integer id){
		ResponseStructure<Book> res=new ResponseStructure<Book>();
		Optional<Book>c=bookDao.findById(id);
		if(c.isPresent()) {
			bookDao.deleteById(id);
			 res.setStatusCode(HttpStatus.CREATED.value());
		      res.setMessage("record deleted");
		     res.setData(c.get());
		     return new ResponseEntity<ResponseStructure<Book>>(res,HttpStatus.OK);
			
		}
		else {

			throw new IdNotFoundException("not id present");
		}
    
	} 
	
	
    
    // ===========CUSTOM METHOD.......
	// 1. Fetch All The records based on The Title
    public ResponseEntity<ResponseStructure<List<Book>>> findByTitle(String title){
	  ResponseStructure<List<Book>>res=new ResponseStructure<List<Book>>();
	  List<Book>opt=bookDao.findByTitle(title);

	  if(!opt.isEmpty()) {
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Saved");
		res.setData(opt);
		return new ResponseEntity<ResponseStructure<List<Book>>>(res,HttpStatus.FOUND);
	  }
	  else
		throw new NoRecordAvailableException("Record not exist");
   }
    
	// 2. Fetch All The records based on The Title And Genre
    public ResponseEntity<ResponseStructure<List<Book>>>fetchTitleAndGenre(String title,String genre){
		ResponseStructure<List<Book>>res=new ResponseStructure<List<Book>>();
		List<Book>opt=bookDao.findByTitleAndGenre(title,genre);

		if(!opt.isEmpty()) {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Saved");
			res.setData(opt);
			return new ResponseEntity<ResponseStructure<List<Book>>>(res,HttpStatus.FOUND);
		}
		else
			throw new NoRecordAvailableException("Record not exist");
    }
    
    
  //3. Fetch All The records based on The Price GreaterThan
		public ResponseEntity<ResponseStructure<List<Book>>>fetchPrice(Double price){
			ResponseStructure<List<Book>>res=new ResponseStructure<List<Book>>();
			List<Book>opt=bookDao.findByPriceGreaterThan(price);

			if(!opt.isEmpty()) {
				res.setStatusCode(HttpStatus.OK.value());
				res.setMessage("Found");
				res.setData(opt);
				return new ResponseEntity<>(res,HttpStatus.FOUND);
			}
			else
				throw new NoRecordAvailableException("Record not exist");
			
		}
		
		// 4. Fetch All The records based on The Price Between specific Range
		public ResponseEntity<ResponseStructure<List<Book>>>fetchPriceBetween(Double stPrice,Double endPrice){
			ResponseStructure<List<Book>>res=new ResponseStructure<List<Book>>();
			List<Book>opt=bookDao.findByPriceBetween(stPrice,endPrice);

			if(!opt.isEmpty()) {
				res.setStatusCode(HttpStatus.OK.value());
				res.setMessage("Found");
				res.setData(opt);
				return new ResponseEntity<>(res,HttpStatus.FOUND);
			}
			else
				throw new NoRecordAvailableException("Record not exist");
			
		}
		

		// 5. Fetch All The records based on The AVALIBILITY
		public ResponseEntity<ResponseStructure<List<Book>>>fetchByAvailablility(){
			ResponseStructure<List<Book>>res=new ResponseStructure<List<Book>>();
			List<Book>opt=bookDao.getBookByAvailablility();

			if(!opt.isEmpty()) {
				res.setStatusCode(HttpStatus.OK.value());
				res.setMessage("Saved");
				res.setData(opt);
				return new ResponseEntity<ResponseStructure<List<Book>>>(res,HttpStatus.FOUND);
			}
			else
				throw new NoRecordAvailableException("Record not exist");
			
		}
		
		//6. Fetch All The records based on The Year
		public ResponseEntity<ResponseStructure<List<Book>>>fetchByYear( Integer year){
			ResponseStructure<List<Book>>res=new ResponseStructure<List<Book>>();
			List<Book>opt=bookDao.getByPublishedYear(year);

			if(!opt.isEmpty()) {
				res.setStatusCode(HttpStatus.OK.value());
				res.setMessage("Saved");
				res.setData(opt);
				return new ResponseEntity<ResponseStructure<List<Book>>>(res,HttpStatus.FOUND);
			}
			else
				throw new NoRecordAvailableException("Record not exist");
			
		}
		
		//7. Fetch All The records based on The Genre
		public ResponseEntity<ResponseStructure<List<Book>>>fetchByGenre(String genre){
			ResponseStructure<List<Book>>res=new ResponseStructure<List<Book>>();
			List<Book>opt=bookDao.getBookByGenre(genre);

			if(!opt.isEmpty()) {
				res.setStatusCode(HttpStatus.OK.value());
				res.setMessage("Saved");
				res.setData(opt);
				return new ResponseEntity<ResponseStructure<List<Book>>>(res,HttpStatus.FOUND);
			}
			else
				throw new NoRecordAvailableException("Record not exist");
			
		}
		

        public ResponseEntity<ResponseStructure<Page<Book>>> getBookByPagination(
                int pageNumber, int pageSize) {

            ResponseStructure<Page<Book>> response = new ResponseStructure<>();
            Page<Book> pages = bookDao.getBookByPagination(pageNumber, pageSize);

            response.setStatusCode(HttpStatus.OK.value());
            response.setMessage("Page " + pageNumber + " retrieved successfully");
            response.setData(pages);

            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        
        
        
        
        
        
        //Sorting
        public ResponseEntity<ResponseStructure<List<Book>>> getBookBySorting(String field) {
            List<Book> books = bookDao.getBookBySorting(field); 

            ResponseStructure<List<Book>> response = new ResponseStructure<>();
            response.setStatusCode(HttpStatus.OK.value());
            response.setMessage("Books sorted successfully by " + field);
            response.setData(books);

            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        
        //Sorting and Pagination
        public ResponseEntity<ResponseStructure<Page<Book>>> getBookByPaginationAndSorting(int pageNumber, int pageSize, String field){
        	   ResponseStructure<Page<Book>> response = new ResponseStructure<>();
        	   Page<Book> pages = bookDao.getBookByPaginationAndSorting(pageNumber, pageSize, field);
        	   response.setStatusCode(HttpStatus.OK.value());
        	   response.setMessage(field);
        	   response.setData(pages);
        	   return new ResponseEntity<>(response, HttpStatus.OK);
        }
        
        
    
    
    
    
    
    
    
    
    
    
    
    
}
