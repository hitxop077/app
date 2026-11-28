package androidx.compose.ui.node;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ZQB7k {
    public static final void aXYSYCVY(H8UuVVi h8UuVVi, VI3TfJlk vI3TfJlk) {
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < h8UuVVi.eLbhX59K()) {
            int i13 = i10 + 2;
            int iAXYSYCVY = h8UuVVi.aXYSYCVY(i10) - h8UuVVi.aXYSYCVY(i13);
            int iAXYSYCVY2 = h8UuVVi.aXYSYCVY(i10 + 1) - h8UuVVi.aXYSYCVY(i13);
            int iAXYSYCVY3 = h8UuVVi.aXYSYCVY(i13);
            i10 += 3;
            while (i11 < iAXYSYCVY) {
                vI3TfJlk.eszJ2B0a(i12, i11);
                i11++;
            }
            while (i12 < iAXYSYCVY2) {
                vI3TfJlk.eLbhX59K(i12);
                i12++;
            }
            while (true) {
                int i14 = iAXYSYCVY3 - 1;
                if (iAXYSYCVY3 > 0) {
                    vI3TfJlk.zDWsfFRp(i11, i12);
                    i11++;
                    i12++;
                    iAXYSYCVY3 = i14;
                }
            }
        }
    }

    public static final boolean dUI84(int i10, int i11, int i12, int i13, VI3TfJlk vI3TfJlk, int[] iArr, int[] iArr2, int i14, int[] iArr3) {
        int iAXYSYCVY;
        int i15;
        int i16 = (i11 - i10) - (i13 - i12);
        boolean z10 = Math.abs(i16) % 2 == 1;
        int i17 = -i14;
        for (int i18 = i17; i18 <= i14; i18 += 2) {
            if (i18 == i17 || (i18 != i14 && XbU7b.aXYSYCVY(iArr, i18 + 1) > XbU7b.aXYSYCVY(iArr, i18 - 1))) {
                iAXYSYCVY = XbU7b.aXYSYCVY(iArr, i18 + 1);
                i15 = iAXYSYCVY;
            } else {
                iAXYSYCVY = XbU7b.aXYSYCVY(iArr, i18 - 1);
                i15 = iAXYSYCVY + 1;
            }
            int i19 = (i12 + (i15 - i10)) - i18;
            int i20 = (i14 == 0 || i15 != iAXYSYCVY) ? i19 : i19 - 1;
            while (true) {
                if (i15 >= i11 || i19 >= i13) {
                    break;
                }
                if (!vI3TfJlk.aXYSYCVY(i15, i19)) {
                    break;
                }
                i15++;
                i19++;
            }
            XbU7b.zDWsfFRp(iArr, i18, i15);
            if (z10) {
                int i21 = i16 - i18;
                if (i21 >= i17 + 1 && i21 <= i14 - 1) {
                    if (XbU7b.aXYSYCVY(iArr2, i21) <= i15) {
                        osx7Pl0E(iAXYSYCVY, i20, i15, i19, false, iArr3);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean eLbhX59K(int i10, int i11, int i12, int i13, VI3TfJlk vI3TfJlk, int[] iArr, int[] iArr2, int i14, int[] iArr3) {
        int iAXYSYCVY;
        int i15;
        int i16;
        int i17 = (i11 - i10) - (i13 - i12);
        boolean z10 = i17 % 2 == 0;
        int i18 = -i14;
        for (int i19 = i18; i19 <= i14; i19 += 2) {
            if (i19 == i18 || (i19 != i14 && XbU7b.aXYSYCVY(iArr2, i19 + 1) < XbU7b.aXYSYCVY(iArr2, i19 - 1))) {
                iAXYSYCVY = XbU7b.aXYSYCVY(iArr2, i19 + 1);
                i15 = iAXYSYCVY;
            } else {
                iAXYSYCVY = XbU7b.aXYSYCVY(iArr2, i19 - 1);
                i15 = iAXYSYCVY - 1;
            }
            int i20 = i13 - ((i11 - i15) - i19);
            int i21 = (i14 == 0 || i15 != iAXYSYCVY) ? i20 : i20 + 1;
            while (true) {
                if (i15 <= i10 || i20 <= i12) {
                    break;
                }
                if (!vI3TfJlk.aXYSYCVY(i15 - 1, i20 - 1)) {
                    break;
                }
                i15--;
                i20--;
            }
            XbU7b.zDWsfFRp(iArr2, i19, i15);
            if (z10 && (i16 = i17 - i19) >= i18 && i16 <= i14) {
                if (XbU7b.aXYSYCVY(iArr, i16) >= i15) {
                    osx7Pl0E(i15, i20, iAXYSYCVY, i21, true, iArr3);
                    return true;
                }
            }
        }
        return false;
    }

    public static final void ivfTYNl(int i10, int i11, VI3TfJlk vI3TfJlk) {
        aXYSYCVY(zDWsfFRp(i10, i11, vI3TfJlk), vI3TfJlk);
    }

    public static final boolean oZ7qYn(int i10, int i11, int i12, int i13, VI3TfJlk vI3TfJlk, int[] iArr, int[] iArr2, int[] iArr3) {
        int i14 = i11 - i10;
        int i15 = i13 - i12;
        if (i14 >= 1 && i15 >= 1) {
            int i16 = ((i14 + i15) + 1) / 2;
            int[] iArr4 = iArr;
            XbU7b.zDWsfFRp(iArr4, 1, i10);
            int[] iArr5 = iArr2;
            XbU7b.zDWsfFRp(iArr5, 1, i11);
            int i17 = 0;
            while (i17 < i16) {
                if (dUI84(i10, i11, i12, i13, vI3TfJlk, iArr4, iArr5, i17, iArr3) || eLbhX59K(i10, i11, i12, i13, vI3TfJlk, iArr, iArr2, i17, iArr3)) {
                    return true;
                }
                i17++;
                iArr4 = iArr;
                iArr5 = iArr2;
            }
        }
        return false;
    }

    public static final void osx7Pl0E(int i10, int i11, int i12, int i13, boolean z10, int[] iArr) {
        iArr[0] = i10;
        iArr[1] = i11;
        iArr[2] = i12;
        iArr[3] = i13;
        iArr[4] = z10 ? 1 : 0;
    }

    public static final void rjljd6i(int[] iArr, int i10, int i11) {
        int i12 = iArr[i10];
        iArr[i10] = iArr[i11];
        iArr[i11] = i12;
    }

    public static final H8UuVVi zDWsfFRp(int i10, int i11, VI3TfJlk vI3TfJlk) {
        int i12 = ((i10 + i11) + 1) / 2;
        H8UuVVi h8UuVVi = new H8UuVVi(i12 * 3);
        H8UuVVi h8UuVVi2 = new H8UuVVi(i12 * 4);
        h8UuVVi2.oZ7qYn(0, i10, 0, i11);
        int i13 = (i12 * 2) + 1;
        int[] iArrEszJ2B0a = XbU7b.eszJ2B0a(new int[i13]);
        int[] iArrEszJ2B0a2 = XbU7b.eszJ2B0a(new int[i13]);
        int[] iArrAXYSYCVY = HUwff.aXYSYCVY(new int[5]);
        while (h8UuVVi2.zDWsfFRp()) {
            int iOsx7Pl0E = h8UuVVi2.osx7Pl0E();
            int iOsx7Pl0E2 = h8UuVVi2.osx7Pl0E();
            int iOsx7Pl0E3 = h8UuVVi2.osx7Pl0E();
            int iOsx7Pl0E4 = h8UuVVi2.osx7Pl0E();
            VI3TfJlk vI3TfJlk2 = vI3TfJlk;
            if (oZ7qYn(iOsx7Pl0E4, iOsx7Pl0E3, iOsx7Pl0E2, iOsx7Pl0E, vI3TfJlk2, iArrEszJ2B0a, iArrEszJ2B0a2, iArrAXYSYCVY)) {
                if (HUwff.eLbhX59K(iArrAXYSYCVY) > 0) {
                    HUwff.eszJ2B0a(iArrAXYSYCVY, h8UuVVi);
                }
                h8UuVVi2.oZ7qYn(iOsx7Pl0E4, HUwff.oZ7qYn(iArrAXYSYCVY), iOsx7Pl0E2, HUwff.rjljd6i(iArrAXYSYCVY));
                h8UuVVi2.oZ7qYn(HUwff.zDWsfFRp(iArrAXYSYCVY), iOsx7Pl0E3, HUwff.ivfTYNl(iArrAXYSYCVY), iOsx7Pl0E);
            }
            vI3TfJlk = vI3TfJlk2;
        }
        h8UuVVi.zPJpxWz();
        h8UuVVi.dUI84(i10, i11, 0);
        return h8UuVVi;
    }
}
