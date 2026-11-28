package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class XbU7b {
    public final AAnYcst eszJ2B0a;
    public View ivfTYNl;
    public int zDWsfFRp = 0;
    public final MY3jR aXYSYCVY = new MY3jR();
    public final List eLbhX59K = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void aXYSYCVY(View view);

        void dUI84(View view, int i10, ViewGroup.LayoutParams layoutParams);

        int eLbhX59K();

        View eszJ2B0a(int i10);

        void ivfTYNl(View view, int i10);

        void oZ7qYn(int i10);

        void osx7Pl0E();

        void qLLw0g(int i10);

        int rjljd6i(View view);

        RecyclerView.GMtmhHQ zDWsfFRp(View view);

        void zPJpxWz(View view);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public MY3jR aXYSYCVY;
        public long eszJ2B0a = 0;

        public int aXYSYCVY(int i10) {
            MY3jR mY3jR = this.aXYSYCVY;
            if (mY3jR == null) {
                return i10 >= 64 ? Long.bitCount(this.eszJ2B0a) : Long.bitCount(this.eszJ2B0a & ((1 << i10) - 1));
            }
            return i10 < 64 ? Long.bitCount(this.eszJ2B0a & ((1 << i10) - 1)) : mY3jR.aXYSYCVY(i10 - 64) + Long.bitCount(this.eszJ2B0a);
        }

        public void dUI84() {
            this.eszJ2B0a = 0L;
            MY3jR mY3jR = this.aXYSYCVY;
            if (mY3jR != null) {
                mY3jR.dUI84();
            }
        }

        public final void eLbhX59K() {
            if (this.aXYSYCVY == null) {
                this.aXYSYCVY = new MY3jR();
            }
        }

        public void eszJ2B0a(int i10) {
            if (i10 < 64) {
                this.eszJ2B0a &= ~(1 << i10);
                return;
            }
            MY3jR mY3jR = this.aXYSYCVY;
            if (mY3jR != null) {
                mY3jR.eszJ2B0a(i10 - 64);
            }
        }

        public void ivfTYNl(int i10, boolean z10) {
            if (i10 >= 64) {
                eLbhX59K();
                this.aXYSYCVY.ivfTYNl(i10 - 64, z10);
                return;
            }
            long j10 = this.eszJ2B0a;
            boolean z11 = (Long.MIN_VALUE & j10) != 0;
            long j11 = (1 << i10) - 1;
            this.eszJ2B0a = ((j10 & (~j11)) << 1) | (j10 & j11);
            if (z10) {
                oZ7qYn(i10);
            } else {
                eszJ2B0a(i10);
            }
            if (z11 || this.aXYSYCVY != null) {
                eLbhX59K();
                this.aXYSYCVY.ivfTYNl(0, z11);
            }
        }

        public void oZ7qYn(int i10) {
            if (i10 < 64) {
                this.eszJ2B0a |= 1 << i10;
            } else {
                eLbhX59K();
                this.aXYSYCVY.oZ7qYn(i10 - 64);
            }
        }

        public boolean osx7Pl0E(int i10) {
            if (i10 >= 64) {
                eLbhX59K();
                return this.aXYSYCVY.osx7Pl0E(i10 - 64);
            }
            long j10 = 1 << i10;
            long j11 = this.eszJ2B0a;
            boolean z10 = (j11 & j10) != 0;
            long j12 = j11 & (~j10);
            this.eszJ2B0a = j12;
            long j13 = j10 - 1;
            this.eszJ2B0a = (j12 & j13) | Long.rotateRight((~j13) & j12, 1);
            MY3jR mY3jR = this.aXYSYCVY;
            if (mY3jR != null) {
                if (mY3jR.zDWsfFRp(0)) {
                    oZ7qYn(63);
                }
                this.aXYSYCVY.osx7Pl0E(0);
            }
            return z10;
        }

        public String toString() {
            if (this.aXYSYCVY == null) {
                return Long.toBinaryString(this.eszJ2B0a);
            }
            return this.aXYSYCVY.toString() + "xx" + Long.toBinaryString(this.eszJ2B0a);
        }

        public boolean zDWsfFRp(int i10) {
            if (i10 < 64) {
                return (this.eszJ2B0a & (1 << i10)) != 0;
            }
            eLbhX59K();
            return this.aXYSYCVY.zDWsfFRp(i10 - 64);
        }
    }

    public XbU7b(AAnYcst aAnYcst) {
        this.eszJ2B0a = aAnYcst;
    }

    public void aXYSYCVY(View view, boolean z10) {
        eszJ2B0a(view, -1, z10);
    }

    public int dUI84() {
        return this.eszJ2B0a.eLbhX59K() - this.eLbhX59K.size();
    }

    public void eLbhX59K(View view, int i10, ViewGroup.LayoutParams layoutParams, boolean z10) {
        int iELbhX59K = i10 < 0 ? this.eszJ2B0a.eLbhX59K() : oZ7qYn(i10);
        this.aXYSYCVY.ivfTYNl(iELbhX59K, z10);
        if (z10) {
            q1ORKN(view);
        }
        this.eszJ2B0a.dUI84(view, iELbhX59K, layoutParams);
    }

    public void eszJ2B0a(View view, int i10, boolean z10) {
        int iELbhX59K = i10 < 0 ? this.eszJ2B0a.eLbhX59K() : oZ7qYn(i10);
        this.aXYSYCVY.ivfTYNl(iELbhX59K, z10);
        if (z10) {
            q1ORKN(view);
        }
        this.eszJ2B0a.ivfTYNl(view, iELbhX59K);
    }

    public View ivfTYNl(int i10) {
        int size = this.eLbhX59K.size();
        for (int i11 = 0; i11 < size; i11++) {
            View view = (View) this.eLbhX59K.get(i11);
            RecyclerView.GMtmhHQ gMtmhHQZDWsfFRp = this.eszJ2B0a.zDWsfFRp(view);
            if (gMtmhHQZDWsfFRp.getLayoutPosition() == i10 && !gMtmhHQZDWsfFRp.isInvalid() && !gMtmhHQZDWsfFRp.isRemoved()) {
                return view;
            }
        }
        return null;
    }

    public boolean jAM6dcNA(View view) {
        int i10 = this.zDWsfFRp;
        if (i10 == 1) {
            if (this.ivfTYNl == view) {
                return false;
            }
            throw new IllegalStateException("Cannot call removeViewIfHidden within removeView(At) for a different view");
        }
        if (i10 == 2) {
            throw new IllegalStateException("Cannot call removeViewIfHidden within removeViewIfHidden");
        }
        try {
            this.zDWsfFRp = 2;
            int iRjljd6i = this.eszJ2B0a.rjljd6i(view);
            if (iRjljd6i == -1) {
                oyaOvpOs(view);
                return true;
            }
            if (!this.aXYSYCVY.zDWsfFRp(iRjljd6i)) {
                return false;
            }
            this.aXYSYCVY.osx7Pl0E(iRjljd6i);
            oyaOvpOs(view);
            this.eszJ2B0a.qLLw0g(iRjljd6i);
            return true;
        } finally {
            this.zDWsfFRp = 0;
        }
    }

    public void mTWLV(View view) {
        int i10 = this.zDWsfFRp;
        if (i10 == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        }
        if (i10 == 2) {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
        try {
            this.zDWsfFRp = 1;
            this.ivfTYNl = view;
            int iRjljd6i = this.eszJ2B0a.rjljd6i(view);
            if (iRjljd6i >= 0) {
                if (this.aXYSYCVY.osx7Pl0E(iRjljd6i)) {
                    oyaOvpOs(view);
                }
                this.eszJ2B0a.qLLw0g(iRjljd6i);
            }
        } finally {
            this.zDWsfFRp = 0;
            this.ivfTYNl = null;
        }
    }

    public final int oZ7qYn(int i10) {
        if (i10 < 0) {
            return -1;
        }
        int iELbhX59K = this.eszJ2B0a.eLbhX59K();
        int i11 = i10;
        while (i11 < iELbhX59K) {
            int iAXYSYCVY = i10 - (i11 - this.aXYSYCVY.aXYSYCVY(i11));
            if (iAXYSYCVY == 0) {
                while (this.aXYSYCVY.zDWsfFRp(i11)) {
                    i11++;
                }
                return i11;
            }
            i11 += iAXYSYCVY;
        }
        return -1;
    }

    public View osx7Pl0E(int i10) {
        return this.eszJ2B0a.eszJ2B0a(oZ7qYn(i10));
    }

    public final boolean oyaOvpOs(View view) {
        if (!this.eLbhX59K.remove(view)) {
            return false;
        }
        this.eszJ2B0a.zPJpxWz(view);
        return true;
    }

    public final void q1ORKN(View view) {
        this.eLbhX59K.add(view);
        this.eszJ2B0a.aXYSYCVY(view);
    }

    public void qLLw0g(View view) {
        int iRjljd6i = this.eszJ2B0a.rjljd6i(view);
        if (iRjljd6i >= 0) {
            this.aXYSYCVY.oZ7qYn(iRjljd6i);
            q1ORKN(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    public void rJCQt16(int i10) {
        int i11 = this.zDWsfFRp;
        if (i11 == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        }
        if (i11 == 2) {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
        try {
            int iOZ7qYn = oZ7qYn(i10);
            View viewEszJ2B0a = this.eszJ2B0a.eszJ2B0a(iOZ7qYn);
            if (viewEszJ2B0a != null) {
                this.zDWsfFRp = 1;
                this.ivfTYNl = viewEszJ2B0a;
                if (this.aXYSYCVY.osx7Pl0E(iOZ7qYn)) {
                    oyaOvpOs(viewEszJ2B0a);
                }
                this.eszJ2B0a.qLLw0g(iOZ7qYn);
            }
        } finally {
            this.zDWsfFRp = 0;
            this.ivfTYNl = null;
        }
    }

    public View rjljd6i(int i10) {
        return this.eszJ2B0a.eszJ2B0a(i10);
    }

    public void rtsRj(View view) {
        int iRjljd6i = this.eszJ2B0a.rjljd6i(view);
        if (iRjljd6i < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.aXYSYCVY.zDWsfFRp(iRjljd6i)) {
            this.aXYSYCVY.eszJ2B0a(iRjljd6i);
            oyaOvpOs(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.aXYSYCVY.toString() + ", hidden list:" + this.eLbhX59K.size();
    }

    public int uTIfLNK0(View view) {
        int iRjljd6i = this.eszJ2B0a.rjljd6i(view);
        if (iRjljd6i == -1 || this.aXYSYCVY.zDWsfFRp(iRjljd6i)) {
            return -1;
        }
        return iRjljd6i - this.aXYSYCVY.aXYSYCVY(iRjljd6i);
    }

    public boolean uYRSwDm(View view) {
        return this.eLbhX59K.contains(view);
    }

    public void yxejkub() {
        this.aXYSYCVY.dUI84();
        for (int size = this.eLbhX59K.size() - 1; size >= 0; size--) {
            this.eszJ2B0a.zPJpxWz((View) this.eLbhX59K.get(size));
            this.eLbhX59K.remove(size);
        }
        this.eszJ2B0a.osx7Pl0E();
    }

    public void zDWsfFRp(int i10) {
        int iOZ7qYn = oZ7qYn(i10);
        this.aXYSYCVY.osx7Pl0E(iOZ7qYn);
        this.eszJ2B0a.oZ7qYn(iOZ7qYn);
    }

    public int zPJpxWz() {
        return this.eszJ2B0a.eLbhX59K();
    }
}
