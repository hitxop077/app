package Df;

import com.android.volley.NetworkResponse;
import p230hf.PostpaidTransactionEligibilityResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public interface RFQ3AA8 {
    void onError(NetworkResponse networkResponse, boolean z10);

    void onSuccess(String str, PostpaidTransactionEligibilityResponse postpaidTransactionEligibilityResponse);
}
