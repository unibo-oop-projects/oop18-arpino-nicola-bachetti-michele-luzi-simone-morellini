package tmw.model.entities;

public interface BossEntity extends Enemy {

    boolean readyToCharge();

    void charge();

    void stopCharge();
}
