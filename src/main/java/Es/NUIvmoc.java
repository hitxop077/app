package Es;

import java.io.IOException;
import java.math.BigInteger;
import p754yr.PGzD6265;
import p754yr.XR9Xco;

/* JADX INFO: loaded from: classes5.dex */
public abstract class NUIvmoc extends SFMiYa {
    public boolean aXYSYCVY;
    public org.bouncycastle.openpgp.NUIvmoc eszJ2B0a;

    public NUIvmoc(org.bouncycastle.openpgp.NUIvmoc nUIvmoc) {
        int iEszJ2B0a = nUIvmoc.eszJ2B0a();
        if (iEszJ2B0a != 1 && iEszJ2B0a != 2) {
            if (iEszJ2B0a == 3) {
                throw new IllegalArgumentException("Can't use an RSA_SIGN key for encryption.");
            }
            switch (iEszJ2B0a) {
                case 16:
                case 18:
                case 20:
                    break;
                case 17:
                    throw new IllegalArgumentException("Can't use DSA for encryption.");
                case 19:
                    throw new IllegalArgumentException("Can't use ECDSA for encryption.");
                default:
                    throw new IllegalArgumentException("unknown asymmetric algorithm: " + nUIvmoc.eszJ2B0a());
            }
        }
        this.eszJ2B0a = nUIvmoc;
        this.aXYSYCVY = zDWsfFRp();
    }

    public static boolean zDWsfFRp() {
        return !wt.U080F.ivfTYNl("org.bouncycastle.openpgp.session_key_obfuscation", false);
    }

    public final byte[] aXYSYCVY(byte[] bArr) throws org.bouncycastle.openpgp.XbU7b {
        try {
            return new XR9Xco(new BigInteger(1, bArr)).getEncoded();
        } catch (IOException e10) {
            throw new org.bouncycastle.openpgp.XbU7b("Invalid MPI encoding: " + e10.getMessage(), e10);
        }
    }

    public abstract byte[] eLbhX59K(org.bouncycastle.openpgp.NUIvmoc nUIvmoc, byte[] bArr);

    @Override // Es.SFMiYa
    public p754yr.HicDZW eszJ2B0a(int i10, byte[] bArr) {
        return new PGzD6265(this.eszJ2B0a.aXYSYCVY(), this.eszJ2B0a.eszJ2B0a(), ivfTYNl(eLbhX59K(this.eszJ2B0a, bArr)));
    }

    public byte[][] ivfTYNl(byte[] bArr) throws org.bouncycastle.openpgp.XbU7b {
        int iEszJ2B0a = this.eszJ2B0a.eszJ2B0a();
        if (iEszJ2B0a == 1 || iEszJ2B0a == 2) {
            return new byte[][]{aXYSYCVY(bArr)};
        }
        if (iEszJ2B0a != 16) {
            if (iEszJ2B0a == 18) {
                return new byte[][]{bArr};
            }
            if (iEszJ2B0a != 20) {
                throw new org.bouncycastle.openpgp.XbU7b("unknown asymmetric algorithm: " + this.eszJ2B0a.eszJ2B0a());
            }
        }
        int length = bArr.length / 2;
        byte[] bArr2 = new byte[length];
        int length2 = bArr.length / 2;
        byte[] bArr3 = new byte[length2];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        System.arraycopy(bArr, length, bArr3, 0, length2);
        return new byte[][]{aXYSYCVY(bArr2), aXYSYCVY(bArr3)};
    }
}
