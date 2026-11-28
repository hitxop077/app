package com.google.android.play.core.integrity;

import android.text.TextUtils;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class EY5bX implements RFQ3AA8 {
    public final ZnYtB8l aXYSYCVY;
    public final Kuh1mAB7 eszJ2B0a;

    public EY5bX(Kuh1mAB7 kuh1mAB7, ZnYtB8l znYtB8l) {
        this.eszJ2B0a = kuh1mAB7;
        this.aXYSYCVY = znYtB8l;
    }

    @Override // com.google.android.play.core.integrity.RFQ3AA8
    public final Task aXYSYCVY(RFQ3AA8.AAnYcst aAnYcst) {
        return this.eszJ2B0a.ivfTYNl(aAnYcst);
    }

    @Override // com.google.android.play.core.integrity.RFQ3AA8
    public final Task eszJ2B0a(final RFQ3AA8.MY3jR mY3jR) {
        mY3jR.zDWsfFRp();
        if (TextUtils.isEmpty(null)) {
            return this.eszJ2B0a.osx7Pl0E(mY3jR.aXYSYCVY(), mY3jR.eszJ2B0a()).rtsRj(new a4dh7ol.GU39Hcg() { // from class: com.google.android.play.core.integrity.ZKBAd
                @Override // a4dh7ol.GU39Hcg
                public final Task eszJ2B0a(Object obj) {
                    EY5bX eY5bX = this.eszJ2B0a;
                    RFQ3AA8.MY3jR mY3jR2 = mY3jR;
                    return a4dh7ol.Lx1jI.osx7Pl0E(new VX4rr(eY5bX.aXYSYCVY, mY3jR2.aXYSYCVY(), ((Long) obj).longValue(), mY3jR2.eszJ2B0a()));
                }
            });
        }
        try {
            ZnYtB8l znYtB8l = this.aXYSYCVY;
            long jAXYSYCVY = mY3jR.aXYSYCVY();
            mY3jR.zDWsfFRp();
            return a4dh7ol.Lx1jI.osx7Pl0E(new VX4rr(znYtB8l, jAXYSYCVY, Long.parseLong(null), mY3jR.eszJ2B0a()));
        } catch (NumberFormatException e10) {
            return a4dh7ol.Lx1jI.ivfTYNl(e10);
        }
    }
}
