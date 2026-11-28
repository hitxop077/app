package androidx.core.view;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ZKBAd {
    public ViewParent aXYSYCVY;
    public final View eLbhX59K;
    public ViewParent eszJ2B0a;
    public int[] ivfTYNl;
    public boolean zDWsfFRp;

    public ZKBAd(View view) {
        this.eLbhX59K = view;
    }

    public boolean aXYSYCVY(float f10, float f11) {
        ViewParent viewParentRjljd6i;
        if (!uTIfLNK0() || (viewParentRjljd6i = rjljd6i(0)) == null) {
            return false;
        }
        return PNhZ1c.aXYSYCVY(viewParentRjljd6i, this.eLbhX59K, f10, f11);
    }

    public boolean dUI84(int i10, int i11, int i12, int i13, int[] iArr, int i14) {
        return oZ7qYn(i10, i11, i12, i13, iArr, i14, null);
    }

    public boolean eLbhX59K(int i10, int i11, int[] iArr, int[] iArr2) {
        return zDWsfFRp(i10, i11, iArr, iArr2, 0);
    }

    public boolean eszJ2B0a(float f10, float f11, boolean z10) {
        ViewParent viewParentRjljd6i;
        if (!uTIfLNK0() || (viewParentRjljd6i = rjljd6i(0)) == null) {
            return false;
        }
        return PNhZ1c.eszJ2B0a(viewParentRjljd6i, this.eLbhX59K, f10, f11, z10);
    }

    public void ivfTYNl(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        oZ7qYn(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    public void jAM6dcNA() {
        rtsRj(0);
    }

    public boolean mTWLV(int i10) {
        return rJCQt16(i10, 0);
    }

    public final boolean oZ7qYn(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        ViewParent viewParentRjljd6i;
        int i15;
        int i16;
        int[] iArr3;
        if (!uTIfLNK0() || (viewParentRjljd6i = rjljd6i(i14)) == null) {
            return false;
        }
        if (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.eLbhX59K.getLocationInWindow(iArr);
            i15 = iArr[0];
            i16 = iArr[1];
        } else {
            i15 = 0;
            i16 = 0;
        }
        if (iArr2 == null) {
            int[] iArrZPJpxWz = zPJpxWz();
            iArrZPJpxWz[0] = 0;
            iArrZPJpxWz[1] = 0;
            iArr3 = iArrZPJpxWz;
        } else {
            iArr3 = iArr2;
        }
        PNhZ1c.zDWsfFRp(viewParentRjljd6i, this.eLbhX59K, i10, i11, i12, i13, i14, iArr3);
        if (iArr != null) {
            this.eLbhX59K.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i15;
            iArr[1] = iArr[1] - i16;
        }
        return true;
    }

    public boolean osx7Pl0E(int i10, int i11, int i12, int i13, int[] iArr) {
        return oZ7qYn(i10, i11, i12, i13, iArr, 0, null);
    }

    public boolean q1ORKN(int i10) {
        return rjljd6i(i10) != null;
    }

    public boolean qLLw0g() {
        return q1ORKN(0);
    }

    public boolean rJCQt16(int i10, int i11) {
        if (q1ORKN(i11)) {
            return true;
        }
        if (!uTIfLNK0()) {
            return false;
        }
        View view = this.eLbhX59K;
        for (ViewParent parent = this.eLbhX59K.getParent(); parent != null; parent = parent.getParent()) {
            if (PNhZ1c.osx7Pl0E(parent, view, this.eLbhX59K, i10, i11)) {
                yxejkub(i11, parent);
                PNhZ1c.ivfTYNl(parent, view, this.eLbhX59K, i10, i11);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    public final ViewParent rjljd6i(int i10) {
        if (i10 == 0) {
            return this.eszJ2B0a;
        }
        if (i10 != 1) {
            return null;
        }
        return this.aXYSYCVY;
    }

    public void rtsRj(int i10) {
        ViewParent viewParentRjljd6i = rjljd6i(i10);
        if (viewParentRjljd6i != null) {
            PNhZ1c.dUI84(viewParentRjljd6i, this.eLbhX59K, i10);
            yxejkub(i10, null);
        }
    }

    public boolean uTIfLNK0() {
        return this.zDWsfFRp;
    }

    public void uYRSwDm(boolean z10) {
        if (this.zDWsfFRp) {
            B7egvu.h50zL1N(this.eLbhX59K);
        }
        this.zDWsfFRp = z10;
    }

    public final void yxejkub(int i10, ViewParent viewParent) {
        if (i10 == 0) {
            this.eszJ2B0a = viewParent;
        } else {
            if (i10 != 1) {
                return;
            }
            this.aXYSYCVY = viewParent;
        }
    }

    public boolean zDWsfFRp(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        ViewParent viewParentRjljd6i;
        int i13;
        int i14;
        if (!uTIfLNK0() || (viewParentRjljd6i = rjljd6i(i12)) == null) {
            return false;
        }
        if (i10 == 0 && i11 == 0) {
            if (iArr2 != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
            }
            return false;
        }
        if (iArr2 != null) {
            this.eLbhX59K.getLocationInWindow(iArr2);
            i13 = iArr2[0];
            i14 = iArr2[1];
        } else {
            i13 = 0;
            i14 = 0;
        }
        if (iArr == null) {
            iArr = zPJpxWz();
        }
        int[] iArr3 = iArr;
        iArr3[0] = 0;
        iArr3[1] = 0;
        PNhZ1c.eLbhX59K(viewParentRjljd6i, this.eLbhX59K, i10, i11, iArr3, i12);
        if (iArr2 != null) {
            this.eLbhX59K.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i13;
            iArr2[1] = iArr2[1] - i14;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    public final int[] zPJpxWz() {
        if (this.ivfTYNl == null) {
            this.ivfTYNl = new int[2];
        }
        return this.ivfTYNl;
    }
}
