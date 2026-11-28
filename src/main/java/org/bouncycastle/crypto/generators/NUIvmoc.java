package org.bouncycastle.crypto.generators;

import Or.Db8eU7XV;
import Or.VX4rr;
import org.bouncycastle.crypto.LksRT6;
import org.bouncycastle.crypto.RNKsLmd;

/* JADX INFO: loaded from: classes5.dex */
public class NUIvmoc extends RNKsLmd {
    public LksRT6 eszJ2B0a;

    public NUIvmoc(LksRT6 lksRT6) {
        this.eszJ2B0a = lksRT6;
    }

    public final byte[] eszJ2B0a() {
        int digestSize = this.eszJ2B0a.getDigestSize();
        byte[] bArr = new byte[digestSize];
        LksRT6 lksRT6 = this.eszJ2B0a;
        byte[] bArr2 = this.password;
        lksRT6.update(bArr2, 0, bArr2.length);
        LksRT6 lksRT7 = this.eszJ2B0a;
        byte[] bArr3 = this.salt;
        lksRT7.update(bArr3, 0, bArr3.length);
        this.eszJ2B0a.doFinal(bArr, 0);
        for (int i10 = 1; i10 < this.iterationCount; i10++) {
            this.eszJ2B0a.update(bArr, 0, digestSize);
            this.eszJ2B0a.doFinal(bArr, 0);
        }
        return bArr;
    }

    @Override // org.bouncycastle.crypto.RNKsLmd
    public org.bouncycastle.crypto.JQAVH generateDerivedMacParameters(int i10) {
        return generateDerivedParameters(i10);
    }

    @Override // org.bouncycastle.crypto.RNKsLmd
    public org.bouncycastle.crypto.JQAVH generateDerivedParameters(int i10) {
        int i11 = i10 / 8;
        if (i11 <= this.eszJ2B0a.getDigestSize()) {
            return new VX4rr(eszJ2B0a(), 0, i11);
        }
        throw new IllegalArgumentException("Can't generate a derived key " + i11 + " bytes long.");
    }

    @Override // org.bouncycastle.crypto.RNKsLmd
    public org.bouncycastle.crypto.JQAVH generateDerivedParameters(int i10, int i11) {
        int i12 = i10 / 8;
        int i13 = i11 / 8;
        int i14 = i12 + i13;
        if (i14 <= this.eszJ2B0a.getDigestSize()) {
            byte[] bArrEszJ2B0a = eszJ2B0a();
            return new Db8eU7XV(new VX4rr(bArrEszJ2B0a, 0, i12), bArrEszJ2B0a, i12, i13);
        }
        throw new IllegalArgumentException("Can't generate a derived key " + i14 + " bytes long.");
    }
}
