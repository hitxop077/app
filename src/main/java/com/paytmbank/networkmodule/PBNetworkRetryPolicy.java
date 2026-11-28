package com.paytmbank.networkmodule;

import com.android.volley.DefaultRetryPolicy;
import com.android.volley.VolleyError;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class PBNetworkRetryPolicy extends DefaultRetryPolicy {
    private float backoffMultiplier;
    private int connectTimeout;
    private int mCurrentRetryCount;
    private float mMaxNumRetries;
    private int readTimeout;
    private int writeTimeout;

    public PBNetworkRetryPolicy(int i10, int i11, int i12, int i13, float f10) {
        this.connectTimeout = i10;
        this.writeTimeout = i11;
        this.readTimeout = i12;
        this.backoffMultiplier = f10;
        if (i13 < 0) {
            this.mMaxNumRetries = 1.0f;
        } else if (i13 > 3) {
            this.mMaxNumRetries = 3.0f;
        } else {
            this.mMaxNumRetries = i13;
        }
    }

    public int getConnectTimeout() {
        return this.connectTimeout;
    }

    @Override // com.android.volley.DefaultRetryPolicy, com.android.volley.RetryPolicy
    public int getCurrentTimeout() {
        return -1;
    }

    public int getReadTimeout() {
        return this.readTimeout;
    }

    public int getWriteTimeout() {
        return this.writeTimeout;
    }

    @Override // com.android.volley.DefaultRetryPolicy
    public boolean hasAttemptRemaining() {
        return ((float) this.mCurrentRetryCount) <= this.mMaxNumRetries;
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

    public void updateTimeoutsForRetry() {
        int i10 = this.connectTimeout;
        float f10 = this.backoffMultiplier;
        this.connectTimeout = i10 + ((int) (i10 * f10));
        int i11 = this.writeTimeout;
        this.writeTimeout = i11 + ((int) (i11 * f10));
        int i12 = this.readTimeout;
        this.readTimeout = i12 + ((int) (i12 * f10));
    }
}
