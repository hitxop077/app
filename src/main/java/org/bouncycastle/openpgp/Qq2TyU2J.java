package org.bouncycastle.openpgp;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class Qq2TyU2J extends OutputStream implements AutoCloseable {
    public final OutputStream njNibPNp;
    public final EY5bX vo5p9AUA;

    public Qq2TyU2J(OutputStream outputStream, EY5bX eY5bX) {
        this.njNibPNp = outputStream;
        this.vo5p9AUA = eY5bX;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.vo5p9AUA.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.njNibPNp.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        this.njNibPNp.write(i10);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.njNibPNp.write(bArr);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.njNibPNp.write(bArr, i10, i11);
    }
}
