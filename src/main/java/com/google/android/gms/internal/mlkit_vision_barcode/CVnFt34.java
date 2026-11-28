package com.google.android.gms.internal.mlkit_vision_barcode;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class CVnFt34 implements OnA77TW {
    public final Q.AAnYcst aXYSYCVY;
    public final U29Z6dm eLbhX59K;
    public Q.AAnYcst eszJ2B0a;

    public CVnFt34(Context context, U29Z6dm u29Z6dm) {
        this.eLbhX59K = u29Z6dm;
        mf6yt.MY3jR mY3jR = mf6yt.MY3jR.dUI84;
        hd07qwtb.JmXmcSi.osx7Pl0E(context);
        final qszy7qz.JQAVH jqavhDUI84 = hd07qwtb.JmXmcSi.eLbhX59K().dUI84(mY3jR);
        if (mY3jR.eszJ2B0a().contains(qszy7qz.RFQ3AA8.aXYSYCVY("json"))) {
            this.eszJ2B0a = new p489q.XR9Xco(new Q.AAnYcst() { // from class: com.google.android.gms.internal.mlkit_vision_barcode.LIHzAH
                @Override // Q.AAnYcst
                public final Object get() {
                    return jqavhDUI84.eszJ2B0a("FIREBASE_ML_SDK", byte[].class, qszy7qz.RFQ3AA8.aXYSYCVY("json"), new qszy7qz.GU39Hcg() { // from class: com.google.android.gms.internal.mlkit_vision_barcode.WLBae6
                        @Override // qszy7qz.GU39Hcg
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.aXYSYCVY = new p489q.XR9Xco(new Q.AAnYcst() { // from class: com.google.android.gms.internal.mlkit_vision_barcode.A5leuy6
            @Override // Q.AAnYcst
            public final Object get() {
                return jqavhDUI84.eszJ2B0a("FIREBASE_ML_SDK", byte[].class, qszy7qz.RFQ3AA8.aXYSYCVY("proto"), new qszy7qz.GU39Hcg() { // from class: com.google.android.gms.internal.mlkit_vision_barcode.S973Qs5
                    @Override // qszy7qz.GU39Hcg
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    public static qszy7qz.LNd998w aXYSYCVY(U29Z6dm u29Z6dm, PRSqf pRSqf) {
        int iEszJ2B0a = u29Z6dm.eszJ2B0a();
        return pRSqf.zza() != 0 ? qszy7qz.LNd998w.osx7Pl0E(pRSqf.eszJ2B0a(iEszJ2B0a, false)) : qszy7qz.LNd998w.oZ7qYn(pRSqf.eszJ2B0a(iEszJ2B0a, false));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.OnA77TW
    public final void eszJ2B0a(PRSqf pRSqf) {
        if (this.eLbhX59K.eszJ2B0a() != 0) {
            ((qszy7qz.HicDZW) this.aXYSYCVY.get()).aXYSYCVY(aXYSYCVY(this.eLbhX59K, pRSqf));
            return;
        }
        Q.AAnYcst aAnYcst = this.eszJ2B0a;
        if (aAnYcst != null) {
            ((qszy7qz.HicDZW) aAnYcst.get()).aXYSYCVY(aXYSYCVY(this.eLbhX59K, pRSqf));
        }
    }
}
