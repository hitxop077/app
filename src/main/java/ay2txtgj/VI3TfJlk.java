package ay2txtgj;

import java.io.InputStream;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VI3TfJlk extends InputStream implements AutoCloseable {
    public long fdmP9GD;
    public final SFMiYa njNibPNp;
    public final NUIvmoc vo5p9AUA;
    public boolean zYD7SXW6 = false;
    public boolean xINpNt2d = false;
    public final byte[] gmzPK = new byte[1];

    public VI3TfJlk(SFMiYa sFMiYa, NUIvmoc nUIvmoc) {
        this.njNibPNp = sFMiYa;
        this.vo5p9AUA = nUIvmoc;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.xINpNt2d) {
            return;
        }
        this.njNibPNp.close();
        this.xINpNt2d = true;
    }

    public final void eszJ2B0a() {
        if (this.zYD7SXW6) {
            return;
        }
        this.njNibPNp.aXYSYCVY(this.vo5p9AUA);
        this.zYD7SXW6 = true;
    }

    @Override // java.io.InputStream
    public int read() {
        if (read(this.gmzPK) == -1) {
            return -1;
        }
        return this.gmzPK[0] & UByte.MAX_VALUE;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        t3jmd7k.MY3jR.osx7Pl0E(!this.xINpNt2d);
        eszJ2B0a();
        int i12 = this.njNibPNp.read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        this.fdmP9GD += (long) i12;
        return i12;
    }
}
