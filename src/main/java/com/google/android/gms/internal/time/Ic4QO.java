package com.google.android.gms.internal.time;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Ic4QO extends JWMyM {
    public final RVhqXS eLbhX59K;

    public Ic4QO(S9Hj6Bxi s9Hj6Bxi, int i10, RVhqXS rVhqXS) {
        super(s9Hj6Bxi, i10);
        this.eLbhX59K = rVhqXS;
        StringBuilder sb2 = new StringBuilder(Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE);
        s9Hj6Bxi.oZ7qYn(sb2);
        sb2.append(true != s9Hj6Bxi.qLLw0g() ? 't' : 'T');
        sb2.append(rVhqXS.zza());
    }

    public static JWMyM ivfTYNl(RVhqXS rVhqXS, S9Hj6Bxi s9Hj6Bxi, int i10) {
        return new Ic4QO(s9Hj6Bxi, i10, rVhqXS);
    }

    @Override // com.google.android.gms.internal.time.JWMyM
    public final void eszJ2B0a(GOAYge gOAYge, Object obj) {
        gOAYge.aXYSYCVY(obj, this.eLbhX59K, eLbhX59K());
    }
}
