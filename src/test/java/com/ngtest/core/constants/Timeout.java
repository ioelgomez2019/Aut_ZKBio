package com.ngtest.core.constants;

import com.ngtest.core.config.EnvironmentConfig;

public final class Timeout {

    public static final long SHORT_SECONDS = 5;
    public static final long MEDIUM_SECONDS = 10;
    public static final long LONG_SECONDS = 20;
    public static final long POLLING_MILLIS = 200;

    private Timeout() {
    }

    public static long implicitWaitSeconds() {
        return Long.parseLong(EnvironmentConfig.getOrDefault(
                "implicit.wait.seconds",
                String.valueOf(MEDIUM_SECONDS)
        ));
    }

    public static long explicitWaitSeconds() {
        return Long.parseLong(EnvironmentConfig.getOrDefault(
                "explicit.wait.seconds",
                String.valueOf(LONG_SECONDS)
        ));
    }
}
