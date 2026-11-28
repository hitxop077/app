package vl88n6;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import p090cr.GU39Hcg;
import p090cr.RNKsLmd;
import p090cr.W7Cnq5;
import p090cr.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RFQ3AA8 implements Closeable {
    public static final String[] vskcqLTQ = new String[128];
    public boolean fdmP9GD;
    public int njNibPNp;
    public boolean xINpNt2d;
    public int[] vo5p9AUA = new int[32];
    public String[] gmzPK = new String[32];
    public int[] zYD7SXW6 = new int[32];

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final RNKsLmd aXYSYCVY;
        public final String[] eszJ2B0a;

        public MY3jR(String[] strArr, RNKsLmd rNKsLmd) {
            this.eszJ2B0a = strArr;
            this.aXYSYCVY = rNKsLmd;
        }

        public static MY3jR eszJ2B0a(String... strArr) {
            try {
                GU39Hcg[] gU39HcgArr = new GU39Hcg[strArr.length];
                p090cr.N1vNRFSd n1vNRFSd = new p090cr.N1vNRFSd();
                for (int i10 = 0; i10 < strArr.length; i10++) {
                    RFQ3AA8.bsO5Vo(n1vNRFSd, strArr[i10]);
                    n1vNRFSd.readByte();
                    gU39HcgArr[i10] = n1vNRFSd.yeAakhkZ();
                }
                return new MY3jR((String[]) strArr.clone(), RNKsLmd.sMxPLer(gU39HcgArr));
            } catch (IOException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            vskcqLTQ[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = vskcqLTQ;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    public static void bsO5Vo(XbU7b xbU7b, String str) {
        String str2;
        String[] strArr = vskcqLTQ;
        xbU7b.bJd1xA(34);
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i10 < i11) {
                        xbU7b.supclA(str, i10, i11);
                    }
                    xbU7b.p5ixf7A(str2);
                    i10 = i11 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i10 < i11) {
                    xbU7b.supclA(str, i10, i11);
                }
                xbU7b.p5ixf7A(str2);
                i10 = i11 + 1;
            }
        }
        if (i10 < length) {
            xbU7b.supclA(str, i10, length);
        }
        xbU7b.bJd1xA(34);
    }

    public static RFQ3AA8 yxejkub(W7Cnq5 w7Cnq5) {
        return new N1vNRFSd(w7Cnq5);
    }

    public abstract void dUI84();

    public final String getPath() {
        return LNd998w.eszJ2B0a(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6);
    }

    public abstract void ivfTYNl();

    public final void jAM6dcNA(int i10) {
        int i11 = this.njNibPNp;
        int[] iArr = this.vo5p9AUA;
        if (i11 == iArr.length) {
            if (i11 == 256) {
                throw new vl88n6.MY3jR("Nesting too deep at " + getPath());
            }
            this.vo5p9AUA = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.gmzPK;
            this.gmzPK = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.zYD7SXW6;
            this.zYD7SXW6 = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.vo5p9AUA;
        int i12 = this.njNibPNp;
        this.njNibPNp = i12 + 1;
        iArr3[i12] = i10;
    }

    public final vl88n6.AAnYcst mK94T(String str) throws vl88n6.AAnYcst {
        throw new vl88n6.AAnYcst(str + " at path " + getPath());
    }

    public abstract void n84TFkA9();

    public abstract void oZ7qYn();

    public abstract void osx7Pl0E();

    public abstract void oyaOvpOs();

    public abstract int q1ORKN();

    public abstract double qLLw0g();

    public abstract AAnYcst rJCQt16();

    public abstract boolean rjljd6i();

    public abstract int rtsRj(MY3jR mY3jR);

    public abstract String uTIfLNK0();

    public abstract String uYRSwDm();

    public abstract boolean zPJpxWz();
}
