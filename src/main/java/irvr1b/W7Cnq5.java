package irvr1b;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 {
    public final int aXYSYCVY;
    public final long eLbhX59K;
    public final int eszJ2B0a;
    public final byte[] zDWsfFRp;
    public static final Charset ivfTYNl = StandardCharsets.US_ASCII;
    public static final String[] osx7Pl0E = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", p497q7.SFMiYa.WEEX_HANSEL_TYPE_DOUBLE, "IFD"};
    public static final int[] dUI84 = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    public static final byte[] oZ7qYn = {65, 83, 67, 73, 73, 0, 0, 0};

    public W7Cnq5(int i10, int i11, byte[] bArr) {
        this(i10, i11, -1L, bArr);
    }

    public static W7Cnq5 aXYSYCVY(double[] dArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[dUI84[12] * dArr.length]);
        byteBufferWrap.order(byteOrder);
        for (double d10 : dArr) {
            byteBufferWrap.putDouble(d10);
        }
        return new W7Cnq5(12, dArr.length, byteBufferWrap.array());
    }

    public static W7Cnq5 dUI84(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[dUI84[4] * jArr.length]);
        byteBufferWrap.order(byteOrder);
        for (long j10 : jArr) {
            byteBufferWrap.putInt((int) j10);
        }
        return new W7Cnq5(4, jArr.length, byteBufferWrap.array());
    }

    public static W7Cnq5 eLbhX59K(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[dUI84[9] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i10 : iArr) {
            byteBufferWrap.putInt(i10);
        }
        return new W7Cnq5(9, iArr.length, byteBufferWrap.array());
    }

    public static W7Cnq5 eszJ2B0a(String str) {
        if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
            return new W7Cnq5(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
        }
        byte[] bytes = str.getBytes(ivfTYNl);
        return new W7Cnq5(1, bytes.length, bytes);
    }

    public static W7Cnq5 ivfTYNl(String str) {
        byte[] bytes = (str + (char) 0).getBytes(ivfTYNl);
        return new W7Cnq5(2, bytes.length, bytes);
    }

    public static W7Cnq5 oZ7qYn(VVpVRy[] vVpVRyArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[dUI84[5] * vVpVRyArr.length]);
        byteBufferWrap.order(byteOrder);
        for (VVpVRy vVpVRy : vVpVRyArr) {
            byteBufferWrap.putInt((int) vVpVRy.aXYSYCVY());
            byteBufferWrap.putInt((int) vVpVRy.eszJ2B0a());
        }
        return new W7Cnq5(5, vVpVRyArr.length, byteBufferWrap.array());
    }

    public static W7Cnq5 osx7Pl0E(long j10, ByteOrder byteOrder) {
        return dUI84(new long[]{j10}, byteOrder);
    }

    public static W7Cnq5 rjljd6i(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[dUI84[3] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i10 : iArr) {
            byteBufferWrap.putShort((short) i10);
        }
        return new W7Cnq5(3, iArr.length, byteBufferWrap.array());
    }

    public static W7Cnq5 zDWsfFRp(VVpVRy[] vVpVRyArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[dUI84[10] * vVpVRyArr.length]);
        byteBufferWrap.order(byteOrder);
        for (VVpVRy vVpVRy : vVpVRyArr) {
            byteBufferWrap.putInt((int) vVpVRy.aXYSYCVY());
            byteBufferWrap.putInt((int) vVpVRy.eszJ2B0a());
        }
        return new W7Cnq5(10, vVpVRyArr.length, byteBufferWrap.array());
    }

    public String toString() {
        return "(" + osx7Pl0E[this.eszJ2B0a] + ", data length:" + this.zDWsfFRp.length + ")";
    }

    public int zPJpxWz() {
        return dUI84[this.eszJ2B0a] * this.aXYSYCVY;
    }

    public W7Cnq5(int i10, int i11, long j10, byte[] bArr) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = j10;
        this.zDWsfFRp = bArr;
    }
}
