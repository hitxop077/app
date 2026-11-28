package coil3.decode;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI extends InputStream implements AutoCloseable {
    public final InputStream njNibPNp;
    public int vo5p9AUA = 1073741824;

    public Lx1jI(InputStream inputStream) {
        this.njNibPNp = inputStream;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.vo5p9AUA;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.njNibPNp.close();
    }

    public final int eszJ2B0a(int i10) {
        if (i10 == -1) {
            this.vo5p9AUA = 0;
        }
        return i10;
    }

    @Override // java.io.InputStream
    public int read() {
        return eszJ2B0a(this.njNibPNp.read());
    }

    @Override // java.io.InputStream
    public long skip(long j10) {
        return this.njNibPNp.skip(j10);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return eszJ2B0a(this.njNibPNp.read(bArr));
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        return eszJ2B0a(this.njNibPNp.read(bArr, i10, i11));
    }
}
