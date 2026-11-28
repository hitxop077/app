package Aa;

import java.nio.ByteOrder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class QLaNltKD {
    public static final ByteOrder aXYSYCVY;
    public static final ByteOrder eLbhX59K;
    public static final VVpVRy eszJ2B0a;
    public static final Bv3FS zDWsfFRp;

    static {
        YcaGN ycaGN = YcaGN.ivfTYNl;
        eszJ2B0a = ycaGN;
        aXYSYCVY = ByteOrder.BIG_ENDIAN;
        eLbhX59K = ByteOrder.LITTLE_ENDIAN;
        zDWsfFRp = ycaGN.buffer(0, 0);
    }

    public static Bv3FS eszJ2B0a(byte[] bArr) {
        return bArr.length == 0 ? zDWsfFRp : new FsJiNjAN(eszJ2B0a, bArr, bArr.length);
    }
}
