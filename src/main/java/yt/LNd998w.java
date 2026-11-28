package yt;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w extends OutputStream implements AutoCloseable {
    public OutputStream njNibPNp;
    public OutputStream vo5p9AUA;

    public LNd998w(OutputStream outputStream, OutputStream outputStream2) {
        this.njNibPNp = outputStream;
        this.vo5p9AUA = outputStream2;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.njNibPNp.close();
        this.vo5p9AUA.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.njNibPNp.flush();
        this.vo5p9AUA.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        this.njNibPNp.write(i10);
        this.vo5p9AUA.write(i10);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.njNibPNp.write(bArr);
        this.vo5p9AUA.write(bArr);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.njNibPNp.write(bArr, i10, i11);
        this.vo5p9AUA.write(bArr, i10, i11);
    }
}
