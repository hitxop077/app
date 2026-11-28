package com.google.android.gms.internal.time;

import com.google.android.gms.tasks.Task;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class I1KGSb0S {
    public final Jg4Z0Io9 aXYSYCVY;
    public final /* synthetic */ UjGBKKw eLbhX59K;
    public final LksRT6 eszJ2B0a;

    public I1KGSb0S(UjGBKKw ujGBKKw, LksRT6 lksRT6, final Jg4Z0Io9 jg4Z0Io9) {
        this.eLbhX59K = ujGBKKw;
        Objects.requireNonNull(lksRT6);
        this.eszJ2B0a = lksRT6;
        Objects.requireNonNull(jg4Z0Io9);
        this.aXYSYCVY = jg4Z0Io9;
        lksRT6.eszJ2B0a(new GMtmhHQ() { // from class: com.google.android.gms.internal.time.RNKsLmd
            @Override // com.google.android.gms.internal.time.GMtmhHQ
            public final void eszJ2B0a(H8UuVVi h8UuVVi) {
                jg4Z0Io9.osx7Pl0E(h8UuVVi);
            }
        });
    }

    public final void aXYSYCVY(GMtmhHQ gMtmhHQ) {
        this.aXYSYCVY.zDWsfFRp(gMtmhHQ);
    }

    public final void eLbhX59K(GMtmhHQ gMtmhHQ) {
        this.aXYSYCVY.dUI84(gMtmhHQ);
    }

    public final Task eszJ2B0a() {
        if (!UjGBKKw.ivfTYNl(this.eLbhX59K)) {
            return a4dh7ol.Lx1jI.osx7Pl0E(null);
        }
        ((ANdw3bYe) Lx1jI.eszJ2B0a.osx7Pl0E()).eszJ2B0a("Disposing of shared InternalTimeSignalSupplier instance");
        this.aXYSYCVY.ivfTYNl();
        return this.eszJ2B0a.zza();
    }

    public final String toString() {
        String str;
        synchronized (this.eLbhX59K.eszJ2B0a) {
            str = "ShareableTimeSignalSupplierAdapter{ShareableTimeSignalSupplierManager.this=" + this.eLbhX59K.toString() + ",delegate=" + String.valueOf(this.eszJ2B0a) + ", internalListenersManager=" + String.valueOf(this.aXYSYCVY) + "}";
        }
        return str;
    }
}
