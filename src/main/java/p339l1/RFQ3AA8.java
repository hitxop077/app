package p339l1;

import com.google.zxing.GU39Hcg;
import com.google.zxing.LNd998w;
import java.util.Map;
import kotlin.UByte;
import p095d1.AAnYcst;
import p095d1.N1vNRFSd;
import p155f1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public final p155f1.RFQ3AA8 eszJ2B0a = new p155f1.RFQ3AA8(MY3jR.yxejkub);

    public N1vNRFSd aXYSYCVY(AAnYcst aAnYcst, Map map) throws GU39Hcg, LNd998w {
        byte[] bArr;
        byte[] bArrEszJ2B0a = new MY3jR(aAnYcst).eszJ2B0a();
        eszJ2B0a(bArrEszJ2B0a, 0, 10, 10, 0);
        int i10 = bArrEszJ2B0a[0] & 15;
        if (i10 == 2 || i10 == 3 || i10 == 4) {
            eszJ2B0a(bArrEszJ2B0a, 20, 84, 40, 1);
            eszJ2B0a(bArrEszJ2B0a, 20, 84, 40, 2);
            bArr = new byte[94];
        } else {
            if (i10 != 5) {
                throw GU39Hcg.getFormatInstance();
            }
            eszJ2B0a(bArrEszJ2B0a, 20, 68, 56, 1);
            eszJ2B0a(bArrEszJ2B0a, 20, 68, 56, 2);
            bArr = new byte[78];
        }
        System.arraycopy(bArrEszJ2B0a, 0, bArr, 0, 10);
        System.arraycopy(bArrEszJ2B0a, 20, bArr, 10, bArr.length - 10);
        return AAnYcst.eszJ2B0a(bArr, i10);
    }

    public final void eszJ2B0a(byte[] bArr, int i10, int i11, int i12, int i13) throws LNd998w {
        int i14 = i11 + i12;
        int i15 = i13 == 0 ? 1 : 2;
        int[] iArr = new int[i14 / i15];
        for (int i16 = 0; i16 < i14; i16++) {
            if (i13 == 0 || i16 % 2 == i13 - 1) {
                iArr[i16 / i15] = bArr[i16 + i10] & UByte.MAX_VALUE;
            }
        }
        try {
            this.eszJ2B0a.eszJ2B0a(iArr, i12 / i15);
            for (int i17 = 0; i17 < i11; i17++) {
                if (i13 == 0 || i17 % 2 == i13 - 1) {
                    bArr[i17 + i10] = (byte) iArr[i17 / i15];
                }
            }
        } catch (p155f1.N1vNRFSd unused) {
            throw LNd998w.getChecksumInstance();
        }
    }
}
