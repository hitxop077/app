package f5kfo1;

import android.graphics.RectF;
import android.text.Layout;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class PNhZ1c {
    public static final float aXYSYCVY(int i10, int i11, float[] fArr) {
        return fArr[((i10 - i11) * 2) + 1];
    }

    public static final boolean dUI84(RectF rectF, float f10, float f11) {
        return f11 >= rectF.left && f10 <= rectF.right;
    }

    public static final int eLbhX59K(UjGBKKw.MY3jR mY3jR, RectF rectF, int i10, int i11, int i12, float f10, float f11, float[] fArr, hkbra00.XbU7b xbU7b, Function2 function2) {
        int iAXYSYCVY;
        int iZDWsfFRp;
        if (!dUI84(rectF, f10, f11)) {
            return -1;
        }
        if ((mY3jR.eLbhX59K() || rectF.right < f11) && (!mY3jR.eLbhX59K() || rectF.left > f10)) {
            iAXYSYCVY = mY3jR.aXYSYCVY();
            int iEszJ2B0a = mY3jR.eszJ2B0a();
            while (iEszJ2B0a - iAXYSYCVY > 1) {
                int i13 = (iEszJ2B0a + iAXYSYCVY) / 2;
                float fEszJ2B0a = eszJ2B0a(i13, i10, fArr);
                if ((mY3jR.eLbhX59K() || fEszJ2B0a <= rectF.right) && (!mY3jR.eLbhX59K() || fEszJ2B0a >= rectF.left)) {
                    iAXYSYCVY = i13;
                } else {
                    iEszJ2B0a = i13;
                }
            }
            if (mY3jR.eLbhX59K()) {
                iAXYSYCVY = iEszJ2B0a;
            }
        } else {
            iAXYSYCVY = mY3jR.eszJ2B0a() - 1;
        }
        int iELbhX59K = xbU7b.eLbhX59K(iAXYSYCVY + 1);
        if (iELbhX59K == -1 || (iZDWsfFRp = xbU7b.zDWsfFRp(iELbhX59K)) <= mY3jR.aXYSYCVY()) {
            return -1;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(iELbhX59K, mY3jR.aXYSYCVY());
        int iCoerceAtMost = RangesKt.coerceAtMost(iZDWsfFRp, mY3jR.eszJ2B0a());
        RectF rectF2 = new RectF(0.0f, i11, 0.0f, i12);
        while (true) {
            rectF2.left = mY3jR.eLbhX59K() ? eszJ2B0a(iCoerceAtMost - 1, i10, fArr) : eszJ2B0a(iCoerceAtLeast, i10, fArr);
            rectF2.right = mY3jR.eLbhX59K() ? aXYSYCVY(iCoerceAtLeast, i10, fArr) : aXYSYCVY(iCoerceAtMost - 1, i10, fArr);
            if (((Boolean) function2.invoke(rectF2, rectF)).booleanValue()) {
                return iCoerceAtMost;
            }
            iCoerceAtMost = xbU7b.eszJ2B0a(iCoerceAtMost);
            if (iCoerceAtMost == -1 || iCoerceAtMost <= mY3jR.aXYSYCVY()) {
                return -1;
            }
            iCoerceAtLeast = RangesKt.coerceAtLeast(xbU7b.eLbhX59K(iCoerceAtMost), mY3jR.aXYSYCVY());
        }
    }

    public static final float eszJ2B0a(int i10, int i11, float[] fArr) {
        return fArr[(i10 - i11) * 2];
    }

    public static final int ivfTYNl(UjGBKKw.MY3jR mY3jR, RectF rectF, int i10, int i11, int i12, float f10, float f11, float[] fArr, hkbra00.XbU7b xbU7b, Function2 function2) {
        int iAXYSYCVY;
        int iELbhX59K;
        if (!dUI84(rectF, f10, f11)) {
            return -1;
        }
        if ((mY3jR.eLbhX59K() || rectF.left > f10) && (!mY3jR.eLbhX59K() || rectF.right < f11)) {
            iAXYSYCVY = mY3jR.aXYSYCVY();
            int iEszJ2B0a = mY3jR.eszJ2B0a();
            while (iEszJ2B0a - iAXYSYCVY > 1) {
                int i13 = (iEszJ2B0a + iAXYSYCVY) / 2;
                float fEszJ2B0a = eszJ2B0a(i13, i10, fArr);
                if ((mY3jR.eLbhX59K() || fEszJ2B0a <= rectF.left) && (!mY3jR.eLbhX59K() || fEszJ2B0a >= rectF.right)) {
                    iAXYSYCVY = i13;
                } else {
                    iEszJ2B0a = i13;
                }
            }
            if (mY3jR.eLbhX59K()) {
                iAXYSYCVY = iEszJ2B0a;
            }
        } else {
            iAXYSYCVY = mY3jR.aXYSYCVY();
        }
        int iZDWsfFRp = xbU7b.zDWsfFRp(iAXYSYCVY);
        if (iZDWsfFRp == -1 || (iELbhX59K = xbU7b.eLbhX59K(iZDWsfFRp)) >= mY3jR.eszJ2B0a()) {
            return -1;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(iELbhX59K, mY3jR.aXYSYCVY());
        int iCoerceAtMost = RangesKt.coerceAtMost(iZDWsfFRp, mY3jR.eszJ2B0a());
        RectF rectF2 = new RectF(0.0f, i11, 0.0f, i12);
        while (true) {
            rectF2.left = mY3jR.eLbhX59K() ? eszJ2B0a(iCoerceAtMost - 1, i10, fArr) : eszJ2B0a(iCoerceAtLeast, i10, fArr);
            rectF2.right = mY3jR.eLbhX59K() ? aXYSYCVY(iCoerceAtLeast, i10, fArr) : aXYSYCVY(iCoerceAtMost - 1, i10, fArr);
            if (((Boolean) function2.invoke(rectF2, rectF)).booleanValue()) {
                return iCoerceAtLeast;
            }
            iCoerceAtLeast = xbU7b.aXYSYCVY(iCoerceAtLeast);
            if (iCoerceAtLeast == -1 || iCoerceAtLeast >= mY3jR.eszJ2B0a()) {
                return -1;
            }
            iCoerceAtMost = RangesKt.coerceAtMost(xbU7b.zDWsfFRp(iCoerceAtLeast), mY3jR.eszJ2B0a());
        }
    }

    public static final int osx7Pl0E(FtRxP0tp ftRxP0tp, Layout layout, UjGBKKw ujGBKKw, int i10, RectF rectF, hkbra00.XbU7b xbU7b, Function2 function2, boolean z10) {
        int lineTop = layout.getLineTop(i10);
        int lineBottom = layout.getLineBottom(i10);
        int lineStart = layout.getLineStart(i10);
        int lineEnd = layout.getLineEnd(i10);
        if (lineStart == lineEnd) {
            return -1;
        }
        float[] fArr = new float[(lineEnd - lineStart) * 2];
        ftRxP0tp.aXYSYCVY(i10, fArr);
        UjGBKKw.MY3jR[] mY3jRArrZDWsfFRp = ujGBKKw.zDWsfFRp(i10);
        IntProgression indices = z10 ? ArraysKt.getIndices(mY3jRArrZDWsfFRp) : RangesKt.downTo(ArraysKt.getLastIndex(mY3jRArrZDWsfFRp), 0);
        int first = indices.getFirst();
        int last = indices.getLast();
        int step = indices.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            int i11 = first;
            while (true) {
                UjGBKKw.MY3jR mY3jR = mY3jRArrZDWsfFRp[i11];
                float fEszJ2B0a = mY3jR.eLbhX59K() ? eszJ2B0a(mY3jR.eszJ2B0a() - 1, lineStart, fArr) : eszJ2B0a(mY3jR.aXYSYCVY(), lineStart, fArr);
                float fAXYSYCVY = mY3jR.eLbhX59K() ? aXYSYCVY(mY3jR.aXYSYCVY(), lineStart, fArr) : aXYSYCVY(mY3jR.eszJ2B0a() - 1, lineStart, fArr);
                int iIvfTYNl = z10 ? ivfTYNl(mY3jR, rectF, lineStart, lineTop, lineBottom, fEszJ2B0a, fAXYSYCVY, fArr, xbU7b, function2) : eLbhX59K(mY3jR, rectF, lineStart, lineTop, lineBottom, fEszJ2B0a, fAXYSYCVY, fArr, xbU7b, function2);
                if (iIvfTYNl >= 0) {
                    return iIvfTYNl;
                }
                if (i11 != last) {
                    i11 += step;
                }
            }
        }
        return -1;
    }

    public static final int[] zDWsfFRp(FtRxP0tp ftRxP0tp, Layout layout, UjGBKKw ujGBKKw, RectF rectF, int i10, Function2 function2) {
        int i11;
        hkbra00.XbU7b jqavh = i10 == 1 ? new hkbra00.JQAVH(ftRxP0tp.z3luKc(), ftRxP0tp.ceTXybVl()) : hkbra00.W7Cnq5.eszJ2B0a(ftRxP0tp.z3luKc(), ftRxP0tp.egsKh());
        int lineForVertical = layout.getLineForVertical((int) rectF.top);
        if (rectF.top > ftRxP0tp.q1ORKN(lineForVertical) && (lineForVertical = lineForVertical + 1) >= ftRxP0tp.uTIfLNK0()) {
            return null;
        }
        int i12 = lineForVertical;
        int lineForVertical2 = layout.getLineForVertical((int) rectF.bottom);
        if (lineForVertical2 == 0 && rectF.bottom < ftRxP0tp.sMxPLer(0)) {
            return null;
        }
        int iOsx7Pl0E = osx7Pl0E(ftRxP0tp, layout, ujGBKKw, i12, rectF, jqavh, function2, true);
        while (true) {
            i11 = i12;
            if (iOsx7Pl0E != -1 || i11 >= lineForVertical2) {
                break;
            }
            i12 = i11 + 1;
            iOsx7Pl0E = osx7Pl0E(ftRxP0tp, layout, ujGBKKw, i12, rectF, jqavh, function2, true);
        }
        if (iOsx7Pl0E == -1) {
            return null;
        }
        int iOsx7Pl0E2 = osx7Pl0E(ftRxP0tp, layout, ujGBKKw, lineForVertical2, rectF, jqavh, function2, false);
        while (iOsx7Pl0E2 == -1 && i11 < lineForVertical2) {
            int i13 = lineForVertical2 - 1;
            iOsx7Pl0E2 = osx7Pl0E(ftRxP0tp, layout, ujGBKKw, i13, rectF, jqavh, function2, false);
            lineForVertical2 = i13;
        }
        if (iOsx7Pl0E2 == -1) {
            return null;
        }
        return new int[]{jqavh.eLbhX59K(iOsx7Pl0E + 1), jqavh.zDWsfFRp(iOsx7Pl0E2 - 1)};
    }
}
