package model;
import model.Engine;

public class Car {
	private Engine engine;
	
	public Car(){
		engine=new Engine();
	}
	
	public void run() {
		engine.start();
	}

}
