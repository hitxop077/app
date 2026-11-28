package Fs;

import java.io.OutputStream;
import org.bouncycastle.crypto.LksRT6;

/* JADX INFO: loaded from: classes5.dex */
public class VVpVRy implements Es.Bv3FS {
    public LksRT6 eszJ2B0a = new Er.LksRT6();

    public class MY3jR extends OutputStream {
        public LksRT6 njNibPNp;

        public MY3jR(LksRT6 lksRT6) {
            this.njNibPNp = lksRT6;
        }

        @Override // java.io.OutputStream
        public void write(int i10) {
            this.njNibPNp.update((byte) i10);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) {
            this.njNibPNp.update(bArr, 0, bArr.length);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) {
            this.njNibPNp.update(bArr, i10, i11);
        }
    }

    @Override // Es.Bv3FS
    public byte[] aXYSYCVY() {
        byte[] bArr = new byte[this.eszJ2B0a.getDigestSize()];
        this.eszJ2B0a.doFinal(bArr, 0);
        return bArr;
    }

    @Override // Es.Bv3FS
    public OutputStream eszJ2B0a() {
        return new MY3jR(this.eszJ2B0a);
    }

    @Override // Es.Bv3FS
    public int getAlgorithm() {
        return 2;
    }
}
