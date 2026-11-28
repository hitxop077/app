package wjvz9nzo;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 extends FilterInputStream {
    public final long njNibPNp;
    public int vo5p9AUA;

    public RFQ3AA8(InputStream inputStream, long j10) {
        super(inputStream);
        this.njNibPNp = j10;
    }

    public static InputStream ivfTYNl(InputStream inputStream, long j10) {
        return new RFQ3AA8(inputStream, j10);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        return (int) Math.max(this.njNibPNp - ((long) this.vo5p9AUA), ((FilterInputStream) this).in.available());
    }

    public final int eszJ2B0a(int i10) throws IOException {
        if (i10 >= 0) {
            this.vo5p9AUA += i10;
            return i10;
        }
        if (this.njNibPNp - ((long) this.vo5p9AUA) <= 0) {
            return i10;
        }
        throw new IOException("Failed to read all expected data, expected: " + this.njNibPNp + ", but read: " + this.vo5p9AUA);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        int i10;
        i10 = super.read();
        eszJ2B0a(i10 >= 0 ? 1 : -1);
        return i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i10, int i11) {
        return eszJ2B0a(super.read(bArr, i10, i11));
    }
}
