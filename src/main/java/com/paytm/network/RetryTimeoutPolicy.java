package com.paytm.network;

import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class RetryTimeoutPolicy {
    private static final String TAG = "RetryTimeoutPolicy";
    private long connectTimeout;
    private float multiplier;
    private long readTimeout;
    private RetryStrategy strategy;
    private long writeTimeout;

    public RetryTimeoutPolicy(RetryStrategy retryStrategy, long j10, long j11, long j12, float f10) {
        this.strategy = retryStrategy;
        this.connectTimeout = j10;
        this.writeTimeout = j11;
        this.readTimeout = j12;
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

    public long calculateConnectTimeout(int i10) {
        long j10;
        long jPow;
        int i11 = i10 + 1;
        if (this.strategy == RetryStrategy.LINEAR) {
            j10 = this.connectTimeout;
            jPow = (long) (this.multiplier * i11 * 1000.0f);
        } else {
            j10 = this.connectTimeout;
            jPow = (long) (Math.pow(this.multiplier, i11) * 1000.0d);
        }
        long j11 = j10 + jPow;
        Objects.toString(this.strategy);
        return j11;
    }

    public long calculateReadTimeout(int i10) {
        long j10;
        long jPow;
        int i11 = i10 + 1;
        if (this.strategy == RetryStrategy.LINEAR) {
            j10 = this.readTimeout;
            jPow = (long) (this.multiplier * i11 * 1000.0f);
        } else {
            j10 = this.readTimeout;
            jPow = (long) (Math.pow(this.multiplier, i11) * 1000.0d);
        }
        long j11 = j10 + jPow;
        Objects.toString(this.strategy);
        return j11;
    }

    public long calculateWriteTimeout(int i10) {
        long j10;
        long jPow;
        int i11 = i10 + 1;
        if (this.strategy == RetryStrategy.LINEAR) {
            j10 = this.writeTimeout;
            jPow = (long) (this.multiplier * i11 * 1000.0f);
        } else {
            j10 = this.writeTimeout;
            jPow = (long) (Math.pow(this.multiplier, i11) * 1000.0d);
        }
        long j11 = j10 + jPow;
        Objects.toString(this.strategy);
        return j11;
    }

    public long getConnectTimeout() {
        return this.connectTimeout;
    }

    public float getMultiplier() {
        return this.multiplier;
    }

    public long getReadTimeout() {
        return this.readTimeout;
    }

    public RetryStrategy getStrategy() {
        return this.strategy;
    }

    public long getWriteTimeout() {
        return this.writeTimeout;
    }

    public void setConnectTimeout(long j10) {
        this.connectTimeout = j10;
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

    public void setReadTimeout(long j10) {
        this.readTimeout = j10;
    }

    public void setStrategy(RetryStrategy retryStrategy) {
        this.strategy = retryStrategy;
        Objects.toString(retryStrategy);
    }

    public void setWriteTimeout(long j10) {
        this.writeTimeout = j10;
    }

    public String toString() {
        return "RetryTimeoutPolicy{strategy=" + this.strategy + ", connectTimeout=" + this.connectTimeout + "ms, writeTimeout=" + this.writeTimeout + "ms, readTimeout=" + this.readTimeout + "ms, multiplier=" + this.multiplier + '}';
    }

    public RetryTimeoutPolicy(String str, long j10, long j11, long j12, float f10) {
        this(mapStringToStrategy(str), j10, j11, j12, f10);
        Objects.toString(this.strategy);
    }
}
