package p063c;

import b9h6jsx2.GU39Hcg;
import b9h6jsx2.NUIvmoc;
import b9h6jsx2.U080F;
import com.google.crypto.tink.shaded.protobuf.Gyx10a;
import com.google.crypto.tink.shaded.protobuf.HicDZW;
import java.security.GeneralSecurityException;
import javax.crypto.spec.SecretKeySpec;
import p122e.H8UuVVi;
import p122e.Jg4Z0Io9;
import p122e.LksRT6;
import p122e.XR9Xco;
import p153f.AXWzg4r;
import p153f.JmXmcSi;
import p153f.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst extends GU39Hcg {

    /* JADX INFO: renamed from: c.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C0777AAnYcst extends GU39Hcg.MY3jR {
        public C0777AAnYcst(Class cls) {
            super(cls);
        }

        @Override // b9h6jsx2.GU39Hcg.MY3jR
        /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
        public void zDWsfFRp(XR9Xco xR9Xco) throws GeneralSecurityException {
            if (xR9Xco.sgXstV() < 16) {
                throw new GeneralSecurityException("key too short");
            }
            AAnYcst.yxejkub(xR9Xco.ydGaB1bU());
        }

        @Override // b9h6jsx2.GU39Hcg.MY3jR
        /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
        public Jg4Z0Io9 eszJ2B0a(XR9Xco xR9Xco) {
            return (Jg4Z0Io9) Jg4Z0Io9.rrOpSI().mK94T(AAnYcst.this.qLLw0g()).eImdmIyv(xR9Xco.ydGaB1bU()).c1pvtY(HicDZW.copyFrom(JmXmcSi.eLbhX59K(xR9Xco.sgXstV()))).uYRSwDm();
        }

        @Override // b9h6jsx2.GU39Hcg.MY3jR
        /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
        public XR9Xco eLbhX59K(HicDZW hicDZW) {
            return XR9Xco.aNB31q(hicDZW, Gyx10a.aXYSYCVY());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends GU39Hcg.AAnYcst {
        public MY3jR(Class cls) {
            super(cls);
        }

        @Override // b9h6jsx2.GU39Hcg.AAnYcst
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public U080F eszJ2B0a(Jg4Z0Io9 jg4Z0Io9) throws GeneralSecurityException {
            p122e.JmXmcSi jmXmcSiSgXstV = jg4Z0Io9.sVizei().sgXstV();
            SecretKeySpec secretKeySpec = new SecretKeySpec(jg4Z0Io9.fIz14cTt().toByteArray(), "HMAC");
            int iYdGaB1bU = jg4Z0Io9.sVizei().ydGaB1bU();
            int i10 = RFQ3AA8.eszJ2B0a[jmXmcSiSgXstV.ordinal()];
            if (i10 == 1) {
                return new AXWzg4r(new O5Z56VT6("HMACSHA1", secretKeySpec), iYdGaB1bU);
            }
            if (i10 == 2) {
                return new AXWzg4r(new O5Z56VT6("HMACSHA256", secretKeySpec), iYdGaB1bU);
            }
            if (i10 == 3) {
                return new AXWzg4r(new O5Z56VT6("HMACSHA512", secretKeySpec), iYdGaB1bU);
            }
            throw new GeneralSecurityException("unknown hash");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[p122e.JmXmcSi.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[p122e.JmXmcSi.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[p122e.JmXmcSi.SHA256.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[p122e.JmXmcSi.SHA512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public AAnYcst() {
        super(Jg4Z0Io9.class, new MY3jR(U080F.class));
    }

    public static void uTIfLNK0(boolean z10) {
        NUIvmoc.rJCQt16(new AAnYcst(), z10);
    }

    public static void yxejkub(H8UuVVi h8UuVVi) throws GeneralSecurityException {
        if (h8UuVVi.ydGaB1bU() < 10) {
            throw new GeneralSecurityException("tag size too small");
        }
        int i10 = RFQ3AA8.eszJ2B0a[h8UuVVi.sgXstV().ordinal()];
        if (i10 == 1) {
            if (h8UuVVi.ydGaB1bU() > 20) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else if (i10 == 2) {
            if (h8UuVVi.ydGaB1bU() > 32) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else {
            if (i10 != 3) {
                throw new GeneralSecurityException("unknown hash type");
            }
            if (h8UuVVi.ydGaB1bU() > 64) {
                throw new GeneralSecurityException("tag size too big");
            }
        }
    }

    @Override // b9h6jsx2.GU39Hcg
    public String eLbhX59K() {
        return "type.googleapis.com/google.crypto.tink.HmacKey";
    }

    @Override // b9h6jsx2.GU39Hcg
    public GU39Hcg.MY3jR ivfTYNl() {
        return new C0777AAnYcst(XR9Xco.class);
    }

    @Override // b9h6jsx2.GU39Hcg
    public LksRT6.RFQ3AA8 osx7Pl0E() {
        return LksRT6.RFQ3AA8.SYMMETRIC;
    }

    @Override // b9h6jsx2.GU39Hcg
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public Jg4Z0Io9 dUI84(HicDZW hicDZW) {
        return Jg4Z0Io9.hOK23P5(hicDZW, Gyx10a.aXYSYCVY());
    }

    public int qLLw0g() {
        return 0;
    }

    @Override // b9h6jsx2.GU39Hcg
    /* JADX INFO: renamed from: uYRSwDm, reason: merged with bridge method [inline-methods] */
    public void rjljd6i(Jg4Z0Io9 jg4Z0Io9) throws GeneralSecurityException {
        p153f.XR9Xco.eLbhX59K(jg4Z0Io9.m7KrVcu(), qLLw0g());
        if (jg4Z0Io9.fIz14cTt().size() < 16) {
            throw new GeneralSecurityException("key too short");
        }
        yxejkub(jg4Z0Io9.sVizei());
    }
}
