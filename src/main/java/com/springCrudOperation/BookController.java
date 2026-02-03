package com.springCrudOperation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/")
public class BookController {
	@Autowired
	private BookRepository bookRepository;

	
	@PostMapping
	public ResponseEntity<ResponseStructure<Book>> saveData(@RequestBody Book book){
		ResponseStructure<Book> response = new ResponseStructure<>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Data Saved");
		response.setData(bookRepository.save(book));
		return new ResponseEntity<ResponseStructure<Book>>(response,HttpStatus.CREATED);
	}
	@PostMapping("/bulk")
	public ResponseEntity<ResponseStructure<List<Book>>> saveMultipleData(@RequestBody List<Book> books) {
	    ResponseStructure<List<Book>> response = new ResponseStructure<>();
	    response.setStatusCode(HttpStatus.CREATED.value());
	    response.setMessage("Multiple Books Saved");
	    response.setData(bookRepository.saveAll(books));
	    return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.FOUND);
	}

	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Book>>> getAllData(){
		ResponseStructure<List<Book>> response = new ResponseStructure<>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Data Found");
		response.setData(bookRepository.findAll());
		return new ResponseEntity<ResponseStructure<List<Book>>>(response,HttpStatus.FOUND);
	}
	
	@GetMapping("{id}")
	public ResponseEntity<ResponseStructure<Book>> getDataById(@PathVariable int id){
		Optional<Book> opt = bookRepository.findById(id);
		ResponseStructure<Book> response = new ResponseStructure<>();
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("Data Found");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Book>>(response, HttpStatus.FOUND);
		}else {
			throw new IdNotFoundException("The data related to the "+id+" does not exist");
		}
	}
	
	@DeleteMapping(""
			+ ""
			+ "={id}")
	public ResponseEntity<ResponseStructure<String>> deleteData(@PathVariable int id){
		Optional<Book> opt = bookRepository.findById(id);
		ResponseStructure<String> response = new ResponseStructure<>();
		if(opt.isPresent()) {
			bookRepository.delete(opt.get());
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Data Deleted");
			response.setData("Successful");
			return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.OK);
		}else {
			throw new IdNotFoundException("The data related to the "+id+" does not exist");
		}
	}
	
	
	@PutMapping
	public ResponseEntity<ResponseStructure<Book>> updateData(@RequestBody Book book){
		ResponseStructure<Book> response = new ResponseStructure<>();
		if(book.getId()==null) {
			response.setStatusCode(HttpStatus.NOT_ACCEPTABLE.value());
			response.setMessage("Id is not present");
//			response.setData("Data isnot updated");
			return new ResponseEntity<ResponseStructure<Book>>(response, HttpStatus.NOT_FOUND);
		}
		
		Optional<Book> opt = bookRepository.findById(book.getId());
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.FOUND.value());
			response.setMessage("Data is updated");
			response.setData(bookRepository.save(book));
			
			return new ResponseEntity<ResponseStructure<Book>>(response, HttpStatus.NOT_FOUND);
		}else {
			throw new IdNotFoundException("The data related to the "+book.getId()+" does not exist");		}
	}
	
	
	@PostMapping("/book")
	public String saveBook(@RequestBody Book book) {
		bookRepository.save(book);
		return "Book Data is Saved";
	}

	// adding multiple record
	@PostMapping("/book/all")
	public String saveAllBooks(@RequestBody List<Book> books) {
		bookRepository.saveAll(books);
		return "Book Data is Saved";
	}
	//Retrival of data
	@GetMapping("/book")
	public List<Book> getAllBooks(){
		return bookRepository.findAll();
	}
	
	@GetMapping("/book/{id}")
	public Book getBookById(@PathVariable Integer id) {
		Optional<Book> opt = bookRepository.findById(id);
		if(opt.isPresent()) {
			return opt.get();
		}else {
			return null;
		}
	}
	
	@PutMapping("/book")
	public String updateBook(@RequestBody Book book) {
		if(book.getId()==null) {
			return "Id Must be present to update the record";
		}
		
		Optional<Book> opt = bookRepository.findById(book.getId());
		if(opt.isPresent()) {
			bookRepository.save(book);
			return "Book Updated";
		}else {
			return "Id not available in the DB";
		}
	}
	
	@DeleteMapping("book/{id}")
	public String deleteBook(@PathVariable Integer id) {
		Optional<Book> opt = bookRepository.findById(id);
		if(opt.isPresent()) {
			bookRepository.delete(opt.get());
			return "Book Deleted";
		}else {
			return "Id not available in the DB";
		}
	}
}
