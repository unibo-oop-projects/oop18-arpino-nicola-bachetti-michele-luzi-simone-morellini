package tmw.model;

import javafx.geometry.*;
import tmw.common.*;

public abstract class AbstractGameEntity implements GameEntity  {
	
	private final Type type;
	private Point2D pos;
	private V2d vel;
	private final Dimension2D dimension;
	protected int hp;
	
	//Componente input
	//Componente grafica
	//Componente fisica????
	
	public AbstractGameEntity(Type type, Point2D pos, V2d vel, int hp, Dimension2D dimension/*aggiungere le componenti mancanti*/) {
		// TODO Auto-generated constructor stub
		this.type = type;
		this.pos = pos;
		this.vel = vel;
		this.hp = hp;
		this.dimension = dimension;
		//altri componenti
	}
	
	@Override
	public Type getType(){
		return type;
	}
	
	@Override
	public void setPos(final Point2D position){
		this.pos = new Point2D(position.getX(), position.getY());
	}

	@Override
	public void setVel(final V2d vel){
		this.vel = new V2d(vel.getX(), vel.getY());
	}
	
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
	
	@Override
	public void takeDamage(final int damage) {
		this.hp -= damage;
	}
	
	@Override
	public boolean isAlive() {
		return this.hp > 0;
	}
	
	@Override
	public Dimension2D getDimension() {
		return this.dimension;
	}
	
	@Override
	public boolean intersect(GameEntity entity) {
		return this.getBoundary().intersects(entity.getBoundary());
	}
	
	@Override
	public void destroy() {
		this.hp = 0;
	}
	
	@Override
	public abstract void update(Point2D newPostion);
	
	/*								DA VEDERE L'UTILITA'
	public void flipVelOnY(){
		this.vel = new V2d(vel.x, -vel.y);
	}

	public void flipVelOnX(){
		this.vel = new V2d(-vel.x, vel.y);
	}
	*/
	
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
