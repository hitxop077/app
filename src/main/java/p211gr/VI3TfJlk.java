package p211gr;

import java.math.BigInteger;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import wt.U080F;

/* JADX INFO: loaded from: classes5.dex */
public class VI3TfJlk extends RkdvoZ {
    public static final UvR31Td gmzPK = new MY3jR(VI3TfJlk.class, 2);
    public final byte[] njNibPNp;
    public final int vo5p9AUA;

    public static class MY3jR extends UvR31Td {
        public MY3jR(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p211gr.UvR31Td
        public RkdvoZ zDWsfFRp(BcXKTU bcXKTU) {
            return VI3TfJlk.nyeBEo(bcXKTU.egsKh());
        }
    }

    public VI3TfJlk(long j10) {
        this.njNibPNp = BigInteger.valueOf(j10).toByteArray();
        this.vo5p9AUA = 0;
    }

    public static boolean fIz14cTt(byte[] bArr) {
        int length = bArr.length;
        if (length != 0) {
            return (length == 1 || bArr[0] != (bArr[1] >> 7) || U080F.zDWsfFRp("org.bouncycastle.asn1.allow_unsafe_integer")) ? false : true;
        }
        return true;
    }

    public static VI3TfJlk fk0tr(Object obj) {
        if (obj == null || (obj instanceof VI3TfJlk)) {
            return (VI3TfJlk) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (VI3TfJlk) gmzPK.aXYSYCVY((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    public static VI3TfJlk nyeBEo(byte[] bArr) {
        return new VI3TfJlk(bArr, false);
    }

    public static long sVizei(byte[] bArr, int i10, int i11) {
        int length = bArr.length;
        int iMax = Math.max(i10, length - 8);
        long j10 = i11 & bArr[iMax];
        while (true) {
            iMax++;
            if (iMax >= length) {
                return j10;
            }
            j10 = (j10 << 8) | ((long) (bArr[iMax] & UByte.MAX_VALUE));
        }
    }

    public static VI3TfJlk wtGiK9b(AfGFIA afGFIA, boolean z10) {
        return (VI3TfJlk) gmzPK.ivfTYNl(afGFIA, z10);
    }

    public static int ydGaB1bU(byte[] bArr, int i10, int i11) {
        int length = bArr.length;
        int iMax = Math.max(i10, length - 4);
        int i12 = i11 & bArr[iMax];
        while (true) {
            iMax++;
            if (iMax >= length) {
                return i12;
            }
            i12 = (i12 << 8) | (bArr[iMax] & 255);
        }
    }

    public static int yiLiUsMh(byte[] bArr) {
        int length = bArr.length - 1;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            if (bArr[i10] != (bArr[i11] >> 7)) {
                break;
            }
            i10 = i11;
        }
        return i10;
    }

    public int aNB31q() {
        byte[] bArr = this.njNibPNp;
        int length = bArr.length;
        int i10 = this.vo5p9AUA;
        if (length - i10 <= 4) {
            return ydGaB1bU(bArr, i10, -1);
        }
        throw new ArithmeticException("ASN.1 Integer out of int range");
    }

    public BigInteger ceTXybVl() {
        return new BigInteger(this.njNibPNp);
    }

    public boolean d3penA(int i10) {
        byte[] bArr = this.njNibPNp;
        int length = bArr.length;
        int i11 = this.vo5p9AUA;
        return length - i11 <= 4 && ydGaB1bU(bArr, i11, -1) == i10;
    }

    @Override // p211gr.RkdvoZ
    public boolean dUI84() {
        return false;
    }

    public BigInteger egsKh() {
        return new BigInteger(1, this.njNibPNp);
    }

    public long hOK23P5() {
        byte[] bArr = this.njNibPNp;
        int length = bArr.length;
        int i10 = this.vo5p9AUA;
        if (length - i10 <= 8) {
            return sVizei(bArr, i10, -1);
        }
        throw new ArithmeticException("ASN.1 Integer out of long range");
    }

    @Override // p211gr.RkdvoZ, p211gr.O5Z56VT6
    public int hashCode() {
        return wt.MY3jR.z3luKc(this.njNibPNp);
    }

    @Override // p211gr.RkdvoZ
    public void ivfTYNl(H8UuVVi h8UuVVi, boolean z10) {
        h8UuVVi.yxejkub(z10, 2, this.njNibPNp);
    }

    public boolean myMyVU(BigInteger bigInteger) {
        return bigInteger != null && ydGaB1bU(this.njNibPNp, this.vo5p9AUA, -1) == bigInteger.intValue() && ceTXybVl().equals(bigInteger);
    }

    @Override // p211gr.RkdvoZ
    public int q1ORKN(boolean z10) {
        return H8UuVVi.dUI84(z10, this.njNibPNp.length);
    }

    public int sgXstV() {
        byte[] bArr = this.njNibPNp;
        int length = bArr.length;
        int i10 = this.vo5p9AUA;
        int i11 = length - i10;
        if (i11 > 4 || (i11 == 4 && (bArr[i10] & ByteCompanionObject.MIN_VALUE) != 0)) {
            throw new ArithmeticException("ASN.1 Integer out of positive int range");
        }
        return ydGaB1bU(bArr, i10, 255);
    }

    public String toString() {
        return ceTXybVl().toString();
    }

    @Override // p211gr.RkdvoZ
    public boolean zDWsfFRp(RkdvoZ rkdvoZ) {
        if (rkdvoZ instanceof VI3TfJlk) {
            return wt.MY3jR.eLbhX59K(this.njNibPNp, ((VI3TfJlk) rkdvoZ).njNibPNp);
        }
        return false;
    }

    public VI3TfJlk(BigInteger bigInteger) {
        this.njNibPNp = bigInteger.toByteArray();
        this.vo5p9AUA = 0;
    }

    public VI3TfJlk(byte[] bArr, boolean z10) {
        if (fIz14cTt(bArr)) {
            throw new IllegalArgumentException("malformed integer");
        }
        this.njNibPNp = z10 ? wt.MY3jR.oZ7qYn(bArr) : bArr;
        this.vo5p9AUA = yiLiUsMh(bArr);
    }
}
