package t9uusaj;

import azd8af.GU39Hcg;
import azd8af.N1vNRFSd;
import azd8af.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR implements AAnYcst {
    public final GU39Hcg aXYSYCVY;
    public final RFQ3AA8 eszJ2B0a;

    /* JADX INFO: renamed from: t9uusaj.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2260MY3jR implements AAnYcst.MY3jR {
        public boolean equals(Object obj) {
            return obj instanceof C2260MY3jR;
        }

        @Override // t9uusaj.AAnYcst.MY3jR
        public AAnYcst eszJ2B0a(RFQ3AA8 rfq3aa8, GU39Hcg gU39Hcg) {
            return new MY3jR(rfq3aa8, gU39Hcg);
        }

        public int hashCode() {
            return C2260MY3jR.class.hashCode();
        }
    }

    public MY3jR(RFQ3AA8 rfq3aa8, GU39Hcg gU39Hcg) {
        this.eszJ2B0a = rfq3aa8;
        this.aXYSYCVY = gU39Hcg;
    }

    @Override // t9uusaj.AAnYcst
    public void eszJ2B0a() {
        GU39Hcg gU39Hcg = this.aXYSYCVY;
        if (gU39Hcg instanceof U080F) {
            this.eszJ2B0a.eszJ2B0a(((U080F) gU39Hcg).eszJ2B0a());
        } else if (gU39Hcg instanceof N1vNRFSd) {
            this.eszJ2B0a.eLbhX59K(gU39Hcg.eszJ2B0a());
        }
    }
}
