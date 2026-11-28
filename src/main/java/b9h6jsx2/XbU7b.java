package b9h6jsx2;

import com.google.crypto.tink.shaded.protobuf.PGzD6265;
import com.google.crypto.tink.shaded.protobuf.QLaNltKD;
import java.security.GeneralSecurityException;
import p122e.LksRT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class XbU7b implements N1vNRFSd {
    public final Class aXYSYCVY;
    public final GU39Hcg eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final GU39Hcg.MY3jR eszJ2B0a;

        public MY3jR(GU39Hcg.MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        public final QLaNltKD aXYSYCVY(QLaNltKD qLaNltKD) {
            this.eszJ2B0a.zDWsfFRp(qLaNltKD);
            return (QLaNltKD) this.eszJ2B0a.eszJ2B0a(qLaNltKD);
        }

        public QLaNltKD eszJ2B0a(com.google.crypto.tink.shaded.protobuf.HicDZW hicDZW) {
            return aXYSYCVY(this.eszJ2B0a.eLbhX59K(hicDZW));
        }
    }

    public XbU7b(GU39Hcg gU39Hcg, Class cls) {
        if (!gU39Hcg.oZ7qYn().contains(cls) && !Void.class.equals(cls)) {
            throw new IllegalArgumentException(String.format("Given internalKeyMananger %s does not support primitive class %s", gU39Hcg.toString(), cls.getName()));
        }
        this.eszJ2B0a = gU39Hcg;
        this.aXYSYCVY = cls;
    }

    @Override // b9h6jsx2.N1vNRFSd
    public final LksRT6 aXYSYCVY(com.google.crypto.tink.shaded.protobuf.HicDZW hicDZW) throws GeneralSecurityException {
        try {
            return (LksRT6) LksRT6.rrOpSI().eImdmIyv(ivfTYNl()).mK94T(osx7Pl0E().eszJ2B0a(hicDZW).ivfTYNl()).c1pvtY(this.eszJ2B0a.osx7Pl0E()).uYRSwDm();
        } catch (PGzD6265 e10) {
            throw new GeneralSecurityException("Unexpected proto", e10);
        }
    }

    public final Object dUI84(QLaNltKD qLaNltKD) throws GeneralSecurityException {
        if (Void.class.equals(this.aXYSYCVY)) {
            throw new GeneralSecurityException("Cannot create a primitive for Void");
        }
        this.eszJ2B0a.rjljd6i(qLaNltKD);
        return this.eszJ2B0a.zDWsfFRp(qLaNltKD, this.aXYSYCVY);
    }

    @Override // b9h6jsx2.N1vNRFSd
    public final Object eLbhX59K(com.google.crypto.tink.shaded.protobuf.HicDZW hicDZW) throws GeneralSecurityException {
        try {
            return dUI84(this.eszJ2B0a.dUI84(hicDZW));
        } catch (PGzD6265 e10) {
            throw new GeneralSecurityException("Failures parsing proto of type " + this.eszJ2B0a.aXYSYCVY().getName(), e10);
        }
    }

    @Override // b9h6jsx2.N1vNRFSd
    public final boolean eszJ2B0a(String str) {
        return str.equals(ivfTYNl());
    }

    public final String ivfTYNl() {
        return this.eszJ2B0a.eLbhX59K();
    }

    public final MY3jR osx7Pl0E() {
        return new MY3jR(this.eszJ2B0a.ivfTYNl());
    }

    @Override // b9h6jsx2.N1vNRFSd
    public final QLaNltKD zDWsfFRp(com.google.crypto.tink.shaded.protobuf.HicDZW hicDZW) throws GeneralSecurityException {
        try {
            return osx7Pl0E().eszJ2B0a(hicDZW);
        } catch (PGzD6265 e10) {
            throw new GeneralSecurityException("Failures parsing proto of type " + this.eszJ2B0a.ivfTYNl().aXYSYCVY().getName(), e10);
        }
    }
}
