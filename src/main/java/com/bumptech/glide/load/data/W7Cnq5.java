package com.bumptech.glide.load.data;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 extends FilterInputStream {
    public static final byte[] gmzPK;
    public static final int xINpNt2d;
    public static final int zYD7SXW6;
    public final byte njNibPNp;
    public int vo5p9AUA;

    static {
        byte[] bArr = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};
        gmzPK = bArr;
        int length = bArr.length;
        zYD7SXW6 = length;
        xINpNt2d = length + 2;
    }

    public W7Cnq5(InputStream inputStream, int i10) {
        super(inputStream);
        if (i10 >= -1 && i10 <= 8) {
            this.njNibPNp = (byte) i10;
            return;
        }
        throw new IllegalArgumentException("Cannot add invalid orientation: " + i10);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i10;
        int i11;
        int i12 = this.vo5p9AUA;
        if (i12 < 2 || i12 > (i11 = xINpNt2d)) {
            i10 = super.read();
        } else {
            i10 = i12 == i11 ? this.njNibPNp : gmzPK[i12 - 2] & UByte.MAX_VALUE;
        }
        if (i10 != -1) {
            this.vo5p9AUA++;
        }
        return i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j10) throws IOException {
        long jSkip = super.skip(j10);
        if (jSkip > 0) {
            this.vo5p9AUA = (int) (((long) this.vo5p9AUA) + jSkip);
        }
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        int i13 = this.vo5p9AUA;
        int i14 = xINpNt2d;
        if (i13 > i14) {
            i12 = super.read(bArr, i10, i11);
        } else if (i13 == i14) {
            bArr[i10] = this.njNibPNp;
            i12 = 1;
        } else if (i13 < 2) {
            i12 = super.read(bArr, i10, 2 - i13);
        } else {
            int iMin = Math.min(i14 - i13, i11);
            System.arraycopy(gmzPK, this.vo5p9AUA - 2, bArr, i10, iMin);
            i12 = iMin;
        }
        if (i12 > 0) {
            this.vo5p9AUA += i12;
        }
        return i12;
    }
}
