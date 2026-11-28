package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.ItX6BnZf;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 extends AAnYcst {
    @Override // org.bouncycastle.crypto.generators.AAnYcst, org.bouncycastle.crypto.HicDZW
    public void aXYSYCVY(ItX6BnZf itX6BnZf) {
        this.eszJ2B0a = itX6BnZf.eszJ2B0a();
        int iAXYSYCVY = (itX6BnZf.aXYSYCVY() + 7) / 8;
        this.aXYSYCVY = iAXYSYCVY;
        if (iAXYSYCVY == 0 || iAXYSYCVY == 21) {
            this.aXYSYCVY = 24;
        } else if (iAXYSYCVY == 14) {
            this.aXYSYCVY = 16;
        } else if (iAXYSYCVY != 24 && iAXYSYCVY != 16) {
            throw new IllegalArgumentException("DESede key must be 192 or 128 bits long.");
        }
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst("DESedeKeyGen", 112, null, org.bouncycastle.crypto.SFMiYa.KEYGEN));
    }

    @Override // org.bouncycastle.crypto.generators.AAnYcst, org.bouncycastle.crypto.HicDZW
    public byte[] eszJ2B0a() {
        int i10 = this.aXYSYCVY;
        byte[] bArr = new byte[i10];
        int i11 = 0;
        while (true) {
            this.eszJ2B0a.nextBytes(bArr);
            Or.LNd998w.osx7Pl0E(bArr);
            i11++;
            if (i11 >= 20 || (!Or.N1vNRFSd.zPJpxWz(bArr, 0, i10) && Or.N1vNRFSd.rjljd6i(bArr, 0))) {
                break;
            }
        }
        if (Or.N1vNRFSd.zPJpxWz(bArr, 0, i10) || !Or.N1vNRFSd.rjljd6i(bArr, 0)) {
            throw new IllegalStateException("Unable to generate DES-EDE key");
        }
        return bArr;
    }
}
