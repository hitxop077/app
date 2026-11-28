package Er;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class O5Z56VT6 implements org.bouncycastle.crypto.LksRT6 {
    public AAnYcst eszJ2B0a = new AAnYcst();

    public static class AAnYcst extends ByteArrayOutputStream {
        public AAnYcst() {
        }

        public void eszJ2B0a(byte[] bArr, int i10) {
            System.arraycopy(((ByteArrayOutputStream) this).buf, 0, bArr, i10, size());
        }

        @Override // java.io.ByteArrayOutputStream
        public void reset() {
            super.reset();
            wt.MY3jR.dUI84(((ByteArrayOutputStream) this).buf);
        }
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int doFinal(byte[] bArr, int i10) {
        int size = this.eszJ2B0a.size();
        this.eszJ2B0a.eszJ2B0a(bArr, i10);
        reset();
        return size;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public String getAlgorithmName() {
        return "NULL";
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int getDigestSize() {
        return this.eszJ2B0a.size();
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void reset() {
        this.eszJ2B0a.reset();
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte b10) throws IOException {
        this.eszJ2B0a.write(b10);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public void update(byte[] bArr, int i10, int i11) throws IOException {
        this.eszJ2B0a.write(bArr, i10, i11);
    }
}
