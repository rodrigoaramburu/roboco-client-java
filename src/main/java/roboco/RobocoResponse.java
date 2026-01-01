package roboco;

public class RobocoResponse {

    private ResponseStatus status;
    private String code;
    private String message;

    public enum ResponseStatus {
        SUCCESS, ERROR
    }

    public RobocoResponse(){

    }

    public RobocoResponse(ResponseStatus status, String code, String message) {
        this.status = status;
        this.code = code;
        this.message = message;
    }

    public ResponseStatus getStatus() {
        return status;
    }

    public void setStatus(ResponseStatus status) {
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    
    
}
