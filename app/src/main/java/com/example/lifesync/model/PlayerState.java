package com.example.lifesync.model;

import java.util.HashMap;
import java.util.Map;

public class PlayerState {
    private final int id;
    private String name;
    private int life;
    private final int startingLife;
    // Map from opponent player id to commander damage received from that opponent
    private final Map<Integer, Integer> commanderDamageMap;
    private boolean conceeded;

    public PlayerState(int id, String name, int startingLife) {
        this.id = id;
        this.name = name;
        this.startingLife = startingLife;
        this.life = startingLife;
        this.conceeded = false;
        this.commanderDamageMap = new HashMap<>();
    }

    public int getId() {
        return id;
    }

    public void toggleConceded(){
        this.conceeded = !this.conceeded;
    }

    public boolean isConceded() {
        return conceeded;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getLife() {
        return life;
    }


    public void adjustLife(int amount) {
        this.life += amount;
    }

    public int getCommanderDamageFrom(int opponentId) {
        Integer val = commanderDamageMap.get(opponentId);
        return val != null ? val : 0;
    }

    public void adjustCommanderDamage(int opponentId, int delta, boolean autoReduceLife) {
        int current = getCommanderDamageFrom(opponentId);
        int updated = Math.max(0, current + delta);
        int actualDelta = updated - current;
        commanderDamageMap.put(opponentId, updated);
        if (autoReduceLife && actualDelta != 0) {
            // Commander damage dealt TO this player reduces their life total
            life -= actualDelta;
        }
    }

    public boolean hasFatalCommanderDamage() {
        for (int dmg : commanderDamageMap.values()) {
            if (dmg >= 21) return true;
        }
        return false;
    }

    public boolean isDefeated(){
        return life <= 0 || hasFatalCommanderDamage() || conceeded;
    }

    public void reset() {
        this.life = this.startingLife;
        this.conceeded = false;
        this.commanderDamageMap.clear();
    }
}
