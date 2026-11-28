package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.ANdw3bYe;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.AjKBk;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.ui.layout.TPlO3;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GMtmhHQ implements TPlO3, TPlO3.MY3jR, EY5bX.MY3jR {
    public final EY5bX aXYSYCVY;
    public final Object eszJ2B0a;
    public final AjKBk eLbhX59K = ANdw3bYe.eszJ2B0a(-1);
    public final AjKBk zDWsfFRp = ANdw3bYe.eszJ2B0a(0);
    public final FjjWA4N ivfTYNl = AWBQ0Hz.ivfTYNl(null, null, 2, null);
    public final FjjWA4N osx7Pl0E = AWBQ0Hz.ivfTYNl(null, null, 2, null);

    public GMtmhHQ(Object obj, EY5bX eY5bX) {
        this.eszJ2B0a = obj;
        this.aXYSYCVY = eY5bX;
    }

    public final TPlO3.MY3jR aXYSYCVY() {
        return (TPlO3.MY3jR) this.ivfTYNl.getValue();
    }

    public void dUI84(int i10) {
        this.eLbhX59K.dUI84(i10);
    }

    public final TPlO3 eLbhX59K() {
        return ivfTYNl();
    }

    @Override // androidx.compose.ui.layout.TPlO3
    public TPlO3.MY3jR eszJ2B0a() {
        if (zDWsfFRp() == 0) {
            this.aXYSYCVY.yxejkub(this);
            TPlO3 tPlO3ELbhX59K = eLbhX59K();
            oZ7qYn(tPlO3ELbhX59K != null ? tPlO3ELbhX59K.eszJ2B0a() : null);
        }
        zPJpxWz(zDWsfFRp() + 1);
        return this;
    }

    @Override // androidx.compose.foundation.lazy.layout.EY5bX.MY3jR
    public int getIndex() {
        return this.eLbhX59K.zDWsfFRp();
    }

    @Override // androidx.compose.foundation.lazy.layout.EY5bX.MY3jR
    public Object getKey() {
        return this.eszJ2B0a;
    }

    public final TPlO3 ivfTYNl() {
        return (TPlO3) this.osx7Pl0E.getValue();
    }

    public final void oZ7qYn(TPlO3.MY3jR mY3jR) {
        this.ivfTYNl.setValue(mY3jR);
    }

    public final void osx7Pl0E() {
        int iZDWsfFRp = zDWsfFRp();
        for (int i10 = 0; i10 < iZDWsfFRp; i10++) {
            release();
        }
    }

    public final void qLLw0g(TPlO3 tPlO3) {
        this.osx7Pl0E.setValue(tPlO3);
    }

    @Override // androidx.compose.ui.layout.TPlO3.MY3jR
    public void release() {
        if (zDWsfFRp() <= 0) {
            throw new IllegalStateException("Release should only be called once");
        }
        zPJpxWz(zDWsfFRp() - 1);
        if (zDWsfFRp() == 0) {
            this.aXYSYCVY.mTWLV(this);
            TPlO3.MY3jR mY3jRAXYSYCVY = aXYSYCVY();
            if (mY3jRAXYSYCVY != null) {
                mY3jRAXYSYCVY.release();
            }
            oZ7qYn(null);
        }
    }

    public final void rjljd6i(TPlO3 tPlO3) {
        androidx.compose.runtime.snapshots.Lx1jI.MY3jR mY3jR = androidx.compose.runtime.snapshots.Lx1jI.ivfTYNl;
        androidx.compose.runtime.snapshots.Lx1jI lx1jIZDWsfFRp = mY3jR.zDWsfFRp();
        Function1 function1OZ7qYn = lx1jIZDWsfFRp != null ? lx1jIZDWsfFRp.oZ7qYn() : null;
        androidx.compose.runtime.snapshots.Lx1jI lx1jIOsx7Pl0E = mY3jR.osx7Pl0E(lx1jIZDWsfFRp);
        try {
            if (tPlO3 != ivfTYNl()) {
                qLLw0g(tPlO3);
                if (zDWsfFRp() > 0) {
                    TPlO3.MY3jR mY3jRAXYSYCVY = aXYSYCVY();
                    if (mY3jRAXYSYCVY != null) {
                        mY3jRAXYSYCVY.release();
                    }
                    oZ7qYn(tPlO3 != null ? tPlO3.eszJ2B0a() : null);
                }
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            mY3jR.uTIfLNK0(lx1jIZDWsfFRp, lx1jIOsx7Pl0E, function1OZ7qYn);
        }
    }

    public final int zDWsfFRp() {
        return this.zDWsfFRp.zDWsfFRp();
    }

    public final void zPJpxWz(int i10) {
        this.zDWsfFRp.dUI84(i10);
    }
}
