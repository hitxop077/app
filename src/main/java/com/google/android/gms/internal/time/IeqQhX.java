package com.google.android.gms.internal.time;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class IeqQhX extends Acgsei {
    public static final IeqQhX aXYSYCVY = new IeqQhX(Acgsei.eLbhX59K());
    public final AtomicReference eszJ2B0a;

    public IeqQhX(Acgsei acgsei) {
        this.eszJ2B0a = new AtomicReference(acgsei);
    }

    public static final IeqQhX zDWsfFRp() {
        return aXYSYCVY;
    }

    @Override // com.google.android.gms.internal.time.Acgsei
    public final Kzoay5 aXYSYCVY() {
        return ((Acgsei) this.eszJ2B0a.get()).aXYSYCVY();
    }

    @Override // com.google.android.gms.internal.time.Acgsei
    public final XVd5q eszJ2B0a() {
        return ((Acgsei) this.eszJ2B0a.get()).eszJ2B0a();
    }
}
