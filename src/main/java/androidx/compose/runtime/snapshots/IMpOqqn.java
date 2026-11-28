package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.XHtY1tQ;
import kotlin.collections.ArraysKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class IMpOqqn {
    public int[] aXYSYCVY = new int[16];
    public XHtY1tQ[] eLbhX59K = new XHtY1tQ[16];
    public int eszJ2B0a;

    public final int aXYSYCVY(Object obj, int i10) {
        int i11 = this.eszJ2B0a - 1;
        int i12 = 0;
        while (i12 <= i11) {
            int i13 = (i12 + i11) >>> 1;
            int i14 = this.aXYSYCVY[i13];
            if (i14 < i10) {
                i12 = i13 + 1;
            } else {
                if (i14 <= i10) {
                    XHtY1tQ xHtY1tQ = this.eLbhX59K[i13];
                    return obj == (xHtY1tQ != null ? xHtY1tQ.get() : null) ? i13 : eLbhX59K(i13, obj, i10);
                }
                i11 = i13 - 1;
            }
        }
        return -(i12 + 1);
    }

    public final void dUI84(int i10) {
        this.eszJ2B0a = i10;
    }

    public final int eLbhX59K(int i10, Object obj, int i11) {
        int i12 = i10 - 1;
        while (true) {
            if (-1 >= i12 || this.aXYSYCVY[i12] != i11) {
                break;
            }
            XHtY1tQ xHtY1tQ = this.eLbhX59K[i12];
            if ((xHtY1tQ != null ? xHtY1tQ.get() : null) == obj) {
                return i12;
            }
            i12--;
        }
        int i13 = i10 + 1;
        int i14 = this.eszJ2B0a;
        while (i13 < i14) {
            if (this.aXYSYCVY[i13] != i11) {
                return -(i13 + 1);
            }
            XHtY1tQ xHtY1tQ2 = this.eLbhX59K[i13];
            if ((xHtY1tQ2 != null ? xHtY1tQ2.get() : null) == obj) {
                return i13;
            }
            i13++;
        }
        i13 = this.eszJ2B0a;
        return -(i13 + 1);
    }

    public final boolean eszJ2B0a(Object obj) {
        int iAXYSYCVY;
        int i10 = this.eszJ2B0a;
        int iELbhX59K = androidx.compose.runtime.RFQ3AA8.eLbhX59K(obj);
        if (i10 > 0) {
            iAXYSYCVY = aXYSYCVY(obj, iELbhX59K);
            if (iAXYSYCVY >= 0) {
                return false;
            }
        } else {
            iAXYSYCVY = -1;
        }
        int i11 = -(iAXYSYCVY + 1);
        XHtY1tQ[] xHtY1tQArr = this.eLbhX59K;
        int length = xHtY1tQArr.length;
        if (i10 == length) {
            int i12 = length * 2;
            XHtY1tQ[] xHtY1tQArr2 = new XHtY1tQ[i12];
            int[] iArr = new int[i12];
            int i13 = i11 + 1;
            ArraysKt.copyInto(xHtY1tQArr, xHtY1tQArr2, i13, i11, i10);
            ArraysKt.copyInto$default(this.eLbhX59K, xHtY1tQArr2, 0, 0, i11, 6, (Object) null);
            ArraysKt.copyInto(this.aXYSYCVY, iArr, i13, i11, i10);
            ArraysKt.copyInto$default(this.aXYSYCVY, iArr, 0, 0, i11, 6, (Object) null);
            this.eLbhX59K = xHtY1tQArr2;
            this.aXYSYCVY = iArr;
        } else {
            int i14 = i11 + 1;
            ArraysKt.copyInto(xHtY1tQArr, xHtY1tQArr, i14, i11, i10);
            int[] iArr2 = this.aXYSYCVY;
            ArraysKt.copyInto(iArr2, iArr2, i14, i11, i10);
        }
        this.eLbhX59K[i11] = new XHtY1tQ(obj);
        this.aXYSYCVY[i11] = iELbhX59K;
        this.eszJ2B0a++;
        return true;
    }

    public final int ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final XHtY1tQ[] osx7Pl0E() {
        return this.eLbhX59K;
    }

    public final int[] zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
