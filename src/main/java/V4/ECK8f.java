package V4;

import android.content.Context;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ECK8f implements RNKsLmd {
    @Override // V4.RNKsLmd
    public final String aXYSYCVY() {
        return "HasmAttestation";
    }

    @Override // V4.RNKsLmd
    public final Boolean eszJ2B0a(Context context, UjGBKKw ujGBKKw) {
        ujGBKKw.getClass();
        String strQ1ORKN = UjGBKKw.q1ORKN(context);
        if (strQ1ORKN.length() <= 0) {
            return Boxing.boxBoolean(false);
        }
        ujGBKKw.zDWsfFRp("HasmAttestation", "KeyboxAnomaly: root not in Google attestation set", strQ1ORKN);
        return Boxing.boxBoolean(true);
    }
}
