package roboco;

public class RobocoRequest {

    private Target target;
    private String command;
    private String value = "";

    enum Target{
        ROBO, SYSTEM
    }

    public RobocoRequest(Target target, String command) {
        this(target, command, "");
    }

    public RobocoRequest(Target target, String command, String value) {
        this.target = target;
        this.command = command;
        this.value = value;
    }

    public Target getTarget() {
        return target;
    }

    public void setTarget(Target target) {
        this.target = target;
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
