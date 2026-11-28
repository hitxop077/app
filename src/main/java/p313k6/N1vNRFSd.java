package p313k6;

import X9.HicDZW;
import X9.JQAVH;
import X9.LNd998w;
import p282j6.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements W7Cnq5 {
        public JQAVH aXYSYCVY;
        public JQAVH dUI84;
        public JQAVH eLbhX59K;
        public final AAnYcst eszJ2B0a = this;
        public JQAVH ivfTYNl;
        public JQAVH oZ7qYn;
        public JQAVH osx7Pl0E;
        public JQAVH zDWsfFRp;

        public AAnYcst(RFQ3AA8 rfq3aa8, p313k6.MY3jR mY3jR, GU39Hcg gU39Hcg) {
            osx7Pl0E(rfq3aa8, mY3jR, gU39Hcg);
        }

        @Override // p313k6.W7Cnq5
        public p282j6.MY3jR aXYSYCVY() {
            return (p282j6.MY3jR) this.ivfTYNl.get();
        }

        @Override // p313k6.W7Cnq5
        public com.paytm.paicommon.provider.MY3jR eLbhX59K() {
            return (com.paytm.paicommon.provider.MY3jR) this.osx7Pl0E.get();
        }

        @Override // p313k6.W7Cnq5
        public com.paytm.paicommon.schedulers.MY3jR eszJ2B0a() {
            return (com.paytm.paicommon.schedulers.MY3jR) this.dUI84.get();
        }

        @Override // p313k6.W7Cnq5
        public com.paytm.paicommon.provider.AAnYcst ivfTYNl() {
            return (com.paytm.paicommon.provider.AAnYcst) this.oZ7qYn.get();
        }

        public final void osx7Pl0E(RFQ3AA8 rfq3aa8, p313k6.MY3jR mY3jR, GU39Hcg gU39Hcg) {
            JQAVH jqavhAXYSYCVY = LNd998w.aXYSYCVY(LNd998w.eszJ2B0a(rfq3aa8));
            this.aXYSYCVY = jqavhAXYSYCVY;
            this.eLbhX59K = LNd998w.aXYSYCVY(JQAVH.eszJ2B0a(gU39Hcg, jqavhAXYSYCVY));
            JQAVH jqavhAXYSYCVY2 = LNd998w.aXYSYCVY(p313k6.AAnYcst.eszJ2B0a(mY3jR, this.aXYSYCVY));
            this.zDWsfFRp = jqavhAXYSYCVY2;
            this.ivfTYNl = LNd998w.aXYSYCVY(HicDZW.eszJ2B0a(gU39Hcg, this.aXYSYCVY, this.eLbhX59K, jqavhAXYSYCVY2));
            this.osx7Pl0E = LNd998w.aXYSYCVY(Lx1jI.eszJ2B0a(gU39Hcg, this.aXYSYCVY, this.zDWsfFRp));
            JQAVH jqavhAXYSYCVY3 = LNd998w.aXYSYCVY(Bv3FS.eszJ2B0a(gU39Hcg, this.aXYSYCVY));
            this.dUI84 = jqavhAXYSYCVY3;
            this.oZ7qYn = LNd998w.aXYSYCVY(VVpVRy.eszJ2B0a(gU39Hcg, this.aXYSYCVY, this.osx7Pl0E, jqavhAXYSYCVY3, this.ivfTYNl));
        }

        @Override // p313k6.W7Cnq5
        public RFQ3AA8 zDWsfFRp() {
            return (RFQ3AA8) this.zDWsfFRp.get();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public p313k6.MY3jR aXYSYCVY;
        public GU39Hcg eLbhX59K;
        public RFQ3AA8 eszJ2B0a;

        public MY3jR aXYSYCVY(p313k6.MY3jR mY3jR) {
            this.aXYSYCVY = (p313k6.MY3jR) HicDZW.aXYSYCVY(mY3jR);
            return this;
        }

        public MY3jR eLbhX59K(RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = (RFQ3AA8) HicDZW.aXYSYCVY(rfq3aa8);
            return this;
        }

        public W7Cnq5 eszJ2B0a() {
            HicDZW.eszJ2B0a(this.eszJ2B0a, RFQ3AA8.class);
            HicDZW.eszJ2B0a(this.aXYSYCVY, p313k6.MY3jR.class);
            HicDZW.eszJ2B0a(this.eLbhX59K, GU39Hcg.class);
            return new AAnYcst(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
        }

        public MY3jR zDWsfFRp(GU39Hcg gU39Hcg) {
            this.eLbhX59K = (GU39Hcg) HicDZW.aXYSYCVY(gU39Hcg);
            return this;
        }

        public MY3jR() {
        }
    }

    public static MY3jR eszJ2B0a() {
        return new MY3jR();
    }
}
