package com.paytm.network;

import com.android.volley.DefaultRetryPolicy;
import com.android.volley.VolleyError;
import net.one97.paytm.phoenix.provider.download.FileDownloadDefaultParamsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class NetworkRetryPolicy extends DefaultRetryPolicy {
    private float backoffMultiplier;
    private int connectTimeout;
    private int mCurrentRetryCount;
    private int mMaxNumRetries;
    private int readTimeout;
    private RetryIntervalPolicy retryIntervalPolicy;
    private RetryTimeoutPolicy retryTimeoutPolicy;
    private int writeTimeout;

    @Deprecated
    public NetworkRetryPolicy(int i10, int i11, int i12, int i13, float f10) {
        this.connectTimeout = i10;
        this.writeTimeout = i11;
        this.readTimeout = i12;
        this.backoffMultiplier = f10;
        if (i13 < 0) {
            this.mMaxNumRetries = 1;
        } else {
            this.mMaxNumRetries = Math.min(i13, 3);
        }
        this.retryIntervalPolicy = null;
        this.retryTimeoutPolicy = null;
    }

    @Override // com.android.volley.DefaultRetryPolicy
    public float getBackoffMultiplier() {
        return this.backoffMultiplier;
    }

    public int getConnectTimeout() {
        return this.connectTimeout;
    }

    @Override // com.android.volley.DefaultRetryPolicy, com.android.volley.RetryPolicy
    public int getCurrentRetryCount() {
        return this.mCurrentRetryCount;
    }

    @Override // com.android.volley.DefaultRetryPolicy, com.android.volley.RetryPolicy
    public int getCurrentTimeout() {
        return -1;
    }

    public int getMaximumRetryCount() {
        return this.mMaxNumRetries;
    }

    public int getReadTimeout() {
        return this.readTimeout;
    }

    public long getRetryConnectTimeout(int i10) {
        if (hasEnhancedPolicies()) {
            return this.retryTimeoutPolicy.calculateConnectTimeout(i10);
        }
        throw new IllegalStateException("getRetryConnectTimeout() should only be called with enhanced policies. Use legacy timeout logic for old constructor.");
    }

    public long getRetryInterval(int i10) {
        if (hasEnhancedPolicies()) {
            return this.retryIntervalPolicy.calculateInterval(i10);
        }
        throw new IllegalStateException("getRetryInterval() should only be called with enhanced policies. Use legacy retry logic for old constructor.");
    }

    public RetryIntervalPolicy getRetryIntervalPolicy() {
        return this.retryIntervalPolicy;
    }

    public long getRetryReadTimeout(int i10) {
        if (hasEnhancedPolicies()) {
            return this.retryTimeoutPolicy.calculateReadTimeout(i10);
        }
        throw new IllegalStateException("getRetryReadTimeout() should only be called with enhanced policies. Use legacy timeout logic for old constructor.");
    }

    public RetryTimeoutPolicy getRetryTimeoutPolicy() {
        return this.retryTimeoutPolicy;
    }

    public long getRetryWriteTimeout(int i10) {
        if (hasEnhancedPolicies()) {
            return this.retryTimeoutPolicy.calculateWriteTimeout(i10);
        }
        throw new IllegalStateException("getRetryWriteTimeout() should only be called with enhanced policies. Use legacy timeout logic for old constructor.");
    }

    public int getWriteTimeout() {
        return this.writeTimeout;
    }

    @Override // com.android.volley.DefaultRetryPolicy
    public boolean hasAttemptRemaining() {
        return this.mCurrentRetryCount <= this.mMaxNumRetries;
    }

    public boolean hasEnhancedPolicies() {
        return (this.retryIntervalPolicy == null || this.retryTimeoutPolicy == null) ? false : true;
    }

    @Override // com.android.volley.DefaultRetryPolicy, com.android.volley.RetryPolicy
    public void retry(VolleyError volleyError) throws VolleyError {
        this.mCurrentRetryCount++;
        int i10 = this.connectTimeout;
        float f10 = this.backoffMultiplier;
        this.connectTimeout = i10 + ((int) (i10 * f10));
        int i11 = this.writeTimeout;
        this.writeTimeout = i11 + ((int) (i11 * f10));
        int i12 = this.readTimeout;
        this.readTimeout = i12 + ((int) (i12 * f10));
        if (!hasAttemptRemaining()) {
            throw volleyError;
        }
    }

    public void setConnectTimeout(int i10) {
        this.connectTimeout = i10;
    }

    public void setReadTimeout(int i10) {
        this.readTimeout = i10;
    }

    public void setWriteTimeout(int i10) {
        this.writeTimeout = i10;
    }

    public void updateEnhancedTimeoutsForRetry(long j10, long j11, long j12) {
        if (hasEnhancedPolicies()) {
            this.connectTimeout = (int) j10;
            this.writeTimeout = (int) j11;
            this.readTimeout = (int) j12;
        }
    }

    public void updateTimeoutsForRetry() {
        int i10 = this.connectTimeout;
        float f10 = this.backoffMultiplier;
        this.connectTimeout = i10 + ((int) (i10 * f10));
        int i11 = this.writeTimeout;
        this.writeTimeout = i11 + ((int) (i11 * f10));
        int i12 = this.readTimeout;
        this.readTimeout = i12 + ((int) (i12 * f10));
    }

    public NetworkRetryPolicy() {
        this(FileDownloadDefaultParamsKt.DOWNLOAD_DEFAULT_TIMEOUT, FileDownloadDefaultParamsKt.DOWNLOAD_DEFAULT_TIMEOUT, FileDownloadDefaultParamsKt.DOWNLOAD_DEFAULT_TIMEOUT, 3, 2.0f);
    }

    public NetworkRetryPolicy(int i10) {
        this(FileDownloadDefaultParamsKt.DOWNLOAD_DEFAULT_TIMEOUT, FileDownloadDefaultParamsKt.DOWNLOAD_DEFAULT_TIMEOUT, FileDownloadDefaultParamsKt.DOWNLOAD_DEFAULT_TIMEOUT, i10, 2.0f);
    }

    public NetworkRetryPolicy(int i10, RetryIntervalPolicy retryIntervalPolicy, RetryTimeoutPolicy retryTimeoutPolicy) {
        if (i10 < 0) {
            this.mMaxNumRetries = 1;
        } else {
            this.mMaxNumRetries = Math.min(i10, 3);
        }
        if (retryIntervalPolicy == null) {
            this.retryIntervalPolicy = new RetryIntervalPolicy(RetryStrategy.LINEAR, 1000L, 1.0f);
        } else {
            this.retryIntervalPolicy = retryIntervalPolicy;
            retryIntervalPolicy.toString();
        }
        if (retryTimeoutPolicy == null) {
            this.retryTimeoutPolicy = new RetryTimeoutPolicy(RetryStrategy.LINEAR, 60000L, 60000L, 60000L, 10.0f);
        } else {
            this.retryTimeoutPolicy = retryTimeoutPolicy;
            retryTimeoutPolicy.toString();
        }
        this.connectTimeout = (int) this.retryTimeoutPolicy.getConnectTimeout();
        this.writeTimeout = (int) this.retryTimeoutPolicy.getWriteTimeout();
        this.readTimeout = (int) this.retryTimeoutPolicy.getReadTimeout();
        this.backoffMultiplier = 1.0f;
    }
}
