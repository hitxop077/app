package q57uv07c;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class YcaGN {
    public static byte[] aXYSYCVY(long j10) {
        return ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j10).array();
    }

    public static int eLbhX59K(byte[] bArr) {
        return bArr[9] & UByte.MAX_VALUE;
    }

    public static List eszJ2B0a(byte[] bArr) {
        long jIvfTYNl = ivfTYNl(zDWsfFRp(bArr));
        long jIvfTYNl2 = ivfTYNl(3840L);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(aXYSYCVY(jIvfTYNl));
        arrayList.add(aXYSYCVY(jIvfTYNl2));
        return arrayList;
    }

    public static long ivfTYNl(long j10) {
        return (j10 * 1000000000) / 48000;
    }

    public static int zDWsfFRp(byte[] bArr) {
        return (bArr[10] & UByte.MAX_VALUE) | ((bArr[11] & UByte.MAX_VALUE) << 8);
    }
}
