package b9h6jsx2;

import com.google.crypto.tink.shaded.protobuf.PGzD6265;
import java.security.GeneralSecurityException;
import p122e.AXWzg4r;
import p122e.AliKj1I;
import p122e.ItX6BnZf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW {
    public final AliKj1I eszJ2B0a;

    public HicDZW(AliKj1I aliKj1I) {
        this.eszJ2B0a = aliKj1I;
    }

    public static void aXYSYCVY(AliKj1I aliKj1I) throws GeneralSecurityException {
        if (aliKj1I == null || aliKj1I.sVizei() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
    }

    public static AliKj1I eLbhX59K(AXWzg4r aXWzg4r, MY3jR mY3jR) throws GeneralSecurityException {
        try {
            AliKj1I aliKj1IYiLiUsMh = AliKj1I.yiLiUsMh(mY3jR.aXYSYCVY(aXWzg4r.ydGaB1bU().toByteArray(), new byte[0]), com.google.crypto.tink.shaded.protobuf.Gyx10a.aXYSYCVY());
            aXYSYCVY(aliKj1IYiLiUsMh);
            return aliKj1IYiLiUsMh;
        } catch (PGzD6265 unused) {
            throw new GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    public static void eszJ2B0a(AXWzg4r aXWzg4r) throws GeneralSecurityException {
        if (aXWzg4r == null || aXWzg4r.ydGaB1bU().size() == 0) {
            throw new GeneralSecurityException("empty keyset");
        }
    }

    public static final HicDZW ivfTYNl(AliKj1I aliKj1I) throws GeneralSecurityException {
        aXYSYCVY(aliKj1I);
        return new HicDZW(aliKj1I);
    }

    public static AXWzg4r zDWsfFRp(AliKj1I aliKj1I, MY3jR mY3jR) throws GeneralSecurityException {
        byte[] bArrEszJ2B0a = mY3jR.eszJ2B0a(aliKj1I.osx7Pl0E(), new byte[0]);
        try {
            if (AliKj1I.yiLiUsMh(mY3jR.aXYSYCVY(bArrEszJ2B0a, new byte[0]), com.google.crypto.tink.shaded.protobuf.Gyx10a.aXYSYCVY()).equals(aliKj1I)) {
                return (AXWzg4r) AXWzg4r.aNB31q().c1pvtY(com.google.crypto.tink.shaded.protobuf.HicDZW.copyFrom(bArrEszJ2B0a)).eImdmIyv(O5Z56VT6.aXYSYCVY(aliKj1I)).uYRSwDm();
            }
            throw new GeneralSecurityException("cannot encrypt keyset");
        } catch (PGzD6265 unused) {
            throw new GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    public static final HicDZW zPJpxWz(Lx1jI lx1jI, MY3jR mY3jR) throws GeneralSecurityException {
        AXWzg4r aXWzg4rEszJ2B0a = lx1jI.eszJ2B0a();
        eszJ2B0a(aXWzg4rEszJ2B0a);
        return new HicDZW(eLbhX59K(aXWzg4rEszJ2B0a, mY3jR));
    }

    public ItX6BnZf dUI84() {
        return O5Z56VT6.aXYSYCVY(this.eszJ2B0a);
    }

    public Object oZ7qYn(Class cls) throws GeneralSecurityException {
        Class clsIvfTYNl = NUIvmoc.ivfTYNl(cls);
        if (clsIvfTYNl != null) {
            return rjljd6i(cls, clsIvfTYNl);
        }
        throw new GeneralSecurityException("No wrapper found for " + cls.getName());
    }

    public AliKj1I osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public void qLLw0g(Bv3FS bv3FS, MY3jR mY3jR) {
        bv3FS.eszJ2B0a(zDWsfFRp(this.eszJ2B0a, mY3jR));
    }

    public final Object rjljd6i(Class cls, Class cls2) {
        return NUIvmoc.oyaOvpOs(NUIvmoc.q1ORKN(this, cls2), cls);
    }

    public String toString() {
        return dUI84().toString();
    }
}
