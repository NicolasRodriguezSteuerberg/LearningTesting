package com.nsteuerberg.test_junit;

import java.time.Duration;

public class Timeouts {

    public void doSomething() throws InterruptedException {
        Thread.sleep(Duration.ofSeconds(2));
    }

    public String getName() throws InterruptedException {
        Thread.sleep(Duration.ofSeconds(1));
        return "hola";
    }
}
