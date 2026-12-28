package pt.mleiria.bot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity(name = "r_learning")
public class RLearningEntity {

    @Id
    @GeneratedValue
    private long id;

    private int step;

    private int state;

    private int action;

    private float reward;

    private float epsilon;

    private int distCm;

    private int light;

    private int touch;

    private int sound;

    private int tachoB;

    private int tachoC;

    // No-args constructor
    public RLearningEntity() {
    }

    // All-args constructor
    public RLearningEntity(int step, int state, int action, float reward, float epsilon, int distCm,
                           int light, int touch, int sound, int tachoB, int tachoC) {
        this.step = step;
        this.state = state;
        this.action = action;
        this.reward = reward;
        this.epsilon = epsilon;
        this.distCm = distCm;
        this.light = light;
        this.touch = touch;
        this.sound = sound;
        this.tachoB = tachoB;
        this.tachoC = tachoC;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getStep() {
        return step;
    }

    public void setStep(int step) {
        this.step = step;
    }

    public int getState() {
        return state;
    }

    public void setState(int state) {
        this.state = state;
    }

    public int getAction() {
        return action;
    }

    public void setAction(int action) {
        this.action = action;
    }

    public float getReward() {
        return reward;
    }

    public void setReward(float reward) {
        this.reward = reward;
    }

    public float getEpsilon() {
        return epsilon;
    }

    public void setEpsilon(float epsilon) {
        this.epsilon = epsilon;
    }

    public int getDistCm() {
        return distCm;
    }

    public void setDistCm(int distCm) {
        this.distCm = distCm;
    }

    public int getLight() {
        return light;
    }

    public void setLight(int light) {
        this.light = light;
    }

    public int getTouch() {
        return touch;
    }

    public void setTouch(int touch) {
        this.touch = touch;
    }

    public int getSound() {
        return sound;
    }

    public void setSound(int sound) {
        this.sound = sound;
    }

    public int getTachoB() {
        return tachoB;
    }

    public void setTachoB(int tachoB) {
        this.tachoB = tachoB;
    }

    public int getTachoC() {
        return tachoC;
    }

    public void setTachoC(int tachoC) {
        this.tachoC = tachoC;
    }

    @Override
    public String toString() {
        return "RLearningEntity{" +
                "id=" + id +
                ", step=" + step +
                ", state=" + state +
                ", action=" + action +
                ", reward=" + reward +
                ", epsilon=" + epsilon +
                ", distCm=" + distCm +
                ", light=" + light +
                ", touch=" + touch +
                ", sound=" + sound +
                ", tachoB=" + tachoB +
                ", tachoC=" + tachoC +
                '}';
    }
}
