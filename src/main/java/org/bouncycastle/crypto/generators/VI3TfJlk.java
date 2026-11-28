package org.bouncycastle.crypto.generators;

import Or.Db8eU7XV;
import Or.VX4rr;
import org.bouncycastle.crypto.LksRT6;
import org.bouncycastle.crypto.RNKsLmd;

/* JADX INFO: loaded from: classes5.dex */
public class VI3TfJlk extends RNKsLmd {
    public final LksRT6 eszJ2B0a;

    public VI3TfJlk() {
        this(Tr.MY3jR.eszJ2B0a());
    }

    public void aXYSYCVY(byte[] bArr, byte[] bArr2) {
        super.init(bArr, bArr2, 1);
    }

    public final byte[] eszJ2B0a(int i10) {
        int digestSize = this.eszJ2B0a.getDigestSize();
        byte[] bArr = new byte[digestSize];
        byte[] bArr2 = new byte[i10];
        int i11 = 0;
        while (true) {
            LksRT6 lksRT6 = this.eszJ2B0a;
            byte[] bArr3 = this.password;
            lksRT6.update(bArr3, 0, bArr3.length);
            LksRT6 lksRT7 = this.eszJ2B0a;
            byte[] bArr4 = this.salt;
            lksRT7.update(bArr4, 0, bArr4.length);
            this.eszJ2B0a.doFinal(bArr, 0);
            int i12 = i10 > digestSize ? digestSize : i10;
            System.arraycopy(bArr, 0, bArr2, i11, i12);
            i11 += i12;
            i10 -= i12;
            if (i10 == 0) {
                return bArr2;
            }
            this.eszJ2B0a.reset();
            this.eszJ2B0a.update(bArr, 0, digestSize);
        }
    }

    @Override // org.bouncycastle.crypto.RNKsLmd
    public org.bouncycastle.crypto.JQAVH generateDerivedMacParameters(int i10) {
        return generateDerivedParameters(i10);
    }

    @Override // org.bouncycastle.crypto.RNKsLmd
    public org.bouncycastle.crypto.JQAVH generateDerivedParameters(int i10) {
        int i11 = i10 / 8;
        return new VX4rr(eszJ2B0a(i11), 0, i11);
    }

    public VI3TfJlk(LksRT6 lksRT6) {
        this.eszJ2B0a = lksRT6;
    }

    @Override // org.bouncycastle.crypto.RNKsLmd
    public org.bouncycastle.crypto.JQAVH generateDerivedParameters(int i10, int i11) {
        int i12 = i10 / 8;
        int i13 = i11 / 8;
        byte[] bArrEszJ2B0a = eszJ2B0a(i12 + i13);
        return new Db8eU7XV(new VX4rr(bArrEszJ2B0a, 0, i12), bArrEszJ2B0a, i12, i13);
    }
}
