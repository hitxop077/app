package com.google.android.gms.internal.mlkit_vision_text_common;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Qhv76 implements LiQxZ8 {
    public final Q.AAnYcst aXYSYCVY;
    public final W7ePUN eLbhX59K;
    public Q.AAnYcst eszJ2B0a;

    public Qhv76(Context context, W7ePUN w7ePUN) {
        this.eLbhX59K = w7ePUN;
        mf6yt.MY3jR mY3jR = mf6yt.MY3jR.dUI84;
        hd07qwtb.JmXmcSi.osx7Pl0E(context);
        final qszy7qz.JQAVH jqavhDUI84 = hd07qwtb.JmXmcSi.eLbhX59K().dUI84(mY3jR);
        if (mY3jR.eszJ2B0a().contains(qszy7qz.RFQ3AA8.aXYSYCVY("json"))) {
            this.eszJ2B0a = new p489q.XR9Xco(new Q.AAnYcst() { // from class: com.google.android.gms.internal.mlkit_vision_text_common.QijDsxJ
                @Override // Q.AAnYcst
                public final Object get() {
                    return jqavhDUI84.eszJ2B0a("FIREBASE_ML_SDK", byte[].class, qszy7qz.RFQ3AA8.aXYSYCVY("json"), new qszy7qz.GU39Hcg() { // from class: com.google.android.gms.internal.mlkit_vision_text_common.AQlgAz
                        @Override // qszy7qz.GU39Hcg
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.aXYSYCVY = new p489q.XR9Xco(new Q.AAnYcst() { // from class: com.google.android.gms.internal.mlkit_vision_text_common.THffL
            @Override // Q.AAnYcst
            public final Object get() {
                return jqavhDUI84.eszJ2B0a("FIREBASE_ML_SDK", byte[].class, qszy7qz.RFQ3AA8.aXYSYCVY("proto"), new qszy7qz.GU39Hcg() { // from class: com.google.android.gms.internal.mlkit_vision_text_common.MkDAk
                    @Override // qszy7qz.GU39Hcg
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    public static qszy7qz.LNd998w aXYSYCVY(W7ePUN w7ePUN, R2PfpT r2PfpT) {
        int iEszJ2B0a = w7ePUN.eszJ2B0a();
        return r2PfpT.zza() != 0 ? qszy7qz.LNd998w.osx7Pl0E(r2PfpT.eszJ2B0a(iEszJ2B0a, false)) : qszy7qz.LNd998w.oZ7qYn(r2PfpT.eszJ2B0a(iEszJ2B0a, false));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.LiQxZ8
    public final void eszJ2B0a(R2PfpT r2PfpT) {
        if (this.eLbhX59K.eszJ2B0a() != 0) {
            ((qszy7qz.HicDZW) this.aXYSYCVY.get()).aXYSYCVY(aXYSYCVY(this.eLbhX59K, r2PfpT));
            return;
        }
        Q.AAnYcst aAnYcst = this.eszJ2B0a;
        if (aAnYcst != null) {
            ((qszy7qz.HicDZW) aAnYcst.get()).aXYSYCVY(aXYSYCVY(this.eLbhX59K, r2PfpT));
        }
    }
}
