package Br;

import Or.CPitRVD;
import Or.Wg91SLQ;
import java.math.BigInteger;
import org.bouncycastle.crypto.UjGBKKw;

/* JADX INFO: loaded from: classes5.dex */
public class Bv3FS implements org.bouncycastle.crypto.LNd998w {
    public UjGBKKw aXYSYCVY;
    public int eLbhX59K = 0;
    public Or.AAnYcst eszJ2B0a;

    @Override // org.bouncycastle.crypto.LNd998w
    public int aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // org.bouncycastle.crypto.LNd998w
    public BigInteger eszJ2B0a(org.bouncycastle.crypto.JQAVH jqavh) {
        byte[] bArr = new byte[this.eLbhX59K];
        this.aXYSYCVY.eszJ2B0a(jqavh, bArr, 0);
        return new BigInteger(1, bArr);
    }

    @Override // org.bouncycastle.crypto.LNd998w
    public void init(org.bouncycastle.crypto.JQAVH jqavh) {
        UjGBKKw lx1jI;
        if (jqavh instanceof CPitRVD) {
            this.eLbhX59K = 32;
            lx1jI = new JQAVH();
        } else {
            if (!(jqavh instanceof Wg91SLQ)) {
                throw new IllegalArgumentException("key is neither X25519 nor X448");
            }
            this.eLbhX59K = 56;
            lx1jI = new Lx1jI();
        }
        this.aXYSYCVY = lx1jI;
        this.eszJ2B0a = (Or.AAnYcst) jqavh;
        this.aXYSYCVY.init(jqavh);
    }
}
