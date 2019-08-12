package tmw.model.entities;

public interface BossEntity extends Enemy {

    void setChargeSpeed();

    void setNormalSpeed();

    boolean readyToCharge();

    void charge();

}
