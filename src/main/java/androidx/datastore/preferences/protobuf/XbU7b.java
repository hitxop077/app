package androidx.datastore.preferences.protobuf;

import com.paytm.network.utils.RedirectTrail;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XbU7b {
    public static final Class aXYSYCVY;
    public static final long eLbhX59K;
    public static final ThreadLocal eszJ2B0a = new ThreadLocal();

    static {
        Class clsIvfTYNl = ivfTYNl("java.io.FileOutputStream");
        aXYSYCVY = clsIvfTYNl;
        eLbhX59K = aXYSYCVY(clsIvfTYNl);
    }

    public static long aXYSYCVY(Class cls) {
        if (cls == null) {
            return -1L;
        }
        try {
            if (ZIAa4n.ceTXybVl()) {
                return ZIAa4n.myMyVU(cls.getDeclaredField("channel"));
            }
            return -1L;
        } catch (Throwable unused) {
            return -1L;
        }
    }

    public static void dUI84(ByteBuffer byteBuffer, OutputStream outputStream) {
        int iPosition = byteBuffer.position();
        try {
            if (byteBuffer.hasArray()) {
                outputStream.write(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            } else if (!oZ7qYn(byteBuffer, outputStream)) {
                byte[] bArrELbhX59K = eLbhX59K(byteBuffer.remaining());
                while (byteBuffer.hasRemaining()) {
                    int iMin = Math.min(byteBuffer.remaining(), bArrELbhX59K.length);
                    byteBuffer.get(bArrELbhX59K, 0, iMin);
                    outputStream.write(bArrELbhX59K, 0, iMin);
                }
            }
        } finally {
            AliKj1I.eLbhX59K(byteBuffer, iPosition);
        }
    }

    public static byte[] eLbhX59K(int i10) {
        int iMax = Math.max(i10, RedirectTrail.MAX_SERIALIZED_LEN);
        byte[] bArrEszJ2B0a = eszJ2B0a();
        if (bArrEszJ2B0a != null && !zDWsfFRp(iMax, bArrEszJ2B0a.length)) {
            return bArrEszJ2B0a;
        }
        byte[] bArr = new byte[iMax];
        if (iMax <= 16384) {
            osx7Pl0E(bArr);
        }
        return bArr;
    }

    public static byte[] eszJ2B0a() {
        SoftReference softReference = (SoftReference) eszJ2B0a.get();
        if (softReference == null) {
            return null;
        }
        return (byte[]) softReference.get();
    }

    public static Class ivfTYNl(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static boolean oZ7qYn(ByteBuffer byteBuffer, OutputStream outputStream) throws IOException {
        WritableByteChannel writableByteChannel;
        long j10 = eLbhX59K;
        if (j10 < 0 || !aXYSYCVY.isInstance(outputStream)) {
            return false;
        }
        try {
            writableByteChannel = (WritableByteChannel) ZIAa4n.z3luKc(outputStream, j10);
        } catch (ClassCastException unused) {
            writableByteChannel = null;
        }
        if (writableByteChannel == null) {
            return false;
        }
        writableByteChannel.write(byteBuffer);
        return true;
    }

    public static void osx7Pl0E(byte[] bArr) {
        eszJ2B0a.set(new SoftReference(bArr));
    }

    public static boolean zDWsfFRp(int i10, int i11) {
        return i11 < i10 && ((float) i11) < ((float) i10) * 0.5f;
    }
}
