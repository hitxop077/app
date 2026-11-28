package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.ItX6BnZf;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst extends org.bouncycastle.crypto.HicDZW {
    @Override // org.bouncycastle.crypto.HicDZW
    public void aXYSYCVY(ItX6BnZf itX6BnZf) {
        super.aXYSYCVY(itX6BnZf);
        int i10 = this.aXYSYCVY;
        if (i10 == 0 || i10 == 7) {
            this.aXYSYCVY = 8;
        } else if (i10 != 8) {
            throw new IllegalArgumentException("DES key must be 64 bits long.");
        }
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(new Dr.AAnYcst("DESKeyGen", 56, null, org.bouncycastle.crypto.SFMiYa.KEYGEN));
    }

    @Override // org.bouncycastle.crypto.HicDZW
    public byte[] eszJ2B0a() {
        byte[] bArr = new byte[8];
        do {
            this.eszJ2B0a.nextBytes(bArr);
            Or.LNd998w.osx7Pl0E(bArr);
        } while (Or.LNd998w.ivfTYNl(bArr, 0));
        return bArr;
    }
}
