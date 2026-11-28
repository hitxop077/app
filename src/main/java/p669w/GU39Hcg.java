package p669w;

import android.os.Process;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class GU39Hcg {
    public static final String aXYSYCVY = HicDZW.mK94T(UUID.randomUUID().toString() + System.currentTimeMillis());
    public static final AtomicLong eLbhX59K = new AtomicLong(0);
    public final String eszJ2B0a;

    public GU39Hcg() {
        byte[] bArr = new byte[10];
        osx7Pl0E(bArr);
        ivfTYNl(bArr);
        zDWsfFRp(bArr);
        String strOyaOvpOs = HicDZW.oyaOvpOs(bArr);
        Locale locale = Locale.US;
        this.eszJ2B0a = String.format(locale, "%s%s%s%s", strOyaOvpOs.substring(0, 12), strOyaOvpOs.substring(12, 16), strOyaOvpOs.subSequence(16, 20), aXYSYCVY.substring(0, 12)).toUpperCase(locale);
    }

    public static byte[] aXYSYCVY(long j10) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(2);
        byteBufferAllocate.putShort((short) j10);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.position(0);
        return byteBufferAllocate.array();
    }

    public static byte[] eszJ2B0a(long j10) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.putInt((int) j10);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.position(0);
        return byteBufferAllocate.array();
    }

    public String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public final void ivfTYNl(byte[] bArr) {
        byte[] bArrAXYSYCVY = aXYSYCVY(eLbhX59K.incrementAndGet());
        bArr[6] = bArrAXYSYCVY[0];
        bArr[7] = bArrAXYSYCVY[1];
    }

    public final void osx7Pl0E(byte[] bArr) {
        long time = new Date().getTime();
        byte[] bArrEszJ2B0a = eszJ2B0a(time / 1000);
        bArr[0] = bArrEszJ2B0a[0];
        bArr[1] = bArrEszJ2B0a[1];
        bArr[2] = bArrEszJ2B0a[2];
        bArr[3] = bArrEszJ2B0a[3];
        byte[] bArrAXYSYCVY = aXYSYCVY(time % 1000);
        bArr[4] = bArrAXYSYCVY[0];
        bArr[5] = bArrAXYSYCVY[1];
    }

    public String toString() {
        return this.eszJ2B0a;
    }

    public final void zDWsfFRp(byte[] bArr) {
        byte[] bArrAXYSYCVY = aXYSYCVY(Integer.valueOf(Process.myPid()).shortValue());
        bArr[8] = bArrAXYSYCVY[0];
        bArr[9] = bArrAXYSYCVY[1];
    }
}
