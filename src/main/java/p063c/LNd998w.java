package p063c;

import b9h6jsx2.Gyx10a;
import b9h6jsx2.NUIvmoc;
import b9h6jsx2.U080F;
import b9h6jsx2.VI3TfJlk;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.logging.Logger;
import p122e.AfGFIA;
import p153f.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class LNd998w implements Gyx10a {
    public static final Logger eszJ2B0a = Logger.getLogger(LNd998w.class.getName());

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements U080F {
        public final byte[] aXYSYCVY;
        public final VI3TfJlk eszJ2B0a;

        @Override // b9h6jsx2.U080F
        public byte[] aXYSYCVY(byte[] bArr) {
            return this.eszJ2B0a.aXYSYCVY().aXYSYCVY().equals(AfGFIA.LEGACY) ? W7Cnq5.eszJ2B0a(this.eszJ2B0a.aXYSYCVY().eszJ2B0a(), ((U080F) this.eszJ2B0a.aXYSYCVY().eLbhX59K()).aXYSYCVY(W7Cnq5.eszJ2B0a(bArr, this.aXYSYCVY))) : W7Cnq5.eszJ2B0a(this.eszJ2B0a.aXYSYCVY().eszJ2B0a(), ((U080F) this.eszJ2B0a.aXYSYCVY().eLbhX59K()).aXYSYCVY(bArr));
        }

        /* JADX INFO: Removed unreachable split cross block B:27:0x0087 */
        @Override // b9h6jsx2.U080F
        public void eszJ2B0a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
            if (bArr.length <= 5) {
                throw new GeneralSecurityException("tag too short");
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
            for (VI3TfJlk.AAnYcst aAnYcst : this.eszJ2B0a.eLbhX59K(bArrCopyOf)) {
                try {
                    if (aAnYcst.aXYSYCVY().equals(AfGFIA.LEGACY)) {
                        ((U080F) aAnYcst.eLbhX59K()).eszJ2B0a(bArrCopyOfRange, W7Cnq5.eszJ2B0a(bArr2, this.aXYSYCVY));
                        return;
                    } else {
                        ((U080F) aAnYcst.eLbhX59K()).eszJ2B0a(bArrCopyOfRange, bArr2);
                        return;
                    }
                } catch (GeneralSecurityException e10) {
                    LNd998w.eszJ2B0a.info("tag prefix matches a key, but cannot verify: " + e10);
                }
            }
            Iterator it2 = this.eszJ2B0a.ivfTYNl().iterator();
            while (it2.hasNext()) {
                try {
                    ((U080F) ((VI3TfJlk.AAnYcst) it2.next()).eLbhX59K()).eszJ2B0a(bArr, bArr2);
                    return;
                } catch (GeneralSecurityException unused) {
                }
            }
            throw new GeneralSecurityException("invalid MAC");
        }

        public AAnYcst(VI3TfJlk vI3TfJlk) {
            this.aXYSYCVY = new byte[]{0};
            this.eszJ2B0a = vI3TfJlk;
        }
    }

    public static void ivfTYNl() {
        NUIvmoc.jAM6dcNA(new LNd998w());
    }

    @Override // b9h6jsx2.Gyx10a
    public Class aXYSYCVY() {
        return U080F.class;
    }

    @Override // b9h6jsx2.Gyx10a
    public Class eLbhX59K() {
        return U080F.class;
    }

    @Override // b9h6jsx2.Gyx10a
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public U080F eszJ2B0a(VI3TfJlk vI3TfJlk) {
        return new AAnYcst(vI3TfJlk);
    }
}
