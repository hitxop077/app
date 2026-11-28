package p211gr;

import java.io.IOException;
import java.io.OutputStream;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;

/* JADX INFO: loaded from: classes5.dex */
public class H8UuVVi {
    public OutputStream eszJ2B0a;

    public H8UuVVi(OutputStream outputStream) {
        this.eszJ2B0a = outputStream;
    }

    public static H8UuVVi aXYSYCVY(OutputStream outputStream, String str) {
        if (str.equals(ASN1Encoding.DER)) {
            return new Wg91SLQ(outputStream);
        }
        return str.equals(ASN1Encoding.DL) ? new FtzTzIH2(outputStream) : new H8UuVVi(outputStream);
    }

    public static int dUI84(boolean z10, int i10) {
        return (z10 ? 1 : 0) + osx7Pl0E(i10) + i10;
    }

    public static H8UuVVi eszJ2B0a(OutputStream outputStream) {
        return new H8UuVVi(outputStream);
    }

    public static int oZ7qYn(int i10) {
        if (i10 < 31) {
            return 1;
        }
        int i11 = 2;
        while (true) {
            i10 >>>= 7;
            if (i10 == 0) {
                return i11;
            }
            i11++;
        }
    }

    public static int osx7Pl0E(int i10) {
        if (i10 < 128) {
            return 1;
        }
        int i11 = 2;
        while (true) {
            i10 >>>= 8;
            if (i10 == 0) {
                return i11;
            }
            i11++;
        }
    }

    public final void bsO5Vo(RkdvoZ rkdvoZ) throws IOException {
        if (rkdvoZ == null) {
            throw new IOException("null object detected");
        }
        sMxPLer(rkdvoZ, true);
        eLbhX59K();
    }

    public void c1pvtY(RkdvoZ[] rkdvoZArr) {
        for (RkdvoZ rkdvoZ : rkdvoZArr) {
            rkdvoZ.ivfTYNl(this, true);
        }
    }

    public FtzTzIH2 ivfTYNl() {
        return new FtzTzIH2(this.eszJ2B0a);
    }

    public final void jAM6dcNA(boolean z10, int i10, XbU7b[] xbU7bArr) throws IOException {
        rtsRj(z10, i10);
        rjljd6i(128);
        q1ORKN(xbU7bArr);
        rjljd6i(0);
        rjljd6i(0);
    }

    public final void mTWLV(boolean z10, int i10, byte[] bArr, int i11, int i12) {
        rtsRj(z10, i10);
        qLLw0g(i12);
        zPJpxWz(bArr, i11, i12);
    }

    public final void n84TFkA9(XbU7b xbU7b) throws IOException {
        if (xbU7b == null) {
            throw new IOException("null object detected");
        }
        sMxPLer(xbU7b.toASN1Primitive(), true);
        eLbhX59K();
    }

    public final void oyaOvpOs(boolean z10, int i10, int i11) throws IOException {
        if (z10) {
            if (i11 < 31) {
                rjljd6i(i10 | i11);
                return;
            }
            byte[] bArr = new byte[6];
            int i12 = 5;
            bArr[5] = (byte) (i11 & 127);
            while (i11 > 127) {
                i11 >>>= 7;
                i12--;
                bArr[i12] = (byte) ((i11 & 127) | 128);
            }
            int i13 = i12 - 1;
            bArr[i13] = (byte) (31 | i10);
            zPJpxWz(bArr, i13, 6 - i13);
        }
    }

    public void q1ORKN(XbU7b[] xbU7bArr) {
        for (XbU7b xbU7b : xbU7bArr) {
            xbU7b.toASN1Primitive().ivfTYNl(this, true);
        }
    }

    public final void qLLw0g(int i10) throws IOException {
        if (i10 < 128) {
            rjljd6i(i10);
            return;
        }
        int i11 = 5;
        byte[] bArr = new byte[5];
        while (true) {
            int i12 = i11 - 1;
            bArr[i12] = (byte) i10;
            i10 >>>= 8;
            if (i10 == 0) {
                int i13 = i11 - 2;
                bArr[i13] = (byte) ((5 - i12) | 128);
                zPJpxWz(bArr, i13, 6 - i12);
                return;
            }
            i11 = i12;
        }
    }

    public final void rJCQt16(boolean z10, int i10, byte[] bArr, int i11, int i12, byte b10) throws IOException {
        rtsRj(z10, i10);
        qLLw0g(i12 + 1);
        zPJpxWz(bArr, i11, i12);
        rjljd6i(b10);
    }

    public final void rjljd6i(int i10) throws IOException {
        this.eszJ2B0a.write(i10);
    }

    public final void rtsRj(boolean z10, int i10) throws IOException {
        if (z10) {
            rjljd6i(i10);
        }
    }

    public void sMxPLer(RkdvoZ rkdvoZ, boolean z10) {
        rkdvoZ.ivfTYNl(this, z10);
    }

    public final void uTIfLNK0(boolean z10, int i10, byte b10) throws IOException {
        rtsRj(z10, i10);
        qLLw0g(1);
        rjljd6i(b10);
    }

    public final void uYRSwDm(boolean z10, int i10, byte b10, byte[] bArr, int i11, int i12) throws IOException {
        rtsRj(z10, i10);
        qLLw0g(i12 + 1);
        rjljd6i(b10);
        zPJpxWz(bArr, i11, i12);
    }

    public final void yxejkub(boolean z10, int i10, byte[] bArr) {
        rtsRj(z10, i10);
        qLLw0g(bArr.length);
        zPJpxWz(bArr, 0, bArr.length);
    }

    public Wg91SLQ zDWsfFRp() {
        return new Wg91SLQ(this.eszJ2B0a);
    }

    public final void zPJpxWz(byte[] bArr, int i10, int i11) throws IOException {
        this.eszJ2B0a.write(bArr, i10, i11);
    }

    public void eLbhX59K() {
    }
}
