package p211gr;

/* JADX INFO: loaded from: classes5.dex */
public abstract class QChIE25g extends RkdvoZ implements ZKBAd {
    public final byte[] njNibPNp;
    public static final UvR31Td vo5p9AUA = new MY3jR(QChIE25g.class, 28);
    public static final char[] gmzPK = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static class MY3jR extends UvR31Td {
        public MY3jR(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p211gr.UvR31Td
        public RkdvoZ zDWsfFRp(BcXKTU bcXKTU) {
            return QChIE25g.nyeBEo(bcXKTU.egsKh());
        }
    }

    public QChIE25g(byte[] bArr, boolean z10) {
        this.njNibPNp = z10 ? wt.MY3jR.oZ7qYn(bArr) : bArr;
    }

    public static void fk0tr(StringBuffer stringBuffer, int i10) {
        int i11;
        if (i10 < 128) {
            wtGiK9b(stringBuffer, i10);
            return;
        }
        byte[] bArr = new byte[5];
        int i12 = 5;
        while (true) {
            i11 = i12 - 1;
            bArr[i11] = (byte) i10;
            i10 >>>= 8;
            if (i10 == 0) {
                break;
            } else {
                i12 = i11;
            }
        }
        int i13 = i12 - 2;
        bArr[i13] = (byte) ((5 - i11) | 128);
        while (true) {
            int i14 = i13 + 1;
            wtGiK9b(stringBuffer, bArr[i13]);
            if (i14 >= 5) {
                return;
            } else {
                i13 = i14;
            }
        }
    }

    public static QChIE25g nyeBEo(byte[] bArr) {
        return new LzHtV(bArr, false);
    }

    public static void wtGiK9b(StringBuffer stringBuffer, int i10) {
        char[] cArr = gmzPK;
        stringBuffer.append(cArr[(i10 >>> 4) & 15]);
        stringBuffer.append(cArr[i10 & 15]);
    }

    @Override // p211gr.RkdvoZ
    public final boolean dUI84() {
        return false;
    }

    @Override // p211gr.ZKBAd
    public final String getString() {
        int length = this.njNibPNp.length;
        StringBuffer stringBuffer = new StringBuffer(((H8UuVVi.osx7Pl0E(length) + length) * 2) + 3);
        stringBuffer.append("#1C");
        fk0tr(stringBuffer, length);
        for (int i10 = 0; i10 < length; i10++) {
            wtGiK9b(stringBuffer, this.njNibPNp[i10]);
        }
        return stringBuffer.toString();
    }

    @Override // p211gr.RkdvoZ, p211gr.O5Z56VT6
    public final int hashCode() {
        return wt.MY3jR.z3luKc(this.njNibPNp);
    }

    @Override // p211gr.RkdvoZ
    public final void ivfTYNl(H8UuVVi h8UuVVi, boolean z10) {
        h8UuVVi.yxejkub(z10, 28, this.njNibPNp);
    }

    @Override // p211gr.RkdvoZ
    public final int q1ORKN(boolean z10) {
        return H8UuVVi.dUI84(z10, this.njNibPNp.length);
    }

    public String toString() {
        return getString();
    }

    @Override // p211gr.RkdvoZ
    public final boolean zDWsfFRp(RkdvoZ rkdvoZ) {
        if (rkdvoZ instanceof QChIE25g) {
            return wt.MY3jR.eLbhX59K(this.njNibPNp, ((QChIE25g) rkdvoZ).njNibPNp);
        }
        return false;
    }
}
