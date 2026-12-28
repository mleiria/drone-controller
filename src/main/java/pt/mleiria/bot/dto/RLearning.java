package pt.mleiria.bot.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RLearning {

    @JsonProperty("Step")
    private int step;

    @JsonProperty("State")
    private int state;

    @JsonProperty("Action")
    private int action;

    @JsonProperty("Reward")
    private float reward;

    @JsonProperty("Eps%")
    private float epsilon;

    @JsonProperty("Dist(cm)")
    private int distCm;

    @JsonProperty("Light")
    private int light;

    @JsonProperty("Touch")
    private int touch;

    @JsonProperty("Sound")
    private int sound;

    @JsonProperty("Tacho_B")
    private int tachoB;

    @JsonProperty("Tacho_C")
    private int tachoC;

    // No-args constructor
    public RLearning() {
    }

    // All-args constructor
    public RLearning(int step, int state, int action, float reward, float epsilon, int distCm,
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
        return "RLearning{" +
                "step=" + step +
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
