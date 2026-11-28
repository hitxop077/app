package p729y1;

import com.google.zxing.GU39Hcg;
import com.google.zxing.LNd998w;
import java.util.Map;
import kotlin.UByte;
import p095d1.AAnYcst;
import p155f1.MY3jR;
import p155f1.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd {
    public final RFQ3AA8 eszJ2B0a = new RFQ3AA8(MY3jR.q1ORKN);

    public p095d1.N1vNRFSd aXYSYCVY(AAnYcst aAnYcst, Map map) throws GU39Hcg, LNd998w {
        MY3jR mY3jR = new MY3jR(aAnYcst);
        GU39Hcg gU39Hcg = null;
        try {
            return eLbhX59K(mY3jR, map);
        } catch (GU39Hcg e10) {
            e = null;
            gU39Hcg = e10;
            try {
                mY3jR.osx7Pl0E();
                mY3jR.dUI84(true);
                mY3jR.ivfTYNl();
                mY3jR.zDWsfFRp();
                mY3jR.aXYSYCVY();
                p095d1.N1vNRFSd n1vNRFSdELbhX59K = eLbhX59K(mY3jR, map);
                n1vNRFSdELbhX59K.uTIfLNK0(new HicDZW(true));
                return n1vNRFSdELbhX59K;
            } catch (GU39Hcg | LNd998w unused) {
                if (gU39Hcg != null) {
                    throw gU39Hcg;
                }
                throw e;
            }
        } catch (LNd998w e11) {
            e = e11;
            mY3jR.osx7Pl0E();
            mY3jR.dUI84(true);
            mY3jR.ivfTYNl();
            mY3jR.zDWsfFRp();
            mY3jR.aXYSYCVY();
            p095d1.N1vNRFSd n1vNRFSdELbhX59K2 = eLbhX59K(mY3jR, map);
            n1vNRFSdELbhX59K2.uTIfLNK0(new HicDZW(true));
            return n1vNRFSdELbhX59K2;
        }
    }

    public final p095d1.N1vNRFSd eLbhX59K(MY3jR mY3jR, Map map) throws GU39Hcg, LNd998w {
        JQAVH jqavhIvfTYNl = mY3jR.ivfTYNl();
        XbU7b xbU7bZDWsfFRp = mY3jR.zDWsfFRp().zDWsfFRp();
        AAnYcst[] aAnYcstArrAXYSYCVY = AAnYcst.aXYSYCVY(mY3jR.eLbhX59K(), jqavhIvfTYNl, xbU7bZDWsfFRp);
        int iELbhX59K = 0;
        for (AAnYcst aAnYcst : aAnYcstArrAXYSYCVY) {
            iELbhX59K += aAnYcst.eLbhX59K();
        }
        byte[] bArr = new byte[iELbhX59K];
        int i10 = 0;
        for (AAnYcst aAnYcst2 : aAnYcstArrAXYSYCVY) {
            byte[] bArrEszJ2B0a = aAnYcst2.eszJ2B0a();
            int iELbhX59K2 = aAnYcst2.eLbhX59K();
            eszJ2B0a(bArrEszJ2B0a, iELbhX59K2);
            int i11 = 0;
            while (i11 < iELbhX59K2) {
                bArr[i10] = bArrEszJ2B0a[i11];
                i11++;
                i10++;
            }
        }
        return LNd998w.eszJ2B0a(bArr, jqavhIvfTYNl, xbU7bZDWsfFRp, map);
    }

    public final void eszJ2B0a(byte[] bArr, int i10) throws LNd998w {
        int length = bArr.length;
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = bArr[i11] & UByte.MAX_VALUE;
        }
        try {
            this.eszJ2B0a.eszJ2B0a(iArr, bArr.length - i10);
            for (int i12 = 0; i12 < i10; i12++) {
                bArr[i12] = (byte) iArr[i12];
            }
        } catch (p155f1.N1vNRFSd unused) {
            throw LNd998w.getChecksumInstance();
        }
    }
}
