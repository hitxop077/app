package com.paytm.network.utils;

import com.paytm.network.RetryIntervalPolicy;
import com.paytm.network.RetryTimeoutPolicy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class RetryPolicyFactory {
    private static final String TAG = "RetryPolicyFactory";

    public static RetryIntervalPolicy createIntervalPolicy(String str, long j10, float f10) {
        return new RetryIntervalPolicy(str, j10, f10);
    }

    public static RetryTimeoutPolicy createTimeoutPolicy(String str, long j10, long j11, long j12, float f10) {
        return new RetryTimeoutPolicy(str, j10, j11, j12, f10);
    }

    public static RetryTimeoutPolicy createUniformTimeoutPolicy(String str, long j10, float f10) {
        return new RetryTimeoutPolicy(str, j10, j10, j10, f10);
    }

    public static String[] getSupportedStrategies() {
        return new String[]{"LINEAR", "EXPONENTIAL"};
    }

    public static boolean isValidStrategy(String str) {
        if (str == null || str.trim().isEmpty()) {
            return false;
        }
        String upperCase = str.trim().toUpperCase();
        return "LINEAR".equals(upperCase) || "EXPONENTIAL".equals(upperCase);
    }
}
