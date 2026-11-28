package zuh13n;

import b9h6jsx2.Gyx10a;
import b9h6jsx2.NUIvmoc;
import b9h6jsx2.VI3TfJlk;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.logging.Logger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AAnYcst implements Gyx10a {
    public static final Logger eszJ2B0a = Logger.getLogger(AAnYcst.class.getName());

    /* JADX INFO: renamed from: zuh13n.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C2409AAnYcst implements b9h6jsx2.MY3jR {
        public final VI3TfJlk eszJ2B0a;

        @Override // b9h6jsx2.MY3jR
        public byte[] aXYSYCVY(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length > 5) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 5);
                byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, 5, bArr.length);
                Iterator it2 = this.eszJ2B0a.eLbhX59K(bArrCopyOfRange).iterator();
                while (it2.hasNext()) {
                    try {
                        return ((b9h6jsx2.MY3jR) ((VI3TfJlk.AAnYcst) it2.next()).eLbhX59K()).aXYSYCVY(bArrCopyOfRange2, bArr2);
                    } catch (GeneralSecurityException e10) {
                        AAnYcst.eszJ2B0a.info("ciphertext prefix matches a key, but cannot decrypt: " + e10.toString());
                    }
                }
            }
            Iterator it3 = this.eszJ2B0a.ivfTYNl().iterator();
            while (it3.hasNext()) {
                try {
                    return ((b9h6jsx2.MY3jR) ((VI3TfJlk.AAnYcst) it3.next()).eLbhX59K()).aXYSYCVY(bArr, bArr2);
                } catch (GeneralSecurityException unused) {
                }
            }
            throw new GeneralSecurityException("decryption failed");
        }

        @Override // b9h6jsx2.MY3jR
        public byte[] eszJ2B0a(byte[] bArr, byte[] bArr2) {
            return p153f.W7Cnq5.eszJ2B0a(this.eszJ2B0a.aXYSYCVY().eszJ2B0a(), ((b9h6jsx2.MY3jR) this.eszJ2B0a.aXYSYCVY().eLbhX59K()).eszJ2B0a(bArr, bArr2));
        }

        public C2409AAnYcst(VI3TfJlk vI3TfJlk) {
            this.eszJ2B0a = vI3TfJlk;
        }
    }

    public static void ivfTYNl() {
        NUIvmoc.jAM6dcNA(new AAnYcst());
    }

    @Override // b9h6jsx2.Gyx10a
    public Class aXYSYCVY() {
        return b9h6jsx2.MY3jR.class;
    }

    @Override // b9h6jsx2.Gyx10a
    public Class eLbhX59K() {
        return b9h6jsx2.MY3jR.class;
    }

    @Override // b9h6jsx2.Gyx10a
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public b9h6jsx2.MY3jR eszJ2B0a(VI3TfJlk vI3TfJlk) {
        return new C2409AAnYcst(vI3TfJlk);
    }
}
