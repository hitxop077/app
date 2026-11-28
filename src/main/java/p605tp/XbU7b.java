package p605tp;

import X9.JQAVH;
import X9.LNd998w;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.CashbackOfferViewModel;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.DealOfferViewModel;
import net.one97.paytm.v2.features.scratchcard.viewmodel.ScratchCardViewModel;
import net.one97.paytm.v2.repo.N1vNRFSd;
import net.one97.paytm.v2.repo.W7Cnq5;
import p635up.GU39Hcg;
import p635up.HicDZW;
import p635up.VVpVRy;
import p752yp.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class XbU7b {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements p605tp.AAnYcst {
        public final AAnYcst aXYSYCVY = this;
        public JQAVH dUI84;
        public JQAVH eLbhX59K;
        public final p635up.XbU7b eszJ2B0a;
        public JQAVH ivfTYNl;
        public JQAVH oZ7qYn;
        public JQAVH osx7Pl0E;
        public JQAVH qLLw0g;
        public JQAVH rjljd6i;
        public JQAVH zDWsfFRp;
        public JQAVH zPJpxWz;

        public AAnYcst(p635up.XbU7b xbU7b, p752yp.MY3jR mY3jR, p635up.MY3jR mY3jR2, p752yp.JQAVH jqavh) {
            this.eszJ2B0a = xbU7b;
            dUI84(xbU7b, mY3jR, mY3jR2, jqavh);
        }

        @Override // p605tp.AAnYcst
        public ScratchCardViewModel aXYSYCVY() {
            return (ScratchCardViewModel) this.qLLw0g.get();
        }

        public final void dUI84(p635up.XbU7b xbU7b, p752yp.MY3jR mY3jR, p635up.MY3jR mY3jR2, p752yp.JQAVH jqavh) {
            p752yp.AAnYcst aAnYcstEszJ2B0a = p752yp.AAnYcst.eszJ2B0a(mY3jR);
            this.eLbhX59K = aAnYcstEszJ2B0a;
            this.zDWsfFRp = LNd998w.aXYSYCVY(VVpVRy.eszJ2B0a(xbU7b, aAnYcstEszJ2B0a));
            this.ivfTYNl = LNd998w.aXYSYCVY(p635up.JQAVH.eszJ2B0a(xbU7b, this.eLbhX59K));
            Lx1jI lx1jIAXYSYCVY = Lx1jI.aXYSYCVY(jqavh);
            this.osx7Pl0E = lx1jIAXYSYCVY;
            this.dUI84 = LNd998w.aXYSYCVY(p635up.LNd998w.eszJ2B0a(mY3jR2, lx1jIAXYSYCVY));
            this.oZ7qYn = LNd998w.aXYSYCVY(p635up.AAnYcst.eszJ2B0a(mY3jR2, this.osx7Pl0E));
            JQAVH jqavhAXYSYCVY = LNd998w.aXYSYCVY(GU39Hcg.eszJ2B0a(xbU7b, this.osx7Pl0E));
            this.rjljd6i = jqavhAXYSYCVY;
            this.zPJpxWz = LNd998w.aXYSYCVY(HicDZW.eszJ2B0a(xbU7b, jqavhAXYSYCVY));
            this.qLLw0g = LNd998w.aXYSYCVY(p635up.Lx1jI.eszJ2B0a(xbU7b, this.eLbhX59K));
        }

        @Override // p605tp.AAnYcst
        public void eLbhX59K(DealOfferViewModel dealOfferViewModel) {
            rjljd6i(dealOfferViewModel);
        }

        @Override // p605tp.AAnYcst
        public void eszJ2B0a(ScratchCardViewModel scratchCardViewModel) {
            zPJpxWz(scratchCardViewModel);
        }

        @Override // p605tp.AAnYcst
        public DealOfferViewModel ivfTYNl() {
            return (DealOfferViewModel) this.ivfTYNl.get();
        }

        public final CashbackOfferViewModel oZ7qYn(CashbackOfferViewModel cashbackOfferViewModel) {
            p665vp.MY3jR.eszJ2B0a(cashbackOfferViewModel, (net.one97.paytm.v2.features.cashbackoffers.repo.XbU7b) this.dUI84.get());
            return cashbackOfferViewModel;
        }

        @Override // p605tp.AAnYcst
        public CashbackOfferViewModel osx7Pl0E() {
            return (CashbackOfferViewModel) this.zDWsfFRp.get();
        }

        public final DealOfferViewModel rjljd6i(DealOfferViewModel dealOfferViewModel) {
            p665vp.HicDZW.eszJ2B0a(dealOfferViewModel, (W7Cnq5) this.oZ7qYn.get());
            return dealOfferViewModel;
        }

        @Override // p605tp.AAnYcst
        public void zDWsfFRp(CashbackOfferViewModel cashbackOfferViewModel) {
            oZ7qYn(cashbackOfferViewModel);
        }

        public final ScratchCardViewModel zPJpxWz(ScratchCardViewModel scratchCardViewModel) {
            Ip.GU39Hcg.eszJ2B0a(scratchCardViewModel, (N1vNRFSd) this.zPJpxWz.get());
            return scratchCardViewModel;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public p752yp.MY3jR aXYSYCVY;
        public p635up.MY3jR eLbhX59K;
        public p635up.XbU7b eszJ2B0a;
        public p752yp.JQAVH zDWsfFRp;

        public p605tp.AAnYcst aXYSYCVY() {
            if (this.eszJ2B0a == null) {
                this.eszJ2B0a = new p635up.XbU7b();
            }
            X9.HicDZW.eszJ2B0a(this.aXYSYCVY, p752yp.MY3jR.class);
            X9.HicDZW.eszJ2B0a(this.eLbhX59K, p635up.MY3jR.class);
            X9.HicDZW.eszJ2B0a(this.zDWsfFRp, p752yp.JQAVH.class);
            return new AAnYcst(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
        }

        public MY3jR eLbhX59K(p635up.MY3jR mY3jR) {
            this.eLbhX59K = (p635up.MY3jR) X9.HicDZW.aXYSYCVY(mY3jR);
            return this;
        }

        public MY3jR eszJ2B0a(p752yp.MY3jR mY3jR) {
            this.aXYSYCVY = (p752yp.MY3jR) X9.HicDZW.aXYSYCVY(mY3jR);
            return this;
        }

        public MY3jR ivfTYNl(p635up.XbU7b xbU7b) {
            this.eszJ2B0a = (p635up.XbU7b) X9.HicDZW.aXYSYCVY(xbU7b);
            return this;
        }

        public MY3jR zDWsfFRp(p752yp.JQAVH jqavh) {
            this.zDWsfFRp = (p752yp.JQAVH) X9.HicDZW.aXYSYCVY(jqavh);
            return this;
        }

        public MY3jR() {
        }
    }

    public static MY3jR eszJ2B0a() {
        return new MY3jR();
    }
}
