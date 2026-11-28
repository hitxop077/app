package p095d1;

import com.google.zxing.AAnYcst;
import com.google.zxing.Bv3FS;
import com.google.zxing.HicDZW;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class GU39Hcg extends AAnYcst {
    public static final byte[] zDWsfFRp = new byte[0];
    public byte[] aXYSYCVY;
    public final int[] eLbhX59K;

    public GU39Hcg(HicDZW hicDZW) {
        super(hicDZW);
        this.aXYSYCVY = zDWsfFRp;
        this.eLbhX59K = new int[32];
    }

    public static int dUI84(int[] iArr) throws Bv3FS {
        int length = iArr.length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            int i14 = iArr[i13];
            if (i14 > i10) {
                i12 = i13;
                i10 = i14;
            }
            if (i14 > i11) {
                i11 = i14;
            }
        }
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < length; i17++) {
            int i18 = i17 - i12;
            int i19 = iArr[i17] * i18 * i18;
            if (i19 > i16) {
                i15 = i17;
                i16 = i19;
            }
        }
        if (i12 <= i15) {
            int i20 = i12;
            i12 = i15;
            i15 = i20;
        }
        if (i12 - i15 <= length / 16) {
            throw Bv3FS.getNotFoundInstance();
        }
        int i21 = i12 - 1;
        int i22 = -1;
        int i23 = i21;
        while (i21 > i15) {
            int i24 = i21 - i15;
            int i25 = i24 * i24 * (i12 - i21) * (i11 - iArr[i21]);
            if (i25 > i22) {
                i23 = i21;
                i22 = i25;
            }
            i21--;
        }
        return i23 << 3;
    }

    @Override // com.google.zxing.AAnYcst
    public AAnYcst aXYSYCVY() throws Bv3FS {
        HicDZW hicDZWIvfTYNl = ivfTYNl();
        int iZDWsfFRp = hicDZWIvfTYNl.zDWsfFRp();
        int iEszJ2B0a = hicDZWIvfTYNl.eszJ2B0a();
        AAnYcst aAnYcst = new AAnYcst(iZDWsfFRp, iEszJ2B0a);
        oZ7qYn(iZDWsfFRp);
        int[] iArr = this.eLbhX59K;
        for (int i10 = 1; i10 < 5; i10++) {
            byte[] bArrELbhX59K = hicDZWIvfTYNl.eLbhX59K((iEszJ2B0a * i10) / 5, this.aXYSYCVY);
            int i11 = (iZDWsfFRp << 2) / 5;
            for (int i12 = iZDWsfFRp / 5; i12 < i11; i12++) {
                int i13 = (bArrELbhX59K[i12] & UByte.MAX_VALUE) >> 3;
                iArr[i13] = iArr[i13] + 1;
            }
        }
        int iDUI84 = dUI84(iArr);
        byte[] bArrAXYSYCVY = hicDZWIvfTYNl.aXYSYCVY();
        for (int i14 = 0; i14 < iEszJ2B0a; i14++) {
            int i15 = i14 * iZDWsfFRp;
            for (int i16 = 0; i16 < iZDWsfFRp; i16++) {
                if ((bArrAXYSYCVY[i15 + i16] & UByte.MAX_VALUE) < iDUI84) {
                    aAnYcst.rJCQt16(i16, i14);
                }
            }
        }
        return aAnYcst;
    }

    @Override // com.google.zxing.AAnYcst
    public MY3jR eLbhX59K(int i10, MY3jR mY3jR) throws Bv3FS {
        HicDZW hicDZWIvfTYNl = ivfTYNl();
        int iZDWsfFRp = hicDZWIvfTYNl.zDWsfFRp();
        if (mY3jR == null || mY3jR.uYRSwDm() < iZDWsfFRp) {
            mY3jR = new MY3jR(iZDWsfFRp);
        } else {
            mY3jR.zDWsfFRp();
        }
        oZ7qYn(iZDWsfFRp);
        byte[] bArrELbhX59K = hicDZWIvfTYNl.eLbhX59K(i10, this.aXYSYCVY);
        int[] iArr = this.eLbhX59K;
        for (int i11 = 0; i11 < iZDWsfFRp; i11++) {
            int i12 = (bArrELbhX59K[i11] & UByte.MAX_VALUE) >> 3;
            iArr[i12] = iArr[i12] + 1;
        }
        int iDUI84 = dUI84(iArr);
        if (iZDWsfFRp < 3) {
            for (int i13 = 0; i13 < iZDWsfFRp; i13++) {
                if ((bArrELbhX59K[i13] & UByte.MAX_VALUE) < iDUI84) {
                    mY3jR.oyaOvpOs(i13);
                }
            }
        } else {
            int i14 = bArrELbhX59K[0] & UByte.MAX_VALUE;
            int i15 = bArrELbhX59K[1] & UByte.MAX_VALUE;
            int i16 = 1;
            while (i16 < iZDWsfFRp - 1) {
                int i17 = i16 + 1;
                int i18 = bArrELbhX59K[i17] & UByte.MAX_VALUE;
                if ((((i15 << 2) - i14) - i18) / 2 < iDUI84) {
                    mY3jR.oyaOvpOs(i16);
                }
                i14 = i15;
                i16 = i17;
                i15 = i18;
            }
        }
        return mY3jR;
    }

    public final void oZ7qYn(int i10) {
        if (this.aXYSYCVY.length < i10) {
            this.aXYSYCVY = new byte[i10];
        }
        for (int i11 = 0; i11 < 32; i11++) {
            this.eLbhX59K[i11] = 0;
        }
    }
}
