package nuw20tz;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.CkUmZ9;
import androidx.camera.core.impl.EzDLb;
import androidx.camera.core.impl.GAJbYy;
import androidx.camera.core.impl.Ncz6mJ;
import androidx.camera.core.internal.compat.quirk.AeFpsRangeQuirk;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Sk4GIh {
    public Set dUI84;
    public Ncz6mJ ivfTYNl;
    public Ncz6mJ oZ7qYn;
    public Ncz6mJ osx7Pl0E;
    public Rect qLLw0g;
    public GAJbYy rjljd6i;
    public androidx.camera.core.impl.QChIE25g uTIfLNK0;
    public androidx.camera.core.impl.QChIE25g uYRSwDm;
    public String yxejkub;
    public Ncz6mJ zPJpxWz;
    public boolean eszJ2B0a = false;
    public final Set aXYSYCVY = new HashSet();
    public final Object eLbhX59K = new Object();
    public AAnYcst zDWsfFRp = AAnYcst.INACTIVE;
    public Matrix q1ORKN = new Matrix();
    public EzDLb mTWLV = EzDLb.aXYSYCVY();
    public EzDLb rJCQt16 = EzDLb.aXYSYCVY();

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        ACTIVE,
        INACTIVE
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[fvzau.N1vNRFSd.AAnYcst.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[fvzau.N1vNRFSd.AAnYcst.OFF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[fvzau.N1vNRFSd.AAnYcst.ON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[fvzau.N1vNRFSd.AAnYcst.PREVIEW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface RFQ3AA8 {
        void ivfTYNl(Sk4GIh sk4GIh);

        void mTWLV(Sk4GIh sk4GIh);

        void rJCQt16(Sk4GIh sk4GIh);

        void zDWsfFRp(Sk4GIh sk4GIh);
    }

    public Sk4GIh(Ncz6mJ ncz6mJ) {
        this.osx7Pl0E = ncz6mJ;
        this.oZ7qYn = ncz6mJ;
    }

    public void aXYSYCVY(EzDLb.AAnYcst aAnYcst, GAJbYy gAJbYy) {
        if (!GAJbYy.eszJ2B0a.equals(gAJbYy.eLbhX59K())) {
            aAnYcst.bsO5Vo(gAJbYy.eLbhX59K());
            return;
        }
        synchronized (this.eLbhX59K) {
            try {
                List listELbhX59K = ((androidx.camera.core.impl.QChIE25g) wodoxfe.HicDZW.dUI84(this.uTIfLNK0)).osx7Pl0E().rtsRj().eLbhX59K(AeFpsRangeQuirk.class);
                boolean z10 = true;
                if (listELbhX59K.size() > 1) {
                    z10 = false;
                }
                wodoxfe.HicDZW.aXYSYCVY(z10, "There should not have more than one AeFpsRangeQuirk.");
                if (!listELbhX59K.isEmpty()) {
                    aAnYcst.bsO5Vo(((AeFpsRangeQuirk) listELbhX59K.get(0)).ivfTYNl());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean akPTh9t(int i10) {
        int iBsO5Vo = ((androidx.camera.core.impl.PI2oT3rO) q1ORKN()).bsO5Vo(-1);
        if (iBsO5Vo != -1 && iBsO5Vo == i10) {
            return false;
        }
        Ncz6mJ.AAnYcst aAnYcstJdF33N = jdF33N(this.osx7Pl0E);
        jo3h9.N1vNRFSd.eszJ2B0a(aAnYcstJdF33N, i10);
        this.osx7Pl0E = aAnYcstJdF33N.ivfTYNl();
        androidx.camera.core.impl.QChIE25g qChIE25gRjljd6i = rjljd6i();
        if (qChIE25gRjljd6i == null) {
            this.oZ7qYn = this.osx7Pl0E;
            return true;
        }
        this.oZ7qYn = ceTXybVl(qChIE25gRjljd6i.osx7Pl0E(), this.ivfTYNl, this.zPJpxWz);
        return true;
    }

    public void baBvqf(androidx.camera.core.impl.D4KLUvX d4KLUvX) {
        this.rjljd6i = hOK23P5(d4KLUvX);
    }

    public androidx.camera.core.impl.QChIE25g bsO5Vo() {
        androidx.camera.core.impl.QChIE25g qChIE25g;
        synchronized (this.eLbhX59K) {
            qChIE25g = this.uYRSwDm;
        }
        return qChIE25g;
    }

    public final void bzHsCEa(RFQ3AA8 rfq3aa8) {
        this.aXYSYCVY.remove(rfq3aa8);
    }

    public EzDLb c1pvtY() {
        return this.rJCQt16;
    }

    public Ncz6mJ ceTXybVl(androidx.camera.core.impl.UjGBKKw ujGBKKw, Ncz6mJ ncz6mJ, Ncz6mJ ncz6mJ2) {
        androidx.camera.core.impl.B7jyquGm b7jyquGmZlPyDfl;
        if (ncz6mJ2 != null) {
            b7jyquGmZlPyDfl = androidx.camera.core.impl.B7jyquGm.oFBLnx7(ncz6mJ2);
            b7jyquGmZlPyDfl.gbFHS2(o6e1e5.Gyx10a.sgXstV);
        } else {
            b7jyquGmZlPyDfl = androidx.camera.core.impl.B7jyquGm.zlPyDfl();
        }
        if (this.osx7Pl0E.ivfTYNl(androidx.camera.core.impl.PI2oT3rO.uTIfLNK0) || this.osx7Pl0E.ivfTYNl(androidx.camera.core.impl.PI2oT3rO.rJCQt16)) {
            androidx.camera.core.impl.D4KLUvX.MY3jR mY3jR = androidx.camera.core.impl.PI2oT3rO.n84TFkA9;
            if (b7jyquGmZlPyDfl.ivfTYNl(mY3jR)) {
                b7jyquGmZlPyDfl.gbFHS2(mY3jR);
            }
        }
        Ncz6mJ ncz6mJ3 = this.osx7Pl0E;
        androidx.camera.core.impl.D4KLUvX.MY3jR mY3jR2 = androidx.camera.core.impl.PI2oT3rO.n84TFkA9;
        if (ncz6mJ3.ivfTYNl(mY3jR2)) {
            androidx.camera.core.impl.D4KLUvX.MY3jR mY3jR3 = androidx.camera.core.impl.PI2oT3rO.rtsRj;
            if (b7jyquGmZlPyDfl.ivfTYNl(mY3jR3) && ((v2muo1.RFQ3AA8) this.osx7Pl0E.eszJ2B0a(mY3jR2)).zDWsfFRp() != null) {
                b7jyquGmZlPyDfl.gbFHS2(mY3jR3);
            }
        }
        Iterator it2 = this.osx7Pl0E.dUI84().iterator();
        while (it2.hasNext()) {
            androidx.camera.core.impl.D4KLUvX.sMxPLer(b7jyquGmZlPyDfl, b7jyquGmZlPyDfl, this.osx7Pl0E, (androidx.camera.core.impl.D4KLUvX.MY3jR) it2.next());
        }
        if (ncz6mJ != null) {
            for (androidx.camera.core.impl.D4KLUvX.MY3jR mY3jR4 : ncz6mJ.dUI84()) {
                if (!mY3jR4.eLbhX59K().equals(o6e1e5.Gyx10a.sgXstV.eLbhX59K())) {
                    androidx.camera.core.impl.D4KLUvX.sMxPLer(b7jyquGmZlPyDfl, b7jyquGmZlPyDfl, ncz6mJ, mY3jR4);
                }
            }
        }
        if (b7jyquGmZlPyDfl.ivfTYNl(androidx.camera.core.impl.PI2oT3rO.rJCQt16)) {
            androidx.camera.core.impl.D4KLUvX.MY3jR mY3jR5 = androidx.camera.core.impl.PI2oT3rO.uTIfLNK0;
            if (b7jyquGmZlPyDfl.ivfTYNl(mY3jR5)) {
                b7jyquGmZlPyDfl.gbFHS2(mY3jR5);
            }
        }
        androidx.camera.core.impl.D4KLUvX.MY3jR mY3jR6 = androidx.camera.core.impl.PI2oT3rO.n84TFkA9;
        if (b7jyquGmZlPyDfl.ivfTYNl(mY3jR6) && ((v2muo1.RFQ3AA8) b7jyquGmZlPyDfl.eszJ2B0a(mY3jR6)).eszJ2B0a() != 0) {
            b7jyquGmZlPyDfl.f4bPf(Ncz6mJ.gA0EO, Boolean.TRUE);
        }
        eLbhX59K(b7jyquGmZlPyDfl);
        return sVizei(ujGBKKw, jdF33N(b7jyquGmZlPyDfl));
    }

    public final void d3penA() {
        this.zDWsfFRp = AAnYcst.ACTIVE;
        sgXstV();
    }

    public GAJbYy dUI84() {
        return this.rjljd6i;
    }

    public void dhljW(List list) {
        if (list.isEmpty()) {
            return;
        }
        this.mTWLV = (EzDLb) list.get(0);
        if (list.size() > 1) {
            this.rJCQt16 = (EzDLb) list.get(1);
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            for (androidx.camera.core.impl.BcXKTU bcXKTU : ((EzDLb) it2.next()).yxejkub()) {
                if (bcXKTU.dUI84() == null) {
                    bcXKTU.mTWLV(getClass());
                }
            }
        }
    }

    public Matrix eImdmIyv() {
        return this.q1ORKN;
    }

    public final void eLbhX59K(androidx.camera.core.impl.B7jyquGm b7jyquGm) {
        BcXKTU.eszJ2B0a("UseCase", "applyFeaturesToConfig: mFeatureGroup = " + this.dUI84 + ", this = " + this);
        Set<j0ovot.AAnYcst> set = this.dUI84;
        if (set == null) {
            return;
        }
        AfGFIA afGFIAOsx7Pl0E = fvzau.MY3jR.zPJpxWz;
        Range range = GAJbYy.eszJ2B0a;
        fvzau.N1vNRFSd.AAnYcst aAnYcstOsx7Pl0E = fvzau.N1vNRFSd.zPJpxWz;
        for (j0ovot.AAnYcst aAnYcst : set) {
            if (aAnYcst instanceof fvzau.MY3jR) {
                afGFIAOsx7Pl0E = ((fvzau.MY3jR) aAnYcst).osx7Pl0E();
            } else if (aAnYcst instanceof fvzau.RFQ3AA8) {
                fvzau.RFQ3AA8 rfq3aa8 = (fvzau.RFQ3AA8) aAnYcst;
                range = new Range(Integer.valueOf(rfq3aa8.dUI84()), Integer.valueOf(rfq3aa8.osx7Pl0E()));
            } else if (aAnYcst instanceof fvzau.N1vNRFSd) {
                aAnYcstOsx7Pl0E = ((fvzau.N1vNRFSd) aAnYcst).osx7Pl0E();
            }
        }
        if ((this instanceof HUwff) || o6e1e5.XbU7b.dhljW(this)) {
            b7jyquGm.f4bPf(androidx.camera.core.impl.IDClkQ0.q1ORKN, afGFIAOsx7Pl0E);
        }
        b7jyquGm.f4bPf(Ncz6mJ.wtGiK9b, range);
        int i10 = MY3jR.eszJ2B0a[aAnYcstOsx7Pl0E.ordinal()];
        if (i10 == 1) {
            b7jyquGm.f4bPf(Ncz6mJ.egsKh, 1);
            b7jyquGm.f4bPf(Ncz6mJ.ceTXybVl, 1);
        } else if (i10 == 2) {
            b7jyquGm.f4bPf(Ncz6mJ.egsKh, 0);
            b7jyquGm.f4bPf(Ncz6mJ.ceTXybVl, 2);
        } else {
            if (i10 != 3) {
                return;
            }
            b7jyquGm.f4bPf(Ncz6mJ.egsKh, 2);
            b7jyquGm.f4bPf(Ncz6mJ.ceTXybVl, 0);
        }
    }

    public Set eTQUrp(androidx.camera.core.impl.UjGBKKw ujGBKKw) {
        return null;
    }

    public boolean egsKh(androidx.camera.core.impl.QChIE25g qChIE25g) {
        int iRJCQt16 = rJCQt16();
        if (iRJCQt16 == -1 || iRJCQt16 == 0) {
            return false;
        }
        if (iRJCQt16 == 1) {
            return true;
        }
        if (iRJCQt16 == 2) {
            return qChIE25g.dUI84();
        }
        throw new AssertionError("Unknown mirrorMode: " + iRJCQt16);
    }

    public final void eszJ2B0a(RFQ3AA8 rfq3aa8) {
        this.aXYSYCVY.add(rfq3aa8);
    }

    public final void f4bPf() {
        this.zDWsfFRp = AAnYcst.INACTIVE;
        sgXstV();
    }

    public boolean fk0tr(int i10) {
        Iterator it2 = nyeBEo().iterator();
        while (it2.hasNext()) {
            if (nhyo99.Kuh1mAB7.aXYSYCVY(i10, ((Integer) it2.next()).intValue())) {
                return true;
            }
        }
        return false;
    }

    public Rect gA0EO() {
        return this.qLLw0g;
    }

    public abstract GAJbYy hOK23P5(androidx.camera.core.impl.D4KLUvX d4KLUvX);

    public final void htsFy(androidx.camera.core.impl.QChIE25g qChIE25g) {
        gOqrBax();
        synchronized (this.eLbhX59K) {
            try {
                androidx.camera.core.impl.QChIE25g qChIE25g2 = this.uTIfLNK0;
                if (qChIE25g == qChIE25g2) {
                    bzHsCEa(qChIE25g2);
                    this.uTIfLNK0 = null;
                }
                androidx.camera.core.impl.QChIE25g qChIE25g3 = this.uYRSwDm;
                if (qChIE25g == qChIE25g3) {
                    bzHsCEa(qChIE25g3);
                    this.uYRSwDm = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.rjljd6i = null;
        this.qLLw0g = null;
        this.oZ7qYn = this.osx7Pl0E;
        this.ivfTYNl = null;
        this.zPJpxWz = null;
    }

    public Ncz6mJ ivfTYNl() {
        return this.osx7Pl0E;
    }

    public String jAM6dcNA() {
        String strJAM6dcNA = this.oZ7qYn.jAM6dcNA("<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(strJAM6dcNA);
        return strJAM6dcNA;
    }

    public void jNLC3lHE(SFMiYa sFMiYa) {
        wodoxfe.HicDZW.eszJ2B0a(true);
    }

    public abstract Ncz6mJ.AAnYcst jdF33N(androidx.camera.core.impl.D4KLUvX d4KLUvX);

    public void kOOHmYh(Set set) {
        this.dUI84 = set != null ? new HashSet(set) : null;
    }

    public void m7KrVcu() {
        this.eszJ2B0a = true;
    }

    public EzDLb mK94T() {
        return this.mTWLV;
    }

    public int mTWLV() {
        return this.oZ7qYn.getInputFormat();
    }

    public final void myMyVU() {
        Iterator it2 = this.aXYSYCVY.iterator();
        while (it2.hasNext()) {
            ((RFQ3AA8) it2.next()).zDWsfFRp(this);
        }
    }

    public int n84TFkA9(androidx.camera.core.impl.QChIE25g qChIE25g, boolean z10) {
        int iQ1ORKN = qChIE25g.osx7Pl0E().q1ORKN(wtGiK9b());
        return (qChIE25g.jAM6dcNA() || !z10) ? iQ1ORKN : irvr1b.RkdvoZ.bsO5Vo(-iQ1ORKN);
    }

    public Set nyeBEo() {
        return Collections.EMPTY_SET;
    }

    public Size oZ7qYn() {
        GAJbYy gAJbYy = this.rjljd6i;
        if (gAJbYy != null) {
            return gAJbYy.osx7Pl0E();
        }
        return null;
    }

    public void oqgjooY(Rect rect) {
        this.qLLw0g = rect;
    }

    public int osx7Pl0E() {
        return ((androidx.camera.core.impl.PI2oT3rO) this.oZ7qYn).rJCQt16(-1);
    }

    public int oyaOvpOs(androidx.camera.core.impl.QChIE25g qChIE25g) {
        return n84TFkA9(qChIE25g, false);
    }

    public void pXVfQS(GAJbYy gAJbYy, GAJbYy gAJbYy2) {
        this.rjljd6i = yiLiUsMh(gAJbYy, gAJbYy2);
    }

    public Ncz6mJ q1ORKN() {
        return this.oZ7qYn;
    }

    public String qLLw0g() {
        return ((androidx.camera.core.impl.QChIE25g) wodoxfe.HicDZW.oZ7qYn(rjljd6i(), "No camera attached to use case: " + this)).osx7Pl0E().ivfTYNl();
    }

    public int rJCQt16() {
        return ((androidx.camera.core.impl.PI2oT3rO) this.oZ7qYn).egsKh(-1);
    }

    public androidx.camera.core.impl.QChIE25g rjljd6i() {
        androidx.camera.core.impl.QChIE25g qChIE25g;
        synchronized (this.eLbhX59K) {
            qChIE25g = this.uTIfLNK0;
        }
        return qChIE25g;
    }

    public void rrOpSI() {
        this.eszJ2B0a = false;
    }

    public String rtsRj() {
        return this.yxejkub;
    }

    public String sMxPLer() {
        if (bsO5Vo() == null) {
            return null;
        }
        return bsO5Vo().osx7Pl0E().ivfTYNl();
    }

    public abstract Ncz6mJ sVizei(androidx.camera.core.impl.UjGBKKw ujGBKKw, Ncz6mJ.AAnYcst aAnYcst);

    public final void sgXstV() {
        int iOrdinal = this.zDWsfFRp.ordinal();
        if (iOrdinal == 0) {
            Iterator it2 = this.aXYSYCVY.iterator();
            while (it2.hasNext()) {
                ((RFQ3AA8) it2.next()).ivfTYNl(this);
            }
        } else {
            if (iOrdinal != 1) {
                return;
            }
            Iterator it3 = this.aXYSYCVY.iterator();
            while (it3.hasNext()) {
                ((RFQ3AA8) it3.next()).mTWLV(this);
            }
        }
    }

    public abstract Ncz6mJ uTIfLNK0(boolean z10, CkUmZ9 ckUmZ9);

    public SFMiYa uYRSwDm() {
        return null;
    }

    public void wZvYQ(Matrix matrix) {
        this.q1ORKN = new Matrix(matrix);
    }

    public int wtGiK9b() {
        return ((androidx.camera.core.impl.PI2oT3rO) this.oZ7qYn).bsO5Vo(0);
    }

    public final void ydGaB1bU() {
        Iterator it2 = this.aXYSYCVY.iterator();
        while (it2.hasNext()) {
            ((RFQ3AA8) it2.next()).rJCQt16(this);
        }
    }

    public abstract GAJbYy yiLiUsMh(GAJbYy gAJbYy, GAJbYy gAJbYy2);

    public Set yxejkub() {
        return this.dUI84;
    }

    public boolean z3luKc() {
        return this.eszJ2B0a;
    }

    public final void zDWsfFRp(androidx.camera.core.impl.QChIE25g qChIE25g, androidx.camera.core.impl.QChIE25g qChIE25g2, Ncz6mJ ncz6mJ, Ncz6mJ ncz6mJ2) {
        synchronized (this.eLbhX59K) {
            try {
                this.uTIfLNK0 = qChIE25g;
                this.uYRSwDm = qChIE25g2;
                eszJ2B0a(qChIE25g);
                if (qChIE25g2 != null) {
                    eszJ2B0a(qChIE25g2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.ivfTYNl = ncz6mJ;
        this.zPJpxWz = ncz6mJ2;
        this.oZ7qYn = ceTXybVl(qChIE25g.osx7Pl0E(), this.ivfTYNl, this.zPJpxWz);
        aNB31q();
    }

    public androidx.camera.core.impl.AfGFIA zPJpxWz() {
        synchronized (this.eLbhX59K) {
            try {
                androidx.camera.core.impl.QChIE25g qChIE25g = this.uTIfLNK0;
                if (qChIE25g == null) {
                    return androidx.camera.core.impl.AfGFIA.eszJ2B0a;
                }
                return qChIE25g.qLLw0g();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void aNB31q() {
    }

    public void fIz14cTt() {
    }

    public void gOqrBax() {
    }
}
