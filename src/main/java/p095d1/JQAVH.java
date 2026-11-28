package p095d1;

import com.google.zxing.AAnYcst;
import com.google.zxing.HicDZW;
import java.lang.reflect.Array;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JQAVH extends GU39Hcg {
    public AAnYcst ivfTYNl;

    public JQAVH(HicDZW hicDZW) {
        super(hicDZW);
    }

    public static void q1ORKN(byte[] bArr, int i10, int i11, int i12, int i13, AAnYcst aAnYcst) {
        int i14 = (i11 * i13) + i10;
        int i15 = 0;
        while (i15 < 8) {
            for (int i16 = 0; i16 < 8; i16++) {
                if ((bArr[i14 + i16] & 255) <= i12) {
                    aAnYcst.rJCQt16(i10 + i16, i11 + i15);
                }
            }
            i15++;
            i14 += i13;
        }
    }

    public static int qLLw0g(int i10, int i11, int i12) {
        if (i10 < i11) {
            return i11;
        }
        return i10 > i12 ? i12 : i10;
    }

    public static int[][] rjljd6i(byte[] bArr, int i10, int i11, int i12, int i13) {
        int i14 = 8;
        int i15 = i13 - 8;
        int i16 = i12 - 8;
        char c10 = 2;
        boolean z10 = true;
        int i17 = 0;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i11, i10);
        int i18 = 0;
        while (i18 < i11) {
            int i19 = i18 << 3;
            if (i19 > i15) {
                i19 = i15;
            }
            int i20 = i17;
            while (i20 < i10) {
                int i21 = i20 << 3;
                if (i21 > i16) {
                    i21 = i16;
                }
                int i22 = (i19 * i12) + i21;
                char c11 = c10;
                boolean z11 = z10;
                int i23 = i17;
                int i24 = i23;
                int i25 = i24;
                int i26 = 255;
                while (i23 < i14) {
                    int i27 = i17;
                    int i28 = i25;
                    while (i27 < i14) {
                        int i29 = bArr[i22 + i27] & 255;
                        i24 += i29;
                        if (i29 < i26) {
                            i26 = i29;
                        }
                        if (i29 > i28) {
                            i28 = i29;
                        }
                        i27++;
                        i14 = 8;
                    }
                    if (i28 - i26 > 24) {
                        while (true) {
                            i23++;
                            i22 += i12;
                            if (i23 < 8) {
                                int i30 = 0;
                                for (int i31 = 8; i30 < i31; i31 = 8) {
                                    i24 += bArr[i22 + i30] & 255;
                                    i30++;
                                }
                            }
                        }
                    }
                    i23++;
                    i22 += i12;
                    i25 = i28;
                    i14 = 8;
                    i17 = 0;
                }
                int i32 = i24 >> 6;
                if (i25 - i26 <= 24) {
                    i32 = i26 / 2;
                    if (i18 > 0 && i20 > 0) {
                        int[] iArr2 = iArr[i18 - 1];
                        int i33 = i20 - 1;
                        int i34 = ((iArr2[i20] + (iArr[i18][i33] * 2)) + iArr2[i33]) / 4;
                        if (i26 < i34) {
                            i32 = i34;
                        }
                    }
                }
                iArr[i18][i20] = i32;
                i20++;
                c10 = c11;
                z10 = z11;
                i14 = 8;
                i17 = 0;
            }
            i18++;
            i14 = 8;
            i17 = 0;
        }
        return iArr;
    }

    public static void zPJpxWz(byte[] bArr, int i10, int i11, int i12, int i13, int[][] iArr, AAnYcst aAnYcst) {
        int i14 = i13 - 8;
        int i15 = i12 - 8;
        for (int i16 = 0; i16 < i11; i16++) {
            int i17 = i16 << 3;
            int i18 = i17 > i14 ? i14 : i17;
            int iQLLw0g = qLLw0g(i16, 2, i11 - 3);
            for (int i19 = 0; i19 < i10; i19++) {
                int i20 = i19 << 3;
                int i21 = i20 > i15 ? i15 : i20;
                int iQLLw0g2 = qLLw0g(i19, 2, i10 - 3);
                int i22 = 0;
                for (int i23 = -2; i23 <= 2; i23++) {
                    int[] iArr2 = iArr[iQLLw0g + i23];
                    i22 += iArr2[iQLLw0g2 - 2] + iArr2[iQLLw0g2 - 1] + iArr2[iQLLw0g2] + iArr2[iQLLw0g2 + 1] + iArr2[iQLLw0g2 + 2];
                }
                q1ORKN(bArr, i21, i18, i22 / 25, i12, aAnYcst);
            }
        }
    }

    @Override // p095d1.GU39Hcg, com.google.zxing.AAnYcst
    public AAnYcst aXYSYCVY() {
        AAnYcst aAnYcst = this.ivfTYNl;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        HicDZW hicDZWIvfTYNl = ivfTYNl();
        int iZDWsfFRp = hicDZWIvfTYNl.zDWsfFRp();
        int iEszJ2B0a = hicDZWIvfTYNl.eszJ2B0a();
        if (iZDWsfFRp < 40 || iEszJ2B0a < 40) {
            this.ivfTYNl = super.aXYSYCVY();
        } else {
            byte[] bArrAXYSYCVY = hicDZWIvfTYNl.aXYSYCVY();
            int i10 = iZDWsfFRp >> 3;
            if ((iZDWsfFRp & 7) != 0) {
                i10++;
            }
            int i11 = i10;
            int i12 = iEszJ2B0a >> 3;
            if ((iEszJ2B0a & 7) != 0) {
                i12++;
            }
            int i13 = i12;
            int[][] iArrRjljd6i = rjljd6i(bArrAXYSYCVY, i11, i13, iZDWsfFRp, iEszJ2B0a);
            AAnYcst aAnYcst2 = new AAnYcst(iZDWsfFRp, iEszJ2B0a);
            zPJpxWz(bArrAXYSYCVY, i11, i13, iZDWsfFRp, iEszJ2B0a, iArrRjljd6i, aAnYcst2);
            this.ivfTYNl = aAnYcst2;
        }
        return this.ivfTYNl;
    }

    @Override // com.google.zxing.AAnYcst
    public AAnYcst eszJ2B0a(HicDZW hicDZW) {
        return new JQAVH(hicDZW);
    }
}
