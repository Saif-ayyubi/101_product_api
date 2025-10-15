package in.ashokit.exception;

//CUSTOM EXCEPTION
public class NoProductsFoundException extends RuntimeException{

    public NoProductsFoundException(){

    }

    public NoProductsFoundException(String msg){
        super(msg);

    }
}
