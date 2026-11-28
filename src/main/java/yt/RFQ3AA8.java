package yt;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 extends InputStream implements AutoCloseable {
    public final InputStream njNibPNp;
    public final OutputStream vo5p9AUA;

    public RFQ3AA8(InputStream inputStream, OutputStream outputStream) {
        this.njNibPNp = inputStream;
        this.vo5p9AUA = outputStream;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.njNibPNp.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.njNibPNp.close();
        this.vo5p9AUA.close();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i10 = this.njNibPNp.read();
        if (i10 >= 0) {
            this.vo5p9AUA.write(i10);
        }
        return i10;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.njNibPNp.read(bArr, i10, i11);
        if (i12 > 0) {
            this.vo5p9AUA.write(bArr, i10, i12);
        }
        return i12;
    }
}
