package p211gr;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class F2eIDhA8 extends B7jyquGm {
    public boolean fdmP9GD;
    public int gmzPK;
    public boolean xINpNt2d;
    public int zYD7SXW6;

    public F2eIDhA8(InputStream inputStream, int i10) throws IOException {
        super(inputStream, i10);
        this.xINpNt2d = false;
        this.fdmP9GD = true;
        this.gmzPK = inputStream.read();
        int i11 = inputStream.read();
        this.zYD7SXW6 = i11;
        if (i11 < 0) {
            throw new EOFException();
        }
        osx7Pl0E();
    }

    public void dUI84(boolean z10) {
        this.fdmP9GD = z10;
        osx7Pl0E();
    }

    public final boolean osx7Pl0E() {
        if (!this.xINpNt2d && this.fdmP9GD && this.gmzPK == 0 && this.zYD7SXW6 == 0) {
            this.xINpNt2d = true;
            ivfTYNl(true);
        }
        return this.xINpNt2d;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (osx7Pl0E()) {
            return -1;
        }
        int i10 = this.njNibPNp.read();
        if (i10 < 0) {
            throw new EOFException();
        }
        int i11 = this.gmzPK;
        this.gmzPK = this.zYD7SXW6;
        this.zYD7SXW6 = i10;
        return i11;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.fdmP9GD || i11 < 3) {
            return super.read(bArr, i10, i11);
        }
        if (this.xINpNt2d) {
            return -1;
        }
        int i12 = this.njNibPNp.read(bArr, i10 + 2, i11 - 2);
        if (i12 < 0) {
            throw new EOFException();
        }
        bArr[i10] = (byte) this.gmzPK;
        bArr[i10 + 1] = (byte) this.zYD7SXW6;
        this.gmzPK = this.njNibPNp.read();
        int i13 = this.njNibPNp.read();
        this.zYD7SXW6 = i13;
        if (i13 >= 0) {
            return i12 + 2;
        }
        throw new EOFException();
    }
}
