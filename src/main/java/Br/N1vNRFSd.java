package Br;

import Or.Jg4Z0Io9;
import Or.JmXmcSi;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class N1vNRFSd {
    public JmXmcSi eszJ2B0a;

    public int aXYSYCVY() {
        return (this.eszJ2B0a.aXYSYCVY().aXYSYCVY().eszJ2B0a().n84TFkA9() + 7) / 8;
    }

    public byte[] eszJ2B0a(org.bouncycastle.crypto.JQAVH jqavh) {
        Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) jqavh;
        LNd998w lNd998w = new LNd998w();
        LNd998w lNd998w2 = new LNd998w();
        lNd998w.init(this.eszJ2B0a.aXYSYCVY());
        BigInteger bigIntegerEszJ2B0a = lNd998w.eszJ2B0a(jg4Z0Io9.aXYSYCVY());
        lNd998w2.init(this.eszJ2B0a.eszJ2B0a());
        BigInteger bigIntegerEszJ2B0a2 = lNd998w2.eszJ2B0a(jg4Z0Io9.eszJ2B0a());
        int iAXYSYCVY = aXYSYCVY();
        byte[] bArr = new byte[iAXYSYCVY * 2];
        wt.AAnYcst.eszJ2B0a(bigIntegerEszJ2B0a2, bArr, 0, iAXYSYCVY);
        wt.AAnYcst.eszJ2B0a(bigIntegerEszJ2B0a, bArr, iAXYSYCVY, iAXYSYCVY);
        return bArr;
    }
}
