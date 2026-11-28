package etnl0dm4;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RFQ3AA8 implements Closeable, AutoCloseable {
    public byte[] gmzPK;
    public final InputStream njNibPNp;
    public final Charset vo5p9AUA;
    public int xINpNt2d;
    public int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends ByteArrayOutputStream {
        public MY3jR(int i10) {
            super(i10);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i10 = ((ByteArrayOutputStream) this).count;
            if (i10 > 0 && ((ByteArrayOutputStream) this).buf[i10 - 1] == 13) {
                i10--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i10, RFQ3AA8.this.vo5p9AUA.name());
            } catch (UnsupportedEncodingException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    public RFQ3AA8(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.njNibPNp) {
            try {
                if (this.gmzPK != null) {
                    this.gmzPK = null;
                    this.njNibPNp.close();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002f  */
    public String dUI84() {
        int i10;
        byte[] bArr;
        int i11;
        synchronized (this.njNibPNp) {
            try {
                if (this.gmzPK == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.zYD7SXW6 >= this.xINpNt2d) {
                    ivfTYNl();
                }
                for (int i12 = this.zYD7SXW6; i12 != this.xINpNt2d; i12++) {
                    byte[] bArr2 = this.gmzPK;
                    if (bArr2[i12] == 10) {
                        int i13 = this.zYD7SXW6;
                        if (i12 != i13) {
                            i11 = i12 - 1;
                            if (bArr2[i11] != 13) {
                                i11 = i12;
                            }
                        } else {
                            i11 = i12;
                        }
                        String str = new String(bArr2, i13, i11 - i13, this.vo5p9AUA.name());
                        this.zYD7SXW6 = i12 + 1;
                        return str;
                    }
                }
                MY3jR mY3jR = new MY3jR((this.xINpNt2d - this.zYD7SXW6) + 80);
                loop1: while (true) {
                    byte[] bArr3 = this.gmzPK;
                    int i14 = this.zYD7SXW6;
                    mY3jR.write(bArr3, i14, this.xINpNt2d - i14);
                    this.xINpNt2d = -1;
                    ivfTYNl();
                    i10 = this.zYD7SXW6;
                    while (i10 != this.xINpNt2d) {
                        bArr = this.gmzPK;
                        if (bArr[i10] == 10) {
                            break loop1;
                        }
                        i10++;
                    }
                }
                int i15 = this.zYD7SXW6;
                if (i10 != i15) {
                    mY3jR.write(bArr, i15, i10 - i15);
                }
                this.zYD7SXW6 = i10 + 1;
                return mY3jR.toString();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void ivfTYNl() throws IOException {
        InputStream inputStream = this.njNibPNp;
        byte[] bArr = this.gmzPK;
        int i10 = inputStream.read(bArr, 0, bArr.length);
        if (i10 == -1) {
            throw new EOFException();
        }
        this.zYD7SXW6 = 0;
        this.xINpNt2d = i10;
    }

    public boolean osx7Pl0E() {
        return this.xINpNt2d == -1;
    }

    public RFQ3AA8(InputStream inputStream, int i10, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(LNd998w.eszJ2B0a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.njNibPNp = inputStream;
        this.vo5p9AUA = charset;
        this.gmzPK = new byte[i10];
    }
}
