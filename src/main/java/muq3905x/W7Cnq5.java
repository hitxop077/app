package muq3905x;

import android.os.Handler;
import com.google.android.exoplayer2.FgkUs1;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class W7Cnq5 extends muq3905x.MY3jR {
    public final HashMap oZ7qYn = new HashMap();
    public Handler rjljd6i;
    public ay2txtgj.I1KGSb0S zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final IMpOqqn.RFQ3AA8 aXYSYCVY;
        public final MY3jR eLbhX59K;
        public final IMpOqqn eszJ2B0a;

        public AAnYcst(IMpOqqn iMpOqqn, IMpOqqn.RFQ3AA8 rfq3aa8, MY3jR mY3jR) {
            this.eszJ2B0a = iMpOqqn;
            this.aXYSYCVY = rfq3aa8;
            this.eLbhX59K = mY3jR;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR implements EY5bX, com.google.android.exoplayer2.drm.N1vNRFSd {
        public com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR gmzPK;
        public final Object njNibPNp;
        public EY5bX.MY3jR vo5p9AUA;

        public MY3jR(Object obj) {
            this.vo5p9AUA = W7Cnq5.this.rtsRj(null);
            this.gmzPK = W7Cnq5.this.rJCQt16(null);
            this.njNibPNp = obj;
        }

        private boolean yxejkub(int i10, IMpOqqn.AAnYcst aAnYcst) {
            IMpOqqn.AAnYcst aAnYcstNyeBEo;
            if (aAnYcst != null) {
                aAnYcstNyeBEo = W7Cnq5.this.nyeBEo(this.njNibPNp, aAnYcst);
                if (aAnYcstNyeBEo == null) {
                    return false;
                }
            } else {
                aAnYcstNyeBEo = null;
            }
            int iJdF33N = W7Cnq5.this.jdF33N(this.njNibPNp, i10);
            EY5bX.MY3jR mY3jR = this.vo5p9AUA;
            if (mY3jR.eszJ2B0a != iJdF33N || !t3jmd7k.YcaGN.eLbhX59K(mY3jR.aXYSYCVY, aAnYcstNyeBEo)) {
                this.vo5p9AUA = W7Cnq5.this.jAM6dcNA(iJdF33N, aAnYcstNyeBEo, 0L);
            }
            com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR mY3jR2 = this.gmzPK;
            if (mY3jR2.eszJ2B0a == iJdF33N && t3jmd7k.YcaGN.eLbhX59K(mY3jR2.aXYSYCVY, aAnYcstNyeBEo)) {
                return true;
            }
            this.gmzPK = W7Cnq5.this.mTWLV(iJdF33N, aAnYcstNyeBEo);
            return true;
        }

        @Override // com.google.android.exoplayer2.drm.N1vNRFSd
        public void bsO5Vo(int i10, IMpOqqn.AAnYcst aAnYcst, int i11) {
            if (yxejkub(i10, aAnYcst)) {
                this.gmzPK.qLLw0g(i11);
            }
        }

        @Override // com.google.android.exoplayer2.drm.N1vNRFSd
        public void c1pvtY(int i10, IMpOqqn.AAnYcst aAnYcst, Exception exc) {
            if (yxejkub(i10, aAnYcst)) {
                this.gmzPK.q1ORKN(exc);
            }
        }

        @Override // com.google.android.exoplayer2.drm.N1vNRFSd
        public void d3penA(int i10, IMpOqqn.AAnYcst aAnYcst) {
            if (yxejkub(i10, aAnYcst)) {
                this.gmzPK.rjljd6i();
            }
        }

        @Override // com.google.android.exoplayer2.drm.N1vNRFSd
        public void eImdmIyv(int i10, IMpOqqn.AAnYcst aAnYcst) {
            if (yxejkub(i10, aAnYcst)) {
                this.gmzPK.zPJpxWz();
            }
        }

        @Override // com.google.android.exoplayer2.drm.N1vNRFSd
        public void eTQUrp(int i10, IMpOqqn.AAnYcst aAnYcst) {
            if (yxejkub(i10, aAnYcst)) {
                this.gmzPK.oZ7qYn();
            }
        }

        @Override // muq3905x.EY5bX
        public void egsKh(int i10, IMpOqqn.AAnYcst aAnYcst, JmXmcSi jmXmcSi, H8UuVVi h8UuVVi) {
            if (yxejkub(i10, aAnYcst)) {
                this.vo5p9AUA.rJCQt16(jmXmcSi, f4bPf(h8UuVVi));
            }
        }

        public final H8UuVVi f4bPf(H8UuVVi h8UuVVi) {
            long jWtGiK9b = W7Cnq5.this.wtGiK9b(this.njNibPNp, h8UuVVi.osx7Pl0E);
            long jWtGiK9b2 = W7Cnq5.this.wtGiK9b(this.njNibPNp, h8UuVVi.dUI84);
            return (jWtGiK9b == h8UuVVi.osx7Pl0E && jWtGiK9b2 == h8UuVVi.dUI84) ? h8UuVVi : new H8UuVVi(h8UuVVi.eszJ2B0a, h8UuVVi.aXYSYCVY, h8UuVVi.eLbhX59K, h8UuVVi.zDWsfFRp, h8UuVVi.ivfTYNl, jWtGiK9b, jWtGiK9b2);
        }

        @Override // muq3905x.EY5bX
        public void fk0tr(int i10, IMpOqqn.AAnYcst aAnYcst, JmXmcSi jmXmcSi, H8UuVVi h8UuVVi) {
            if (yxejkub(i10, aAnYcst)) {
                this.vo5p9AUA.qLLw0g(jmXmcSi, f4bPf(h8UuVVi));
            }
        }

        @Override // muq3905x.EY5bX
        public void mK94T(int i10, IMpOqqn.AAnYcst aAnYcst, JmXmcSi jmXmcSi, H8UuVVi h8UuVVi, IOException iOException, boolean z10) {
            if (yxejkub(i10, aAnYcst)) {
                this.vo5p9AUA.yxejkub(jmXmcSi, f4bPf(h8UuVVi), iOException, z10);
            }
        }

        @Override // com.google.android.exoplayer2.drm.N1vNRFSd
        public void nyeBEo(int i10, IMpOqqn.AAnYcst aAnYcst) {
            if (yxejkub(i10, aAnYcst)) {
                this.gmzPK.uTIfLNK0();
            }
        }

        @Override // muq3905x.EY5bX
        public void oyaOvpOs(int i10, IMpOqqn.AAnYcst aAnYcst, H8UuVVi h8UuVVi) {
            if (yxejkub(i10, aAnYcst)) {
                this.vo5p9AUA.rjljd6i(f4bPf(h8UuVVi));
            }
        }

        @Override // muq3905x.EY5bX
        public void sMxPLer(int i10, IMpOqqn.AAnYcst aAnYcst, JmXmcSi jmXmcSi, H8UuVVi h8UuVVi) {
            if (yxejkub(i10, aAnYcst)) {
                this.vo5p9AUA.uTIfLNK0(jmXmcSi, f4bPf(h8UuVVi));
            }
        }
    }

    @Override // muq3905x.MY3jR
    public void c1pvtY(ay2txtgj.I1KGSb0S i1KGSb0S) {
        this.zPJpxWz = i1KGSb0S;
        this.rjljd6i = t3jmd7k.YcaGN.n84TFkA9();
    }

    public final void fk0tr(final Object obj, IMpOqqn iMpOqqn) {
        t3jmd7k.MY3jR.eszJ2B0a(!this.oZ7qYn.containsKey(obj));
        IMpOqqn.RFQ3AA8 rfq3aa8 = new IMpOqqn.RFQ3AA8() { // from class: muq3905x.XbU7b
            @Override // muq3905x.IMpOqqn.RFQ3AA8
            public final void eszJ2B0a(IMpOqqn iMpOqqn2, FgkUs1 fgkUs1) {
                this.eszJ2B0a.gA0EO(obj, iMpOqqn2, fgkUs1);
            }
        };
        MY3jR mY3jR = new MY3jR(obj);
        this.oZ7qYn.put(obj, new AAnYcst(iMpOqqn, rfq3aa8, mY3jR));
        iMpOqqn.zPJpxWz((Handler) t3jmd7k.MY3jR.ivfTYNl(this.rjljd6i), mY3jR);
        iMpOqqn.q1ORKN((Handler) t3jmd7k.MY3jR.ivfTYNl(this.rjljd6i), mY3jR);
        iMpOqqn.yxejkub(rfq3aa8, this.zPJpxWz, bsO5Vo());
        if (sMxPLer()) {
            return;
        }
        iMpOqqn.eLbhX59K(rfq3aa8);
    }

    public abstract void gA0EO(Object obj, IMpOqqn iMpOqqn, FgkUs1 fgkUs1);

    @Override // muq3905x.MY3jR
    public void mK94T() {
        for (AAnYcst aAnYcst : this.oZ7qYn.values()) {
            aAnYcst.eszJ2B0a.zDWsfFRp(aAnYcst.aXYSYCVY);
            aAnYcst.eszJ2B0a.ivfTYNl(aAnYcst.eLbhX59K);
            aAnYcst.eszJ2B0a.uTIfLNK0(aAnYcst.eLbhX59K);
        }
        this.oZ7qYn.clear();
    }

    @Override // muq3905x.MY3jR
    public void n84TFkA9() {
        for (AAnYcst aAnYcst : this.oZ7qYn.values()) {
            aAnYcst.eszJ2B0a.rjljd6i(aAnYcst.aXYSYCVY);
        }
    }

    @Override // muq3905x.IMpOqqn
    public void osx7Pl0E() {
        Iterator it2 = this.oZ7qYn.values().iterator();
        while (it2.hasNext()) {
            ((AAnYcst) it2.next()).eszJ2B0a.osx7Pl0E();
        }
    }

    @Override // muq3905x.MY3jR
    public void oyaOvpOs() {
        for (AAnYcst aAnYcst : this.oZ7qYn.values()) {
            aAnYcst.eszJ2B0a.eLbhX59K(aAnYcst.aXYSYCVY);
        }
    }

    public int jdF33N(Object obj, int i10) {
        return i10;
    }

    public IMpOqqn.AAnYcst nyeBEo(Object obj, IMpOqqn.AAnYcst aAnYcst) {
        return aAnYcst;
    }

    public long wtGiK9b(Object obj, long j10) {
        return j10;
    }
}
