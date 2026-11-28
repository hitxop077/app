package org.bouncycastle.openpgp;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
public class Lx1jI implements EY5bX {
    public static final Date eLbhX59K = JQAVH.aXYSYCVY;
    public boolean aXYSYCVY = false;
    public p754yr.XbU7b eszJ2B0a;

    public final void aXYSYCVY(OutputStream outputStream, char c10, byte[] bArr, long j10) throws IOException {
        outputStream.write(c10);
        outputStream.write((byte) bArr.length);
        for (int i10 = 0; i10 != bArr.length; i10++) {
            outputStream.write(bArr[i10]);
        }
        long j11 = j10 / 1000;
        outputStream.write((byte) (j11 >> 24));
        outputStream.write((byte) (j11 >> 16));
        outputStream.write((byte) (j11 >> 8));
        outputStream.write((byte) j11);
    }

    @Override // org.bouncycastle.openpgp.EY5bX
    public void close() throws IOException {
        p754yr.XbU7b xbU7b = this.eszJ2B0a;
        if (xbU7b != null) {
            xbU7b.eszJ2B0a();
            this.eszJ2B0a.flush();
            this.eszJ2B0a = null;
        }
    }

    public OutputStream eszJ2B0a(OutputStream outputStream, char c10, String str, Date date, byte[] bArr) throws IOException {
        if (this.eszJ2B0a != null) {
            throw new IllegalStateException("generator already in open state");
        }
        this.eszJ2B0a = new p754yr.XbU7b(outputStream, 11, bArr);
        aXYSYCVY(this.eszJ2B0a, c10, wt.AXWzg4r.zPJpxWz(str), date.getTime());
        return new Qq2TyU2J(this.eszJ2B0a, this);
    }
}
