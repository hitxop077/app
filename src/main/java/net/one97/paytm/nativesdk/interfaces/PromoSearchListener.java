package net.one97.paytm.nativesdk.interfaces;

import com.android.volley.VolleyError;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface PromoSearchListener {
    void onPromoSearchError(VolleyError volleyError);

    void onPromoSearchSuccess(String str);
}
