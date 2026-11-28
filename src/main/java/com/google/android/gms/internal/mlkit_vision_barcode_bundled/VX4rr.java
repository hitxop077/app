package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class VX4rr implements FgkUs1 {
    protected int zza = 0;

    public final byte[] ivfTYNl() {
        try {
            int iEszJ2B0a = eszJ2B0a();
            byte[] bArr = new byte[iEszJ2B0a];
            FjjWA4N fjjWA4N = new FjjWA4N(bArr, 0, iEszJ2B0a);
            aXYSYCVY(fjjWA4N);
            fjjWA4N.eLbhX59K();
            return bArr;
        } catch (IOException e10) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e10);
        }
    }

    public abstract int zDWsfFRp(SUkpKn2 sUkpKn2);
}
