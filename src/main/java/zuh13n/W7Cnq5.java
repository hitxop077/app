package zuh13n;

import b9h6jsx2.NUIvmoc;
import com.google.crypto.tink.shaded.protobuf.Gyx10a;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import p122e.LksRT6;
import p122e.SFMiYa;
import p122e.U080F;
import p153f.JmXmcSi;
import p153f.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 extends b9h6jsx2.GU39Hcg {

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends b9h6jsx2.GU39Hcg.MY3jR {
        public AAnYcst(Class cls) {
            super(cls);
        }

        @Override // b9h6jsx2.GU39Hcg.MY3jR
        /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
        public void zDWsfFRp(U080F u080f) throws InvalidAlgorithmParameterException {
            XR9Xco.eszJ2B0a(u080f.myMyVU());
        }

        @Override // b9h6jsx2.GU39Hcg.MY3jR
        /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
        public SFMiYa eszJ2B0a(U080F u080f) {
            return (SFMiYa) SFMiYa.fIz14cTt().c1pvtY(com.google.crypto.tink.shaded.protobuf.HicDZW.copyFrom(JmXmcSi.eLbhX59K(u080f.myMyVU()))).eImdmIyv(W7Cnq5.this.qLLw0g()).uYRSwDm();
        }

        @Override // b9h6jsx2.GU39Hcg.MY3jR
        /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
        public U080F eLbhX59K(com.google.crypto.tink.shaded.protobuf.HicDZW hicDZW) {
            return U080F.sgXstV(hicDZW, Gyx10a.aXYSYCVY());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends b9h6jsx2.GU39Hcg.AAnYcst {
        public MY3jR(Class cls) {
            super(cls);
        }

        @Override // b9h6jsx2.GU39Hcg.AAnYcst
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public b9h6jsx2.MY3jR eszJ2B0a(SFMiYa sFMiYa) {
            return new nnx5y.MY3jR(sFMiYa.ydGaB1bU().toByteArray());
        }
    }

    public W7Cnq5() {
        super(SFMiYa.class, new MY3jR(b9h6jsx2.MY3jR.class));
    }

    public static void uTIfLNK0(boolean z10) {
        if (zPJpxWz()) {
            NUIvmoc.rJCQt16(new W7Cnq5(), z10);
        }
    }

    public static boolean zPJpxWz() {
        try {
            Cipher.getInstance("AES/GCM-SIV/NoPadding");
            return true;
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
            return false;
        }
    }

    @Override // b9h6jsx2.GU39Hcg
    public String eLbhX59K() {
        return "type.googleapis.com/google.crypto.tink.AesGcmSivKey";
    }

    @Override // b9h6jsx2.GU39Hcg
    public b9h6jsx2.GU39Hcg.MY3jR ivfTYNl() {
        return new AAnYcst(U080F.class);
    }

    @Override // b9h6jsx2.GU39Hcg
    public LksRT6.RFQ3AA8 osx7Pl0E() {
        return LksRT6.RFQ3AA8.SYMMETRIC;
    }

    @Override // b9h6jsx2.GU39Hcg
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public SFMiYa dUI84(com.google.crypto.tink.shaded.protobuf.HicDZW hicDZW) {
        return SFMiYa.sVizei(hicDZW, Gyx10a.aXYSYCVY());
    }

    public int qLLw0g() {
        return 0;
    }

    @Override // b9h6jsx2.GU39Hcg
    /* JADX INFO: renamed from: uYRSwDm, reason: merged with bridge method [inline-methods] */
    public void rjljd6i(SFMiYa sFMiYa) throws GeneralSecurityException {
        XR9Xco.eLbhX59K(sFMiYa.aNB31q(), qLLw0g());
        XR9Xco.eszJ2B0a(sFMiYa.ydGaB1bU().size());
    }
}
