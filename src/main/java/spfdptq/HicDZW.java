package spfdptq;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW {
    public static final HicDZW eszJ2B0a = new HicDZW();

    public static final MY3jR aXYSYCVY(MY3jR[] tensors) {
        int iAXYSYCVY;
        if (btgy23u.MY3jR.zDWsfFRp(HicDZW.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(tensors, "tensors");
            int i10 = 0;
            int iAXYSYCVY2 = tensors[0].aXYSYCVY(0);
            int length = tensors.length - 1;
            if (length >= 0) {
                int i11 = 0;
                iAXYSYCVY = 0;
                while (true) {
                    int i12 = i11 + 1;
                    iAXYSYCVY += tensors[i11].aXYSYCVY(1);
                    if (i12 > length) {
                        break;
                    }
                    i11 = i12;
                }
            } else {
                iAXYSYCVY = 0;
            }
            MY3jR mY3jR = new MY3jR(new int[]{iAXYSYCVY2, iAXYSYCVY});
            float[] fArrEszJ2B0a = mY3jR.eszJ2B0a();
            if (iAXYSYCVY2 > 0) {
                int i13 = 0;
                while (true) {
                    int i14 = i13 + 1;
                    int i15 = i13 * iAXYSYCVY;
                    int length2 = tensors.length - 1;
                    if (length2 >= 0) {
                        int i16 = i10;
                        while (true) {
                            int i17 = i16 + 1;
                            float[] fArrEszJ2B0a2 = tensors[i16].eszJ2B0a();
                            int iAXYSYCVY3 = tensors[i16].aXYSYCVY(1);
                            System.arraycopy(fArrEszJ2B0a2, i13 * iAXYSYCVY3, fArrEszJ2B0a, i15, iAXYSYCVY3);
                            i15 += iAXYSYCVY3;
                            if (i17 > length2) {
                                break;
                            }
                            i16 = i17;
                        }
                    }
                    if (i14 >= iAXYSYCVY2) {
                        break;
                    }
                    i13 = i14;
                    i10 = 0;
                }
            }
            return mY3jR;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, HicDZW.class);
            return null;
        }
    }

    public static final MY3jR dUI84(MY3jR x10, int i10) {
        MY3jR mY3jR;
        float[] fArr;
        MY3jR mY3jR2 = null;
        if (btgy23u.MY3jR.zDWsfFRp(HicDZW.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            int i11 = 0;
            int iAXYSYCVY = x10.aXYSYCVY(0);
            int iAXYSYCVY2 = x10.aXYSYCVY(1);
            int iAXYSYCVY3 = x10.aXYSYCVY(2);
            int i12 = (iAXYSYCVY2 - i10) + 1;
            MY3jR mY3jR3 = new MY3jR(new int[]{iAXYSYCVY, i12, iAXYSYCVY3});
            float[] fArrEszJ2B0a = x10.eszJ2B0a();
            float[] fArrEszJ2B0a2 = mY3jR3.eszJ2B0a();
            if (iAXYSYCVY > 0) {
                int i13 = 0;
                while (true) {
                    int i14 = i13 + 1;
                    if (iAXYSYCVY3 > 0) {
                        int i15 = i11;
                        while (true) {
                            int i16 = i15 + 1;
                            if (i12 > 0) {
                                int i17 = i11;
                                while (true) {
                                    int i18 = i17 + 1;
                                    int i19 = i17 * iAXYSYCVY3;
                                    int i20 = (i13 * i12 * iAXYSYCVY3) + i19 + i15;
                                    int i21 = (i13 * iAXYSYCVY2 * iAXYSYCVY3) + i19 + i15;
                                    fArrEszJ2B0a2[i20] = Float.MIN_VALUE;
                                    if (i10 > 0) {
                                        int i22 = 0;
                                        while (true) {
                                            mY3jR = mY3jR2;
                                            int i23 = i22 + 1;
                                            fArr = fArrEszJ2B0a;
                                            try {
                                                fArrEszJ2B0a2[i20] = Math.max(fArrEszJ2B0a2[i20], fArr[i21 + (i22 * iAXYSYCVY3)]);
                                                if (i23 >= i10) {
                                                    break;
                                                }
                                                fArrEszJ2B0a = fArr;
                                                i22 = i23;
                                                mY3jR2 = mY3jR;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                btgy23u.MY3jR.aXYSYCVY(th, HicDZW.class);
                                                return mY3jR;
                                            }
                                        }
                                    } else {
                                        fArr = fArrEszJ2B0a;
                                        mY3jR = mY3jR2;
                                    }
                                    if (i18 >= i12) {
                                        break;
                                    }
                                    fArrEszJ2B0a = fArr;
                                    i17 = i18;
                                    mY3jR2 = mY3jR;
                                }
                            } else {
                                fArr = fArrEszJ2B0a;
                                mY3jR = mY3jR2;
                            }
                            if (i16 >= iAXYSYCVY3) {
                                break;
                            }
                            fArrEszJ2B0a = fArr;
                            i15 = i16;
                            mY3jR2 = mY3jR;
                            i11 = 0;
                        }
                    } else {
                        fArr = fArrEszJ2B0a;
                        mY3jR = mY3jR2;
                    }
                    if (i14 >= iAXYSYCVY) {
                        break;
                    }
                    fArrEszJ2B0a = fArr;
                    i13 = i14;
                    mY3jR2 = mY3jR;
                    i11 = 0;
                }
            }
            return mY3jR3;
        } catch (Throwable th3) {
            th = th3;
            mY3jR = mY3jR2;
        }
    }

    public static final MY3jR eLbhX59K(MY3jR x10, MY3jR w10) {
        MY3jR mY3jR;
        float[] fArr;
        float[] fArr2;
        MY3jR mY3jR2 = null;
        if (btgy23u.MY3jR.zDWsfFRp(HicDZW.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            Intrinsics.checkNotNullParameter(w10, "w");
            int i10 = 0;
            int iAXYSYCVY = x10.aXYSYCVY(0);
            int iAXYSYCVY2 = x10.aXYSYCVY(1);
            int iAXYSYCVY3 = x10.aXYSYCVY(2);
            int iAXYSYCVY4 = w10.aXYSYCVY(0);
            int i11 = (iAXYSYCVY2 - iAXYSYCVY4) + 1;
            int iAXYSYCVY5 = w10.aXYSYCVY(2);
            MY3jR mY3jR3 = new MY3jR(new int[]{iAXYSYCVY, i11, iAXYSYCVY5});
            float[] fArrEszJ2B0a = x10.eszJ2B0a();
            float[] fArrEszJ2B0a2 = mY3jR3.eszJ2B0a();
            float[] fArrEszJ2B0a3 = w10.eszJ2B0a();
            if (iAXYSYCVY > 0) {
                int i12 = 0;
                while (true) {
                    int i13 = i12 + 1;
                    if (iAXYSYCVY5 > 0) {
                        int i14 = i10;
                        while (true) {
                            int i15 = i14 + 1;
                            if (i11 > 0) {
                                int i16 = 0;
                                while (true) {
                                    mY3jR = mY3jR2;
                                    int i17 = i16 + 1;
                                    float f10 = 0.0f;
                                    if (iAXYSYCVY4 > 0) {
                                        int i18 = 0;
                                        while (true) {
                                            fArr = fArrEszJ2B0a;
                                            int i19 = i18 + 1;
                                            if (iAXYSYCVY3 > 0) {
                                                int i20 = 0;
                                                while (true) {
                                                    fArr2 = fArrEszJ2B0a3;
                                                    int i21 = i20 + 1;
                                                    try {
                                                        f10 += fArr[(iAXYSYCVY2 * iAXYSYCVY3 * i12) + ((i18 + i16) * iAXYSYCVY3) + i20] * fArr2[(((i18 * iAXYSYCVY3) + i20) * iAXYSYCVY5) + i14];
                                                        if (i21 >= iAXYSYCVY3) {
                                                            break;
                                                        }
                                                        i20 = i21;
                                                        fArrEszJ2B0a3 = fArr2;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        btgy23u.MY3jR.aXYSYCVY(th, HicDZW.class);
                                                        return mY3jR;
                                                    }
                                                }
                                            } else {
                                                fArr2 = fArrEszJ2B0a3;
                                            }
                                            if (i19 >= iAXYSYCVY4) {
                                                break;
                                            }
                                            fArrEszJ2B0a3 = fArr2;
                                            i18 = i19;
                                            fArrEszJ2B0a = fArr;
                                        }
                                    } else {
                                        fArr = fArrEszJ2B0a;
                                        fArr2 = fArrEszJ2B0a3;
                                    }
                                    fArrEszJ2B0a2[(i11 * iAXYSYCVY5 * i12) + (i16 * iAXYSYCVY5) + i14] = f10;
                                    if (i17 >= i11) {
                                        break;
                                    }
                                    fArrEszJ2B0a = fArr;
                                    fArrEszJ2B0a3 = fArr2;
                                    i16 = i17;
                                    mY3jR2 = mY3jR;
                                }
                            } else {
                                fArr = fArrEszJ2B0a;
                                fArr2 = fArrEszJ2B0a3;
                                mY3jR = mY3jR2;
                            }
                            if (i15 >= iAXYSYCVY5) {
                                break;
                            }
                            fArrEszJ2B0a = fArr;
                            fArrEszJ2B0a3 = fArr2;
                            i14 = i15;
                            mY3jR2 = mY3jR;
                        }
                    } else {
                        fArr = fArrEszJ2B0a;
                        fArr2 = fArrEszJ2B0a3;
                        mY3jR = mY3jR2;
                    }
                    if (i13 >= iAXYSYCVY) {
                        break;
                    }
                    fArrEszJ2B0a = fArr;
                    fArrEszJ2B0a3 = fArr2;
                    i12 = i13;
                    mY3jR2 = mY3jR;
                    i10 = 0;
                }
            }
            return mY3jR3;
        } catch (Throwable th3) {
            th = th3;
            mY3jR = null;
        }
    }

    public static final void eszJ2B0a(MY3jR x10, MY3jR b10) {
        if (btgy23u.MY3jR.zDWsfFRp(HicDZW.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            Intrinsics.checkNotNullParameter(b10, "b");
            int iAXYSYCVY = x10.aXYSYCVY(0);
            int iAXYSYCVY2 = x10.aXYSYCVY(1);
            int iAXYSYCVY3 = x10.aXYSYCVY(2);
            float[] fArrEszJ2B0a = x10.eszJ2B0a();
            float[] fArrEszJ2B0a2 = b10.eszJ2B0a();
            if (iAXYSYCVY <= 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                if (iAXYSYCVY2 > 0) {
                    int i12 = 0;
                    while (true) {
                        int i13 = i12 + 1;
                        if (iAXYSYCVY3 > 0) {
                            int i14 = 0;
                            while (true) {
                                int i15 = i14 + 1;
                                int i16 = (i10 * iAXYSYCVY2 * iAXYSYCVY3) + (i12 * iAXYSYCVY3) + i14;
                                fArrEszJ2B0a[i16] = fArrEszJ2B0a[i16] + fArrEszJ2B0a2[i14];
                                if (i15 >= iAXYSYCVY3) {
                                    break;
                                } else {
                                    i14 = i15;
                                }
                            }
                        }
                        if (i13 >= iAXYSYCVY2) {
                            break;
                        } else {
                            i12 = i13;
                        }
                    }
                }
                if (i11 >= iAXYSYCVY) {
                    return;
                } else {
                    i10 = i11;
                }
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, HicDZW.class);
        }
    }

    public static final MY3jR ivfTYNl(String[] texts, int i10, MY3jR w10) {
        if (btgy23u.MY3jR.zDWsfFRp(HicDZW.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(texts, "texts");
            Intrinsics.checkNotNullParameter(w10, "w");
            int length = texts.length;
            int iAXYSYCVY = w10.aXYSYCVY(1);
            MY3jR mY3jR = new MY3jR(new int[]{length, i10, iAXYSYCVY});
            float[] fArrEszJ2B0a = mY3jR.eszJ2B0a();
            float[] fArrEszJ2B0a2 = w10.eszJ2B0a();
            if (length > 0) {
                int i11 = 0;
                while (true) {
                    int i12 = i11 + 1;
                    int[] iArrZDWsfFRp = JQAVH.eszJ2B0a.zDWsfFRp(texts[i11], i10);
                    if (i10 > 0) {
                        int i13 = 0;
                        while (true) {
                            int i14 = i13 + 1;
                            System.arraycopy(fArrEszJ2B0a2, iArrZDWsfFRp[i13] * iAXYSYCVY, fArrEszJ2B0a, (iAXYSYCVY * i10 * i11) + (i13 * iAXYSYCVY), iAXYSYCVY);
                            if (i14 >= i10) {
                                break;
                            }
                            i13 = i14;
                        }
                    }
                    if (i12 >= length) {
                        break;
                    }
                    i11 = i12;
                }
            }
            return mY3jR;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, HicDZW.class);
            return null;
        }
    }

    public static final MY3jR oZ7qYn(MY3jR x10, MY3jR w10) {
        if (btgy23u.MY3jR.zDWsfFRp(HicDZW.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            Intrinsics.checkNotNullParameter(w10, "w");
            int i10 = 0;
            int iAXYSYCVY = x10.aXYSYCVY(0);
            int iAXYSYCVY2 = w10.aXYSYCVY(0);
            int iAXYSYCVY3 = w10.aXYSYCVY(1);
            MY3jR mY3jR = new MY3jR(new int[]{iAXYSYCVY, iAXYSYCVY3});
            float[] fArrEszJ2B0a = x10.eszJ2B0a();
            float[] fArrEszJ2B0a2 = w10.eszJ2B0a();
            float[] fArrEszJ2B0a3 = mY3jR.eszJ2B0a();
            if (iAXYSYCVY > 0) {
                int i11 = 0;
                while (true) {
                    int i12 = i11 + 1;
                    if (iAXYSYCVY3 > 0) {
                        int i13 = i10;
                        while (true) {
                            int i14 = i13 + 1;
                            int i15 = (i11 * iAXYSYCVY3) + i13;
                            fArrEszJ2B0a3[i15] = 0.0f;
                            if (iAXYSYCVY2 > 0) {
                                int i16 = i10;
                                while (true) {
                                    int i17 = i16 + 1;
                                    fArrEszJ2B0a3[i15] = fArrEszJ2B0a3[i15] + (fArrEszJ2B0a[(i11 * iAXYSYCVY2) + i16] * fArrEszJ2B0a2[(i16 * iAXYSYCVY3) + i13]);
                                    if (i17 >= iAXYSYCVY2) {
                                        break;
                                    }
                                    i16 = i17;
                                }
                            }
                            if (i14 >= iAXYSYCVY3) {
                                break;
                            }
                            i13 = i14;
                            i10 = 0;
                        }
                    }
                    if (i12 >= iAXYSYCVY) {
                        break;
                    }
                    i11 = i12;
                    i10 = 0;
                }
            }
            return mY3jR;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, HicDZW.class);
            return null;
        }
    }

    public static final void osx7Pl0E(MY3jR x10, int i10) {
        if (btgy23u.MY3jR.zDWsfFRp(HicDZW.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            if (i10 >= x10.eLbhX59K()) {
                return;
            }
            int iELbhX59K = x10.eLbhX59K();
            int iAXYSYCVY = 1;
            if (i10 < iELbhX59K) {
                int i11 = i10;
                while (true) {
                    int i12 = i11 + 1;
                    iAXYSYCVY *= x10.aXYSYCVY(i11);
                    if (i12 >= iELbhX59K) {
                        break;
                    } else {
                        i11 = i12;
                    }
                }
            }
            int[] iArr = new int[i10 + 1];
            if (i10 > 0) {
                int i13 = 0;
                while (true) {
                    int i14 = i13 + 1;
                    iArr[i13] = x10.aXYSYCVY(i13);
                    if (i14 >= i10) {
                        break;
                    } else {
                        i13 = i14;
                    }
                }
            }
            iArr[i10] = iAXYSYCVY;
            x10.zDWsfFRp(iArr);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, HicDZW.class);
        }
    }

    public static final MY3jR q1ORKN(MY3jR x10) {
        if (btgy23u.MY3jR.zDWsfFRp(HicDZW.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            int iAXYSYCVY = x10.aXYSYCVY(0);
            int iAXYSYCVY2 = x10.aXYSYCVY(1);
            int iAXYSYCVY3 = x10.aXYSYCVY(2);
            MY3jR mY3jR = new MY3jR(new int[]{iAXYSYCVY3, iAXYSYCVY2, iAXYSYCVY});
            float[] fArrEszJ2B0a = x10.eszJ2B0a();
            float[] fArrEszJ2B0a2 = mY3jR.eszJ2B0a();
            if (iAXYSYCVY > 0) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    if (iAXYSYCVY2 > 0) {
                        int i12 = 0;
                        while (true) {
                            int i13 = i12 + 1;
                            if (iAXYSYCVY3 > 0) {
                                int i14 = 0;
                                while (true) {
                                    int i15 = i14 + 1;
                                    fArrEszJ2B0a2[(i14 * iAXYSYCVY * iAXYSYCVY2) + (i12 * iAXYSYCVY) + i10] = fArrEszJ2B0a[(i10 * iAXYSYCVY2 * iAXYSYCVY3) + (i12 * iAXYSYCVY3) + i14];
                                    if (i15 >= iAXYSYCVY3) {
                                        break;
                                    }
                                    i14 = i15;
                                }
                            }
                            if (i13 >= iAXYSYCVY2) {
                                break;
                            }
                            i12 = i13;
                        }
                    }
                    if (i11 >= iAXYSYCVY) {
                        break;
                    }
                    i10 = i11;
                }
            }
            return mY3jR;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, HicDZW.class);
            return null;
        }
    }

    public static final MY3jR qLLw0g(MY3jR x10) {
        if (btgy23u.MY3jR.zDWsfFRp(HicDZW.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            int iAXYSYCVY = x10.aXYSYCVY(0);
            int iAXYSYCVY2 = x10.aXYSYCVY(1);
            MY3jR mY3jR = new MY3jR(new int[]{iAXYSYCVY2, iAXYSYCVY});
            float[] fArrEszJ2B0a = x10.eszJ2B0a();
            float[] fArrEszJ2B0a2 = mY3jR.eszJ2B0a();
            if (iAXYSYCVY > 0) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    if (iAXYSYCVY2 > 0) {
                        int i12 = 0;
                        while (true) {
                            int i13 = i12 + 1;
                            fArrEszJ2B0a2[(i12 * iAXYSYCVY) + i10] = fArrEszJ2B0a[(i10 * iAXYSYCVY2) + i12];
                            if (i13 >= iAXYSYCVY2) {
                                break;
                            }
                            i12 = i13;
                        }
                    }
                    if (i11 >= iAXYSYCVY) {
                        break;
                    }
                    i10 = i11;
                }
            }
            return mY3jR;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, HicDZW.class);
            return null;
        }
    }

    public static final void rjljd6i(MY3jR x10) {
        if (btgy23u.MY3jR.zDWsfFRp(HicDZW.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            float[] fArrEszJ2B0a = x10.eszJ2B0a();
            int length = fArrEszJ2B0a.length - 1;
            if (length < 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                if (fArrEszJ2B0a[i10] < 0.0f) {
                    fArrEszJ2B0a[i10] = 0.0f;
                }
                if (i11 > length) {
                    return;
                } else {
                    i10 = i11;
                }
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, HicDZW.class);
        }
    }

    public static final MY3jR zDWsfFRp(MY3jR x10, MY3jR w10, MY3jR b10) {
        if (btgy23u.MY3jR.zDWsfFRp(HicDZW.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            Intrinsics.checkNotNullParameter(w10, "w");
            Intrinsics.checkNotNullParameter(b10, "b");
            int iAXYSYCVY = x10.aXYSYCVY(0);
            int iAXYSYCVY2 = b10.aXYSYCVY(0);
            MY3jR mY3jROZ7qYn = oZ7qYn(x10, w10);
            float[] fArrEszJ2B0a = b10.eszJ2B0a();
            float[] fArrEszJ2B0a2 = mY3jROZ7qYn.eszJ2B0a();
            if (iAXYSYCVY > 0) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    if (iAXYSYCVY2 > 0) {
                        int i12 = 0;
                        while (true) {
                            int i13 = i12 + 1;
                            int i14 = (i10 * iAXYSYCVY2) + i12;
                            fArrEszJ2B0a2[i14] = fArrEszJ2B0a2[i14] + fArrEszJ2B0a[i12];
                            if (i13 >= iAXYSYCVY2) {
                                break;
                            }
                            i12 = i13;
                        }
                    }
                    if (i11 >= iAXYSYCVY) {
                        break;
                    }
                    i10 = i11;
                }
            }
            return mY3jROZ7qYn;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, HicDZW.class);
            return null;
        }
    }

    public static final void zPJpxWz(MY3jR x10) {
        if (btgy23u.MY3jR.zDWsfFRp(HicDZW.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(x10, "x");
            int i10 = 0;
            int iAXYSYCVY = x10.aXYSYCVY(0);
            int iAXYSYCVY2 = x10.aXYSYCVY(1);
            float[] fArrEszJ2B0a = x10.eszJ2B0a();
            if (iAXYSYCVY <= 0) {
                return;
            }
            while (true) {
                int i11 = i10 + 1;
                int i12 = i10 * iAXYSYCVY2;
                int i13 = i12 + iAXYSYCVY2;
                float f10 = Float.MIN_VALUE;
                if (i12 < i13) {
                    int i14 = i12;
                    while (true) {
                        int i15 = i14 + 1;
                        float f11 = fArrEszJ2B0a[i14];
                        if (f11 > f10) {
                            f10 = f11;
                        }
                        if (i15 >= i13) {
                            break;
                        } else {
                            i14 = i15;
                        }
                    }
                }
                float f12 = 0.0f;
                if (i12 < i13) {
                    int i16 = i12;
                    while (true) {
                        int i17 = i16 + 1;
                        float fExp = (float) Math.exp(fArrEszJ2B0a[i16] - f10);
                        fArrEszJ2B0a[i16] = fExp;
                        f12 += fExp;
                        if (i17 >= i13) {
                            break;
                        } else {
                            i16 = i17;
                        }
                    }
                }
                if (i12 < i13) {
                    while (true) {
                        int i18 = i12 + 1;
                        fArrEszJ2B0a[i12] = fArrEszJ2B0a[i12] / f12;
                        if (i18 >= i13) {
                            break;
                        } else {
                            i12 = i18;
                        }
                    }
                }
                if (i11 >= iAXYSYCVY) {
                    return;
                } else {
                    i10 = i11;
                }
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, HicDZW.class);
        }
    }
}
