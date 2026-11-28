package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GUko5pr implements FL9zl3 {
    public static ND6vh eLbhX59K(Object obj, long j10) {
        return (ND6vh) A7mylo.nyeBEo(obj, j10);
    }

    @Override // com.google.android.gms.internal.measurement.FL9zl3
    public final void aXYSYCVY(Object obj, long j10) {
        eLbhX59K(obj, j10).zzb();
    }

    @Override // com.google.android.gms.internal.measurement.FL9zl3
    public final void eszJ2B0a(Object obj, Object obj2, long j10) {
        ND6vh nD6vhELbhX59K = eLbhX59K(obj, j10);
        ND6vh nD6vhELbhX59K2 = eLbhX59K(obj2, j10);
        int size = nD6vhELbhX59K.size();
        int size2 = nD6vhELbhX59K2.size();
        if (size > 0 && size2 > 0) {
            if (!nD6vhELbhX59K.eszJ2B0a()) {
                nD6vhELbhX59K = nD6vhELbhX59K.osx7Pl0E(size2 + size);
            }
            nD6vhELbhX59K.addAll(nD6vhELbhX59K2);
        }
        if (size > 0) {
            nD6vhELbhX59K2 = nD6vhELbhX59K;
        }
        A7mylo.zPJpxWz(obj, j10, nD6vhELbhX59K2);
    }
}
