package zuh13n;

import b9h6jsx2.NUIvmoc;
import com.google.crypto.tink.shaded.protobuf.Gyx10a;
import java.security.GeneralSecurityException;
import p122e.LksRT6;
import p153f.JmXmcSi;
import p153f.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd extends b9h6jsx2.GU39Hcg {

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends b9h6jsx2.GU39Hcg.MY3jR {
        public AAnYcst(Class cls) {
            super(cls);
        }

        @Override // b9h6jsx2.GU39Hcg.MY3jR
        /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
        public void zDWsfFRp(p122e.JQAVH jqavh) throws GeneralSecurityException {
            XR9Xco.eszJ2B0a(jqavh.myMyVU());
            if (jqavh.sgXstV().sgXstV() != 12 && jqavh.sgXstV().sgXstV() != 16) {
                throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
            }
        }

        @Override // b9h6jsx2.GU39Hcg.MY3jR
        /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
        public p122e.HicDZW eszJ2B0a(p122e.JQAVH jqavh) {
            return (p122e.HicDZW) p122e.HicDZW.m7KrVcu().c1pvtY(com.google.crypto.tink.shaded.protobuf.HicDZW.copyFrom(JmXmcSi.eLbhX59K(jqavh.myMyVU()))).eImdmIyv(jqavh.sgXstV()).mK94T(N1vNRFSd.this.zPJpxWz()).uYRSwDm();
        }

        @Override // b9h6jsx2.GU39Hcg.MY3jR
        /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
        public p122e.JQAVH eLbhX59K(com.google.crypto.tink.shaded.protobuf.HicDZW hicDZW) {
            return p122e.JQAVH.ydGaB1bU(hicDZW, Gyx10a.aXYSYCVY());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends b9h6jsx2.GU39Hcg.AAnYcst {
        public MY3jR(Class cls) {
            super(cls);
        }

        @Override // b9h6jsx2.GU39Hcg.AAnYcst
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public b9h6jsx2.MY3jR eszJ2B0a(p122e.HicDZW hicDZW) {
            return new p153f.AAnYcst(hicDZW.aNB31q().toByteArray(), hicDZW.fIz14cTt().sgXstV());
        }
    }

    public N1vNRFSd() {
        super(p122e.HicDZW.class, new MY3jR(b9h6jsx2.MY3jR.class));
    }

    public static void q1ORKN(boolean z10) {
        NUIvmoc.rJCQt16(new N1vNRFSd(), z10);
    }

    @Override // b9h6jsx2.GU39Hcg
    public String eLbhX59K() {
        return "type.googleapis.com/google.crypto.tink.AesEaxKey";
    }

    @Override // b9h6jsx2.GU39Hcg
    public b9h6jsx2.GU39Hcg.MY3jR ivfTYNl() {
        return new AAnYcst(p122e.JQAVH.class);
    }

    @Override // b9h6jsx2.GU39Hcg
    public LksRT6.RFQ3AA8 osx7Pl0E() {
        return LksRT6.RFQ3AA8.SYMMETRIC;
    }

    @Override // b9h6jsx2.GU39Hcg
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public p122e.HicDZW dUI84(com.google.crypto.tink.shaded.protobuf.HicDZW hicDZW) {
        return p122e.HicDZW.rrOpSI(hicDZW, Gyx10a.aXYSYCVY());
    }

    @Override // b9h6jsx2.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void rjljd6i(p122e.HicDZW hicDZW) throws GeneralSecurityException {
        XR9Xco.eLbhX59K(hicDZW.sVizei(), zPJpxWz());
        XR9Xco.eszJ2B0a(hicDZW.aNB31q().size());
        if (hicDZW.fIz14cTt().sgXstV() != 12 && hicDZW.fIz14cTt().sgXstV() != 16) {
            throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
        }
    }

    public int zPJpxWz() {
        return 0;
    }
}
