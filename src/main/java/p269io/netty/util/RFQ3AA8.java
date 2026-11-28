package p269io.netty.util;

import kotlin.UByte;
import p269io.netty.util.internal.Lx1jI;
import p269io.netty.util.internal.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 implements CharSequence, Comparable {
    public final int gmzPK;
    public final byte[] njNibPNp;
    public final int vo5p9AUA;
    public String xINpNt2d;
    public int zYD7SXW6;
    public static final RFQ3AA8 fdmP9GD = qLLw0g("");
    public static final VVpVRy vskcqLTQ = new MY3jR();
    public static final VVpVRy pz7TsV = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements VVpVRy {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements VVpVRy {
    }

    public RFQ3AA8(byte[] bArr, int i10, int i11, boolean z10) {
        if (z10) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            this.njNibPNp = bArr2;
            this.vo5p9AUA = 0;
        } else {
            if (Lx1jI.aXYSYCVY(i10, i11, bArr.length)) {
                throw new IndexOutOfBoundsException("expected: 0 <= start(" + i10 + ") <= start + length(" + i11 + ") <= value.length(" + bArr.length + ')');
            }
            this.njNibPNp = bArr;
            this.vo5p9AUA = i10;
        }
        this.gmzPK = i11;
    }

    public static char dUI84(byte b10) {
        return (char) (b10 & UByte.MAX_VALUE);
    }

    public static char eImdmIyv(char c10) {
        return oyaOvpOs(c10) ? (char) (c10 + ' ') : c10;
    }

    public static boolean oyaOvpOs(char c10) {
        return c10 >= 'A' && c10 <= 'Z';
    }

    public static RFQ3AA8 qLLw0g(String str) {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(str);
        rfq3aa8.xINpNt2d = str;
        return rfq3aa8;
    }

    public static boolean rJCQt16(char c10, char c11) {
        return c10 == c11 || eImdmIyv(c10) == eImdmIyv(c11);
    }

    public static byte rjljd6i(char c10) {
        if (c10 > 255) {
            c10 = '?';
        }
        return (byte) c10;
    }

    public static int rtsRj(CharSequence charSequence, char c10, int i10) {
        if (charSequence instanceof String) {
            return ((String) charSequence).indexOf(c10, i10);
        }
        if (charSequence instanceof RFQ3AA8) {
            return ((RFQ3AA8) charSequence).jAM6dcNA(c10, i10);
        }
        if (charSequence == null) {
            return -1;
        }
        int length = charSequence.length();
        if (i10 < 0) {
            i10 = 0;
        }
        while (i10 < length) {
            if (charSequence.charAt(i10) == c10) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static boolean uYRSwDm(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == null || charSequence2 == null) {
            return charSequence == charSequence2;
        }
        if (charSequence instanceof RFQ3AA8) {
            return ((RFQ3AA8) charSequence).uTIfLNK0(charSequence2);
        }
        if (charSequence2 instanceof RFQ3AA8) {
            return ((RFQ3AA8) charSequence2).uTIfLNK0(charSequence);
        }
        if (charSequence.length() != charSequence2.length()) {
            return false;
        }
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            if (!rJCQt16(charSequence.charAt(i10), charSequence2.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public static boolean yxejkub(byte b10, byte b11) {
        return b10 == b11 || LNd998w.aXYSYCVY(b10) == LNd998w.aXYSYCVY(b11);
    }

    public static byte zPJpxWz(char c10) {
        return (byte) c10;
    }

    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: bsO5Vo, reason: merged with bridge method [inline-methods] */
    public RFQ3AA8 subSequence(int i10, int i11) {
        return c1pvtY(i10, i11, true);
    }

    public RFQ3AA8 c1pvtY(int i10, int i11, boolean z10) {
        int i12 = i11 - i10;
        if (!Lx1jI.aXYSYCVY(i10, i12, length())) {
            if (i10 == 0 && i11 == length()) {
                return this;
            }
            return i11 == i10 ? fdmP9GD : new RFQ3AA8(this.njNibPNp, i10 + this.vo5p9AUA, i12, z10);
        }
        throw new IndexOutOfBoundsException("expected: 0 <= start(" + i10 + ") <= end (" + i11 + ") <= length(" + length() + ')');
    }

    @Override // java.lang.CharSequence
    public char charAt(int i10) {
        return dUI84(oZ7qYn(i10));
    }

    public String eTQUrp(int i10, int i11) {
        int i12 = i11 - i10;
        if (i12 == 0) {
            return "";
        }
        if (!Lx1jI.aXYSYCVY(i10, i12, length())) {
            return new String(this.njNibPNp, 0, i10 + this.vo5p9AUA, i12);
        }
        throw new IndexOutOfBoundsException("expected: 0 <= start(" + i10 + ") <= srcIdx + length(" + i12 + ") <= srcLen(" + length() + ')');
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass() == RFQ3AA8.class) {
            if (this == obj) {
                return true;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            if (length() == rfq3aa8.length() && hashCode() == rfq3aa8.hashCode() && U080F.n84TFkA9(eszJ2B0a(), osx7Pl0E(), rfq3aa8.eszJ2B0a(), rfq3aa8.osx7Pl0E(), length())) {
                return true;
            }
        }
        return false;
    }

    public byte[] eszJ2B0a() {
        return this.njNibPNp;
    }

    public int hashCode() {
        int i10 = this.zYD7SXW6;
        if (i10 != 0) {
            return i10;
        }
        int iM7KrVcu = U080F.m7KrVcu(this.njNibPNp, this.vo5p9AUA, this.gmzPK);
        this.zYD7SXW6 = iM7KrVcu;
        return iM7KrVcu;
    }

    public boolean isEmpty() {
        return this.gmzPK == 0;
    }

    public int jAM6dcNA(char c10, int i10) {
        if (c10 > 255) {
            return -1;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        byte bZPJpxWz = zPJpxWz(c10);
        int i11 = this.vo5p9AUA;
        int i12 = this.gmzPK + i11;
        for (int i13 = i10 + i11; i13 < i12; i13++) {
            if (this.njNibPNp[i13] == bZPJpxWz) {
                return i13 - this.vo5p9AUA;
            }
        }
        return -1;
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.gmzPK;
    }

    public String mK94T(int i10) {
        return eTQUrp(i10, length());
    }

    public final boolean n84TFkA9(RFQ3AA8 rfq3aa8) {
        byte[] bArr = this.njNibPNp;
        byte[] bArr2 = rfq3aa8.njNibPNp;
        int i10 = this.vo5p9AUA;
        int i11 = rfq3aa8.vo5p9AUA;
        int i12 = this.gmzPK + i10;
        while (i10 < i12) {
            if (!yxejkub(bArr[i10], bArr2[i11])) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    public byte oZ7qYn(int i10) {
        if (i10 >= 0 && i10 < this.gmzPK) {
            return U080F.sVizei() ? U080F.eTQUrp(this.njNibPNp, i10 + this.vo5p9AUA) : this.njNibPNp[i10 + this.vo5p9AUA];
        }
        throw new IndexOutOfBoundsException("index: " + i10 + " must be in the range [0," + this.gmzPK + ")");
    }

    public int osx7Pl0E() {
        return this.vo5p9AUA;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public int compareTo(CharSequence charSequence) {
        int i10 = 0;
        if (this == charSequence) {
            return 0;
        }
        int length = length();
        int length2 = charSequence.length();
        int iMin = Math.min(length, length2);
        int iOsx7Pl0E = osx7Pl0E();
        while (i10 < iMin) {
            int iDUI84 = dUI84(this.njNibPNp[iOsx7Pl0E]) - charSequence.charAt(i10);
            if (iDUI84 != 0) {
                return iDUI84;
            }
            i10++;
            iOsx7Pl0E++;
        }
        return length - length2;
    }

    @Override // java.lang.CharSequence
    public String toString() {
        String str = this.xINpNt2d;
        if (str != null) {
            return str;
        }
        String strMK94T = mK94T(0);
        this.xINpNt2d = strMK94T;
        return strMK94T;
    }

    public boolean uTIfLNK0(CharSequence charSequence) {
        if (this == charSequence) {
            return true;
        }
        if (charSequence == null || charSequence.length() != length()) {
            return false;
        }
        if (!(charSequence instanceof RFQ3AA8)) {
            byte[] bArr = this.njNibPNp;
            int i10 = this.vo5p9AUA;
            for (int i11 = 0; i11 < charSequence.length(); i11++) {
                if (!rJCQt16(dUI84(bArr[i10]), charSequence.charAt(i11))) {
                    return false;
                }
                i10++;
            }
            return true;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) charSequence;
        byte[] bArr2 = this.njNibPNp;
        if (this.vo5p9AUA != 0 || rfq3aa8.vo5p9AUA != 0 || this.gmzPK != bArr2.length) {
            return n84TFkA9(rfq3aa8);
        }
        byte[] bArr3 = rfq3aa8.njNibPNp;
        for (int i12 = 0; i12 < bArr2.length; i12++) {
            if (!yxejkub(bArr2[i12], bArr3[i12])) {
                return false;
            }
        }
        return true;
    }

    public RFQ3AA8(CharSequence charSequence) {
        this(charSequence, 0, charSequence.length());
    }

    public RFQ3AA8(CharSequence charSequence, int i10, int i11) {
        if (!Lx1jI.aXYSYCVY(i10, i11, charSequence.length())) {
            this.njNibPNp = U080F.qLLw0g(i11);
            int i12 = 0;
            while (i12 < i11) {
                this.njNibPNp[i12] = rjljd6i(charSequence.charAt(i10));
                i12++;
                i10++;
            }
            this.vo5p9AUA = 0;
            this.gmzPK = i11;
            return;
        }
        throw new IndexOutOfBoundsException("expected: 0 <= start(" + i10 + ") <= start + length(" + i11 + ") <= value.length(" + charSequence.length() + ')');
    }
}
