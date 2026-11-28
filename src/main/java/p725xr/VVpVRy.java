package p725xr;

import java.math.BigInteger;
import p638us.N1vNRFSd;
import p638us.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class VVpVRy {
    public int aXYSYCVY(XbU7b xbU7b) {
        return (xbU7b.osx7Pl0E() + 7) / 8;
    }

    public byte[] eLbhX59K(BigInteger bigInteger, int i10) {
        byte[] byteArray = bigInteger.toByteArray();
        if (i10 < byteArray.length) {
            byte[] bArr = new byte[i10];
            System.arraycopy(byteArray, byteArray.length - i10, bArr, 0, i10);
            return bArr;
        }
        if (i10 <= byteArray.length) {
            return byteArray;
        }
        byte[] bArr2 = new byte[i10];
        System.arraycopy(byteArray, 0, bArr2, i10 - byteArray.length, byteArray.length);
        return bArr2;
    }

    public int eszJ2B0a(N1vNRFSd n1vNRFSd) {
        return (n1vNRFSd.n84TFkA9() + 7) / 8;
    }
}
