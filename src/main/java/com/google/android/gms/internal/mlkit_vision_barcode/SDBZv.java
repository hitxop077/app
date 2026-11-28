package com.google.android.gms.internal.mlkit_vision_barcode;

import java.io.UnsupportedEncodingException;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class SDBZv implements PRSqf {
    public Do6pME6L aXYSYCVY = new Do6pME6L();
    public final int eLbhX59K;
    public final W1m5t eszJ2B0a;

    public SDBZv(W1m5t w1m5t, int i10) {
        this.eszJ2B0a = w1m5t;
        YMR2Hx.eszJ2B0a();
        this.eLbhX59K = i10;
    }

    public static PRSqf ivfTYNl(W1m5t w1m5t) {
        return new SDBZv(w1m5t, 0);
    }

    public static PRSqf osx7Pl0E(W1m5t w1m5t, int i10) {
        return new SDBZv(w1m5t, 1);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.PRSqf
    public final String aXYSYCVY() {
        YwPP2dLC ywPP2dLCDUI84 = this.eszJ2B0a.qLLw0g().dUI84();
        return (ywPP2dLCDUI84 == null || IMpOqqn.eLbhX59K(ywPP2dLCDUI84.qLLw0g())) ? "NA" : (String) f5zilcb.VVpVRy.uTIfLNK0(ywPP2dLCDUI84.qLLw0g());
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.PRSqf
    public final PRSqf eLbhX59K(Do6pME6L do6pME6L) {
        this.aXYSYCVY = do6pME6L;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.PRSqf
    public final byte[] eszJ2B0a(int i10, boolean z10) {
        this.aXYSYCVY.osx7Pl0E(Boolean.valueOf(1 == (i10 ^ 1)));
        this.aXYSYCVY.ivfTYNl(Boolean.FALSE);
        this.eszJ2B0a.zPJpxWz(this.aXYSYCVY.uTIfLNK0());
        try {
            YMR2Hx.eszJ2B0a();
            if (i10 == 0) {
                return new K.LNd998w().zPJpxWz(Pcdg2.eszJ2B0a).qLLw0g(true).rjljd6i().aXYSYCVY(this.eszJ2B0a.qLLw0g()).getBytes(Constants.PROTOCOL_CHARSET);
            }
            DrFoIW5 drFoIW5QLLw0g = this.eszJ2B0a.qLLw0g();
            C0PPI c0ppi = new C0PPI();
            Pcdg2.eszJ2B0a.eszJ2B0a(c0ppi);
            return c0ppi.aXYSYCVY().eszJ2B0a(drFoIW5QLLw0g);
        } catch (UnsupportedEncodingException e10) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.PRSqf
    public final PRSqf zDWsfFRp(SBUCIPYw sBUCIPYw) {
        this.eszJ2B0a.osx7Pl0E(sBUCIPYw);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.PRSqf
    public final int zza() {
        return this.eLbhX59K;
    }
}
