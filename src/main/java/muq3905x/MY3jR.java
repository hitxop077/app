package muq3905x;

import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.FgkUs1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import w071tq0.CPitRVD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR implements IMpOqqn {
    public CPitRVD dUI84;
    public Looper ivfTYNl;
    public FgkUs1 osx7Pl0E;
    public final ArrayList eszJ2B0a = new ArrayList(1);
    public final HashSet aXYSYCVY = new HashSet(1);
    public final EY5bX.MY3jR eLbhX59K = new EY5bX.MY3jR();
    public final com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR zDWsfFRp = new com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR();

    public final CPitRVD bsO5Vo() {
        return (CPitRVD) t3jmd7k.MY3jR.oZ7qYn(this.dUI84);
    }

    public abstract void c1pvtY(ay2txtgj.I1KGSb0S i1KGSb0S);

    public final void eImdmIyv(FgkUs1 fgkUs1) {
        this.osx7Pl0E = fgkUs1;
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            ((IMpOqqn.RFQ3AA8) it2.next()).eszJ2B0a(this, fgkUs1);
        }
    }

    @Override // muq3905x.IMpOqqn
    public final void eLbhX59K(IMpOqqn.RFQ3AA8 rfq3aa8) {
        boolean zIsEmpty = this.aXYSYCVY.isEmpty();
        this.aXYSYCVY.remove(rfq3aa8);
        if (zIsEmpty || !this.aXYSYCVY.isEmpty()) {
            return;
        }
        oyaOvpOs();
    }

    @Override // muq3905x.IMpOqqn
    public final void ivfTYNl(EY5bX eY5bX) {
        this.eLbhX59K.jAM6dcNA(eY5bX);
    }

    public final EY5bX.MY3jR jAM6dcNA(int i10, IMpOqqn.AAnYcst aAnYcst, long j10) {
        return this.eLbhX59K.rtsRj(i10, aAnYcst, j10);
    }

    public abstract void mK94T();

    public final com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR mTWLV(int i10, IMpOqqn.AAnYcst aAnYcst) {
        return this.zDWsfFRp.yxejkub(i10, aAnYcst);
    }

    @Override // muq3905x.IMpOqqn
    public final void q1ORKN(Handler handler, com.google.android.exoplayer2.drm.N1vNRFSd n1vNRFSd) {
        t3jmd7k.MY3jR.ivfTYNl(handler);
        t3jmd7k.MY3jR.ivfTYNl(n1vNRFSd);
        this.zDWsfFRp.dUI84(handler, n1vNRFSd);
    }

    public final com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR rJCQt16(IMpOqqn.AAnYcst aAnYcst) {
        return this.zDWsfFRp.yxejkub(0, aAnYcst);
    }

    @Override // muq3905x.IMpOqqn
    public final void rjljd6i(IMpOqqn.RFQ3AA8 rfq3aa8) {
        t3jmd7k.MY3jR.ivfTYNl(this.ivfTYNl);
        boolean zIsEmpty = this.aXYSYCVY.isEmpty();
        this.aXYSYCVY.add(rfq3aa8);
        if (zIsEmpty) {
            n84TFkA9();
        }
    }

    public final EY5bX.MY3jR rtsRj(IMpOqqn.AAnYcst aAnYcst) {
        return this.eLbhX59K.rtsRj(0, aAnYcst, 0L);
    }

    public final boolean sMxPLer() {
        return !this.aXYSYCVY.isEmpty();
    }

    @Override // muq3905x.IMpOqqn
    public final void uTIfLNK0(com.google.android.exoplayer2.drm.N1vNRFSd n1vNRFSd) {
        this.zDWsfFRp.uYRSwDm(n1vNRFSd);
    }

    @Override // muq3905x.IMpOqqn
    public final void yxejkub(IMpOqqn.RFQ3AA8 rfq3aa8, ay2txtgj.I1KGSb0S i1KGSb0S, CPitRVD cPitRVD) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.ivfTYNl;
        t3jmd7k.MY3jR.eszJ2B0a(looper == null || looper == looperMyLooper);
        this.dUI84 = cPitRVD;
        FgkUs1 fgkUs1 = this.osx7Pl0E;
        this.eszJ2B0a.add(rfq3aa8);
        if (this.ivfTYNl == null) {
            this.ivfTYNl = looperMyLooper;
            this.aXYSYCVY.add(rfq3aa8);
            c1pvtY(i1KGSb0S);
        } else if (fgkUs1 != null) {
            rjljd6i(rfq3aa8);
            rfq3aa8.eszJ2B0a(this, fgkUs1);
        }
    }

    @Override // muq3905x.IMpOqqn
    public final void zDWsfFRp(IMpOqqn.RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a.remove(rfq3aa8);
        if (!this.eszJ2B0a.isEmpty()) {
            eLbhX59K(rfq3aa8);
            return;
        }
        this.ivfTYNl = null;
        this.osx7Pl0E = null;
        this.dUI84 = null;
        this.aXYSYCVY.clear();
        mK94T();
    }

    @Override // muq3905x.IMpOqqn
    public final void zPJpxWz(Handler handler, EY5bX eY5bX) {
        t3jmd7k.MY3jR.ivfTYNl(handler);
        t3jmd7k.MY3jR.ivfTYNl(eY5bX);
        this.eLbhX59K.osx7Pl0E(handler, eY5bX);
    }

    public void n84TFkA9() {
    }

    public void oyaOvpOs() {
    }
}
