package p211gr;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import yt.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public class MNBnd extends B7jyquGm {
    public static final byte[] xINpNt2d = new byte[0];
    public final int gmzPK;
    public int zYD7SXW6;

    public MNBnd(InputStream inputStream, int i10, int i11) {
        super(inputStream, i11);
        if (i10 <= 0) {
            if (i10 < 0) {
                throw new IllegalArgumentException("negative lengths not allowed");
            }
            ivfTYNl(true);
        }
        this.gmzPK = i10;
        this.zYD7SXW6 = i10;
    }

    public void dUI84(byte[] bArr) throws IOException {
        int i10 = this.zYD7SXW6;
        if (i10 != bArr.length) {
            throw new IllegalArgumentException("buffer length not right for data");
        }
        if (i10 == 0) {
            return;
        }
        int iEszJ2B0a = eszJ2B0a();
        int i11 = this.zYD7SXW6;
        if (i11 >= iEszJ2B0a) {
            throw new IOException("corrupted stream - out of bounds length found: " + this.zYD7SXW6 + " >= " + iEszJ2B0a);
        }
        int iDUI84 = i11 - AAnYcst.dUI84(this.njNibPNp, bArr, 0, bArr.length);
        this.zYD7SXW6 = iDUI84;
        if (iDUI84 == 0) {
            ivfTYNl(true);
            return;
        }
        throw new EOFException("DEF length " + this.gmzPK + " object truncated by " + this.zYD7SXW6);
    }

    public byte[] oZ7qYn() throws IOException {
        if (this.zYD7SXW6 == 0) {
            return xINpNt2d;
        }
        int iEszJ2B0a = eszJ2B0a();
        int i10 = this.zYD7SXW6;
        if (i10 >= iEszJ2B0a) {
            throw new IOException("corrupted stream - out of bounds length found: " + this.zYD7SXW6 + " >= " + iEszJ2B0a);
        }
        byte[] bArr = new byte[i10];
        int iDUI84 = i10 - AAnYcst.dUI84(this.njNibPNp, bArr, 0, i10);
        this.zYD7SXW6 = iDUI84;
        if (iDUI84 == 0) {
            ivfTYNl(true);
            return bArr;
        }
        throw new EOFException("DEF length " + this.gmzPK + " object truncated by " + this.zYD7SXW6);
    }

    public int osx7Pl0E() {
        return this.zYD7SXW6;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.zYD7SXW6 == 0) {
            return -1;
        }
        int i10 = this.njNibPNp.read();
        if (i10 >= 0) {
            int i11 = this.zYD7SXW6 - 1;
            this.zYD7SXW6 = i11;
            if (i11 == 0) {
                ivfTYNl(true);
            }
            return i10;
        }
        throw new EOFException("DEF length " + this.gmzPK + " object truncated by " + this.zYD7SXW6);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.zYD7SXW6;
        if (i12 == 0) {
            return -1;
        }
        int i13 = this.njNibPNp.read(bArr, i10, Math.min(i11, i12));
        if (i13 >= 0) {
            int i14 = this.zYD7SXW6 - i13;
            this.zYD7SXW6 = i14;
            if (i14 == 0) {
                ivfTYNl(true);
            }
            return i13;
        }
        throw new EOFException("DEF length " + this.gmzPK + " object truncated by " + this.zYD7SXW6);
    }
}
