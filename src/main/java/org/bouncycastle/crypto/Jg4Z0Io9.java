package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Jg4Z0Io9 implements Qq2TyU2J {
    @Override // org.bouncycastle.crypto.Qq2TyU2J
    public int aXYSYCVY(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int iZDWsfFRp = zDWsfFRp();
        int iELbhX59K = 0;
        for (int i13 = 0; i13 != i11; i13++) {
            iELbhX59K += eLbhX59K(bArr, i10, bArr2, i12 + iELbhX59K);
            i10 += iZDWsfFRp;
        }
        return iELbhX59K;
    }

    @Override // org.bouncycastle.crypto.Qq2TyU2J
    public int zDWsfFRp() {
        return eszJ2B0a();
    }
}
