package p754yr;

import java.io.IOException;
import java.io.OutputStream;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class XbU7b extends OutputStream implements AutoCloseable {
    public int gmzPK;
    public OutputStream njNibPNp;
    public byte[] vo5p9AUA;
    public int xINpNt2d;
    public int zYD7SXW6;

    public XbU7b(OutputStream outputStream) {
        this.njNibPNp = outputStream;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        eszJ2B0a();
        this.njNibPNp.flush();
        this.njNibPNp.close();
    }

    public final void dUI84(long j10) throws IOException {
        if (j10 >= 192) {
            if (j10 <= 8383) {
                j10 -= 192;
                this.njNibPNp.write((byte) (((j10 >> 8) & 255) + 192));
            } else {
                this.njNibPNp.write(255);
                this.njNibPNp.write((byte) (j10 >> 24));
                this.njNibPNp.write((byte) (j10 >> 16));
                this.njNibPNp.write((byte) (j10 >> 8));
            }
        }
        this.njNibPNp.write((byte) j10);
    }

    public void eszJ2B0a() throws IOException {
        if (this.vo5p9AUA != null) {
            ivfTYNl(true);
            MY3jR.mK94T(this.vo5p9AUA, (byte) 0);
            this.vo5p9AUA = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.njNibPNp.flush();
    }

    public final void ivfTYNl(boolean z10) throws IOException {
        if (z10) {
            dUI84(this.xINpNt2d);
            this.njNibPNp.write(this.vo5p9AUA, 0, this.xINpNt2d);
        } else {
            this.njNibPNp.write(this.zYD7SXW6 | 224);
            this.njNibPNp.write(this.vo5p9AUA, 0, this.gmzPK);
        }
        this.xINpNt2d = 0;
    }

    public void oZ7qYn(N1vNRFSd n1vNRFSd) {
        n1vNRFSd.eszJ2B0a(this);
    }

    public final void osx7Pl0E(int i10, boolean z10, boolean z11, long j10) throws IOException {
        if (this.vo5p9AUA != null) {
            ivfTYNl(true);
            this.vo5p9AUA = null;
        }
        if (!z10) {
            write(i10 | 192);
            if (z11) {
                this.xINpNt2d = 0;
                return;
            } else {
                dUI84(j10);
                return;
            }
        }
        int i11 = i10 << 2;
        int i12 = i11 | 128;
        if (z11) {
            write(i11 | 131);
            return;
        }
        if (j10 <= 255) {
            write(i12);
            write((byte) j10);
        } else if (j10 <= 65535) {
            write(i11 | 129);
            write((byte) (j10 >> 8));
            write((byte) j10);
        } else {
            write(i11 | 130);
            write((byte) (j10 >> 24));
            write((byte) (j10 >> 16));
            write((byte) (j10 >> 8));
            write((byte) j10);
        }
    }

    public final void q1ORKN(byte[] bArr, int i10, int i11) throws IOException {
        if (this.xINpNt2d == this.gmzPK) {
            ivfTYNl(false);
        }
        int i12 = this.gmzPK;
        int i13 = this.xINpNt2d;
        if (i11 <= i12 - i13) {
            System.arraycopy(bArr, i10, this.vo5p9AUA, i13, i11);
        } else {
            System.arraycopy(bArr, i10, this.vo5p9AUA, i13, i12 - i13);
            int i14 = this.gmzPK;
            int i15 = this.xINpNt2d;
            int i16 = i10 + (i14 - i15);
            int i17 = i14 - i15;
            while (true) {
                i11 -= i17;
                ivfTYNl(false);
                int i18 = this.gmzPK;
                if (i11 <= i18) {
                    break;
                }
                System.arraycopy(bArr, i16, this.vo5p9AUA, 0, i18);
                i17 = this.gmzPK;
                i16 += i17;
            }
            System.arraycopy(bArr, i16, this.vo5p9AUA, 0, i11);
        }
        this.xINpNt2d += i11;
    }

    public final void qLLw0g(byte b10) throws IOException {
        if (this.xINpNt2d == this.gmzPK) {
            ivfTYNl(false);
        }
        byte[] bArr = this.vo5p9AUA;
        int i10 = this.xINpNt2d;
        this.xINpNt2d = i10 + 1;
        bArr[i10] = b10;
    }

    public void rjljd6i(int i10, byte[] bArr, boolean z10) {
        osx7Pl0E(i10, z10, false, bArr.length);
        write(bArr);
    }

    @Override // java.io.OutputStream
    public void write(int i10) {
        if (this.vo5p9AUA != null) {
            qLLw0g((byte) i10);
        } else {
            this.njNibPNp.write(i10);
        }
    }

    public void zPJpxWz(HicDZW hicDZW) {
        hicDZW.eszJ2B0a(this);
    }

    public XbU7b(OutputStream outputStream, int i10) throws IOException {
        this.njNibPNp = outputStream;
        osx7Pl0E(i10, true, true, 0L);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        if (this.vo5p9AUA != null) {
            q1ORKN(bArr, i10, i11);
        } else {
            this.njNibPNp.write(bArr, i10, i11);
        }
    }

    public XbU7b(OutputStream outputStream, int i10, long j10) throws IOException {
        this.njNibPNp = outputStream;
        osx7Pl0E(i10, false, false, j10);
    }

    public XbU7b(OutputStream outputStream, int i10, long j10, boolean z10) throws IOException {
        this.njNibPNp = outputStream;
        if (j10 <= 4294967295L) {
            osx7Pl0E(i10, z10, false, j10);
            return;
        }
        osx7Pl0E(i10, false, true, 0L);
        this.gmzPK = 65536;
        this.vo5p9AUA = new byte[65536];
        this.zYD7SXW6 = 16;
        this.xINpNt2d = 0;
    }

    public XbU7b(OutputStream outputStream, int i10, byte[] bArr) throws IOException {
        this.njNibPNp = outputStream;
        osx7Pl0E(i10, false, true, 0L);
        this.vo5p9AUA = bArr;
        int length = bArr.length;
        this.zYD7SXW6 = 0;
        while (length != 1) {
            length >>>= 1;
            this.zYD7SXW6++;
        }
        int i11 = this.zYD7SXW6;
        if (i11 > 30) {
            throw new IOException("Buffer cannot be greater than 2^30 in length.");
        }
        this.gmzPK = 1 << i11;
        this.xINpNt2d = 0;
    }
}
