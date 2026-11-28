package p003a;

import b9h6jsx2.GU39Hcg;
import b9h6jsx2.LNd998w;
import b9h6jsx2.NUIvmoc;
import b9h6jsx2.W7Cnq5;
import com.google.crypto.tink.shaded.protobuf.HicDZW;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import p122e.Gyx10a;
import p122e.LksRT6;
import p122e.VI3TfJlk;
import p153f.JmXmcSi;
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
        public void zDWsfFRp(Gyx10a gyx10a) throws InvalidAlgorithmParameterException {
            if (gyx10a.sgXstV() == 64) {
                return;
            }
            throw new InvalidAlgorithmParameterException("invalid key size: " + gyx10a.sgXstV() + ". Valid keys must have 64 bytes.");
        }

        @Override // b9h6jsx2.GU39Hcg.MY3jR
        /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
        public VI3TfJlk eszJ2B0a(Gyx10a gyx10a) {
            return (VI3TfJlk) VI3TfJlk.fIz14cTt().c1pvtY(HicDZW.copyFrom(JmXmcSi.eLbhX59K(gyx10a.sgXstV()))).eImdmIyv(MY3jR.this.q1ORKN()).uYRSwDm();
        }

        @Override // b9h6jsx2.GU39Hcg.MY3jR
        /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
        public Gyx10a eLbhX59K(HicDZW hicDZW) {
            return Gyx10a.aNB31q(hicDZW, com.google.crypto.tink.shaded.protobuf.Gyx10a.aXYSYCVY());
        }
    }

    /* JADX INFO: renamed from: a.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C0267MY3jR extends GU39Hcg.AAnYcst {
        public C0267MY3jR(Class cls) {
            super(cls);
        }

        @Override // b9h6jsx2.GU39Hcg.AAnYcst
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public LNd998w eszJ2B0a(VI3TfJlk vI3TfJlk) {
            return new p153f.LNd998w(vI3TfJlk.ydGaB1bU().toByteArray());
        }
    }

    public MY3jR() {
        super(VI3TfJlk.class, new C0267MY3jR(LNd998w.class));
    }

    private static W7Cnq5 qLLw0g(int i10, W7Cnq5.AAnYcst aAnYcst) {
        return W7Cnq5.eszJ2B0a(new MY3jR().eLbhX59K(), ((Gyx10a) Gyx10a.ydGaB1bU().c1pvtY(i10).uYRSwDm()).osx7Pl0E(), aAnYcst);
    }

    public static void uYRSwDm(boolean z10) {
        NUIvmoc.rJCQt16(new MY3jR(), z10);
    }

    public static final W7Cnq5 zPJpxWz() {
        return qLLw0g(64, W7Cnq5.AAnYcst.TINK);
    }

    @Override // b9h6jsx2.GU39Hcg
    public String eLbhX59K() {
        return "type.googleapis.com/google.crypto.tink.AesSivKey";
    }

    @Override // b9h6jsx2.GU39Hcg
    public GU39Hcg.MY3jR ivfTYNl() {
        return new AAnYcst(Gyx10a.class);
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
    public VI3TfJlk dUI84(HicDZW hicDZW) {
        return VI3TfJlk.sVizei(hicDZW, com.google.crypto.tink.shaded.protobuf.Gyx10a.aXYSYCVY());
    }

    @Override // b9h6jsx2.GU39Hcg
    /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
    public void rjljd6i(VI3TfJlk vI3TfJlk) throws GeneralSecurityException {
        XR9Xco.eLbhX59K(vI3TfJlk.aNB31q(), q1ORKN());
        if (vI3TfJlk.ydGaB1bU().size() == 64) {
            return;
        }
        throw new InvalidKeyException("invalid key size: " + vI3TfJlk.ydGaB1bU().size() + ". Valid keys must have 64 bytes.");
    }
}
