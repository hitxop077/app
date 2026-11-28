package Bp;

import X9.HicDZW;
import X9.JQAVH;
import X9.LNd998w;
import net.one97.paytm.v2.features.offerdetail.viewmodel.GameCampainViewModel;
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

        public AAnYcst(Cp.MY3jR mY3jR, p752yp.JQAVH jqavh) {
            eszJ2B0a(mY3jR, jqavh);
        }

        public final GameCampainViewModel aXYSYCVY(GameCampainViewModel gameCampainViewModel) {
            Ep.MY3jR.eszJ2B0a(gameCampainViewModel, (Dp.AAnYcst) this.ivfTYNl.get());
            return gameCampainViewModel;
        }

        @Override // Bp.RFQ3AA8
        public GameCampainViewModel dUI84() {
            return (GameCampainViewModel) this.aXYSYCVY.get();
        }

        public final void eszJ2B0a(Cp.MY3jR mY3jR, p752yp.JQAVH jqavh) {
            this.aXYSYCVY = LNd998w.aXYSYCVY(Cp.AAnYcst.eszJ2B0a(mY3jR));
            Lx1jI lx1jIAXYSYCVY = Lx1jI.aXYSYCVY(jqavh);
            this.eLbhX59K = lx1jIAXYSYCVY;
            JQAVH jqavhAXYSYCVY = LNd998w.aXYSYCVY(Cp.LNd998w.eszJ2B0a(mY3jR, lx1jIAXYSYCVY));
            this.zDWsfFRp = jqavhAXYSYCVY;
            this.ivfTYNl = LNd998w.aXYSYCVY(Cp.RFQ3AA8.eszJ2B0a(mY3jR, jqavhAXYSYCVY));
        }

        @Override // Bp.RFQ3AA8
        public void osx7Pl0E(GameCampainViewModel gameCampainViewModel) {
            aXYSYCVY(gameCampainViewModel);
        }
    }

    /* JADX INFO: renamed from: Bp.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0013MY3jR {
        public p752yp.JQAVH aXYSYCVY;
        public Cp.MY3jR eszJ2B0a;

        public C0013MY3jR aXYSYCVY(p752yp.JQAVH jqavh) {
            this.aXYSYCVY = (p752yp.JQAVH) HicDZW.aXYSYCVY(jqavh);
            return this;
        }

        public C0013MY3jR eLbhX59K(Cp.MY3jR mY3jR) {
            this.eszJ2B0a = (Cp.MY3jR) HicDZW.aXYSYCVY(mY3jR);
            return this;
        }

        public RFQ3AA8 eszJ2B0a() {
            HicDZW.eszJ2B0a(this.eszJ2B0a, Cp.MY3jR.class);
            HicDZW.eszJ2B0a(this.aXYSYCVY, p752yp.JQAVH.class);
            return new AAnYcst(this.eszJ2B0a, this.aXYSYCVY);
        }

        public C0013MY3jR() {
        }
    }

    public static C0013MY3jR eszJ2B0a() {
        return new C0013MY3jR();
    }
}
