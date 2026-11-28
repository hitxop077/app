package com.google.android.gms.internal.mlkit_common;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class UvR31Td implements PGzD6265 {
    public final Q.AAnYcst aXYSYCVY;
    public final GMtmhHQ eLbhX59K;
    public Q.AAnYcst eszJ2B0a;

    public UvR31Td(Context context, GMtmhHQ gMtmhHQ) {
        this.eLbhX59K = gMtmhHQ;
        mf6yt.MY3jR mY3jR = mf6yt.MY3jR.dUI84;
        hd07qwtb.JmXmcSi.osx7Pl0E(context);
        final qszy7qz.JQAVH jqavhDUI84 = hd07qwtb.JmXmcSi.eLbhX59K().dUI84(mY3jR);
        if (mY3jR.eszJ2B0a().contains(qszy7qz.RFQ3AA8.aXYSYCVY("json"))) {
            this.eszJ2B0a = new p489q.XR9Xco(new Q.AAnYcst() { // from class: com.google.android.gms.internal.mlkit_common.I1KGSb0S
                @Override // Q.AAnYcst
                public final Object get() {
                    return jqavhDUI84.eszJ2B0a("FIREBASE_ML_SDK", byte[].class, qszy7qz.RFQ3AA8.aXYSYCVY("json"), new qszy7qz.GU39Hcg() { // from class: com.google.android.gms.internal.mlkit_common.QChIE25g
                        @Override // qszy7qz.GU39Hcg
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.aXYSYCVY = new p489q.XR9Xco(new Q.AAnYcst() { // from class: com.google.android.gms.internal.mlkit_common.UjGBKKw
            @Override // Q.AAnYcst
            public final Object get() {
                return jqavhDUI84.eszJ2B0a("FIREBASE_ML_SDK", byte[].class, qszy7qz.RFQ3AA8.aXYSYCVY("proto"), new qszy7qz.GU39Hcg() { // from class: com.google.android.gms.internal.mlkit_common.RNKsLmd
                    @Override // qszy7qz.GU39Hcg
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }
}
