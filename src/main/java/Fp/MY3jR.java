package Fp;

import Ip.GU39Hcg;
import X9.HicDZW;
import X9.JQAVH;
import X9.LNd998w;
import net.one97.paytm.v2.features.scratchcard.viewmodel.ScratchCardViewModel;
import net.one97.paytm.v2.repo.N1vNRFSd;
import p752yp.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RFQ3AA8 {
        public JQAVH aXYSYCVY;
        public JQAVH eLbhX59K;
        public final AAnYcst eszJ2B0a = this;
        public JQAVH ivfTYNl;
        public JQAVH zDWsfFRp;

        public AAnYcst(Gp.MY3jR mY3jR, p752yp.JQAVH jqavh) {
            aXYSYCVY(mY3jR, jqavh);
        }

        public final void aXYSYCVY(Gp.MY3jR mY3jR, p752yp.JQAVH jqavh) {
            this.aXYSYCVY = LNd998w.aXYSYCVY(Gp.LNd998w.eszJ2B0a(mY3jR));
            Lx1jI lx1jIAXYSYCVY = Lx1jI.aXYSYCVY(jqavh);
            this.eLbhX59K = lx1jIAXYSYCVY;
            JQAVH jqavhAXYSYCVY = LNd998w.aXYSYCVY(Gp.AAnYcst.eszJ2B0a(mY3jR, lx1jIAXYSYCVY));
            this.zDWsfFRp = jqavhAXYSYCVY;
            this.ivfTYNl = LNd998w.aXYSYCVY(Gp.RFQ3AA8.eszJ2B0a(mY3jR, jqavhAXYSYCVY));
        }

        public final ScratchCardViewModel eLbhX59K(ScratchCardViewModel scratchCardViewModel) {
            GU39Hcg.eszJ2B0a(scratchCardViewModel, (N1vNRFSd) this.ivfTYNl.get());
            return scratchCardViewModel;
        }

        @Override // Fp.RFQ3AA8
        public void eszJ2B0a(ScratchCardViewModel scratchCardViewModel) {
            eLbhX59K(scratchCardViewModel);
        }

        @Override // Fp.RFQ3AA8
        public ScratchCardViewModel ivfTYNl() {
            return (ScratchCardViewModel) this.aXYSYCVY.get();
        }
    }

    /* JADX INFO: renamed from: Fp.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0047MY3jR {
        public p752yp.JQAVH aXYSYCVY;
        public Gp.MY3jR eszJ2B0a;

        public C0047MY3jR aXYSYCVY(p752yp.JQAVH jqavh) {
            this.aXYSYCVY = (p752yp.JQAVH) HicDZW.aXYSYCVY(jqavh);
            return this;
        }

        public C0047MY3jR eLbhX59K(Gp.MY3jR mY3jR) {
            this.eszJ2B0a = (Gp.MY3jR) HicDZW.aXYSYCVY(mY3jR);
            return this;
        }

        public RFQ3AA8 eszJ2B0a() {
            HicDZW.eszJ2B0a(this.eszJ2B0a, Gp.MY3jR.class);
            HicDZW.eszJ2B0a(this.aXYSYCVY, p752yp.JQAVH.class);
            return new AAnYcst(this.eszJ2B0a, this.aXYSYCVY);
        }

        public C0047MY3jR() {
        }
    }

    public static C0047MY3jR eszJ2B0a() {
        return new C0047MY3jR();
    }
}
