package p605tp;

import X9.JQAVH;
import net.one97.paytm.v2.features.scratchcard.viewmodel.ScratchCardViewModel;
import net.one97.paytm.v2.repo.N1vNRFSd;
import p635up.GU39Hcg;
import p635up.HicDZW;
import p635up.Lx1jI;
import p635up.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements p605tp.MY3jR {
        public JQAVH aXYSYCVY;
        public JQAVH eLbhX59K;
        public final AAnYcst eszJ2B0a = this;
        public JQAVH ivfTYNl;
        public JQAVH osx7Pl0E;
        public JQAVH zDWsfFRp;

        public AAnYcst(XbU7b xbU7b, p752yp.MY3jR mY3jR, p752yp.JQAVH jqavh) {
            eLbhX59K(xbU7b, mY3jR, jqavh);
        }

        @Override // p605tp.MY3jR
        public ScratchCardViewModel aXYSYCVY() {
            return (ScratchCardViewModel) this.eLbhX59K.get();
        }

        public final void eLbhX59K(XbU7b xbU7b, p752yp.MY3jR mY3jR, p752yp.JQAVH jqavh) {
            p752yp.AAnYcst aAnYcstEszJ2B0a = p752yp.AAnYcst.eszJ2B0a(mY3jR);
            this.aXYSYCVY = aAnYcstEszJ2B0a;
            this.eLbhX59K = X9.LNd998w.aXYSYCVY(Lx1jI.eszJ2B0a(xbU7b, aAnYcstEszJ2B0a));
            p752yp.Lx1jI lx1jIAXYSYCVY = p752yp.Lx1jI.aXYSYCVY(jqavh);
            this.zDWsfFRp = lx1jIAXYSYCVY;
            JQAVH jqavhAXYSYCVY = X9.LNd998w.aXYSYCVY(GU39Hcg.eszJ2B0a(xbU7b, lx1jIAXYSYCVY));
            this.ivfTYNl = jqavhAXYSYCVY;
            this.osx7Pl0E = X9.LNd998w.aXYSYCVY(HicDZW.eszJ2B0a(xbU7b, jqavhAXYSYCVY));
        }

        @Override // p605tp.MY3jR
        public void eszJ2B0a(ScratchCardViewModel scratchCardViewModel) {
            zDWsfFRp(scratchCardViewModel);
        }

        public final ScratchCardViewModel zDWsfFRp(ScratchCardViewModel scratchCardViewModel) {
            Ip.GU39Hcg.eszJ2B0a(scratchCardViewModel, (N1vNRFSd) this.osx7Pl0E.get());
            return scratchCardViewModel;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public p752yp.MY3jR aXYSYCVY;
        public p752yp.JQAVH eLbhX59K;
        public XbU7b eszJ2B0a;

        public p605tp.MY3jR aXYSYCVY() {
            if (this.eszJ2B0a == null) {
                this.eszJ2B0a = new XbU7b();
            }
            X9.HicDZW.eszJ2B0a(this.aXYSYCVY, p752yp.MY3jR.class);
            X9.HicDZW.eszJ2B0a(this.eLbhX59K, p752yp.JQAVH.class);
            return new AAnYcst(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        }

        public MY3jR eLbhX59K(p635up.MY3jR mY3jR) {
            X9.HicDZW.aXYSYCVY(mY3jR);
            return this;
        }

        public MY3jR eszJ2B0a(p752yp.MY3jR mY3jR) {
            this.aXYSYCVY = (p752yp.MY3jR) X9.HicDZW.aXYSYCVY(mY3jR);
            return this;
        }

        public MY3jR ivfTYNl(XbU7b xbU7b) {
            this.eszJ2B0a = (XbU7b) X9.HicDZW.aXYSYCVY(xbU7b);
            return this;
        }

        public MY3jR zDWsfFRp(p752yp.JQAVH jqavh) {
            this.eLbhX59K = (p752yp.JQAVH) X9.HicDZW.aXYSYCVY(jqavh);
            return this;
        }

        public MY3jR() {
        }
    }

    public static MY3jR eszJ2B0a() {
        return new MY3jR();
    }
}
