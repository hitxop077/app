package yt;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AAnYcst {
    public static int eszJ2B0a = 4096;

    public static void aXYSYCVY(InputStream inputStream, OutputStream outputStream, int i10) throws IOException {
        byte[] bArr = new byte[i10];
        while (true) {
            int i11 = inputStream.read(bArr, 0, i10);
            if (i11 < 0) {
                return;
            } else {
                outputStream.write(bArr, 0, i11);
            }
        }
    }

    public static int dUI84(InputStream inputStream, byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        while (i12 < i11) {
            int i13 = inputStream.read(bArr, i10 + i12, i11 - i12);
            if (i13 < 0) {
                break;
            }
            i12 += i13;
        }
        return i12;
    }

    public static long eLbhX59K(InputStream inputStream, long j10, OutputStream outputStream) throws IOException {
        int i10 = eszJ2B0a;
        byte[] bArr = new byte[i10];
        long j11 = 0;
        while (true) {
            int i11 = inputStream.read(bArr, 0, i10);
            if (i11 < 0) {
                return j11;
            }
            long j12 = i11;
            if (j10 - j11 < j12) {
                throw new MY3jR("Data Overflow");
            }
            j11 += j12;
            outputStream.write(bArr, 0, i11);
        }
    }

    public static void eszJ2B0a(InputStream inputStream, OutputStream outputStream) throws IOException {
        aXYSYCVY(inputStream, outputStream, eszJ2B0a);
    }

    public static byte[] ivfTYNl(InputStream inputStream, int i10) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        eLbhX59K(inputStream, i10, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static int osx7Pl0E(InputStream inputStream, byte[] bArr) {
        return dUI84(inputStream, bArr, 0, bArr.length);
    }

    public static byte[] zDWsfFRp(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        eszJ2B0a(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }
}
