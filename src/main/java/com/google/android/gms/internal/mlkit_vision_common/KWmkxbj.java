package com.google.android.gms.internal.mlkit_vision_common;

import java.io.UnsupportedEncodingException;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class KWmkxbj implements UqxrpY {
    public EknO3 aXYSYCVY = new EknO3();
    public final QZbqw9bE eszJ2B0a;

    public KWmkxbj(QZbqw9bE qZbqw9bE, int i10) {
        this.eszJ2B0a = qZbqw9bE;
        DTIDQgE.eszJ2B0a();
    }

    public static UqxrpY ivfTYNl(QZbqw9bE qZbqw9bE) {
        return new KWmkxbj(qZbqw9bE, 0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.UqxrpY
    public final byte[] aXYSYCVY(int i10, boolean z10) {
        this.aXYSYCVY.osx7Pl0E(Boolean.valueOf(1 == (i10 ^ 1)));
        this.aXYSYCVY.ivfTYNl(Boolean.FALSE);
        this.eszJ2B0a.ivfTYNl(this.aXYSYCVY.uTIfLNK0());
        try {
            DTIDQgE.eszJ2B0a();
            if (i10 == 0) {
                return new K.LNd998w().zPJpxWz(J91M57db.eszJ2B0a).qLLw0g(true).rjljd6i().aXYSYCVY(this.eszJ2B0a.osx7Pl0E()).getBytes(Constants.PROTOCOL_CHARSET);
            }
            MoZI6DVe moZI6DVeOsx7Pl0E = this.eszJ2B0a.osx7Pl0E();
            SFMiYa sFMiYa = new SFMiYa();
            J91M57db.eszJ2B0a.eszJ2B0a(sFMiYa);
            return sFMiYa.aXYSYCVY().eszJ2B0a(moZI6DVeOsx7Pl0E);
        } catch (UnsupportedEncodingException e10) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.UqxrpY
    public final UqxrpY eLbhX59K(MsY3Fb1M msY3Fb1M) {
        this.eszJ2B0a.eLbhX59K(msY3Fb1M);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.UqxrpY
    public final String eszJ2B0a() {
        LQxb1W8 lQxb1W8ELbhX59K = this.eszJ2B0a.osx7Pl0E().eLbhX59K();
        return (lQxb1W8ELbhX59K == null || NkLCk.aXYSYCVY(lQxb1W8ELbhX59K.qLLw0g())) ? "NA" : (String) f5zilcb.VVpVRy.uTIfLNK0(lQxb1W8ELbhX59K.qLLw0g());
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.UqxrpY
    public final UqxrpY zDWsfFRp(EknO3 eknO3) {
        this.aXYSYCVY = eknO3;
        return this;
    }
}
