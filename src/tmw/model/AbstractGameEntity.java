package tmw.model;

import com.sun.corba.se.impl.ior.GenericTaggedComponent;

import javafx.geometry.Dimension2D;
import javafx.geometry.Rectangle2D;
import tmw.common.*;

public abstract class AbstractGameEntity implements GameEntity  {
	
	private final Type type;
	private P2d pos;
	private V2d vel;
	private final Dimension2D dimension;
	protected int hp;
	protected double speed;
	
	//FINIRE L'IMPLEMENTAZIONE DI SPEED
	
	//Componente input
	//Componente grafica
	//Componente fisica????
	
	public AbstractGameEntity(Type type, P2d pos, V2d vel, int hp, double speed, Dimension2D dimension/*aggiungere le componenti mancanti*/) {
		// TODO Auto-generated constructor stub
		this.type = type;
		this.pos = pos;
		this.vel = vel;
		this.hp = hp;
		this.dimension = dimension;
		this.speed = speed;
		//altri componenti
	}
	
	@Override
	public Type getType(){
		return type;
	}
	
	@Override
	public void setPos(final P2d position){
		this.pos = new P2d(position.getX(), position.getY());
	}

	@Override
	public void setVel(final V2d vel){
		this.vel = new V2d(vel.getX(), vel.getY());
	}
	
	@Override
	public void setSpeed(double newSpeed) {
		this.speed = newSpeed;
	}
	
	@Override
	public double getSpeed() {
		return this.speed;
	}
	
	@Override
	public Rectangle2D getBoundary(){	
		return new Rectangle2D(this.pos.getX(), this.pos.getY(), this.dimension.getWidth(), this.dimension.getHeight());
	}
	
	@Override
	public P2d getCurrentPos(){
		return pos;
	}
	
	@Override
	public P2d getCentralPosition() {
		final P2d upperLeftCorner = new P2d(this.getBoundary().getMinX(), this.getBoundary().getMinY());
		final P2d lowerLeftCorner = new P2d(this.getBoundary().getMaxX(), this.getBoundary().getMaxY());
		return new P2d((upperLeftCorner.getX() + lowerLeftCorner.getX())/2, (upperLeftCorner.getY() + lowerLeftCorner.getY())/2);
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
	public abstract void update(P2d newPostion);
	
	@Override
	public abstract void shoot();
	
	@Override
	public abstract boolean readyToShoot();
	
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
