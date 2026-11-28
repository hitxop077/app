package p397ms;

import Ir.XbU7b;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import kotlin.UByte;
import kotlin.io.ConstantsKt;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR extends FilterInputStream implements AutoCloseable {
    public int fdmP9GD;
    public boolean gmzPK;
    public final Cipher njNibPNp;
    public final byte[] vo5p9AUA;
    public int xINpNt2d;
    public byte[] zYD7SXW6;

    public MY3jR(InputStream inputStream, Cipher cipher) {
        super(inputStream);
        this.vo5p9AUA = new byte[ConstantsKt.MINIMUM_BLOCK_SIZE];
        this.gmzPK = false;
        this.njNibPNp = cipher;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        return this.xINpNt2d - this.fdmP9GD;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws XbU7b {
        try {
            ((FilterInputStream) this).in.close();
            if (!this.gmzPK) {
                eszJ2B0a();
            }
            this.fdmP9GD = 0;
            this.xINpNt2d = 0;
        } catch (Throwable th2) {
            if (!this.gmzPK) {
                eszJ2B0a();
            }
            throw th2;
        }
    }

    public final byte[] eszJ2B0a() throws XbU7b {
        try {
            if (this.gmzPK) {
                return null;
            }
            this.gmzPK = true;
            return this.njNibPNp.doFinal();
        } catch (GeneralSecurityException e10) {
            throw new XbU7b("Error finalising cipher", e10);
        }
    }

    public final int ivfTYNl() throws IOException {
        if (this.gmzPK) {
            return -1;
        }
        this.fdmP9GD = 0;
        this.xINpNt2d = 0;
        while (true) {
            int i10 = this.xINpNt2d;
            if (i10 != 0) {
                return i10;
            }
            int i11 = ((FilterInputStream) this).in.read(this.vo5p9AUA);
            if (i11 == -1) {
                byte[] bArrEszJ2B0a = eszJ2B0a();
                this.zYD7SXW6 = bArrEszJ2B0a;
                if (bArrEszJ2B0a == null || bArrEszJ2B0a.length == 0) {
                    return -1;
                }
                int length = bArrEszJ2B0a.length;
                this.xINpNt2d = length;
                return length;
            }
            byte[] bArrUpdate = this.njNibPNp.update(this.vo5p9AUA, 0, i11);
            this.zYD7SXW6 = bArrUpdate;
            if (bArrUpdate != null) {
                this.xINpNt2d = bArrUpdate.length;
            }
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        if (this.fdmP9GD >= this.xINpNt2d && ivfTYNl() < 0) {
            return -1;
        }
        byte[] bArr = this.zYD7SXW6;
        int i10 = this.fdmP9GD;
        this.fdmP9GD = i10 + 1;
        return bArr[i10] & UByte.MAX_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j10) {
        if (j10 <= 0) {
            return 0L;
        }
        int iMin = (int) Math.min(j10, available());
        this.fdmP9GD += iMin;
        return iMin;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        if (this.fdmP9GD >= this.xINpNt2d && ivfTYNl() < 0) {
            return -1;
        }
        int iMin = Math.min(i11, available());
        System.arraycopy(this.zYD7SXW6, this.fdmP9GD, bArr, i10, iMin);
        this.fdmP9GD += iMin;
        return iMin;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i10) {
    }
}
