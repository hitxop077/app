package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ArqY6z extends S104V {
    public final AtomicReferenceFieldUpdater aXYSYCVY;
    public final AtomicReferenceFieldUpdater eLbhX59K;
    public final AtomicReferenceFieldUpdater eszJ2B0a;
    public final AtomicReferenceFieldUpdater ivfTYNl;
    public final AtomicReferenceFieldUpdater zDWsfFRp;

    public ArqY6z(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        super(null);
        this.eszJ2B0a = atomicReferenceFieldUpdater;
        this.aXYSYCVY = atomicReferenceFieldUpdater2;
        this.eLbhX59K = atomicReferenceFieldUpdater3;
        this.zDWsfFRp = atomicReferenceFieldUpdater4;
        this.ivfTYNl = atomicReferenceFieldUpdater5;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.S104V
    public final LV4CzgpJ aXYSYCVY(GAJbYy gAJbYy, LV4CzgpJ lV4CzgpJ) {
        return (LV4CzgpJ) this.eLbhX59K.getAndSet(gAJbYy, lV4CzgpJ);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.S104V
    public final boolean dUI84(GAJbYy gAJbYy, LV4CzgpJ lV4CzgpJ, LV4CzgpJ lV4CzgpJ2) {
        return KPH7ZX6.eszJ2B0a(this.eLbhX59K, gAJbYy, lV4CzgpJ, lV4CzgpJ2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.S104V
    public final void eLbhX59K(LV4CzgpJ lV4CzgpJ, LV4CzgpJ lV4CzgpJ2) {
        this.aXYSYCVY.lazySet(lV4CzgpJ, lV4CzgpJ2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.S104V
    public final DuA2vx eszJ2B0a(GAJbYy gAJbYy, DuA2vx duA2vx) {
        return (DuA2vx) this.zDWsfFRp.getAndSet(gAJbYy, duA2vx);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.S104V
    public final boolean ivfTYNl(GAJbYy gAJbYy, DuA2vx duA2vx, DuA2vx duA2vx2) {
        return KPH7ZX6.eszJ2B0a(this.zDWsfFRp, gAJbYy, duA2vx, duA2vx2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.S104V
    public final boolean osx7Pl0E(GAJbYy gAJbYy, Object obj, Object obj2) {
        return KPH7ZX6.eszJ2B0a(this.ivfTYNl, gAJbYy, obj, obj2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.S104V
    public final void zDWsfFRp(LV4CzgpJ lV4CzgpJ, Thread thread) {
        this.eszJ2B0a.lazySet(lV4CzgpJ, thread);
    }
}
