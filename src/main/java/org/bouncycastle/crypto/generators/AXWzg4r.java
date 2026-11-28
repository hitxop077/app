package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.ItX6BnZf;

/* JADX INFO: loaded from: classes5.dex */
public class AXWzg4r extends org.bouncycastle.crypto.HicDZW {
    public static void eLbhX59K(byte[] bArr) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("Poly1305 key must be 256 bits.");
        }
        bArr[3] = (byte) (bArr[3] & 15);
        bArr[7] = (byte) (bArr[7] & 15);
        bArr[11] = (byte) (bArr[11] & 15);
        bArr[15] = (byte) (bArr[15] & 15);
        bArr[4] = (byte) (bArr[4] & (-4));
        bArr[8] = (byte) (bArr[8] & (-4));
        bArr[12] = (byte) (bArr[12] & (-4));
    }

    @Override // org.bouncycastle.crypto.HicDZW
    public void aXYSYCVY(ItX6BnZf itX6BnZf) {
        super.aXYSYCVY(new ItX6BnZf(itX6BnZf.eszJ2B0a(), 256));
    }

    @Override // org.bouncycastle.crypto.HicDZW
    public byte[] eszJ2B0a() {
        byte[] bArrEszJ2B0a = super.eszJ2B0a();
        eLbhX59K(bArrEszJ2B0a);
        return bArrEszJ2B0a;
    }
}
