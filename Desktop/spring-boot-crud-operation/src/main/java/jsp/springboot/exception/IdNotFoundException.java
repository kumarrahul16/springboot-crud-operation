package jsp.springboot.exception;

public class IdNotFoundException extends RuntimeException{
	public IdNotFoundException (String msg) {
		super(msg);
	}

}
