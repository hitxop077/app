package com.google.android.gms.internal.mlkit_vision_common;

import android.content.Context;
import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class S8B65 implements GUko5pr {
    public final Q.AAnYcst aXYSYCVY;
    public final RnbdIhH eLbhX59K;
    public Q.AAnYcst eszJ2B0a;

    public S8B65(Context context, RnbdIhH rnbdIhH) {
        this.eLbhX59K = rnbdIhH;
        mf6yt.MY3jR mY3jR = mf6yt.MY3jR.dUI84;
        hd07qwtb.JmXmcSi.osx7Pl0E(context);
        final qszy7qz.JQAVH jqavhDUI84 = hd07qwtb.JmXmcSi.eLbhX59K().dUI84(mY3jR);
        if (mY3jR.eszJ2B0a().contains(qszy7qz.RFQ3AA8.aXYSYCVY("json"))) {
            this.eszJ2B0a = new p489q.XR9Xco(new Q.AAnYcst() { // from class: com.google.android.gms.internal.mlkit_vision_common.ZVXB15
                @Override // Q.AAnYcst
                public final Object get() {
                    return jqavhDUI84.eszJ2B0a("FIREBASE_ML_SDK", byte[].class, qszy7qz.RFQ3AA8.aXYSYCVY("json"), new qszy7qz.GU39Hcg() { // from class: com.google.android.gms.internal.mlkit_vision_common.AEY8zQq
                        @Override // qszy7qz.GU39Hcg
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.aXYSYCVY = new p489q.XR9Xco(new Q.AAnYcst() { // from class: com.google.android.gms.internal.mlkit_vision_common.LWoSaCGL
            @Override // Q.AAnYcst
            public final Object get() {
                return jqavhDUI84.eszJ2B0a(tqdchUKWAvwgVj.XJrHTMhJL, byte[].class, qszy7qz.RFQ3AA8.aXYSYCVY("proto"), new qszy7qz.GU39Hcg() { // from class: com.google.android.gms.internal.mlkit_vision_common.BCEZ1ax
                    @Override // qszy7qz.GU39Hcg
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    public static qszy7qz.LNd998w aXYSYCVY(RnbdIhH rnbdIhH, UqxrpY uqxrpY) {
        return qszy7qz.LNd998w.oZ7qYn(uqxrpY.aXYSYCVY(rnbdIhH.eszJ2B0a(), false));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.GUko5pr
    public final void eszJ2B0a(UqxrpY uqxrpY) {
        if (this.eLbhX59K.eszJ2B0a() != 0) {
            ((qszy7qz.HicDZW) this.aXYSYCVY.get()).aXYSYCVY(aXYSYCVY(this.eLbhX59K, uqxrpY));
            return;
        }
        Q.AAnYcst aAnYcst = this.eszJ2B0a;
        if (aAnYcst != null) {
            ((qszy7qz.HicDZW) aAnYcst.get()).aXYSYCVY(aXYSYCVY(this.eLbhX59K, uqxrpY));
        }
    }
}
