package p576sr;

import java.math.BigInteger;
import java.util.Random;
import p638us.HicDZW;
import p638us.LNd998w;
import p638us.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public abstract class N1vNRFSd {
    public static byte[] aXYSYCVY(HicDZW hicDZW) {
        HicDZW hicDZWETQUrp = hicDZW.eTQUrp();
        XbU7b xbU7bOsx7Pl0E = hicDZWETQUrp.osx7Pl0E();
        byte[] bArrIvfTYNl = xbU7bOsx7Pl0E.ivfTYNl();
        if (!xbU7bOsx7Pl0E.rjljd6i()) {
            if (zDWsfFRp(hicDZWETQUrp.dUI84().zDWsfFRp(xbU7bOsx7Pl0E)).oZ7qYn()) {
                int length = bArrIvfTYNl.length - 1;
                bArrIvfTYNl[length] = (byte) (bArrIvfTYNl[length] | 1);
                return bArrIvfTYNl;
            }
            int length2 = bArrIvfTYNl.length - 1;
            bArrIvfTYNl[length2] = (byte) (bArrIvfTYNl[length2] & 254);
        }
        return bArrIvfTYNl;
    }

    public static XbU7b eLbhX59K(p638us.N1vNRFSd n1vNRFSd, XbU7b xbU7b) {
        XbU7b xbU7bEszJ2B0a;
        if (xbU7b.rjljd6i()) {
            return xbU7b;
        }
        XbU7b xbU7bUYRSwDm = n1vNRFSd.uYRSwDm(LNd998w.eszJ2B0a);
        Random random = new Random();
        int iOsx7Pl0E = xbU7b.osx7Pl0E();
        do {
            XbU7b xbU7bUYRSwDm2 = n1vNRFSd.uYRSwDm(new BigInteger(iOsx7Pl0E, random));
            XbU7b xbU7bEszJ2B0a2 = xbU7b;
            xbU7bEszJ2B0a = xbU7bUYRSwDm;
            for (int i10 = 1; i10 <= iOsx7Pl0E - 1; i10++) {
                XbU7b xbU7bYxejkub = xbU7bEszJ2B0a2.yxejkub();
                xbU7bEszJ2B0a = xbU7bEszJ2B0a.yxejkub().eszJ2B0a(xbU7bYxejkub.zPJpxWz(xbU7bUYRSwDm2));
                xbU7bEszJ2B0a2 = xbU7bYxejkub.eszJ2B0a(xbU7b);
            }
            if (!xbU7bEszJ2B0a2.rjljd6i()) {
                return null;
            }
        } while (xbU7bEszJ2B0a.yxejkub().eszJ2B0a(xbU7bEszJ2B0a).rjljd6i());
        return xbU7bEszJ2B0a;
    }

    public static HicDZW eszJ2B0a(p638us.N1vNRFSd n1vNRFSd, byte[] bArr) {
        XbU7b xbU7bZPJpxWz;
        XbU7b xbU7bUYRSwDm = n1vNRFSd.uYRSwDm(BigInteger.valueOf(bArr[bArr.length - 1] & 1));
        XbU7b xbU7bUYRSwDm2 = n1vNRFSd.uYRSwDm(new BigInteger(1, bArr));
        if (!zDWsfFRp(xbU7bUYRSwDm2).equals(n1vNRFSd.yxejkub())) {
            xbU7bUYRSwDm2 = xbU7bUYRSwDm2.aXYSYCVY();
        }
        if (xbU7bUYRSwDm2.rjljd6i()) {
            xbU7bZPJpxWz = n1vNRFSd.mTWLV().uYRSwDm();
        } else {
            XbU7b xbU7bELbhX59K = eLbhX59K(n1vNRFSd, xbU7bUYRSwDm2.yxejkub().dUI84().zPJpxWz(n1vNRFSd.mTWLV()).eszJ2B0a(n1vNRFSd.yxejkub()).eszJ2B0a(xbU7bUYRSwDm2));
            if (xbU7bELbhX59K != null) {
                if (!zDWsfFRp(xbU7bELbhX59K).equals(xbU7bUYRSwDm)) {
                    xbU7bELbhX59K = xbU7bELbhX59K.aXYSYCVY();
                }
                xbU7bZPJpxWz = xbU7bUYRSwDm2.zPJpxWz(xbU7bELbhX59K);
            } else {
                xbU7bZPJpxWz = null;
            }
        }
        if (xbU7bZPJpxWz != null) {
            return n1vNRFSd.z3luKc(xbU7bUYRSwDm2.oyaOvpOs(), xbU7bZPJpxWz.oyaOvpOs());
        }
        throw new IllegalArgumentException("Invalid point compression");
    }

    public static XbU7b zDWsfFRp(XbU7b xbU7b) {
        XbU7b xbU7bEszJ2B0a = xbU7b;
        for (int i10 = 1; i10 < xbU7b.osx7Pl0E(); i10++) {
            xbU7bEszJ2B0a = xbU7bEszJ2B0a.yxejkub().eszJ2B0a(xbU7b);
        }
        return xbU7bEszJ2B0a;
    }
}
