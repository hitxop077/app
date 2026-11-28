package p211gr;

import java.io.IOException;
import kotlin.UByte;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MY3jR extends RkdvoZ implements ZKBAd {
    public static final UvR31Td vo5p9AUA = new C1387MY3jR(MY3jR.class, 30);
    public final char[] njNibPNp;

    /* JADX INFO: renamed from: gr.MY3jR$MY3jR, reason: collision with other inner class name */
    public static class C1387MY3jR extends UvR31Td {
        public C1387MY3jR(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p211gr.UvR31Td
        public RkdvoZ zDWsfFRp(BcXKTU bcXKTU) {
            return MY3jR.nyeBEo(bcXKTU.egsKh());
        }
    }

    public MY3jR(String str) {
        if (str == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        this.njNibPNp = str.toCharArray();
    }

    public static MY3jR nyeBEo(byte[] bArr) {
        return new Q5YIo(bArr);
    }

    public static MY3jR wtGiK9b(char[] cArr) {
        return new Q5YIo(cArr);
    }

    @Override // p211gr.RkdvoZ
    public final boolean dUI84() {
        return false;
    }

    @Override // p211gr.ZKBAd
    public final String getString() {
        return new String(this.njNibPNp);
    }

    @Override // p211gr.RkdvoZ, p211gr.O5Z56VT6
    public final int hashCode() {
        return wt.MY3jR.ceTXybVl(this.njNibPNp);
    }

    @Override // p211gr.RkdvoZ
    public final void ivfTYNl(H8UuVVi h8UuVVi, boolean z10) throws IOException {
        int length = this.njNibPNp.length;
        h8UuVVi.rtsRj(z10, 30);
        h8UuVVi.qLLw0g(length * 2);
        byte[] bArr = new byte[8];
        int i10 = length & (-4);
        int i11 = 0;
        while (i11 < i10) {
            char[] cArr = this.njNibPNp;
            char c10 = cArr[i11];
            char c11 = cArr[i11 + 1];
            char c12 = cArr[i11 + 2];
            char c13 = cArr[i11 + 3];
            i11 += 4;
            bArr[0] = (byte) (c10 >> '\b');
            bArr[1] = (byte) c10;
            bArr[2] = (byte) (c11 >> '\b');
            bArr[3] = (byte) c11;
            bArr[4] = (byte) (c12 >> '\b');
            bArr[5] = (byte) c12;
            bArr[6] = (byte) (c13 >> '\b');
            bArr[7] = (byte) c13;
            h8UuVVi.zPJpxWz(bArr, 0, 8);
        }
        if (i11 < length) {
            int i12 = 0;
            do {
                char c14 = this.njNibPNp[i11];
                i11++;
                int i13 = i12 + 1;
                bArr[i12] = (byte) (c14 >> '\b');
                i12 += 2;
                bArr[i13] = (byte) c14;
            } while (i11 < length);
            h8UuVVi.zPJpxWz(bArr, 0, i12);
        }
    }

    @Override // p211gr.RkdvoZ
    public final int q1ORKN(boolean z10) {
        return H8UuVVi.dUI84(z10, this.njNibPNp.length * 2);
    }

    public String toString() {
        return getString();
    }

    @Override // p211gr.RkdvoZ
    public final boolean zDWsfFRp(RkdvoZ rkdvoZ) {
        if (rkdvoZ instanceof MY3jR) {
            return wt.MY3jR.zDWsfFRp(this.njNibPNp, ((MY3jR) rkdvoZ).njNibPNp);
        }
        return false;
    }

    public MY3jR(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        int length = bArr.length;
        if ((length & 1) != 0) {
            throw new IllegalArgumentException("malformed BMPString encoding encountered");
        }
        int i10 = length / 2;
        char[] cArr = new char[i10];
        for (int i11 = 0; i11 != i10; i11++) {
            int i12 = i11 * 2;
            cArr[i11] = (char) ((bArr[i12 + 1] & UByte.MAX_VALUE) | (bArr[i12] << 8));
        }
        this.njNibPNp = cArr;
    }

    public MY3jR(char[] cArr) {
        if (cArr == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        this.njNibPNp = cArr;
    }
}
