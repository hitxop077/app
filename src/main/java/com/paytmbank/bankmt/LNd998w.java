package com.paytmbank.bankmt;

import com.android.volley.RetryPolicy;
import com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface;
import com.paytmbank.bankmt.moneytransfer.ppsNew.MTCommManager;
import com.paytmbank.networkmodule.PBNetworkRetryPolicy;
import p557s7.Timeouts;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class LNd998w {
    public Integer aXYSYCVY;
    public Timeouts eszJ2B0a;

    public LNd998w(String str) {
        BankMTInterface mTCommunicator = MTCommManager.getMTCommunicator();
        this.aXYSYCVY = mTCommunicator != null ? Integer.valueOf(mTCommunicator.getIntegerFromGTM("bank_mt_default_wallet_timeout", 60000)) : null;
    }

    public final RetryPolicy eszJ2B0a() {
        String.valueOf(this.eszJ2B0a);
        Timeouts timeouts = this.eszJ2B0a;
        if (timeouts != null) {
            Integer writeTimeout = timeouts.getWriteTimeout();
            if (writeTimeout == null) {
                writeTimeout = this.aXYSYCVY;
            }
            if (writeTimeout != null) {
                int iIntValue = writeTimeout.intValue();
                Integer readTimeout = timeouts.getReadTimeout();
                if (readTimeout == null) {
                    readTimeout = this.aXYSYCVY;
                }
                if (readTimeout != null) {
                    int iIntValue2 = readTimeout.intValue();
                    Integer connectTimeout = timeouts.getConnectTimeout();
                    int iIntValue3 = connectTimeout != null ? connectTimeout.intValue() : 2500;
                    Integer maxNumRetries = timeouts.getMaxNumRetries();
                    int iIntValue4 = maxNumRetries != null ? maxNumRetries.intValue() : 0;
                    Float backoffMultiplier = timeouts.getBackoffMultiplier();
                    return new PBNetworkRetryPolicy(iIntValue3, iIntValue, iIntValue2, iIntValue4, backoffMultiplier != null ? backoffMultiplier.floatValue() : 0.0f);
                }
            }
        }
        return null;
    }
}
