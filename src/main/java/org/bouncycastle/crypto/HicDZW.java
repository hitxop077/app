package org.bouncycastle.crypto;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class HicDZW {
    public int aXYSYCVY;
    public SecureRandom eszJ2B0a;

    public void aXYSYCVY(ItX6BnZf itX6BnZf) {
        this.eszJ2B0a = itX6BnZf.eszJ2B0a();
        this.aXYSYCVY = (itX6BnZf.aXYSYCVY() + 7) / 8;
        Gyx10a.eszJ2B0a(new Dr.AAnYcst("SymKeyGen", itX6BnZf.aXYSYCVY()));
    }

    public byte[] eszJ2B0a() {
        byte[] bArr = new byte[this.aXYSYCVY];
        this.eszJ2B0a.nextBytes(bArr);
        return bArr;
    }
}
