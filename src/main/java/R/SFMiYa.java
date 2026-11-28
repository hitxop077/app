package R;

import android.util.Base64;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.UUID;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class SFMiYa {
    public static final byte eszJ2B0a = Byte.parseByte("01110000", 2);
    public static final byte aXYSYCVY = Byte.parseByte("00001111", 2);

    public static String aXYSYCVY(byte[] bArr) {
        return new String(Base64.encode(bArr, 11), Charset.defaultCharset()).substring(0, 22);
    }

    public static byte[] eLbhX59K(UUID uuid, byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.putLong(uuid.getMostSignificantBits());
        byteBufferWrap.putLong(uuid.getLeastSignificantBits());
        return byteBufferWrap.array();
    }

    public String eszJ2B0a() {
        byte[] bArrELbhX59K = eLbhX59K(UUID.randomUUID(), new byte[17]);
        byte b10 = bArrELbhX59K[0];
        bArrELbhX59K[16] = b10;
        bArrELbhX59K[0] = (byte) ((b10 & aXYSYCVY) | eszJ2B0a);
        return aXYSYCVY(bArrELbhX59K);
    }
}
