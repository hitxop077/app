package org.bouncycastle.crypto.generators;

import Or.Db8eU7XV;
import Or.VX4rr;
import org.bouncycastle.crypto.LksRT6;
import org.bouncycastle.crypto.RNKsLmd;
import org.bouncycastle.crypto.ZKBAd;

/* JADX INFO: loaded from: classes5.dex */
public class O5Z56VT6 extends RNKsLmd {
    public byte[] aXYSYCVY;
    public ZKBAd eszJ2B0a;

    public O5Z56VT6() {
        this(Tr.MY3jR.eLbhX59K());
    }

    private byte[] aXYSYCVY(int i10) {
        int i11;
        int macSize = this.eszJ2B0a.getMacSize();
        int i12 = ((i10 + macSize) - 1) / macSize;
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[i12 * macSize];
        this.eszJ2B0a.init(new VX4rr(this.password));
        int i13 = 0;
        for (int i14 = 1; i14 <= i12; i14++) {
            while (true) {
                byte b10 = (byte) (bArr[i11] + 1);
                bArr[i11] = b10;
                i11 = b10 == 0 ? i11 - 1 : 3;
            }
            eszJ2B0a(this.salt, this.iterationCount, bArr, bArr2, i13);
            i13 += macSize;
        }
        return bArr2;
    }

    public final void eszJ2B0a(byte[] bArr, int i10, byte[] bArr2, byte[] bArr3, int i11) {
        if (i10 == 0) {
            throw new IllegalArgumentException("iteration count must be at least 1.");
        }
        if (bArr != null) {
            this.eszJ2B0a.update(bArr, 0, bArr.length);
        }
        this.eszJ2B0a.update(bArr2, 0, bArr2.length);
        this.eszJ2B0a.doFinal(this.aXYSYCVY, 0);
        byte[] bArr4 = this.aXYSYCVY;
        System.arraycopy(bArr4, 0, bArr3, i11, bArr4.length);
        for (int i12 = 1; i12 < i10; i12++) {
            ZKBAd zKBAd = this.eszJ2B0a;
            byte[] bArr5 = this.aXYSYCVY;
            zKBAd.update(bArr5, 0, bArr5.length);
            this.eszJ2B0a.doFinal(this.aXYSYCVY, 0);
            int i13 = 0;
            while (true) {
                byte[] bArr6 = this.aXYSYCVY;
                if (i13 != bArr6.length) {
                    int i14 = i11 + i13;
                    bArr3[i14] = (byte) (bArr6[i13] ^ bArr3[i14]);
                    i13++;
                }
            }
        }
    }

    @Override // org.bouncycastle.crypto.RNKsLmd
    public org.bouncycastle.crypto.JQAVH generateDerivedMacParameters(int i10) {
        return generateDerivedParameters(i10);
    }

    @Override // org.bouncycastle.crypto.RNKsLmd
    public org.bouncycastle.crypto.JQAVH generateDerivedParameters(int i10) {
        int i11 = i10 / 8;
        return new VX4rr(aXYSYCVY(i11), 0, i11);
    }

    public O5Z56VT6(LksRT6 lksRT6) {
        Jr.W7Cnq5 w7Cnq5 = new Jr.W7Cnq5(lksRT6);
        this.eszJ2B0a = w7Cnq5;
        this.aXYSYCVY = new byte[w7Cnq5.getMacSize()];
    }

    @Override // org.bouncycastle.crypto.RNKsLmd
    public org.bouncycastle.crypto.JQAVH generateDerivedParameters(int i10, int i11) {
        int i12 = i10 / 8;
        int i13 = i11 / 8;
        byte[] bArrAXYSYCVY = aXYSYCVY(i12 + i13);
        return new Db8eU7XV(new VX4rr(bArrAXYSYCVY, 0, i12), bArrAXYSYCVY, i12, i13);
    }
}
