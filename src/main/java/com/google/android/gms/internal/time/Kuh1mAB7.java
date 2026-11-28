package com.google.android.gms.internal.time;

import com.google.android.gms.tasks.Task;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Kuh1mAB7 implements cfjx7a8d.LNd998w {
    public final YcfoFJkg aXYSYCVY;
    public final Object eLbhX59K = new Object();
    public final LksRT6 eszJ2B0a;
    public boolean ivfTYNl;
    public final GMtmhHQ zDWsfFRp;

    public Kuh1mAB7(LksRT6 lksRT6, YcfoFJkg ycfoFJkg) {
        Objects.requireNonNull(lksRT6);
        this.eszJ2B0a = lksRT6;
        Objects.requireNonNull(ycfoFJkg);
        this.aXYSYCVY = ycfoFJkg;
        GMtmhHQ gMtmhHQ = new GMtmhHQ() { // from class: com.google.android.gms.internal.time.FsJiNjAN
            @Override // com.google.android.gms.internal.time.GMtmhHQ
            public final void eszJ2B0a(H8UuVVi h8UuVVi) {
                Kuh1mAB7.eLbhX59K(this.eszJ2B0a, h8UuVVi);
            }
        };
        this.zDWsfFRp = gMtmhHQ;
        lksRT6.eszJ2B0a(gMtmhHQ);
    }

    public static /* synthetic */ void eLbhX59K(Kuh1mAB7 kuh1mAB7, H8UuVVi h8UuVVi) {
        synchronized (kuh1mAB7.eLbhX59K) {
            try {
                if (kuh1mAB7.ivfTYNl) {
                    return;
                }
                QLaNltKD qLaNltKD = new QLaNltKD(h8UuVVi);
                YcfoFJkg ycfoFJkg = kuh1mAB7.aXYSYCVY;
                Objects.requireNonNull(ycfoFJkg);
                ycfoFJkg.osx7Pl0E(qLaNltKD);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Task aXYSYCVY() {
        synchronized (this.eLbhX59K) {
            try {
                if (this.ivfTYNl) {
                    return a4dh7ol.Lx1jI.osx7Pl0E(null);
                }
                this.aXYSYCVY.ivfTYNl();
                this.ivfTYNl = true;
                return this.eszJ2B0a.zza();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // cfjx7a8d.LNd998w
    public final cuinv0ii.AAnYcst eszJ2B0a() {
        cuinv0ii.AAnYcst aAnYcst;
        synchronized (this.eLbhX59K) {
            zDWsfFRp();
            aAnYcst = (cuinv0ii.AAnYcst) this.aXYSYCVY.eLbhX59K();
        }
        return aAnYcst;
    }

    public final void finalize() throws Throwable {
        synchronized (this.eLbhX59K) {
            try {
                if (!this.ivfTYNl) {
                    ((ANdw3bYe) Lx1jI.eszJ2B0a.osx7Pl0E()).eszJ2B0a("TrustedTimeClientAdapter.finalize() causing dispose()");
                    aXYSYCVY();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        super.finalize();
    }

    public final String toString() {
        String str;
        synchronized (this.eLbhX59K) {
            str = "TrustedTimeClientAdapter{internalTimeSignalSupplier=" + String.valueOf(this.eszJ2B0a) + ", apiListenersManager=" + String.valueOf(this.aXYSYCVY) + ", disposed=" + this.ivfTYNl + "}";
        }
        return str;
    }

    public final void zDWsfFRp() {
        if (this.ivfTYNl) {
            throw new IllegalStateException("dispose() has been called");
        }
    }
}
