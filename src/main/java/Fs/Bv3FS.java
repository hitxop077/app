package Fs;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class Bv3FS {
    public static final byte[] eLbhX59K = xt.XbU7b.eszJ2B0a("416E6F6E796D6F75732053656E64657220202020");
    public final int aXYSYCVY;
    public final Es.Bv3FS eszJ2B0a;

    public Bv3FS(Es.Bv3FS bv3FS, int i10) {
        this.eszJ2B0a = bv3FS;
        this.aXYSYCVY = i10;
    }

    public static int eLbhX59K(int i10) throws org.bouncycastle.openpgp.XbU7b {
        if (i10 == 7) {
            return 16;
        }
        if (i10 == 8) {
            return 24;
        }
        if (i10 == 9) {
            return 32;
        }
        throw new org.bouncycastle.openpgp.XbU7b("unknown symmetric algorithm ID: " + i10);
    }

    public static byte[] eszJ2B0a(Es.Bv3FS bv3FS, byte[] bArr, int i10, byte[] bArr2) throws IOException {
        OutputStream outputStreamEszJ2B0a = bv3FS.eszJ2B0a();
        outputStreamEszJ2B0a.write(0);
        outputStreamEszJ2B0a.write(0);
        outputStreamEszJ2B0a.write(0);
        outputStreamEszJ2B0a.write(1);
        outputStreamEszJ2B0a.write(bArr);
        outputStreamEszJ2B0a.write(bArr2);
        byte[] bArr3 = new byte[i10];
        System.arraycopy(bv3FS.aXYSYCVY(), 0, bArr3, 0, i10);
        return bArr3;
    }

    public byte[] aXYSYCVY(byte[] bArr, byte[] bArr2) throws org.bouncycastle.openpgp.XbU7b {
        try {
            return eszJ2B0a(this.eszJ2B0a, bArr, eLbhX59K(this.aXYSYCVY), bArr2);
        } catch (IOException e10) {
            throw new org.bouncycastle.openpgp.XbU7b("Exception performing KDF: " + e10.getMessage(), e10);
        }
    }
}
