package tmw.model;

import javafx.geometry.*;
import tmw.common.*;

public class GameObjectImpl implements GameObject  {
	
	private final Type type;
	private Point2D pos;
	private V2d vel;
	private Dimension2D dimension;
	//Classe innestate per evitare di dover aggiornare i dati della hitbox
	
	//Componente input
	//Componente grafica
	//Componente fisica????
	
	public GameObjectImpl(Type type, Point2D pos, V2d vel/*aggiungere le componenti mancanti*/) {
		// TODO Auto-generated constructor stub
		this.type = type;
		this.pos = pos;
		this.vel = vel;
		//altri componenti
	}
	
	@Override
	public Type getType(){
		return type;
	}
	
	@Override
	public void setPos(Point2D position){
		this.pos = position;
	}

	@Override
	public void setVel(V2d vel){
		this.vel = vel;
	}
	
	/*								DA VEDERE L'UTILITA'
	public void flipVelOnY(){
		this.vel = new V2d(vel.x, -vel.y);
	}

	public void flipVelOnX(){
		this.vel = new V2d(-vel.x, vel.y);
	}
	*/
	
	@Override
	public Rectangle2D getBoundary(){	
		return new Rectangle2D(this.pos.getX(), this.pos.getY(), this.dimension.getWidth(), this.dimension.getHeight());
	}
	
	@Override
	public Point2D getCurrentPos(){
		return pos;
	}
	
	@Override
	public V2d getCurrentVel(){
		return vel;
	}
	
	/*
	public void updateInput(InputController c){
		input.update(this, c);
	}

	public void updatePhysics(int dt, World w){
		phys.update(dt, this, w);
	}
	
	public void updateGraphics(Graphics g){
		graph.update(this, g);
	}
	*/
}
