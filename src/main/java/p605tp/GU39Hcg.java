package p605tp;

import X9.JQAVH;
import X9.LNd998w;
import net.one97.paytm.v2.features.cashbacklanding.ui.IMpOqqn;
import net.one97.paytm.v2.features.cashbacklanding.ui.ZKBAd;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.CashbackOfferViewModel;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.DealOfferViewModel;
import net.one97.paytm.v2.features.cashbacklanding.viewmodel.TopOfferViewModel;
import net.one97.paytm.v2.features.offerdetail.viewmodel.GameCampainViewModel;
import net.one97.paytm.v2.features.scratchcard.viewmodel.ScratchCardViewModel;
import net.one97.paytm.v2.repo.N1vNRFSd;
import net.one97.paytm.v2.repo.RFQ3AA8;
import net.one97.paytm.v2.repo.W7Cnq5;
import p635up.Bv3FS;
import p635up.SFMiYa;
import p635up.U080F;
import p635up.VVpVRy;
import p635up.XbU7b;
import p665vp.HicDZW;
import p665vp.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class GU39Hcg {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements RFQ3AA8 {
        public final AAnYcst aXYSYCVY = this;
        public JQAVH dUI84;
        public JQAVH eLbhX59K;
        public final XbU7b eszJ2B0a;
        public JQAVH ivfTYNl;
        public JQAVH mTWLV;
        public JQAVH oZ7qYn;
        public JQAVH osx7Pl0E;
        public JQAVH q1ORKN;
        public JQAVH qLLw0g;
        public JQAVH rJCQt16;
        public JQAVH rjljd6i;
        public JQAVH uTIfLNK0;
        public JQAVH uYRSwDm;
        public JQAVH yxejkub;
        public JQAVH zDWsfFRp;
        public JQAVH zPJpxWz;

        public AAnYcst(XbU7b xbU7b, p752yp.MY3jR mY3jR, p635up.MY3jR mY3jR2, p752yp.JQAVH jqavh, Cp.MY3jR mY3jR3, SFMiYa sFMiYa) {
            this.eszJ2B0a = xbU7b;
            zPJpxWz(xbU7b, mY3jR, mY3jR2, jqavh, mY3jR3, sFMiYa);
        }

        @Override // p605tp.RFQ3AA8
        public ScratchCardViewModel aXYSYCVY() {
            return (ScratchCardViewModel) this.rJCQt16.get();
        }

        @Override // p605tp.RFQ3AA8
        public IMpOqqn dUI84() {
            return (IMpOqqn) this.osx7Pl0E.get();
        }

        @Override // p605tp.RFQ3AA8
        public void eLbhX59K(DealOfferViewModel dealOfferViewModel) {
            q1ORKN(dealOfferViewModel);
        }

        @Override // p605tp.RFQ3AA8
        public void eszJ2B0a(ScratchCardViewModel scratchCardViewModel) {
            uYRSwDm(scratchCardViewModel);
        }

        @Override // p605tp.RFQ3AA8
        public DealOfferViewModel ivfTYNl() {
            return (DealOfferViewModel) this.ivfTYNl.get();
        }

        public final TopOfferViewModel mTWLV(TopOfferViewModel topOfferViewModel) {
            Lx1jI.eszJ2B0a(topOfferViewModel, (RFQ3AA8) this.uYRSwDm.get());
            return topOfferViewModel;
        }

        @Override // p605tp.RFQ3AA8
        public void oZ7qYn(IMpOqqn iMpOqqn) {
            yxejkub(iMpOqqn);
        }

        @Override // p605tp.RFQ3AA8
        public void osx7Pl0E(GameCampainViewModel gameCampainViewModel) {
            uTIfLNK0(gameCampainViewModel);
        }

        public final DealOfferViewModel q1ORKN(DealOfferViewModel dealOfferViewModel) {
            HicDZW.eszJ2B0a(dealOfferViewModel, (W7Cnq5) this.rjljd6i.get());
            return dealOfferViewModel;
        }

        public final CashbackOfferViewModel qLLw0g(CashbackOfferViewModel cashbackOfferViewModel) {
            p665vp.MY3jR.eszJ2B0a(cashbackOfferViewModel, (net.one97.paytm.v2.features.cashbackoffers.repo.XbU7b) this.oZ7qYn.get());
            return cashbackOfferViewModel;
        }

        @Override // p605tp.RFQ3AA8
        public void rjljd6i(TopOfferViewModel topOfferViewModel) {
            mTWLV(topOfferViewModel);
        }

        public final GameCampainViewModel uTIfLNK0(GameCampainViewModel gameCampainViewModel) {
            Ep.MY3jR.eszJ2B0a(gameCampainViewModel, (Dp.AAnYcst) this.mTWLV.get());
            return gameCampainViewModel;
        }

        public final ScratchCardViewModel uYRSwDm(ScratchCardViewModel scratchCardViewModel) {
            Ip.GU39Hcg.eszJ2B0a(scratchCardViewModel, (N1vNRFSd) this.uTIfLNK0.get());
            return scratchCardViewModel;
        }

        public final IMpOqqn yxejkub(IMpOqqn iMpOqqn) {
            ZKBAd.eszJ2B0a(iMpOqqn, (CashbackOfferViewModel) this.zDWsfFRp.get());
            ZKBAd.zDWsfFRp(iMpOqqn, (DealOfferViewModel) this.ivfTYNl.get());
            ZKBAd.osx7Pl0E(iMpOqqn, p635up.W7Cnq5.eszJ2B0a(this.eszJ2B0a));
            ZKBAd.aXYSYCVY(iMpOqqn, (GameCampainViewModel) this.zPJpxWz.get());
            ZKBAd.ivfTYNl(iMpOqqn, (TopOfferViewModel) this.qLLw0g.get());
            ZKBAd.eLbhX59K(iMpOqqn, p635up.W7Cnq5.eszJ2B0a(this.eszJ2B0a));
            return iMpOqqn;
        }

        @Override // p605tp.RFQ3AA8
        public void zDWsfFRp(CashbackOfferViewModel cashbackOfferViewModel) {
            qLLw0g(cashbackOfferViewModel);
        }

        public final void zPJpxWz(XbU7b xbU7b, p752yp.MY3jR mY3jR, p635up.MY3jR mY3jR2, p752yp.JQAVH jqavh, Cp.MY3jR mY3jR3, SFMiYa sFMiYa) {
            p752yp.AAnYcst aAnYcstEszJ2B0a = p752yp.AAnYcst.eszJ2B0a(mY3jR);
            this.eLbhX59K = aAnYcstEszJ2B0a;
            this.zDWsfFRp = LNd998w.aXYSYCVY(VVpVRy.eszJ2B0a(xbU7b, aAnYcstEszJ2B0a));
            this.ivfTYNl = LNd998w.aXYSYCVY(p635up.JQAVH.eszJ2B0a(xbU7b, this.eLbhX59K));
            this.osx7Pl0E = LNd998w.aXYSYCVY(U080F.eszJ2B0a(sFMiYa));
            p752yp.Lx1jI lx1jIAXYSYCVY = p752yp.Lx1jI.aXYSYCVY(jqavh);
            this.dUI84 = lx1jIAXYSYCVY;
            this.oZ7qYn = LNd998w.aXYSYCVY(p635up.LNd998w.eszJ2B0a(mY3jR2, lx1jIAXYSYCVY));
            this.rjljd6i = LNd998w.aXYSYCVY(p635up.AAnYcst.eszJ2B0a(mY3jR2, this.dUI84));
            this.zPJpxWz = LNd998w.aXYSYCVY(Cp.AAnYcst.eszJ2B0a(mY3jR3));
            this.qLLw0g = LNd998w.aXYSYCVY(Bv3FS.eszJ2B0a(xbU7b, this.eLbhX59K));
            JQAVH jqavhAXYSYCVY = LNd998w.aXYSYCVY(p635up.GU39Hcg.eszJ2B0a(xbU7b, this.dUI84));
            this.q1ORKN = jqavhAXYSYCVY;
            this.uTIfLNK0 = LNd998w.aXYSYCVY(p635up.HicDZW.eszJ2B0a(xbU7b, jqavhAXYSYCVY));
            this.uYRSwDm = LNd998w.aXYSYCVY(p635up.RFQ3AA8.eszJ2B0a(mY3jR2, this.rjljd6i));
            JQAVH jqavhAXYSYCVY2 = LNd998w.aXYSYCVY(Cp.LNd998w.eszJ2B0a(mY3jR3, this.dUI84));
            this.yxejkub = jqavhAXYSYCVY2;
            this.mTWLV = LNd998w.aXYSYCVY(Cp.RFQ3AA8.eszJ2B0a(mY3jR3, jqavhAXYSYCVY2));
            this.rJCQt16 = LNd998w.aXYSYCVY(p635up.Lx1jI.eszJ2B0a(xbU7b, this.eLbhX59K));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public p752yp.MY3jR aXYSYCVY;
        public p635up.MY3jR eLbhX59K;
        public XbU7b eszJ2B0a;
        public Cp.MY3jR ivfTYNl;
        public SFMiYa osx7Pl0E;
        public p752yp.JQAVH zDWsfFRp;

        public RFQ3AA8 aXYSYCVY() {
            if (this.eszJ2B0a == null) {
                this.eszJ2B0a = new XbU7b();
            }
            X9.HicDZW.eszJ2B0a(this.aXYSYCVY, p752yp.MY3jR.class);
            X9.HicDZW.eszJ2B0a(this.eLbhX59K, p635up.MY3jR.class);
            X9.HicDZW.eszJ2B0a(this.zDWsfFRp, p752yp.JQAVH.class);
            X9.HicDZW.eszJ2B0a(this.ivfTYNl, Cp.MY3jR.class);
            X9.HicDZW.eszJ2B0a(this.osx7Pl0E, SFMiYa.class);
            return new AAnYcst(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E);
        }

        public MY3jR dUI84(SFMiYa sFMiYa) {
            this.osx7Pl0E = (SFMiYa) X9.HicDZW.aXYSYCVY(sFMiYa);
            return this;
        }

        public MY3jR eLbhX59K(p635up.MY3jR mY3jR) {
            this.eLbhX59K = (p635up.MY3jR) X9.HicDZW.aXYSYCVY(mY3jR);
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

        public MY3jR osx7Pl0E(Cp.MY3jR mY3jR) {
            this.ivfTYNl = (Cp.MY3jR) X9.HicDZW.aXYSYCVY(mY3jR);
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
