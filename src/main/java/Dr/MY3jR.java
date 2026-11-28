package Dr;

import java.math.BigInteger;
import p638us.N1vNRFSd;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MY3jR {
    public static int aXYSYCVY(N1vNRFSd n1vNRFSd) {
        int iN84TFkA9 = (n1vNRFSd.n84TFkA9() + 1) / 2;
        if (iN84TFkA9 > 256) {
            return 256;
        }
        return iN84TFkA9;
    }

    public static int eLbhX59K(int i10) {
        if (i10 < 2048) {
            return i10 >= 1024 ? 80 : 20;
        }
        if (i10 < 3072) {
            return 112;
        }
        if (i10 >= 7680) {
            return i10 >= 15360 ? 256 : 192;
        }
        return 128;
    }

    public static int eszJ2B0a(BigInteger bigInteger) {
        return eLbhX59K(bigInteger.bitLength());
    }
}
