package zuh13n;

import com.google.crypto.tink.shaded.protobuf.Gyx10a;
import java.security.GeneralSecurityException;
import p122e.LksRT6;
import p122e.NUIvmoc;
import p122e.O5Z56VT6;
import p153f.JmXmcSi;
import p153f.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class GU39Hcg extends b9h6jsx2.GU39Hcg {

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends b9h6jsx2.GU39Hcg.AAnYcst {
        public MY3jR(Class cls) {
            super(cls);
        }

        @Override // b9h6jsx2.GU39Hcg.AAnYcst
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public b9h6jsx2.MY3jR eszJ2B0a(NUIvmoc nUIvmoc) {
            return new p153f.JQAVH(nUIvmoc.ydGaB1bU().toByteArray());
        }
    }

    public GU39Hcg() {
        super(NUIvmoc.class, new MY3jR(b9h6jsx2.MY3jR.class));
    }

    public static void q1ORKN(boolean z10) {
        b9h6jsx2.NUIvmoc.rJCQt16(new GU39Hcg(), z10);
    }

    @Override // b9h6jsx2.GU39Hcg
    public String eLbhX59K() {
        return "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key";
    }

    @Override // b9h6jsx2.GU39Hcg
    public b9h6jsx2.GU39Hcg.MY3jR ivfTYNl() {
        return new AAnYcst(O5Z56VT6.class);
    }

    @Override // b9h6jsx2.GU39Hcg
    public LksRT6.RFQ3AA8 osx7Pl0E() {
        return LksRT6.RFQ3AA8.SYMMETRIC;
    }

    @Override // b9h6jsx2.GU39Hcg
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public NUIvmoc dUI84(com.google.crypto.tink.shaded.protobuf.HicDZW hicDZW) {
        return NUIvmoc.sVizei(hicDZW, Gyx10a.aXYSYCVY());
    }

    @Override // b9h6jsx2.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void rjljd6i(NUIvmoc nUIvmoc) throws GeneralSecurityException {
        XR9Xco.eLbhX59K(nUIvmoc.aNB31q(), zPJpxWz());
        if (nUIvmoc.ydGaB1bU().size() != 32) {
            throw new GeneralSecurityException("invalid ChaCha20Poly1305Key: incorrect key length");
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
        public NUIvmoc eszJ2B0a(O5Z56VT6 o5z56vt6) {
            return (NUIvmoc) NUIvmoc.fIz14cTt().eImdmIyv(GU39Hcg.this.zPJpxWz()).c1pvtY(com.google.crypto.tink.shaded.protobuf.HicDZW.copyFrom(JmXmcSi.eLbhX59K(32))).uYRSwDm();
        }

        @Override // b9h6jsx2.GU39Hcg.MY3jR
        /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
        public O5Z56VT6 eLbhX59K(com.google.crypto.tink.shaded.protobuf.HicDZW hicDZW) {
            return O5Z56VT6.myMyVU(hicDZW, Gyx10a.aXYSYCVY());
        }

        @Override // b9h6jsx2.GU39Hcg.MY3jR
        /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
        public void zDWsfFRp(O5Z56VT6 o5z56vt6) {
        }
    }
}
