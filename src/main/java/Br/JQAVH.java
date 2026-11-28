package Br;

import Or.BcXKTU;
import Or.CPitRVD;
import org.bouncycastle.crypto.Gyx10a;
import org.bouncycastle.crypto.UjGBKKw;

/* JADX INFO: loaded from: classes5.dex */
public final class JQAVH implements UjGBKKw {
    public CPitRVD eszJ2B0a;

    @Override // org.bouncycastle.crypto.UjGBKKw
    public int aXYSYCVY() {
        return 32;
    }

    @Override // org.bouncycastle.crypto.UjGBKKw
    public void eszJ2B0a(org.bouncycastle.crypto.JQAVH jqavh, byte[] bArr, int i10) {
        this.eszJ2B0a.eLbhX59K((BcXKTU) jqavh, bArr, i10);
    }

    @Override // org.bouncycastle.crypto.UjGBKKw
    public void init(org.bouncycastle.crypto.JQAVH jqavh) {
        CPitRVD cPitRVD = (CPitRVD) jqavh;
        this.eszJ2B0a = cPitRVD;
        Gyx10a.eszJ2B0a(HicDZW.eLbhX59K("X25519", cPitRVD));
    }
}
