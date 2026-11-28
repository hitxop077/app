package com.google.android.play.integrity.internal;

import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ZQB7k extends Kuh1mAB7 {
    public final /* synthetic */ Kuh1mAB7 gmzPK;
    public final /* synthetic */ a4dh7ol.HicDZW vo5p9AUA;
    public final /* synthetic */ XbU7b zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZQB7k(XbU7b xbU7b, a4dh7ol.HicDZW hicDZW, a4dh7ol.HicDZW hicDZW2, Kuh1mAB7 kuh1mAB7) {
        super(hicDZW);
        this.vo5p9AUA = hicDZW2;
        this.gmzPK = kuh1mAB7;
        Objects.requireNonNull(xbU7b);
        this.zYD7SXW6 = xbU7b;
    }

    @Override // com.google.android.play.integrity.internal.Kuh1mAB7
    public final void aXYSYCVY() {
        XbU7b xbU7b = this.zYD7SXW6;
        synchronized (xbU7b.osx7Pl0E) {
            try {
                XbU7b.mTWLV(xbU7b, this.vo5p9AUA);
                if (xbU7b.q1ORKN.getAndIncrement() > 0) {
                    xbU7b.aXYSYCVY.zDWsfFRp("Already connected to the service.", new Object[0]);
                }
                XbU7b.jAM6dcNA(xbU7b, this.gmzPK);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
