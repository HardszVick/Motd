package com.hardszvick.motd.service;

import com.hardszvick.motd.domain.MOTDRotator;

public class MOTDService {

    private final MOTDRotator rotator;
    private String currentMotd;
    private String patternMotd;

    public MOTDService(MOTDRotator rotator,  String patternMotd) {
        this.rotator = rotator;
        this.patternMotd = patternMotd;
        updateMotd();
    }

    public void updateMotd() {
        currentMotd = this.patternMotd + "\n" + rotator.nextMotd();
    }

    public String getCurrentMotd() {
        return currentMotd;
    }
}
