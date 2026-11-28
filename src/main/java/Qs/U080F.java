package Qs;

import org.bouncycastle.crypto.LksRT6;

/* JADX INFO: loaded from: classes5.dex */
public abstract class U080F {
    public static int aXYSYCVY(byte[] bArr, int i10, int i11) {
        int i12 = (i10 * i11) / 8;
        return (bArr[i12] >>> (((~i10) & ((8 / i11) - 1)) * i11)) & ((1 << i11) - 1);
    }

    public static W7Cnq5 eLbhX59K(XbU7b xbU7b, byte[] bArr, byte[] bArr2) {
        N1vNRFSd n1vNRFSdELbhX59K = xbU7b.eLbhX59K();
        int iZDWsfFRp = n1vNRFSdELbhX59K.zDWsfFRp();
        int iIvfTYNl = n1vNRFSdELbhX59K.ivfTYNl();
        int iOZ7qYn = n1vNRFSdELbhX59K.oZ7qYn();
        byte[] bArr3 = new byte[iIvfTYNl * iZDWsfFRp];
        LksRT6 lksRT6ELbhX59K = AAnYcst.eLbhX59K(n1vNRFSdELbhX59K);
        Gyx10a gyx10aEszJ2B0a = xbU7b.eszJ2B0a();
        int iEszJ2B0a = eszJ2B0a(bArr, iZDWsfFRp, n1vNRFSdELbhX59K);
        bArr[iZDWsfFRp] = (byte) ((iEszJ2B0a >>> 8) & 255);
        bArr[iZDWsfFRp + 1] = (byte) iEszJ2B0a;
        int i10 = iZDWsfFRp + 23;
        byte[] bArrAXYSYCVY = MY3jR.osx7Pl0E().zDWsfFRp(xbU7b.aXYSYCVY()).rjljd6i(xbU7b.zDWsfFRp()).dUI84(0, i10).aXYSYCVY();
        gyx10aEszJ2B0a.zDWsfFRp(0);
        int i11 = 0;
        while (i11 < iIvfTYNl) {
            wt.SFMiYa.wtGiK9b((short) i11, bArrAXYSYCVY, 20);
            gyx10aEszJ2B0a.aXYSYCVY(bArrAXYSYCVY, i11 < iIvfTYNl + (-1), 23);
            int iAXYSYCVY = aXYSYCVY(bArr, i11, iOZ7qYn);
            for (int i12 = 0; i12 < iAXYSYCVY; i12++) {
                bArrAXYSYCVY[22] = (byte) i12;
                lksRT6ELbhX59K.update(bArrAXYSYCVY, 0, i10);
                lksRT6ELbhX59K.doFinal(bArrAXYSYCVY, 23);
            }
            System.arraycopy(bArrAXYSYCVY, 23, bArr3, iZDWsfFRp * i11, iZDWsfFRp);
            i11++;
        }
        return new W7Cnq5(n1vNRFSdELbhX59K, bArr2, bArr3);
    }

    public static int eszJ2B0a(byte[] bArr, int i10, N1vNRFSd n1vNRFSd) {
        int iOZ7qYn = (1 << n1vNRFSd.oZ7qYn()) - 1;
        int iAXYSYCVY = 0;
        for (int i11 = 0; i11 < (i10 * 8) / n1vNRFSd.oZ7qYn(); i11++) {
            iAXYSYCVY = (iAXYSYCVY + iOZ7qYn) - aXYSYCVY(bArr, i11, n1vNRFSd.oZ7qYn());
        }
        return iAXYSYCVY << n1vNRFSd.eLbhX59K();
    }

    public static byte[] zDWsfFRp(N1vNRFSd n1vNRFSd, byte[] bArr, int i10, byte[] bArr2) {
        LksRT6 lksRT6ELbhX59K = AAnYcst.eLbhX59K(n1vNRFSd);
        byte[] bArrAXYSYCVY = MY3jR.osx7Pl0E().zDWsfFRp(bArr).rjljd6i(i10).oZ7qYn(-32640).dUI84(0, 22).aXYSYCVY();
        lksRT6ELbhX59K.update(bArrAXYSYCVY, 0, bArrAXYSYCVY.length);
        LksRT6 lksRT6ELbhX59K2 = AAnYcst.eLbhX59K(n1vNRFSd);
        byte[] bArrAXYSYCVY2 = MY3jR.osx7Pl0E().zDWsfFRp(bArr).rjljd6i(i10).dUI84(0, lksRT6ELbhX59K2.getDigestSize() + 23).aXYSYCVY();
        Gyx10a gyx10a = new Gyx10a(bArr, bArr2, AAnYcst.eLbhX59K(n1vNRFSd));
        gyx10a.ivfTYNl(i10);
        gyx10a.zDWsfFRp(0);
        int iIvfTYNl = n1vNRFSd.ivfTYNl();
        int iZDWsfFRp = n1vNRFSd.zDWsfFRp();
        int iOZ7qYn = (1 << n1vNRFSd.oZ7qYn()) - 1;
        int i11 = 0;
        while (i11 < iIvfTYNl) {
            gyx10a.aXYSYCVY(bArrAXYSYCVY2, i11 < iIvfTYNl + (-1), 23);
            wt.SFMiYa.wtGiK9b((short) i11, bArrAXYSYCVY2, 20);
            for (int i12 = 0; i12 < iOZ7qYn; i12++) {
                bArrAXYSYCVY2[22] = (byte) i12;
                lksRT6ELbhX59K2.update(bArrAXYSYCVY2, 0, bArrAXYSYCVY2.length);
                lksRT6ELbhX59K2.doFinal(bArrAXYSYCVY2, 23);
            }
            lksRT6ELbhX59K.update(bArrAXYSYCVY2, 23, iZDWsfFRp);
            i11++;
        }
        byte[] bArr3 = new byte[lksRT6ELbhX59K.getDigestSize()];
        lksRT6ELbhX59K.doFinal(bArr3, 0);
        return bArr3;
    }
}
