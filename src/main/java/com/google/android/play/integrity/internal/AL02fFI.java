package com.google.android.play.integrity.internal;

import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AL02fFI extends Kuh1mAB7 {
    public final /* synthetic */ XbU7b vo5p9AUA;

    public AL02fFI(XbU7b xbU7b) {
        Objects.requireNonNull(xbU7b);
        this.vo5p9AUA = xbU7b;
    }

    @Override // com.google.android.play.integrity.internal.Kuh1mAB7
    public final void aXYSYCVY() {
        XbU7b xbU7b = this.vo5p9AUA;
        synchronized (xbU7b.osx7Pl0E) {
            try {
                if (xbU7b.q1ORKN.get() > 0 && xbU7b.q1ORKN.decrementAndGet() > 0) {
                    xbU7b.aXYSYCVY.zDWsfFRp("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                if (xbU7b.uYRSwDm != null) {
                    xbU7b.aXYSYCVY.zDWsfFRp("Unbind from service.", new Object[0]);
                    xbU7b.eszJ2B0a.unbindService(xbU7b.uTIfLNK0);
                    xbU7b.dUI84 = false;
                    xbU7b.uYRSwDm = null;
                    xbU7b.uTIfLNK0 = null;
                }
                xbU7b.c1pvtY();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
