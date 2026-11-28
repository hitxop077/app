package net.one97.paytm.scanner.utils;

import com.android.volley.RetryPolicy;
import com.paytm.network.NetworkRetryPolicy;
import p557s7.Timeouts;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RkdvoZ {
    public int aXYSYCVY = Ec.MY3jR.eszJ2B0a().getIntegerFromGTM(ScanNPayPaymentsConstants.DEFAULT_WALLET_TIMEOUT, 60000);
    public Timeouts eszJ2B0a;

    public RkdvoZ(String str) {
        this.eszJ2B0a = str != null ? p557s7.XbU7b.eszJ2B0a.rJCQt16(str) : null;
    }

    public final RetryPolicy eszJ2B0a() {
        String.valueOf(this.eszJ2B0a);
        Timeouts timeouts = this.eszJ2B0a;
        if (timeouts == null) {
            return null;
        }
        Integer connectTimeout = timeouts.getConnectTimeout();
        int iIntValue = connectTimeout != null ? connectTimeout.intValue() : 2500;
        Integer writeTimeout = timeouts.getWriteTimeout();
        int iIntValue2 = writeTimeout != null ? writeTimeout.intValue() : this.aXYSYCVY;
        Integer readTimeout = timeouts.getReadTimeout();
        int iIntValue3 = readTimeout != null ? readTimeout.intValue() : this.aXYSYCVY;
        Integer maxNumRetries = timeouts.getMaxNumRetries();
        int iIntValue4 = maxNumRetries != null ? maxNumRetries.intValue() : 0;
        Float backoffMultiplier = timeouts.getBackoffMultiplier();
        return new NetworkRetryPolicy(iIntValue, iIntValue2, iIntValue3, iIntValue4, backoffMultiplier != null ? backoffMultiplier.floatValue() : 0.0f);
    }
}
