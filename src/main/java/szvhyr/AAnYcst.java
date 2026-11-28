package szvhyr;

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AAnYcst implements N1vNRFSd.RFQ3AA8 {
    public final N1vNRFSd aXYSYCVY;
    public xg1i86h.N1vNRFSd eLbhX59K;
    public final ArrayList eszJ2B0a = new ArrayList();
    public int ivfTYNl;
    public boolean osx7Pl0E;
    public xg1i86h.N1vNRFSd zDWsfFRp;

    public AAnYcst(N1vNRFSd n1vNRFSd, List list) {
        xg1i86h.N1vNRFSd n1vNRFSd2 = xg1i86h.N1vNRFSd.ivfTYNl;
        this.eLbhX59K = n1vNRFSd2;
        this.zDWsfFRp = n1vNRFSd2;
        osx7Pl0E(list, false);
        osx7Pl0E(list, true);
        n1vNRFSd.dUI84(this);
        this.aXYSYCVY = n1vNRFSd;
    }

    @Override // szvhyr.N1vNRFSd.RFQ3AA8
    public void aXYSYCVY(xg1i86h.N1vNRFSd n1vNRFSd, xg1i86h.N1vNRFSd n1vNRFSd2) {
        this.eLbhX59K = n1vNRFSd;
        this.zDWsfFRp = n1vNRFSd2;
        zPJpxWz();
    }

    public void dUI84() {
        if (this.osx7Pl0E) {
            return;
        }
        this.osx7Pl0E = true;
        this.aXYSYCVY.q1ORKN(this);
        for (int size = this.eszJ2B0a.size() - 1; size >= 0; size--) {
            ((androidx.core.view.insets.MY3jR) this.eszJ2B0a.get(size)).oZ7qYn(null);
        }
        this.eszJ2B0a.clear();
    }

    @Override // szvhyr.N1vNRFSd.RFQ3AA8
    public void eLbhX59K() {
        this.ivfTYNl++;
    }

    @Override // szvhyr.N1vNRFSd.RFQ3AA8
    public void eszJ2B0a() {
        int i10 = this.ivfTYNl;
        boolean z10 = i10 > 0;
        int i11 = i10 - 1;
        this.ivfTYNl = i11;
        if (z10 && i11 == 0) {
            zPJpxWz();
        }
    }

    @Override // szvhyr.N1vNRFSd.RFQ3AA8
    public void ivfTYNl(int i10) {
        for (int size = this.eszJ2B0a.size() - 1; size >= 0; size--) {
            ((androidx.core.view.insets.MY3jR) this.eszJ2B0a.get(size)).eszJ2B0a(i10);
        }
    }

    public androidx.core.view.insets.MY3jR oZ7qYn(int i10) {
        return (androidx.core.view.insets.MY3jR) this.eszJ2B0a.get(i10);
    }

    public final void osx7Pl0E(List list, boolean z10) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.core.view.insets.MY3jR mY3jR = (androidx.core.view.insets.MY3jR) list.get(i10);
            if (mY3jR.dUI84() == z10) {
                Object objZDWsfFRp = mY3jR.zDWsfFRp();
                if (objZDWsfFRp != null) {
                    throw new IllegalStateException(mY3jR + " is already controlled by " + objZDWsfFRp);
                }
                mY3jR.oZ7qYn(this);
                this.eszJ2B0a.add(mY3jR);
            }
        }
    }

    public int rjljd6i() {
        return this.eszJ2B0a.size();
    }

    @Override // szvhyr.N1vNRFSd.RFQ3AA8
    public void zDWsfFRp(int i10, xg1i86h.N1vNRFSd n1vNRFSd, RectF rectF) {
        xg1i86h.N1vNRFSd n1vNRFSd2 = this.zDWsfFRp;
        for (int size = this.eszJ2B0a.size() - 1; size >= 0; size--) {
            androidx.core.view.insets.MY3jR mY3jR = (androidx.core.view.insets.MY3jR) this.eszJ2B0a.get(size);
            int iIvfTYNl = mY3jR.ivfTYNl();
            if ((iIvfTYNl & i10) != 0) {
                mY3jR.q1ORKN(true);
                if (iIvfTYNl == 1) {
                    int i11 = n1vNRFSd2.eszJ2B0a;
                    if (i11 > 0) {
                        mY3jR.qLLw0g(n1vNRFSd.eszJ2B0a / i11);
                    }
                    mY3jR.zPJpxWz(rectF.left);
                } else if (iIvfTYNl == 2) {
                    int i12 = n1vNRFSd2.aXYSYCVY;
                    if (i12 > 0) {
                        mY3jR.qLLw0g(n1vNRFSd.aXYSYCVY / i12);
                    }
                    mY3jR.zPJpxWz(rectF.top);
                } else if (iIvfTYNl == 4) {
                    int i13 = n1vNRFSd2.eLbhX59K;
                    if (i13 > 0) {
                        mY3jR.qLLw0g(n1vNRFSd.eLbhX59K / i13);
                    }
                    mY3jR.zPJpxWz(rectF.right);
                } else if (iIvfTYNl == 8) {
                    int i14 = n1vNRFSd2.zDWsfFRp;
                    if (i14 > 0) {
                        mY3jR.qLLw0g(n1vNRFSd.zDWsfFRp / i14);
                    }
                    mY3jR.zPJpxWz(rectF.bottom);
                }
            }
        }
    }

    public final void zPJpxWz() {
        xg1i86h.N1vNRFSd n1vNRFSdEszJ2B0a = xg1i86h.N1vNRFSd.ivfTYNl;
        for (int size = this.eszJ2B0a.size() - 1; size >= 0; size--) {
            n1vNRFSdEszJ2B0a = xg1i86h.N1vNRFSd.eszJ2B0a(n1vNRFSdEszJ2B0a, ((androidx.core.view.insets.MY3jR) this.eszJ2B0a.get(size)).aXYSYCVY(this.eLbhX59K, this.zDWsfFRp, n1vNRFSdEszJ2B0a));
        }
    }
}
