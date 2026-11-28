package com.paytm.network;

import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class RetryIntervalPolicy {
    private static final String TAG = "RetryIntervalPolicy";
    private long baseIntervalTime;
    private float multiplier;
    private RetryStrategy strategy;

    public RetryIntervalPolicy(RetryStrategy retryStrategy, long j10, float f10) {
        this.strategy = retryStrategy;
        this.baseIntervalTime = j10;
        if (f10 < 0.0f) {
            this.multiplier = 0.0f;
        } else if (f10 > 10.0f) {
            this.multiplier = 10.0f;
        } else {
            this.multiplier = f10;
        }
        Objects.toString(retryStrategy);
    }

    private static RetryStrategy mapStringToStrategy(String str) {
        if (str == null || str.trim().isEmpty()) {
            return RetryStrategy.LINEAR;
        }
        String upperCase = str.trim().toUpperCase();
        upperCase.getClass();
        if (upperCase.equals("LINEAR")) {
            return RetryStrategy.LINEAR;
        }
        return !upperCase.equals("EXPONENTIAL") ? RetryStrategy.LINEAR : RetryStrategy.EXPONENTIAL;
    }

    public long calculateInterval(int i10) {
        long j10;
        long jPow;
        int i11 = i10 + 1;
        if (this.strategy == RetryStrategy.LINEAR) {
            j10 = this.baseIntervalTime;
            jPow = (long) (this.multiplier * i11 * 1000.0f);
        } else {
            j10 = this.baseIntervalTime;
            jPow = (long) (Math.pow(this.multiplier, i11) * 1000.0d);
        }
        long j11 = j10 + jPow;
        Objects.toString(this.strategy);
        return j11;
    }

    public long getBaseIntervalTime() {
        return this.baseIntervalTime;
    }

    public float getMultiplier() {
        return this.multiplier;
    }

    public RetryStrategy getStrategy() {
        return this.strategy;
    }

    public void setBaseIntervalTime(long j10) {
        this.baseIntervalTime = j10;
    }

    public void setMultiplier(float f10) {
        if (f10 < 0.0f) {
            this.multiplier = 0.0f;
        } else if (f10 > 10.0f) {
            this.multiplier = 10.0f;
        } else {
            this.multiplier = f10;
        }
    }

    public void setStrategy(RetryStrategy retryStrategy) {
        this.strategy = retryStrategy;
        Objects.toString(retryStrategy);
    }

    public String toString() {
        return "RetryIntervalPolicy{strategy=" + this.strategy + ", baseIntervalTime=" + this.baseIntervalTime + "ms, multiplier=" + this.multiplier + '}';
    }

    public RetryIntervalPolicy(String str, long j10, float f10) {
        this(mapStringToStrategy(str), j10, f10);
        Objects.toString(this.strategy);
    }
}
