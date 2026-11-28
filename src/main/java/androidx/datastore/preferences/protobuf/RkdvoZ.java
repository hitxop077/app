package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RkdvoZ {
    public static final ByteBuffer ivfTYNl;
    public static final HicDZW osx7Pl0E;
    public static final byte[] zDWsfFRp;
    public static final Charset eszJ2B0a = Charset.forName("US-ASCII");
    public static final Charset aXYSYCVY = Charset.forName("UTF-8");
    public static final Charset eLbhX59K = Charset.forName("ISO-8859-1");

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface AAnYcst extends List, RandomAccess {
        boolean rJCQt16();

        void uTIfLNK0();

        AAnYcst zPJpxWz(int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        boolean eszJ2B0a(int i10);
    }

    static {
        byte[] bArr = new byte[0];
        zDWsfFRp = bArr;
        ivfTYNl = ByteBuffer.wrap(bArr);
        osx7Pl0E = HicDZW.qLLw0g(bArr);
    }

    public static Object aXYSYCVY(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    public static int dUI84(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    public static int eLbhX59K(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    public static Object eszJ2B0a(Object obj) {
        obj.getClass();
        return obj;
    }

    public static int ivfTYNl(byte[] bArr, int i10, int i11) {
        int iDUI84 = dUI84(i11, bArr, i10, i11);
        if (iDUI84 == 0) {
            return 1;
        }
        return iDUI84;
    }

    public static int osx7Pl0E(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    public static int zDWsfFRp(byte[] bArr) {
        return ivfTYNl(bArr, 0, bArr.length);
    }
}
