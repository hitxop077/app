package Fs;

import org.bouncycastle.crypto.PGzD6265;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 {
    public Es.VVpVRy eszJ2B0a;

    public class MY3jR extends Es.AAnYcst {
        public MY3jR(char[] cArr, Es.VVpVRy vVpVRy) {
            super(cArr, vVpVRy);
        }

        @Override // Es.AAnYcst
        public byte[] eLbhX59K(int i10, byte[] bArr, byte[] bArr2, byte[] bArr3, int i11, int i12) throws org.bouncycastle.openpgp.XbU7b {
            try {
                org.bouncycastle.crypto.W7Cnq5 w7Cnq5ELbhX59K = Lx1jI.eLbhX59K(false, Fs.MY3jR.eszJ2B0a(i10), bArr, bArr2);
                byte[] bArr4 = new byte[i12];
                w7Cnq5ELbhX59K.eszJ2B0a(bArr4, w7Cnq5ELbhX59K.oZ7qYn(bArr3, i11, i12, bArr4, 0));
                return bArr4;
            } catch (PGzD6265 e10) {
                throw new org.bouncycastle.openpgp.XbU7b("decryption failed: " + e10.getMessage(), e10);
            }
        }
    }

    public RFQ3AA8(Es.VVpVRy vVpVRy) {
        this.eszJ2B0a = vVpVRy;
    }

    public Es.AAnYcst eszJ2B0a(char[] cArr) {
        return new MY3jR(cArr, this.eszJ2B0a);
    }
}
