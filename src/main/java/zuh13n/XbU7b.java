package zuh13n;

import b9h6jsx2.NUIvmoc;
import com.google.crypto.tink.shaded.protobuf.Gyx10a;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import p122e.LksRT6;
import p122e.VVpVRy;
import p153f.JmXmcSi;
import p153f.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b extends b9h6jsx2.GU39Hcg {

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends b9h6jsx2.GU39Hcg.MY3jR {
        public AAnYcst(Class cls) {
            super(cls);
        }

        @Override // b9h6jsx2.GU39Hcg.MY3jR
        /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
        public void zDWsfFRp(VVpVRy vVpVRy) throws InvalidAlgorithmParameterException {
            XR9Xco.eszJ2B0a(vVpVRy.sgXstV());
        }

        @Override // b9h6jsx2.GU39Hcg.MY3jR
        /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
        public p122e.Bv3FS eszJ2B0a(VVpVRy vVpVRy) {
            return (p122e.Bv3FS) p122e.Bv3FS.fIz14cTt().c1pvtY(com.google.crypto.tink.shaded.protobuf.HicDZW.copyFrom(JmXmcSi.eLbhX59K(vVpVRy.sgXstV()))).eImdmIyv(XbU7b.this.q1ORKN()).uYRSwDm();
        }

        @Override // b9h6jsx2.GU39Hcg.MY3jR
        /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
        public VVpVRy eLbhX59K(com.google.crypto.tink.shaded.protobuf.HicDZW hicDZW) {
            return VVpVRy.aNB31q(hicDZW, Gyx10a.aXYSYCVY());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends b9h6jsx2.GU39Hcg.AAnYcst {
        public MY3jR(Class cls) {
            super(cls);
        }

        @Override // b9h6jsx2.GU39Hcg.AAnYcst
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public b9h6jsx2.MY3jR eszJ2B0a(p122e.Bv3FS bv3FS) {
            return new p153f.RFQ3AA8(bv3FS.ydGaB1bU().toByteArray());
        }
    }

    public XbU7b() {
        super(p122e.Bv3FS.class, new MY3jR(b9h6jsx2.MY3jR.class));
    }

    public static b9h6jsx2.W7Cnq5 qLLw0g(int i10, b9h6jsx2.W7Cnq5.AAnYcst aAnYcst) {
        return b9h6jsx2.W7Cnq5.eszJ2B0a(new XbU7b().eLbhX59K(), ((VVpVRy) VVpVRy.ydGaB1bU().c1pvtY(i10).uYRSwDm()).osx7Pl0E(), aAnYcst);
    }

    public static void uYRSwDm(boolean z10) {
        NUIvmoc.rJCQt16(new XbU7b(), z10);
    }

    public static final b9h6jsx2.W7Cnq5 zPJpxWz() {
        return qLLw0g(32, b9h6jsx2.W7Cnq5.AAnYcst.TINK);
    }

    @Override // b9h6jsx2.GU39Hcg
    public String eLbhX59K() {
        return "type.googleapis.com/google.crypto.tink.AesGcmKey";
    }

    @Override // b9h6jsx2.GU39Hcg
    public b9h6jsx2.GU39Hcg.MY3jR ivfTYNl() {
        return new AAnYcst(VVpVRy.class);
    }

    @Override // b9h6jsx2.GU39Hcg
    public LksRT6.RFQ3AA8 osx7Pl0E() {
        return LksRT6.RFQ3AA8.SYMMETRIC;
    }

    public int q1ORKN() {
        return 0;
    }

    @Override // b9h6jsx2.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public p122e.Bv3FS dUI84(com.google.crypto.tink.shaded.protobuf.HicDZW hicDZW) {
        return p122e.Bv3FS.sVizei(hicDZW, Gyx10a.aXYSYCVY());
    }

    @Override // b9h6jsx2.GU39Hcg
    /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
    public void rjljd6i(p122e.Bv3FS bv3FS) throws GeneralSecurityException {
        XR9Xco.eLbhX59K(bv3FS.aNB31q(), q1ORKN());
        XR9Xco.eszJ2B0a(bv3FS.ydGaB1bU().size());
    }
}
