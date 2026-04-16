package org.example.vividaxis.service;

import org.example.vividaxis.entity.VividAxisState;
import org.example.vividaxis.repository.StateRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VividAxisService {

    private final StateRepository stateRepository;
    private static final double ALPHA = 0.3;

    public VividAxisService(StateRepository stateRepository) {
        this.stateRepository = stateRepository;
    }

    @Transactional
    public String mixColor(String itemHexColor) {
        VividAxisState currentState = stateRepository.findById(1L)
                .orElseGet(() -> new VividAxisState(1L, "add8e6"));

        int[] currentRgb = hexToRgb(currentState.getCurrentColorHex());
        int[] itemRgb = hexToRgb(itemHexColor);

        int r = (int) Math.round(currentRgb[0] + (itemRgb[0] - currentRgb[0]) * ALPHA);
        int g = (int) Math.round(currentRgb[1] + (itemRgb[1] - currentRgb[1]) * ALPHA);
        int b = (int) Math.round(currentRgb[2] + (itemRgb[2] - currentRgb[2]) * ALPHA);

        String newHex = rgbToHex(r, g, b);
        currentState.setCurrentColorHex(newHex);
        stateRepository.save(currentState);

        return newHex;
    }

    private int[] hexToRgb(String hex) {
        return new int[]{
                Integer.valueOf(hex.substring(0, 2), 16),
                Integer.valueOf(hex.substring(2, 4), 16),
                Integer.valueOf(hex.substring(4, 6), 16)
        };
    }

    private String rgbToHex(int r, int g, int b) {
        return String.format("%02x%02x%02x", r, g, b);
    }
}