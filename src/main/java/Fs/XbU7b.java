package Fs;

import java.io.OutputStream;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class XbU7b implements Es.Lx1jI {
    public boolean aXYSYCVY;
    public int eLbhX59K;
    public SecureRandom eszJ2B0a;

    public class MY3jR implements Es.JQAVH {
        public final org.bouncycastle.crypto.W7Cnq5 eszJ2B0a;

        public MY3jR(byte[] bArr) throws org.bouncycastle.openpgp.XbU7b {
            try {
                this.eszJ2B0a = Lx1jI.aXYSYCVY(true, Fs.MY3jR.eszJ2B0a(XbU7b.this.eLbhX59K), XbU7b.this.aXYSYCVY, bArr);
            } catch (IllegalArgumentException e10) {
                throw new org.bouncycastle.openpgp.XbU7b("invalid parameters: " + e10.getMessage(), e10);
            }
        }

        @Override // Es.JQAVH
        public Es.Bv3FS aXYSYCVY() {
            if (XbU7b.this.aXYSYCVY) {
                return new VVpVRy();
            }
            return null;
        }

        @Override // Es.JQAVH
        public OutputStream eLbhX59K(OutputStream outputStream) {
            return new Ir.RFQ3AA8(outputStream, this.eszJ2B0a);
        }

        @Override // Es.JQAVH
        public int eszJ2B0a() {
            return this.eszJ2B0a.aXYSYCVY();
        }
    }

    public XbU7b(int i10) {
        this.eLbhX59K = i10;
        if (i10 == 0) {
            throw new IllegalArgumentException("null cipher specified");
        }
    }

    @Override // Es.Lx1jI
    public SecureRandom aXYSYCVY() {
        if (this.eszJ2B0a == null) {
            this.eszJ2B0a = new SecureRandom();
        }
        return this.eszJ2B0a;
    }

    @Override // Es.Lx1jI
    public Es.JQAVH eszJ2B0a(byte[] bArr) {
        return new MY3jR(bArr);
    }

    @Override // Es.Lx1jI
    public int getAlgorithm() {
        return this.eLbhX59K;
    }

    public XbU7b ivfTYNl(SecureRandom secureRandom) {
        this.eszJ2B0a = secureRandom;
        return this;
    }

    public XbU7b osx7Pl0E(boolean z10) {
        this.aXYSYCVY = z10;
        return this;
    }
}
