package p216h1;

import kotlin.UByte;
import p095d1.AAnYcst;
import p095d1.N1vNRFSd;
import p155f1.MY3jR;
import p155f1.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w {
    public final RFQ3AA8 eszJ2B0a = new RFQ3AA8(MY3jR.uTIfLNK0);

    public N1vNRFSd aXYSYCVY(AAnYcst aAnYcst) throws com.google.zxing.LNd998w {
        MY3jR mY3jR = new MY3jR(aAnYcst);
        AAnYcst[] aAnYcstArrAXYSYCVY = AAnYcst.aXYSYCVY(mY3jR.eLbhX59K(), mY3jR.aXYSYCVY());
        int iELbhX59K = 0;
        for (AAnYcst aAnYcst2 : aAnYcstArrAXYSYCVY) {
            iELbhX59K += aAnYcst2.eLbhX59K();
        }
        byte[] bArr = new byte[iELbhX59K];
        int length = aAnYcstArrAXYSYCVY.length;
        for (int i10 = 0; i10 < length; i10++) {
            AAnYcst aAnYcst3 = aAnYcstArrAXYSYCVY[i10];
            byte[] bArrEszJ2B0a = aAnYcst3.eszJ2B0a();
            int iELbhX59K2 = aAnYcst3.eLbhX59K();
            eszJ2B0a(bArrEszJ2B0a, iELbhX59K2);
            for (int i11 = 0; i11 < iELbhX59K2; i11++) {
                bArr[(i11 * length) + i10] = bArrEszJ2B0a[i11];
            }
        }
        return RFQ3AA8.eszJ2B0a(bArr);
    }

    public final void eszJ2B0a(byte[] bArr, int i10) throws com.google.zxing.LNd998w {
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
            throw com.google.zxing.LNd998w.getChecksumInstance();
        }
    }
}
