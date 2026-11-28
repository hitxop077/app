package Bt;

import java.io.IOException;
import java.io.InputStream;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class AAnYcst extends InputStream implements AutoCloseable {
    public int gmzPK;
    public byte[] njNibPNp;
    public int vo5p9AUA;
    public final Lx1jI zYD7SXW6;

    public AAnYcst(InputStream inputStream) {
        this(inputStream, p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE, null);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Lx1jI.eszJ2B0a(this.zYD7SXW6);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.gmzPK >= this.vo5p9AUA) {
            byte[] bArr = this.njNibPNp;
            int i10 = read(bArr, 0, bArr.length);
            this.vo5p9AUA = i10;
            this.gmzPK = 0;
            if (i10 == -1) {
                return -1;
            }
        }
        byte[] bArr2 = this.njNibPNp;
        int i11 = this.gmzPK;
        this.gmzPK = i11 + 1;
        return bArr2[i11] & UByte.MAX_VALUE;
    }

    public AAnYcst(InputStream inputStream, int i10, byte[] bArr) throws IOException {
        Lx1jI lx1jI = new Lx1jI();
        this.zYD7SXW6 = lx1jI;
        if (i10 <= 0) {
            throw new IllegalArgumentException("Bad buffer size:" + i10);
        }
        if (inputStream == null) {
            throw new IllegalArgumentException("source is null");
        }
        this.njNibPNp = new byte[i10];
        this.vo5p9AUA = 0;
        this.gmzPK = 0;
        try {
            Lx1jI.eLbhX59K(lx1jI, inputStream);
            if (bArr != null) {
                N1vNRFSd.rtsRj(lx1jI, bArr);
            }
        } catch (RFQ3AA8 e10) {
            throw new IOException("Brotli decoder initialization failed", e10);
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (i10 < 0) {
            throw new IllegalArgumentException("Bad offset: " + i10);
        }
        if (i11 >= 0) {
            int i12 = i10 + i11;
            if (i12 > bArr.length) {
                throw new IllegalArgumentException("Buffer overflow: " + i12 + " > " + bArr.length);
            }
            if (i11 == 0) {
                return 0;
            }
            int iMax = Math.max(this.vo5p9AUA - this.gmzPK, 0);
            if (iMax != 0) {
                iMax = Math.min(iMax, i11);
                System.arraycopy(this.njNibPNp, this.gmzPK, bArr, i10, iMax);
                this.gmzPK += iMax;
                i10 += iMax;
                i11 -= iMax;
                if (i11 == 0) {
                    return iMax;
                }
            }
            try {
                Lx1jI lx1jI = this.zYD7SXW6;
                lx1jI.wZvYQ = bArr;
                lx1jI.yiLiUsMh = i10;
                lx1jI.gOqrBax = i11;
                lx1jI.bzHsCEa = 0;
                N1vNRFSd.rjljd6i(lx1jI);
                int i13 = this.zYD7SXW6.bzHsCEa;
                if (i13 == 0) {
                    return -1;
                }
                return i13 + iMax;
            } catch (RFQ3AA8 e10) {
                throw new IOException("Brotli stream decoding failed", e10);
            }
        }
        throw new IllegalArgumentException("Bad length: " + i11);
    }
}
