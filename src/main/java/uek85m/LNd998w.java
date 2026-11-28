package uek85m;

import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LNd998w {
    public static String aXYSYCVY(byte[] bArr) {
        if (bArr == null) {
            return SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        }
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            sb2.append(String.format("%02X ", Byte.valueOf(b10)));
        }
        return sb2.toString().trim();
    }

    public static String eLbhX59K(long j10) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long hours = timeUnit.toHours(j10);
        TimeUnit timeUnit2 = TimeUnit.HOURS;
        long minutes = timeUnit.toMinutes(j10 - timeUnit2.toMillis(hours));
        long millis = j10 - timeUnit2.toMillis(hours);
        TimeUnit timeUnit3 = TimeUnit.MINUTES;
        long seconds = timeUnit.toSeconds(millis - timeUnit3.toMillis(minutes));
        return String.format(Locale.US, "%02d:%02d:%02d.%03d", Long.valueOf(hours), Long.valueOf(minutes), Long.valueOf(seconds), Long.valueOf(((j10 - timeUnit2.toMillis(hours)) - timeUnit3.toMillis(minutes)) - TimeUnit.SECONDS.toMillis(seconds)));
    }

    public static String eszJ2B0a(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        }
        int iPosition = byteBuffer.position();
        try {
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            return aXYSYCVY(bArr);
        } finally {
            byteBuffer.position(iPosition);
        }
    }

    public static String ivfTYNl(long j10) {
        return eLbhX59K(j10);
    }

    public static String osx7Pl0E(long j10) {
        return ivfTYNl(TimeUnit.MICROSECONDS.toMillis(j10));
    }

    public static String zDWsfFRp(MediaFormat mediaFormat) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{");
        sb2.append("csd-0");
        sb2.append(" = ");
        sb2.append(eszJ2B0a(mediaFormat.getByteBuffer("csd-0")));
        if (mediaFormat.containsKey("csd-1")) {
            sb2.append(", ");
            sb2.append("csd-1");
            sb2.append(" = ");
            sb2.append(eszJ2B0a(mediaFormat.getByteBuffer("csd-1")));
        }
        if (mediaFormat.containsKey("csd-2")) {
            sb2.append(", ");
            sb2.append("csd-2");
            sb2.append(" = ");
            sb2.append(eszJ2B0a(mediaFormat.getByteBuffer("csd-2")));
        }
        sb2.append("}");
        return sb2.toString();
    }
}
