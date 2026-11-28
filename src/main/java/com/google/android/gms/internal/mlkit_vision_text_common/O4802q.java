package com.google.android.gms.internal.mlkit_vision_text_common;

import java.io.UnsupportedEncodingException;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class O4802q implements R2PfpT {
    public Dr1V6Z2y aXYSYCVY = new Dr1V6Z2y();
    public final int eLbhX59K;
    public final Pajtr eszJ2B0a;

    public O4802q(Pajtr pajtr, int i10) {
        this.eszJ2B0a = pajtr;
        HcxteB.eszJ2B0a();
        this.eLbhX59K = i10;
    }

    public static R2PfpT ivfTYNl(Pajtr pajtr) {
        return new O4802q(pajtr, 0);
    }

    public static R2PfpT osx7Pl0E(Pajtr pajtr, int i10) {
        return new O4802q(pajtr, 1);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.R2PfpT
    public final String aXYSYCVY() {
        UnFfHj unFfHjOsx7Pl0E = this.eszJ2B0a.zPJpxWz().osx7Pl0E();
        return (unFfHjOsx7Pl0E == null || BYxfGM7.aXYSYCVY(unFfHjOsx7Pl0E.qLLw0g())) ? "NA" : (String) f5zilcb.VVpVRy.uTIfLNK0(unFfHjOsx7Pl0E.qLLw0g());
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.R2PfpT
    public final R2PfpT eLbhX59K(Wk92Wgca wk92Wgca) {
        this.eszJ2B0a.osx7Pl0E(wk92Wgca);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.R2PfpT
    public final byte[] eszJ2B0a(int i10, boolean z10) {
        this.aXYSYCVY.osx7Pl0E(Boolean.valueOf(1 == (i10 ^ 1)));
        this.aXYSYCVY.ivfTYNl(Boolean.FALSE);
        this.eszJ2B0a.rjljd6i(this.aXYSYCVY.uTIfLNK0());
        try {
            HcxteB.eszJ2B0a();
            if (i10 == 0) {
                return new K.LNd998w().zPJpxWz(ZVXB15.eszJ2B0a).qLLw0g(true).rjljd6i().aXYSYCVY(this.eszJ2B0a.zPJpxWz()).getBytes(Constants.PROTOCOL_CHARSET);
            }
            XgF5KhJB xgF5KhJBZPJpxWz = this.eszJ2B0a.zPJpxWz();
            PI2oT3rO pI2oT3rO = new PI2oT3rO();
            ZVXB15.eszJ2B0a.eszJ2B0a(pI2oT3rO);
            return pI2oT3rO.aXYSYCVY().eszJ2B0a(xgF5KhJBZPJpxWz);
        } catch (UnsupportedEncodingException e10) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.R2PfpT
    public final R2PfpT zDWsfFRp(Dr1V6Z2y dr1V6Z2y) {
        this.aXYSYCVY = dr1V6Z2y;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.R2PfpT
    public final int zza() {
        return this.eLbhX59K;
    }
}
