package St;

import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class N1vNRFSd {
    public static final Charset eszJ2B0a = StandardCharsets.UTF_8;

    public static void aXYSYCVY(DataOutputStream dataOutputStream, String str) {
        rjljd6i(str);
        try {
            byte[] bytes = str.getBytes(eszJ2B0a);
            byte length = (byte) ((bytes.length >>> 8) & 255);
            byte length2 = (byte) (bytes.length & 255);
            dataOutputStream.write(length);
            dataOutputStream.write(length2);
            dataOutputStream.write(bytes);
        } catch (IOException e10) {
            throw new Rt.AAnYcst(e10);
        }
    }

    public static void dUI84(Long l10) {
        if (l10 == null) {
            return;
        }
        if (l10.longValue() < 0 || l10.longValue() > 4294967295L) {
            throw new IllegalArgumentException("This property must be a number between 0 and 4294967295");
        }
    }

    public static byte[] eLbhX59K(int i10) {
        zPJpxWz(i10);
        long j10 = i10;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i11 = 0;
        do {
            byte b10 = (byte) (j10 % 128);
            j10 /= 128;
            if (j10 > 0) {
                b10 = (byte) (b10 | ByteCompanionObject.MIN_VALUE);
            }
            byteArrayOutputStream.write(b10);
            i11++;
            if (j10 <= 0) {
                break;
            }
        } while (i11 < 4);
        return byteArrayOutputStream.toByteArray();
    }

    public static String eszJ2B0a(DataInputStream dataInputStream) throws Rt.AAnYcst {
        try {
            byte[] bArr = new byte[dataInputStream.readUnsignedShort()];
            dataInputStream.readFully(bArr);
            String str = new String(bArr, eszJ2B0a);
            rjljd6i(str);
            return str;
        } catch (IOException e10) {
            throw new Rt.AAnYcst(50002, e10);
        }
    }

    public static int ivfTYNl(DataInputStream dataInputStream) throws IOException {
        int i10 = dataInputStream.read();
        int i11 = dataInputStream.read();
        if ((i10 | i11) >= 0) {
            return (i10 << 8) + i11;
        }
        throw new EOFException();
    }

    public static void oZ7qYn(Integer num) {
        if (num == null) {
            return;
        }
        if (num.intValue() < 0 || num.intValue() > 65535) {
            throw new IllegalArgumentException("This property must be a number between 0 and 65535");
        }
    }

    public static Tt.RFQ3AA8 osx7Pl0E(DataInputStream dataInputStream) throws IOException {
        byte b10;
        int i10 = 0;
        int i11 = 0;
        int i12 = 1;
        do {
            b10 = dataInputStream.readByte();
            i10++;
            i11 += (b10 & ByteCompanionObject.MAX_VALUE) * i12;
            i12 *= 128;
        } while ((b10 & ByteCompanionObject.MIN_VALUE) != 0);
        if (i11 >= 0 && i11 <= 268435455) {
            return new Tt.RFQ3AA8(i11, i10);
        }
        throw new IOException("This property must be a number between 0 and 268435455. Read value was: " + i11);
    }

    public static void qLLw0g(long j10, DataOutputStream dataOutputStream) {
        dataOutputStream.writeByte((byte) (j10 >>> 24));
        dataOutputStream.writeByte((byte) (j10 >>> 16));
        dataOutputStream.writeByte((byte) (j10 >>> 8));
        dataOutputStream.writeByte((byte) j10);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003c A[PHI: r1
  0x003c: PHI (r1v2 int) = (r1v1 int), (r1v1 int), (r1v7 int) binds: [B:25:0x004e, B:28:0x0055, B:16:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    public static void rjljd6i(String str) {
        boolean z10;
        int i10 = 0;
        while (i10 < str.length()) {
            char cCharAt = str.charAt(i10);
            if (Character.isHighSurrogate(cCharAt)) {
                i10++;
                if (i10 != str.length()) {
                    char cCharAt2 = str.charAt(i10);
                    if (Character.isLowSurrogate(cCharAt2)) {
                        int i11 = ((cCharAt2 & 1023) | ((cCharAt & 1023) << 10)) & 65535;
                        if (i11 != 65535 && i11 != 65534) {
                            z10 = false;
                        }
                    }
                }
                z10 = true;
            } else if (Character.isISOControl(cCharAt) || Character.isLowSurrogate(cCharAt) || (cCharAt >= 64976 && (cCharAt <= 64991 || cCharAt >= 65534))) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                throw new IllegalArgumentException(String.format("Invalid UTF-8 char: [%04x]", Integer.valueOf(cCharAt)));
            }
            i10++;
        }
    }

    public static Long zDWsfFRp(DataInputStream dataInputStream) throws IOException {
        byte[] bArr = new byte[8];
        dataInputStream.readFully(bArr, 4, 4);
        return Long.valueOf((((long) bArr[0]) << 56) + (((long) (bArr[1] & UByte.MAX_VALUE)) << 48) + (((long) (bArr[2] & UByte.MAX_VALUE)) << 40) + (((long) (bArr[3] & UByte.MAX_VALUE)) << 32) + (((long) (bArr[4] & UByte.MAX_VALUE)) << 24) + ((long) ((bArr[5] & UByte.MAX_VALUE) << 16)) + ((long) ((bArr[6] & UByte.MAX_VALUE) << 8)) + ((long) (bArr[7] & UByte.MAX_VALUE)));
    }

    public static void zPJpxWz(int i10) {
        if (i10 < 0 || i10 > 268435455) {
            throw new IllegalArgumentException("This property must be a number between 0 and 268435455");
        }
    }
}
