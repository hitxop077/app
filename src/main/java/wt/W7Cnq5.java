package wt;

import Er.ZKBAd;
import easypay.manager.Constants;

/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 {
    public static char[] aXYSYCVY = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public final byte[] eszJ2B0a;

    public W7Cnq5(byte[] bArr) {
        this(bArr, Constants.ACTION_NB_PREVIOUS_BTN_CLICKED);
    }

    public static byte[] eszJ2B0a(byte[] bArr, int i10) {
        if (i10 % 8 != 0) {
            throw new IllegalArgumentException("bitLength must be a multiple of 8");
        }
        ZKBAd zKBAd = new ZKBAd(256);
        zKBAd.update(bArr, 0, bArr.length);
        int i11 = i10 / 8;
        byte[] bArr2 = new byte[i11];
        zKBAd.aXYSYCVY(bArr2, 0, i11);
        return bArr2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof W7Cnq5) {
            return MY3jR.eLbhX59K(((W7Cnq5) obj).eszJ2B0a, this.eszJ2B0a);
        }
        return false;
    }

    public int hashCode() {
        return MY3jR.z3luKc(this.eszJ2B0a);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 != this.eszJ2B0a.length; i10++) {
            if (i10 > 0) {
                stringBuffer.append(p497q7.SFMiYa.COLON);
            }
            stringBuffer.append(aXYSYCVY[(this.eszJ2B0a[i10] >>> 4) & 15]);
            stringBuffer.append(aXYSYCVY[this.eszJ2B0a[i10] & 15]);
        }
        return stringBuffer.toString();
    }

    public W7Cnq5(byte[] bArr, int i10) {
        this.eszJ2B0a = eszJ2B0a(bArr, i10);
    }
}
