package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes5.dex */
public class RkdvoZ {
    public AliKj1I aXYSYCVY;
    public AAnYcst eszJ2B0a;

    public RkdvoZ(AAnYcst aAnYcst, AliKj1I aliKj1I) {
        this.eszJ2B0a = aAnYcst;
        this.aXYSYCVY = aliKj1I;
    }

    public AAnYcst aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public byte[] eszJ2B0a() {
        return this.aXYSYCVY.getEncoded(this.eszJ2B0a.aXYSYCVY());
    }
}
