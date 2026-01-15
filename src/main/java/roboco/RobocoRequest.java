package roboco;

public class RobocoRequest {

    private String command;
    private String value = "";

    public RobocoRequest(String command) {
        this(command, "");
    }

    public RobocoRequest(String command, String value) {
        this.command = command;
        this.value = value;
    }

    public String getCommand() {
        return command;
    }

    public void setCommand(String command) {
        this.command = command;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    
        
}
