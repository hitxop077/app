package p754yr;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import p783zr.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class FsJiNjAN extends InputStream {
    public InputStream njNibPNp;

    public FsJiNjAN(InputStream inputStream) {
        this.njNibPNp = inputStream;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.njNibPNp.available();
    }

    public final void eszJ2B0a(byte[] bArr, int i10, int i11) throws IOException {
        if (i11 > 0) {
            int i12 = read();
            if (i12 < 0) {
                throw new EOFException();
            }
            bArr[i10] = (byte) i12;
            i10++;
            i11--;
        }
        while (i11 > 0) {
            int i13 = this.njNibPNp.read(bArr, i10, i11);
            if (i13 < 0) {
                throw new EOFException();
            }
            i10 += i13;
            i11 -= i13;
        }
    }

    public BgOcqi ivfTYNl() throws IOException {
        boolean z10;
        int i10 = read();
        if (i10 < 0) {
            return null;
        }
        if (i10 < 192) {
            z10 = false;
        } else if (i10 <= 223) {
            i10 = ((i10 - 192) << 8) + this.njNibPNp.read() + 192;
            z10 = false;
        } else {
            if (i10 != 255) {
                throw new IOException("unrecognised length reading user attribute sub packet");
            }
            i10 = (this.njNibPNp.read() << 24) | (this.njNibPNp.read() << 16) | (this.njNibPNp.read() << 8) | this.njNibPNp.read();
            z10 = true;
        }
        int i11 = this.njNibPNp.read();
        if (i11 < 0) {
            throw new EOFException("unexpected EOF reading user attribute sub packet");
        }
        int i12 = i10 - 1;
        byte[] bArr = new byte[i12];
        eszJ2B0a(bArr, 0, i12);
        return i11 != 1 ? new BgOcqi(i11, z10, bArr) : new MY3jR(z10, bArr);
    }

    @Override // java.io.InputStream
    public int read() {
        return this.njNibPNp.read();
    }
}
