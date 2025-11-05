package com.hardszvick.motd.domain;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class MOTDRotator {

    private final List<String> motds;
    private final AtomicInteger index = new AtomicInteger(0);

    public MOTDRotator(List<String> motds) {
        this.motds = motds;
    }

    public String nextMotd() {
        int i = index.getAndIncrement() % motds.size();
        return motds.get(i);
    }
}
