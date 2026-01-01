package roboco.exception;

public class RobocoClientException extends RuntimeException {

    private String code;

    public RobocoClientException(String message, String code){
        super(message);
        this.code = code;
    }

    public String getCode(){
        return this.code;
    }

}
