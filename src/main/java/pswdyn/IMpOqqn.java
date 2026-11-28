package pswdyn;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class IMpOqqn extends FilterInputStream implements AutoCloseable {
    public final hw7y7j.AAnYcst fdmP9GD;
    public int gmzPK;
    public volatile byte[] njNibPNp;
    public int vo5p9AUA;
    public int xINpNt2d;
    public int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class MY3jR extends IOException {
        private static final long serialVersionUID = -4338378848813561757L;

        public MY3jR(String str) {
            super(str);
        }
    }

    public IMpOqqn(InputStream inputStream, hw7y7j.AAnYcst aAnYcst) {
        this(inputStream, aAnYcst, 65536);
    }

    public static IOException dUI84() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.njNibPNp == null || inputStream == null) {
            throw dUI84();
        }
        return (this.vo5p9AUA - this.xINpNt2d) + inputStream.available();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.njNibPNp != null) {
            this.fdmP9GD.put(this.njNibPNp);
            this.njNibPNp = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public final int eszJ2B0a(InputStream inputStream, byte[] bArr) throws IOException {
        int i10 = this.zYD7SXW6;
        if (i10 != -1) {
            int i11 = this.xINpNt2d - i10;
            int i12 = this.gmzPK;
            if (i11 < i12) {
                if (i10 == 0 && i12 > bArr.length && this.vo5p9AUA == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i12) {
                        i12 = length;
                    }
                    byte[] bArr2 = (byte[]) this.fdmP9GD.eLbhX59K(i12, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.njNibPNp = bArr2;
                    this.fdmP9GD.put(bArr);
                    bArr = bArr2;
                } else if (i10 > 0) {
                    System.arraycopy(bArr, i10, bArr, 0, bArr.length - i10);
                }
                int i13 = this.xINpNt2d - this.zYD7SXW6;
                this.xINpNt2d = i13;
                this.zYD7SXW6 = 0;
                this.vo5p9AUA = 0;
                int i14 = inputStream.read(bArr, i13, bArr.length - i13);
                int i15 = this.xINpNt2d;
                if (i14 > 0) {
                    i15 += i14;
                }
                this.vo5p9AUA = i15;
                return i14;
            }
        }
        int i16 = inputStream.read(bArr);
        if (i16 > 0) {
            this.zYD7SXW6 = -1;
            this.xINpNt2d = 0;
            this.vo5p9AUA = i16;
        }
        return i16;
    }

    public synchronized void ivfTYNl() {
        this.gmzPK = this.njNibPNp.length;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i10) {
        this.gmzPK = Math.max(this.gmzPK, i10);
        this.zYD7SXW6 = this.xINpNt2d;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    public synchronized void osx7Pl0E() {
        if (this.njNibPNp != null) {
            this.fdmP9GD.put(this.njNibPNp);
            this.njNibPNp = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        byte[] bArr = this.njNibPNp;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            throw dUI84();
        }
        if (this.xINpNt2d >= this.vo5p9AUA && eszJ2B0a(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.njNibPNp && (bArr = this.njNibPNp) == null) {
            throw dUI84();
        }
        int i10 = this.vo5p9AUA;
        int i11 = this.xINpNt2d;
        if (i10 - i11 <= 0) {
            return -1;
        }
        this.xINpNt2d = i11 + 1;
        return bArr[i11] & UByte.MAX_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        if (this.njNibPNp == null) {
            throw new IOException("Stream is closed");
        }
        int i10 = this.zYD7SXW6;
        if (-1 == i10) {
            throw new MY3jR("Mark has been invalidated, pos: " + this.xINpNt2d + " markLimit: " + this.gmzPK);
        }
        this.xINpNt2d = i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j10) {
        if (j10 < 1) {
            return 0L;
        }
        byte[] bArr = this.njNibPNp;
        if (bArr == null) {
            throw dUI84();
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            throw dUI84();
        }
        int i10 = this.vo5p9AUA;
        int i11 = this.xINpNt2d;
        if (i10 - i11 >= j10) {
            this.xINpNt2d = (int) (((long) i11) + j10);
            return j10;
        }
        long j11 = ((long) i10) - ((long) i11);
        this.xINpNt2d = i10;
        if (this.zYD7SXW6 == -1 || j10 > this.gmzPK) {
            long jSkip = inputStream.skip(j10 - j11);
            if (jSkip > 0) {
                this.zYD7SXW6 = -1;
            }
            return j11 + jSkip;
        }
        if (eszJ2B0a(inputStream, bArr) == -1) {
            return j11;
        }
        int i12 = this.vo5p9AUA;
        int i13 = this.xINpNt2d;
        if (i12 - i13 >= j10 - j11) {
            this.xINpNt2d = (int) ((((long) i13) + j10) - j11);
            return j10;
        }
        long j12 = (j11 + ((long) i12)) - ((long) i13);
        this.xINpNt2d = i12;
        return j12;
    }

    public IMpOqqn(InputStream inputStream, hw7y7j.AAnYcst aAnYcst, int i10) {
        super(inputStream);
        this.zYD7SXW6 = -1;
        this.fdmP9GD = aAnYcst;
        this.njNibPNp = (byte[]) aAnYcst.eLbhX59K(i10, byte[].class);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i10, int i11) {
        int i12;
        int i13;
        byte[] bArr2 = this.njNibPNp;
        if (bArr2 == null) {
            throw dUI84();
        }
        if (i11 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i14 = this.xINpNt2d;
            int i15 = this.vo5p9AUA;
            if (i14 < i15) {
                int i16 = i15 - i14 >= i11 ? i11 : i15 - i14;
                System.arraycopy(bArr2, i14, bArr, i10, i16);
                this.xINpNt2d += i16;
                if (i16 == i11 || inputStream.available() == 0) {
                    return i16;
                }
                i10 += i16;
                i12 = i11 - i16;
            } else {
                i12 = i11;
            }
            while (true) {
                if (this.zYD7SXW6 == -1 && i12 >= bArr2.length) {
                    i13 = inputStream.read(bArr, i10, i12);
                    if (i13 == -1) {
                        return i12 != i11 ? i11 - i12 : -1;
                    }
                } else {
                    if (eszJ2B0a(inputStream, bArr2) == -1) {
                        return i12 != i11 ? i11 - i12 : -1;
                    }
                    if (bArr2 != this.njNibPNp && (bArr2 = this.njNibPNp) == null) {
                        throw dUI84();
                    }
                    int i17 = this.vo5p9AUA;
                    int i18 = this.xINpNt2d;
                    i13 = i17 - i18 >= i12 ? i12 : i17 - i18;
                    System.arraycopy(bArr2, i18, bArr, i10, i13);
                    this.xINpNt2d += i13;
                }
                i12 -= i13;
                if (i12 == 0) {
                    return i11;
                }
                if (inputStream.available() == 0) {
                    return i11 - i12;
                }
                i10 += i13;
            }
        } else {
            throw dUI84();
        }
    }
}
