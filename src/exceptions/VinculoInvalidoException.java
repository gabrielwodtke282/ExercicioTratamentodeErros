package exceptions;

public class VinculoInvalidoException extends Exception{
    private static final long serialVersionUID = 2L;

    public VinculoInvalidoException(String msg){
        super(msg);
    }
}
