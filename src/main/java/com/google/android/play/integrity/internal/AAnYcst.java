package com.google.android.play.integrity.internal;

import android.os.IBinder;
import android.os.IInterface;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst extends Kuh1mAB7 {
    public final /* synthetic */ LNd998w gmzPK;
    public final /* synthetic */ IBinder vo5p9AUA;

    public AAnYcst(LNd998w lNd998w, IBinder iBinder) {
        this.vo5p9AUA = iBinder;
        Objects.requireNonNull(lNd998w);
        this.gmzPK = lNd998w;
    }

    @Override // com.google.android.play.integrity.internal.Kuh1mAB7
    public final void aXYSYCVY() {
        XbU7b xbU7b = this.gmzPK.njNibPNp;
        xbU7b.uYRSwDm = (IInterface) xbU7b.rjljd6i.eszJ2B0a(this.vo5p9AUA);
        XbU7b.rtsRj(xbU7b);
        xbU7b.dUI84 = false;
        Iterator it2 = xbU7b.zDWsfFRp.iterator();
        while (it2.hasNext()) {
            ((Runnable) it2.next()).run();
        }
        xbU7b.zDWsfFRp.clear();
    }
}
