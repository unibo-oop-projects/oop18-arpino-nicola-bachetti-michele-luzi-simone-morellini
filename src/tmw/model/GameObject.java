package tmw.model;

import tmw.common.*;

public class GameObject {
	
	public static enum Type { MILK, STELLE, ABBRACCIO, COOKIE, GOCCIOLE, BULLET, BOSS }
	
	private final Type type;
	private P2d pos;
	private V2d vel;
	private HitBox hitbox; //Classe innestate per evitare di dover aggiornare i dati della hitbox
	
	//Componente input
	//Componente grafica
	//Componente fisica????
	
	public GameObject(Type type, P2d pos, V2d vel, HitBox hitbox /*aggiungere le componenti mancanti*/) {
		// TODO Auto-generated constructor stub
		this.type = type;
		this.pos = pos;
		this.vel = vel;
		//altri componenti
	}
	
	public Type getType(){
		return type;
	}
	
	public void setPos(P2d pos){
		this.pos = pos;
	}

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
	public HitBox getHitBox(){
		return this.hitbox;
	}
	
	public P2d getCurrentPos(){
		return pos;
	}
	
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
