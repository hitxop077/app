package com.bumptech.glide.load.data;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 extends OutputStream implements AutoCloseable {
    public hw7y7j.AAnYcst gmzPK;
    public final OutputStream njNibPNp;
    public byte[] vo5p9AUA;
    public int zYD7SXW6;

    public RFQ3AA8(OutputStream outputStream, hw7y7j.AAnYcst aAnYcst) {
        this(outputStream, aAnYcst, 65536);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.njNibPNp.close();
            osx7Pl0E();
        } catch (Throwable th2) {
            this.njNibPNp.close();
            throw th2;
        }
    }

    public final void eszJ2B0a() throws IOException {
        int i10 = this.zYD7SXW6;
        if (i10 > 0) {
            this.njNibPNp.write(this.vo5p9AUA, 0, i10);
            this.zYD7SXW6 = 0;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        eszJ2B0a();
        this.njNibPNp.flush();
    }

    public final void ivfTYNl() throws IOException {
        if (this.zYD7SXW6 == this.vo5p9AUA.length) {
            eszJ2B0a();
        }
    }

    public final void osx7Pl0E() {
        byte[] bArr = this.vo5p9AUA;
        if (bArr != null) {
            this.gmzPK.put(bArr);
            this.vo5p9AUA = null;
        }
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        byte[] bArr = this.vo5p9AUA;
        int i11 = this.zYD7SXW6;
        this.zYD7SXW6 = i11 + 1;
        bArr[i11] = (byte) i10;
        ivfTYNl();
    }

    public RFQ3AA8(OutputStream outputStream, hw7y7j.AAnYcst aAnYcst, int i10) {
        this.njNibPNp = outputStream;
        this.gmzPK = aAnYcst;
        this.vo5p9AUA = (byte[]) aAnYcst.eLbhX59K(i10, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        do {
            int i13 = i11 - i12;
            int i14 = i10 + i12;
            int i15 = this.zYD7SXW6;
            if (i15 == 0 && i13 >= this.vo5p9AUA.length) {
                this.njNibPNp.write(bArr, i14, i13);
                return;
            }
            int iMin = Math.min(i13, this.vo5p9AUA.length - i15);
            System.arraycopy(bArr, i14, this.vo5p9AUA, this.zYD7SXW6, iMin);
            this.zYD7SXW6 += iMin;
            i12 += iMin;
            ivfTYNl();
        } while (i12 < i11);
    }
}
