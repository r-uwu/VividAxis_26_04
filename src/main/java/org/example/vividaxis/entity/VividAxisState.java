package org.example.vividaxis.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class VividAxisState {
    @Id
    private Long id;
    private String currentColorHex;

    protected VividAxisState() {}

    public VividAxisState(Long id, String currentColorHex) {
        this.id = id;
        this.currentColorHex = currentColorHex;
    }

    public String getCurrentColorHex() { return currentColorHex; }
    public void setCurrentColorHex(String currentColorHex) { this.currentColorHex = currentColorHex; }
}