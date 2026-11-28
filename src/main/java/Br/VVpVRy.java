package Br;

import Or.Ctz0A;
import Or.FjjWA4N;
import org.bouncycastle.crypto.UjGBKKw;

/* JADX INFO: loaded from: classes5.dex */
public class VVpVRy implements UjGBKKw {
    public FjjWA4N aXYSYCVY;
    public final UjGBKKw eszJ2B0a;

    public VVpVRy(UjGBKKw ujGBKKw) {
        this.eszJ2B0a = ujGBKKw;
    }

    @Override // org.bouncycastle.crypto.UjGBKKw
    public int aXYSYCVY() {
        return this.eszJ2B0a.aXYSYCVY() * 2;
    }

    @Override // org.bouncycastle.crypto.UjGBKKw
    public void eszJ2B0a(org.bouncycastle.crypto.JQAVH jqavh, byte[] bArr, int i10) {
        Ctz0A ctz0A = (Ctz0A) jqavh;
        this.eszJ2B0a.init(this.aXYSYCVY.eszJ2B0a());
        this.eszJ2B0a.eszJ2B0a(ctz0A.eszJ2B0a(), bArr, i10);
        this.eszJ2B0a.init(this.aXYSYCVY.aXYSYCVY());
        this.eszJ2B0a.eszJ2B0a(ctz0A.aXYSYCVY(), bArr, i10 + this.eszJ2B0a.aXYSYCVY());
    }

    @Override // org.bouncycastle.crypto.UjGBKKw
    public void init(org.bouncycastle.crypto.JQAVH jqavh) {
        FjjWA4N fjjWA4N = (FjjWA4N) jqavh;
        this.aXYSYCVY = fjjWA4N;
        this.eszJ2B0a.init(fjjWA4N.aXYSYCVY());
    }
}
