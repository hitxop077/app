package Ir;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.crypto.BgOcqi;
import org.bouncycastle.crypto.PGzD6265;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 extends FilterOutputStream implements AutoCloseable {
    public Kr.MY3jR gmzPK;
    public org.bouncycastle.crypto.W7Cnq5 njNibPNp;
    public BgOcqi vo5p9AUA;
    public byte[] xINpNt2d;
    public final byte[] zYD7SXW6;

    public RFQ3AA8(OutputStream outputStream, org.bouncycastle.crypto.W7Cnq5 w7Cnq5) {
        super(outputStream);
        this.zYD7SXW6 = new byte[1];
        this.njNibPNp = w7Cnq5;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        IOException mY3jR;
        IOException iOException;
        eszJ2B0a(0, true);
        try {
            org.bouncycastle.crypto.W7Cnq5 w7Cnq5 = this.njNibPNp;
            if (w7Cnq5 != null) {
                int iEszJ2B0a = w7Cnq5.eszJ2B0a(this.xINpNt2d, 0);
                if (iEszJ2B0a != 0) {
                    ((FilterOutputStream) this).out.write(this.xINpNt2d, 0, iEszJ2B0a);
                }
            } else {
                Kr.MY3jR mY3jR2 = this.gmzPK;
                if (mY3jR2 != null) {
                    int iDoFinal = mY3jR2.doFinal(this.xINpNt2d, 0);
                    if (iDoFinal != 0) {
                        ((FilterOutputStream) this).out.write(this.xINpNt2d, 0, iDoFinal);
                    }
                } else {
                    BgOcqi bgOcqi = this.vo5p9AUA;
                    if (bgOcqi != null) {
                        bgOcqi.reset();
                    }
                }
            }
            iOException = null;
        } catch (PGzD6265 e10) {
            mY3jR = new XbU7b("Error finalising cipher data", e10);
            iOException = mY3jR;
        } catch (Exception e11) {
            mY3jR = new MY3jR("Error closing stream: ", e11);
            iOException = mY3jR;
        }
        try {
            flush();
            ((FilterOutputStream) this).out.close();
        } catch (IOException e12) {
            if (iOException == null) {
                iOException = e12;
            }
        }
        if (iOException != null) {
            throw iOException;
        }
    }

    public final void eszJ2B0a(int i10, boolean z10) {
        if (z10) {
            org.bouncycastle.crypto.W7Cnq5 w7Cnq5 = this.njNibPNp;
            if (w7Cnq5 != null) {
                i10 = w7Cnq5.eLbhX59K(i10);
            } else {
                Kr.MY3jR mY3jR = this.gmzPK;
                if (mY3jR != null) {
                    i10 = mY3jR.getOutputSize(i10);
                }
            }
        } else {
            org.bouncycastle.crypto.W7Cnq5 w7Cnq6 = this.njNibPNp;
            if (w7Cnq6 != null) {
                i10 = w7Cnq6.ivfTYNl(i10);
            } else {
                Kr.MY3jR mY3jR2 = this.gmzPK;
                if (mY3jR2 != null) {
                    i10 = mY3jR2.getUpdateOutputSize(i10);
                }
            }
        }
        byte[] bArr = this.xINpNt2d;
        if (bArr == null || bArr.length < i10) {
            this.xINpNt2d = new byte[i10];
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        ((FilterOutputStream) this).out.flush();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i10) throws IOException {
        byte[] bArr = this.zYD7SXW6;
        byte b10 = (byte) i10;
        bArr[0] = b10;
        BgOcqi bgOcqi = this.vo5p9AUA;
        if (bgOcqi != null) {
            ((FilterOutputStream) this).out.write(bgOcqi.ivfTYNl(b10));
        } else {
            write(bArr, 0, 1);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        eszJ2B0a(i11, false);
        org.bouncycastle.crypto.W7Cnq5 w7Cnq5 = this.njNibPNp;
        if (w7Cnq5 != null) {
            int iOZ7qYn = w7Cnq5.oZ7qYn(bArr, i10, i11, this.xINpNt2d, 0);
            if (iOZ7qYn != 0) {
                ((FilterOutputStream) this).out.write(this.xINpNt2d, 0, iOZ7qYn);
                return;
            }
            return;
        }
        Kr.MY3jR mY3jR = this.gmzPK;
        if (mY3jR == null) {
            this.vo5p9AUA.processBytes(bArr, i10, i11, this.xINpNt2d, 0);
            ((FilterOutputStream) this).out.write(this.xINpNt2d, 0, i11);
        } else {
            int iProcessBytes = mY3jR.processBytes(bArr, i10, i11, this.xINpNt2d, 0);
            if (iProcessBytes != 0) {
                ((FilterOutputStream) this).out.write(this.xINpNt2d, 0, iProcessBytes);
            }
        }
    }
}
