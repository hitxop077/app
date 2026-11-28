package Fs;

import java.io.OutputStream;
import org.bouncycastle.crypto.LksRT6;

/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 implements Es.VVpVRy {

    public class AAnYcst extends OutputStream {
        public LksRT6 njNibPNp;

        public AAnYcst(LksRT6 lksRT6) {
            this.njNibPNp = lksRT6;
        }

        public byte[] eszJ2B0a() {
            byte[] bArr = new byte[this.njNibPNp.getDigestSize()];
            this.njNibPNp.doFinal(bArr, 0);
            return bArr;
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

    public class MY3jR implements Es.Bv3FS {
        public final /* synthetic */ AAnYcst aXYSYCVY;
        public final /* synthetic */ LksRT6 eLbhX59K;
        public final /* synthetic */ int eszJ2B0a;

        public MY3jR(int i10, AAnYcst aAnYcst, LksRT6 lksRT6) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = aAnYcst;
            this.eLbhX59K = lksRT6;
        }

        @Override // Es.Bv3FS
        public byte[] aXYSYCVY() {
            return this.aXYSYCVY.eszJ2B0a();
        }

        @Override // Es.Bv3FS
        public OutputStream eszJ2B0a() {
            return this.aXYSYCVY;
        }

        @Override // Es.Bv3FS
        public int getAlgorithm() {
            return this.eszJ2B0a;
        }
    }

    @Override // Es.VVpVRy
    public Es.Bv3FS get(int i10) throws org.bouncycastle.openpgp.XbU7b {
        LksRT6 lksRT6AXYSYCVY = Fs.MY3jR.aXYSYCVY(i10);
        return new MY3jR(i10, new AAnYcst(lksRT6AXYSYCVY), lksRT6AXYSYCVY);
    }
}
