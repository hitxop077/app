package p003a;

import b9h6jsx2.Gyx10a;
import b9h6jsx2.LNd998w;
import b9h6jsx2.NUIvmoc;
import b9h6jsx2.VI3TfJlk;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.logging.Logger;
import p153f.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class RFQ3AA8 implements Gyx10a {
    public static final Logger eszJ2B0a = Logger.getLogger(RFQ3AA8.class.getName());

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements LNd998w {
        public VI3TfJlk eszJ2B0a;

        public MY3jR(VI3TfJlk vI3TfJlk) {
            this.eszJ2B0a = vI3TfJlk;
        }

        @Override // b9h6jsx2.LNd998w
        public byte[] aXYSYCVY(byte[] bArr, byte[] bArr2) {
            return W7Cnq5.eszJ2B0a(this.eszJ2B0a.aXYSYCVY().eszJ2B0a(), ((LNd998w) this.eszJ2B0a.aXYSYCVY().eLbhX59K()).aXYSYCVY(bArr, bArr2));
        }

        @Override // b9h6jsx2.LNd998w
        public byte[] eszJ2B0a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length > 5) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 5);
                byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, 5, bArr.length);
                Iterator it2 = this.eszJ2B0a.eLbhX59K(bArrCopyOfRange).iterator();
                while (it2.hasNext()) {
                    try {
                        return ((LNd998w) ((VI3TfJlk.AAnYcst) it2.next()).eLbhX59K()).eszJ2B0a(bArrCopyOfRange2, bArr2);
                    } catch (GeneralSecurityException e10) {
                        RFQ3AA8.eszJ2B0a.info("ciphertext prefix matches a key, but cannot decrypt: " + e10.toString());
                    }
                }
            }
            Iterator it3 = this.eszJ2B0a.ivfTYNl().iterator();
            while (it3.hasNext()) {
                try {
                    return ((LNd998w) ((VI3TfJlk.AAnYcst) it3.next()).eLbhX59K()).eszJ2B0a(bArr, bArr2);
                } catch (GeneralSecurityException unused) {
                }
            }
            throw new GeneralSecurityException("decryption failed");
        }
    }

    public static void ivfTYNl() {
        NUIvmoc.jAM6dcNA(new RFQ3AA8());
    }

    @Override // b9h6jsx2.Gyx10a
    public Class aXYSYCVY() {
        return LNd998w.class;
    }

    @Override // b9h6jsx2.Gyx10a
    public Class eLbhX59K() {
        return LNd998w.class;
    }

    @Override // b9h6jsx2.Gyx10a
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public LNd998w eszJ2B0a(VI3TfJlk vI3TfJlk) {
        return new MY3jR(vI3TfJlk);
    }
}
