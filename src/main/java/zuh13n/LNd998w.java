package zuh13n;

import com.google.crypto.tink.shaded.protobuf.Gyx10a;
import java.security.GeneralSecurityException;
import p122e.LksRT6;
import p153f.JmXmcSi;
import p153f.VI3TfJlk;
import p153f.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class LNd998w extends b9h6jsx2.GU39Hcg {

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends b9h6jsx2.GU39Hcg.MY3jR {
        public AAnYcst(Class cls) {
            super(cls);
        }

        @Override // b9h6jsx2.GU39Hcg.MY3jR
        /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
        public void zDWsfFRp(p122e.W7Cnq5 w7Cnq5) throws GeneralSecurityException {
            XR9Xco.eszJ2B0a(w7Cnq5.sgXstV());
            LNd998w.this.uYRSwDm(w7Cnq5.ydGaB1bU());
        }

        @Override // b9h6jsx2.GU39Hcg.MY3jR
        /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
        public p122e.XbU7b eszJ2B0a(p122e.W7Cnq5 w7Cnq5) {
            return (p122e.XbU7b) p122e.XbU7b.rrOpSI().eImdmIyv(w7Cnq5.ydGaB1bU()).c1pvtY(com.google.crypto.tink.shaded.protobuf.HicDZW.copyFrom(JmXmcSi.eLbhX59K(w7Cnq5.sgXstV()))).mK94T(LNd998w.this.qLLw0g()).uYRSwDm();
        }

        @Override // b9h6jsx2.GU39Hcg.MY3jR
        /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
        public p122e.W7Cnq5 eLbhX59K(com.google.crypto.tink.shaded.protobuf.HicDZW hicDZW) {
            return p122e.W7Cnq5.aNB31q(hicDZW, Gyx10a.aXYSYCVY());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends b9h6jsx2.GU39Hcg.AAnYcst {
        public MY3jR(Class cls) {
            super(cls);
        }

        @Override // b9h6jsx2.GU39Hcg.AAnYcst
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public VI3TfJlk eszJ2B0a(p122e.XbU7b xbU7b) {
            return new p153f.MY3jR(xbU7b.fIz14cTt().toByteArray(), xbU7b.sVizei().sgXstV());
        }
    }

    public LNd998w() {
        super(p122e.XbU7b.class, new MY3jR(VI3TfJlk.class));
    }

    @Override // b9h6jsx2.GU39Hcg
    public String eLbhX59K() {
        return "type.googleapis.com/google.crypto.tink.AesCtrKey";
    }

    @Override // b9h6jsx2.GU39Hcg
    public b9h6jsx2.GU39Hcg.MY3jR ivfTYNl() {
        return new AAnYcst(p122e.W7Cnq5.class);
    }

    @Override // b9h6jsx2.GU39Hcg
    public LksRT6.RFQ3AA8 osx7Pl0E() {
        return LksRT6.RFQ3AA8.SYMMETRIC;
    }

    @Override // b9h6jsx2.GU39Hcg
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public p122e.XbU7b dUI84(com.google.crypto.tink.shaded.protobuf.HicDZW hicDZW) {
        return p122e.XbU7b.hOK23P5(hicDZW, Gyx10a.aXYSYCVY());
    }

    public int qLLw0g() {
        return 0;
    }

    @Override // b9h6jsx2.GU39Hcg
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void rjljd6i(p122e.XbU7b xbU7b) throws GeneralSecurityException {
        XR9Xco.eLbhX59K(xbU7b.m7KrVcu(), qLLw0g());
        XR9Xco.eszJ2B0a(xbU7b.fIz14cTt().size());
        uYRSwDm(xbU7b.sVizei());
    }

    public final void uYRSwDm(p122e.GU39Hcg gU39Hcg) throws GeneralSecurityException {
        if (gU39Hcg.sgXstV() < 12 || gU39Hcg.sgXstV() > 16) {
            throw new GeneralSecurityException("invalid IV size");
        }
    }
}
