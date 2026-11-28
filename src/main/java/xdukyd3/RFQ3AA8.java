package xdukyd3;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.FileLock;
import java.nio.charset.StandardCharsets;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import kotlin.UByte;
import kotlin.io.ConstantsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {
    public static byte[] aXYSYCVY(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th2) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            deflater.end();
            throw th4;
        }
    }

    public static long dUI84(InputStream inputStream, int i10) throws IOException {
        byte[] bArrZDWsfFRp = zDWsfFRp(inputStream, i10);
        long j10 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            j10 += ((long) (bArrZDWsfFRp[i11] & UByte.MAX_VALUE)) << (i11 * 8);
        }
        return j10;
    }

    public static RuntimeException eLbhX59K(String str) {
        return new IllegalStateException(str);
    }

    public static int eszJ2B0a(int i10) {
        return ((i10 + 7) & (-8)) / 8;
    }

    public static byte[] ivfTYNl(InputStream inputStream, int i10, int i11) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i11];
            byte[] bArr2 = new byte[EmiUtil.EMI_PLAN_REQUEST_CODE];
            int i12 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i12 < i10) {
                int i13 = inputStream.read(bArr2);
                if (i13 < 0) {
                    throw eLbhX59K("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i10 + " bytes");
                }
                inflater.setInput(bArr2, 0, i13);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i11 - iInflate);
                    i12 += i13;
                } catch (DataFormatException e10) {
                    throw eLbhX59K(e10.getMessage());
                }
            }
            if (i12 == i10) {
                if (!inflater.finished()) {
                    throw eLbhX59K("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw eLbhX59K("Didn't read enough bytes during decompression. expected=" + i10 + " actual=" + i12);
        } catch (Throwable th2) {
            inflater.end();
            throw th2;
        }
    }

    public static void jAM6dcNA(OutputStream outputStream, int i10) throws IOException {
        yxejkub(outputStream, i10, 1);
    }

    public static void mTWLV(OutputStream outputStream, int i10) throws IOException {
        yxejkub(outputStream, i10, 2);
    }

    public static int oZ7qYn(InputStream inputStream) {
        return (int) dUI84(inputStream, 2);
    }

    public static String osx7Pl0E(InputStream inputStream, int i10) {
        return new String(zDWsfFRp(inputStream, i10), StandardCharsets.UTF_8);
    }

    public static void q1ORKN(InputStream inputStream, OutputStream outputStream, FileLock fileLock) throws IOException {
        if (fileLock == null || !fileLock.isValid()) {
            throw new IOException("Unable to acquire a lock on the underlying file channel.");
        }
        byte[] bArr = new byte[ConstantsKt.MINIMUM_BLOCK_SIZE];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 <= 0) {
                return;
            } else {
                outputStream.write(bArr, 0, i10);
            }
        }
    }

    public static int qLLw0g(String str) {
        return str.getBytes(StandardCharsets.UTF_8).length;
    }

    public static void rJCQt16(OutputStream outputStream, long j10) throws IOException {
        yxejkub(outputStream, j10, 4);
    }

    public static long rjljd6i(InputStream inputStream) {
        return dUI84(inputStream, 4);
    }

    public static void uTIfLNK0(OutputStream outputStream, byte[] bArr) throws IOException {
        rJCQt16(outputStream, bArr.length);
        byte[] bArrAXYSYCVY = aXYSYCVY(bArr);
        rJCQt16(outputStream, bArrAXYSYCVY.length);
        outputStream.write(bArrAXYSYCVY);
    }

    public static void uYRSwDm(OutputStream outputStream, String str) throws IOException {
        outputStream.write(str.getBytes(StandardCharsets.UTF_8));
    }

    public static void yxejkub(OutputStream outputStream, long j10, int i10) throws IOException {
        byte[] bArr = new byte[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            bArr[i11] = (byte) ((j10 >> (i11 * 8)) & 255);
        }
        outputStream.write(bArr);
    }

    public static byte[] zDWsfFRp(InputStream inputStream, int i10) throws IOException {
        byte[] bArr = new byte[i10];
        int i11 = 0;
        while (i11 < i10) {
            int i12 = inputStream.read(bArr, i11, i10 - i11);
            if (i12 < 0) {
                throw eLbhX59K("Not enough bytes to read: " + i10);
            }
            i11 += i12;
        }
        return bArr;
    }

    public static int zPJpxWz(InputStream inputStream) {
        return (int) dUI84(inputStream, 1);
    }
}
