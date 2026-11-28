package p432o1;

import com.google.zxing.Bv3FS;
import com.google.zxing.Gyx10a;
import com.google.zxing.N1vNRFSd;
import com.google.zxing.RFQ3AA8;
import com.google.zxing.SFMiYa;
import com.google.zxing.U080F;
import com.google.zxing.VI3TfJlk;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;
import p095d1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class NUIvmoc implements SFMiYa {
    public static void ivfTYNl(MY3jR mY3jR, int i10, int[] iArr) throws Bv3FS {
        int length = iArr.length;
        int i11 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int iUYRSwDm = mY3jR.uYRSwDm();
        if (i10 >= iUYRSwDm) {
            throw Bv3FS.getNotFoundInstance();
        }
        boolean z10 = !mY3jR.oZ7qYn(i10);
        while (i10 < iUYRSwDm) {
            if (mY3jR.oZ7qYn(i10) == z10) {
                i11++;
                if (i11 == length) {
                    break;
                }
                iArr[i11] = 1;
                z10 = !z10;
            } else {
                iArr[i11] = iArr[i11] + 1;
            }
            i10++;
        }
        if (i11 != length) {
            if (i11 != length - 1 || i10 != iUYRSwDm) {
                throw Bv3FS.getNotFoundInstance();
            }
        }
    }

    public static void osx7Pl0E(MY3jR mY3jR, int i10, int[] iArr) throws Bv3FS {
        int length = iArr.length;
        boolean zOZ7qYn = mY3jR.oZ7qYn(i10);
        while (i10 > 0 && length >= 0) {
            i10--;
            if (mY3jR.oZ7qYn(i10) != zOZ7qYn) {
                length--;
                zOZ7qYn = !zOZ7qYn;
            }
        }
        if (length >= 0) {
            throw Bv3FS.getNotFoundInstance();
        }
        ivfTYNl(mY3jR, i10 + 1, iArr);
    }

    public static float zDWsfFRp(int[] iArr, int[] iArr2, float f10) {
        int length = iArr.length;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            i10 += iArr[i12];
            i11 += iArr2[i12];
        }
        if (i10 < i11) {
            return Float.POSITIVE_INFINITY;
        }
        float f11 = i10;
        float f12 = f11 / i11;
        float f13 = f10 * f12;
        float f14 = 0.0f;
        for (int i13 = 0; i13 < length; i13++) {
            int i14 = iArr[i13];
            float f15 = iArr2[i13] * f12;
            float f16 = i14;
            float f17 = f16 > f15 ? f16 - f15 : f15 - f16;
            if (f17 > f13) {
                return Float.POSITIVE_INFINITY;
            }
            f14 += f17;
        }
        return f14 / f11;
    }

    public abstract VI3TfJlk aXYSYCVY(int i10, MY3jR mY3jR, Map map);

    public final VI3TfJlk eLbhX59K(RFQ3AA8 rfq3aa8, Map map) throws Bv3FS {
        Map map2;
        int i10;
        Map map3 = map;
        int iZDWsfFRp = rfq3aa8.zDWsfFRp();
        int iELbhX59K = rfq3aa8.eLbhX59K();
        MY3jR mY3jR = new MY3jR(iZDWsfFRp);
        int i11 = 1;
        boolean z10 = map3 != null && map3.containsKey(N1vNRFSd.TRY_HARDER);
        int iMax = Math.max(1, iELbhX59K >> (z10 ? 8 : 5));
        int i12 = z10 ? iELbhX59K : 15;
        int i13 = iELbhX59K / 2;
        int i14 = 0;
        while (i14 < i12) {
            int i15 = i14 + 1;
            int i16 = i15 / 2;
            if ((i14 & 1) != 0) {
                i16 = -i16;
            }
            int i17 = (i16 * iMax) + i13;
            if (i17 < 0 || i17 >= iELbhX59K) {
                break;
            }
            try {
                mY3jR = rfq3aa8.aXYSYCVY(i17, mY3jR);
                int i18 = 0;
                while (i18 < 2) {
                    if (i18 == i11) {
                        mY3jR.rtsRj();
                        if (map3 != null) {
                            N1vNRFSd n1vNRFSd = N1vNRFSd.NEED_RESULT_POINT_CALLBACK;
                            if (map3.containsKey(n1vNRFSd)) {
                                EnumMap enumMap = new EnumMap(N1vNRFSd.class);
                                enumMap.putAll(map3);
                                enumMap.remove(n1vNRFSd);
                                map3 = enumMap;
                            }
                        }
                    }
                    try {
                        VI3TfJlk vI3TfJlkAXYSYCVY = aXYSYCVY(i17, mY3jR, map3);
                        if (i18 == i11) {
                            try {
                                vI3TfJlkAXYSYCVY.oZ7qYn(Gyx10a.ORIENTATION, 180);
                                com.google.zxing.NUIvmoc[] nUIvmocArrIvfTYNl = vI3TfJlkAXYSYCVY.ivfTYNl();
                                if (nUIvmocArrIvfTYNl != null) {
                                    i10 = i11;
                                    float f10 = iZDWsfFRp;
                                    try {
                                        map2 = map3;
                                        try {
                                            try {
                                                nUIvmocArrIvfTYNl[0] = new com.google.zxing.NUIvmoc((f10 - nUIvmocArrIvfTYNl[0].eLbhX59K()) - 1.0f, nUIvmocArrIvfTYNl[0].zDWsfFRp());
                                                nUIvmocArrIvfTYNl[i10] = new com.google.zxing.NUIvmoc((f10 - nUIvmocArrIvfTYNl[i10].eLbhX59K()) - 1.0f, nUIvmocArrIvfTYNl[i10].zDWsfFRp());
                                            } catch (U080F unused) {
                                                continue;
                                                i18++;
                                                map3 = map2;
                                                i11 = i10;
                                                iZDWsfFRp = iZDWsfFRp;
                                            }
                                        } catch (U080F unused2) {
                                            i18++;
                                            map3 = map2;
                                            i11 = i10;
                                            iZDWsfFRp = iZDWsfFRp;
                                        }
                                    } catch (U080F unused3) {
                                        map2 = map3;
                                    }
                                }
                            } catch (U080F unused4) {
                                map2 = map3;
                                i10 = i11;
                            }
                        }
                        return vI3TfJlkAXYSYCVY;
                    } catch (U080F unused5) {
                        map2 = map3;
                        i10 = i11;
                    }
                }
            } catch (Bv3FS unused6) {
            }
            i14 = i15;
            i11 = i11;
            iZDWsfFRp = iZDWsfFRp;
        }
        throw Bv3FS.getNotFoundInstance();
    }

    @Override // com.google.zxing.SFMiYa
    public VI3TfJlk eszJ2B0a(RFQ3AA8 rfq3aa8, Map map) throws Bv3FS {
        try {
            return eLbhX59K(rfq3aa8, map);
        } catch (Bv3FS e10) {
            if (map == null || !map.containsKey(N1vNRFSd.TRY_HARDER) || !rfq3aa8.ivfTYNl()) {
                throw e10;
            }
            RFQ3AA8 rfq3aa8Osx7Pl0E = rfq3aa8.osx7Pl0E();
            VI3TfJlk vI3TfJlkELbhX59K = eLbhX59K(rfq3aa8Osx7Pl0E, map);
            Map mapZDWsfFRp = vI3TfJlkELbhX59K.zDWsfFRp();
            int iIntValue = 270;
            if (mapZDWsfFRp != null) {
                Gyx10a gyx10a = Gyx10a.ORIENTATION;
                if (mapZDWsfFRp.containsKey(gyx10a)) {
                    iIntValue = (((Integer) mapZDWsfFRp.get(gyx10a)).intValue() + 270) % 360;
                }
            }
            vI3TfJlkELbhX59K.oZ7qYn(Gyx10a.ORIENTATION, Integer.valueOf(iIntValue));
            com.google.zxing.NUIvmoc[] nUIvmocArrIvfTYNl = vI3TfJlkELbhX59K.ivfTYNl();
            if (nUIvmocArrIvfTYNl != null) {
                int iELbhX59K = rfq3aa8Osx7Pl0E.eLbhX59K();
                for (int i10 = 0; i10 < nUIvmocArrIvfTYNl.length; i10++) {
                    nUIvmocArrIvfTYNl[i10] = new com.google.zxing.NUIvmoc((iELbhX59K - nUIvmocArrIvfTYNl[i10].zDWsfFRp()) - 1.0f, nUIvmocArrIvfTYNl[i10].eLbhX59K());
                }
            }
            return vI3TfJlkELbhX59K;
        }
    }

    @Override // com.google.zxing.SFMiYa
    public void reset() {
    }
}
