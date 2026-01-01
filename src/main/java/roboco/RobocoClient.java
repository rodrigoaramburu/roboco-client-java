package roboco;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;

import roboco.RobocoRequest.Target;
import roboco.RobocoResponse.ResponseStatus;
import roboco.exception.RobocoClientException;
import roboco.exception.RobocoSocketException;
import tools.jackson.databind.ObjectMapper;


public class RobocoClient {

    private String username;    
    private Socket clientSocket;

    private BufferedReader in;
    private PrintWriter out;
    private ObjectMapper objectMapper;

    public RobocoClient(String username){
        this(username, "localhost", 9999);
        this.username = username;
        
    }

    public RobocoClient(String username, String host, Integer port){
        this.username = username;
        this.objectMapper = new ObjectMapper();

        try {
            this.clientSocket = new Socket(host, port);
        
            this.out = new PrintWriter(clientSocket.getOutputStream(), true);
            this.in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

            this.sendRawCommand(new RobocoRequest(Target.SYSTEM, "SETUSERNAME", this.username));

        } catch (UnknownHostException e) {
            throw new RobocoSocketException("unknown host", e);
        } catch (IOException e) {
            throw new RobocoSocketException("io exception", e);
        }
    }

    public RobocoResponse sendRawCommand(RobocoRequest request){

        this.out.println( this.objectMapper.writeValueAsString(request) );

        try {
            
            RobocoResponse response = this.objectMapper.readValue(this.in.readLine(), RobocoResponse.class);
            if(response.getStatus() != ResponseStatus.SUCCESS){
			    this.clientSocket.close();
			    throw new RobocoClientException(response.getMessage(), response.getCode());
		    }
            return response;

        } catch (IOException e) {
            throw new RobocoSocketException("read error socket", e);
        }

    } 

    public RobocoResponse roboMove(){
        return this.sendRawCommand(
            new RobocoRequest(Target.ROBO, "MOVE")
        );
    }

    public RobocoResponse roboTurnLeft(){
        return this.sendRawCommand(
            new RobocoRequest(Target.ROBO, "TURN_LEFT")
        );
    }

    public RobocoResponse roboTurnRight(){
        return this.sendRawCommand(
            new RobocoRequest(Target.ROBO, "TURN_RIGHT")
        );
    }

    public void disconnect(){
		this.sendRawCommand(
			new RobocoRequest(Target.SYSTEM, "DISCONNECT")
		);
		try {
            this.clientSocket.close();
        } catch (IOException e) {
            throw new RobocoSocketException("disconnect error", e);
        }
	}

	public boolean isFinish(){
		RobocoResponse response = this.sendRawCommand(
			new RobocoRequest(Target.SYSTEM, "IS_FINISH")
		);
        
		return response.getStatus() == ResponseStatus.SUCCESS 
				&& response.getCode().equals("LEVEL.FINISHED");
	}

}
