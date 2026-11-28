package p063c;

import b9h6jsx2.GU39Hcg;
import b9h6jsx2.U080F;
import com.google.crypto.tink.shaded.protobuf.Gyx10a;
import com.google.crypto.tink.shaded.protobuf.HicDZW;
import java.security.GeneralSecurityException;
import p122e.LksRT6;
import p122e.RFQ3AA8;
import p153f.AXWzg4r;
import p153f.JmXmcSi;
import p153f.NUIvmoc;
import p153f.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends GU39Hcg {

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends GU39Hcg.MY3jR {
        public AAnYcst(Class cls) {
            super(cls);
        }

        @Override // b9h6jsx2.GU39Hcg.MY3jR
        /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
        public void zDWsfFRp(p122e.AAnYcst aAnYcst) throws GeneralSecurityException {
            MY3jR.mTWLV(aAnYcst.sgXstV());
            MY3jR.rJCQt16(aAnYcst.myMyVU());
        }

        @Override // b9h6jsx2.GU39Hcg.MY3jR
        /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
        public p122e.MY3jR eszJ2B0a(p122e.AAnYcst aAnYcst) {
            return (p122e.MY3jR) p122e.MY3jR.m7KrVcu().mK94T(0).c1pvtY(HicDZW.copyFrom(JmXmcSi.eLbhX59K(aAnYcst.myMyVU()))).eImdmIyv(aAnYcst.sgXstV()).uYRSwDm();
        }

        @Override // b9h6jsx2.GU39Hcg.MY3jR
        /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
        public p122e.AAnYcst eLbhX59K(HicDZW hicDZW) {
            return p122e.AAnYcst.ydGaB1bU(hicDZW, Gyx10a.aXYSYCVY());
        }
    }

    /* JADX INFO: renamed from: c.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C0778MY3jR extends GU39Hcg.AAnYcst {
        public C0778MY3jR(Class cls) {
            super(cls);
        }

        @Override // b9h6jsx2.GU39Hcg.AAnYcst
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public U080F eszJ2B0a(p122e.MY3jR mY3jR) {
            return new AXWzg4r(new NUIvmoc(mY3jR.aNB31q().toByteArray()), mY3jR.fIz14cTt().sgXstV());
        }
    }

    public MY3jR() {
        super(p122e.MY3jR.class, new C0778MY3jR(U080F.class));
    }

    public static void mTWLV(RFQ3AA8 rfq3aa8) throws GeneralSecurityException {
        if (rfq3aa8.sgXstV() < 10) {
            throw new GeneralSecurityException("tag size too short");
        }
        if (rfq3aa8.sgXstV() > 16) {
            throw new GeneralSecurityException("tag size too long");
        }
    }

    public static void rJCQt16(int i10) throws GeneralSecurityException {
        if (i10 != 32) {
            throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
        }
    }

    public static void uYRSwDm(boolean z10) {
        b9h6jsx2.NUIvmoc.rJCQt16(new MY3jR(), z10);
    }

    @Override // b9h6jsx2.GU39Hcg
    public String eLbhX59K() {
        return "type.googleapis.com/google.crypto.tink.AesCmacKey";
    }

    @Override // b9h6jsx2.GU39Hcg
    public GU39Hcg.MY3jR ivfTYNl() {
        return new AAnYcst(p122e.AAnYcst.class);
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
    public p122e.MY3jR dUI84(HicDZW hicDZW) {
        return p122e.MY3jR.rrOpSI(hicDZW, Gyx10a.aXYSYCVY());
    }

    @Override // b9h6jsx2.GU39Hcg
    /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
    public void rjljd6i(p122e.MY3jR mY3jR) throws GeneralSecurityException {
        XR9Xco.eLbhX59K(mY3jR.sVizei(), q1ORKN());
        rJCQt16(mY3jR.aNB31q().size());
        mTWLV(mY3jR.fIz14cTt());
    }
}
