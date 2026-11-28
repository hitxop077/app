package zuh13n;

import b9h6jsx2.NUIvmoc;
import com.google.crypto.tink.shaded.protobuf.Gyx10a;
import java.security.GeneralSecurityException;
import p122e.I1KGSb0S;
import p122e.UjGBKKw;
import p153f.JmXmcSi;
import p153f.LksRT6;
import p153f.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Bv3FS extends b9h6jsx2.GU39Hcg {

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends b9h6jsx2.GU39Hcg.AAnYcst {
        public MY3jR(Class cls) {
            super(cls);
        }

        @Override // b9h6jsx2.GU39Hcg.AAnYcst
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public b9h6jsx2.MY3jR eszJ2B0a(I1KGSb0S i1KGSb0S) {
            return new LksRT6(i1KGSb0S.ydGaB1bU().toByteArray());
        }
    }

    public Bv3FS() {
        super(I1KGSb0S.class, new MY3jR(b9h6jsx2.MY3jR.class));
    }

    public static void q1ORKN(boolean z10) {
        NUIvmoc.rJCQt16(new Bv3FS(), z10);
    }

    @Override // b9h6jsx2.GU39Hcg
    public String eLbhX59K() {
        return "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key";
    }

    @Override // b9h6jsx2.GU39Hcg
    public b9h6jsx2.GU39Hcg.MY3jR ivfTYNl() {
        return new AAnYcst(UjGBKKw.class);
    }

    @Override // b9h6jsx2.GU39Hcg
    public e.LksRT6.RFQ3AA8 osx7Pl0E() {
        return e.LksRT6.RFQ3AA8.SYMMETRIC;
    }

    @Override // b9h6jsx2.GU39Hcg
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public I1KGSb0S dUI84(com.google.crypto.tink.shaded.protobuf.HicDZW hicDZW) {
        return I1KGSb0S.sVizei(hicDZW, Gyx10a.aXYSYCVY());
    }

    @Override // b9h6jsx2.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void rjljd6i(I1KGSb0S i1KGSb0S) throws GeneralSecurityException {
        XR9Xco.eLbhX59K(i1KGSb0S.aNB31q(), zPJpxWz());
        if (i1KGSb0S.ydGaB1bU().size() != 32) {
            throw new GeneralSecurityException("invalid XChaCha20Poly1305Key: incorrect key length");
        }
    }

    public int zPJpxWz() {
        return 0;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends b9h6jsx2.GU39Hcg.MY3jR {
        public AAnYcst(Class cls) {
            super(cls);
        }

        @Override // b9h6jsx2.GU39Hcg.MY3jR
        /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
        public I1KGSb0S eszJ2B0a(UjGBKKw ujGBKKw) {
            return (I1KGSb0S) I1KGSb0S.fIz14cTt().eImdmIyv(Bv3FS.this.zPJpxWz()).c1pvtY(com.google.crypto.tink.shaded.protobuf.HicDZW.copyFrom(JmXmcSi.eLbhX59K(32))).uYRSwDm();
        }

        @Override // b9h6jsx2.GU39Hcg.MY3jR
        /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
        public UjGBKKw eLbhX59K(com.google.crypto.tink.shaded.protobuf.HicDZW hicDZW) {
            return UjGBKKw.myMyVU(hicDZW, Gyx10a.aXYSYCVY());
        }

        @Override // b9h6jsx2.GU39Hcg.MY3jR
        /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
        public void zDWsfFRp(UjGBKKw ujGBKKw) {
        }
    }
}
