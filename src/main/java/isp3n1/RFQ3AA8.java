package isp3n1;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.zip.CRC32;
import java.util.zip.ZipException;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public long aXYSYCVY;
        public long eszJ2B0a;
    }

    public static MY3jR aXYSYCVY(RandomAccessFile randomAccessFile) throws IOException {
        long length = randomAccessFile.length();
        long j10 = length - 22;
        if (j10 < 0) {
            throw new ZipException("File too short to be a zip file: " + randomAccessFile.length());
        }
        long j11 = length - 65558;
        long j12 = j11 >= 0 ? j11 : 0L;
        int iReverseBytes = Integer.reverseBytes(101010256);
        do {
            randomAccessFile.seek(j10);
            if (randomAccessFile.readInt() == iReverseBytes) {
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                randomAccessFile.skipBytes(2);
                MY3jR mY3jR = new MY3jR();
                mY3jR.aXYSYCVY = ((long) Integer.reverseBytes(randomAccessFile.readInt())) & 4294967295L;
                mY3jR.eszJ2B0a = ((long) Integer.reverseBytes(randomAccessFile.readInt())) & 4294967295L;
                return mY3jR;
            }
            j10--;
        } while (j10 >= j12);
        throw new ZipException("End Of Central Directory signature not found");
    }

    public static long eLbhX59K(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            return eszJ2B0a(randomAccessFile, aXYSYCVY(randomAccessFile));
        } finally {
            randomAccessFile.close();
        }
    }

    public static long eszJ2B0a(RandomAccessFile randomAccessFile, MY3jR mY3jR) throws IOException {
        CRC32 crc32 = new CRC32();
        long j10 = mY3jR.aXYSYCVY;
        randomAccessFile.seek(mY3jR.eszJ2B0a);
        int iMin = (int) Math.min(16384L, j10);
        byte[] bArr = new byte[SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE];
        int i10 = randomAccessFile.read(bArr, 0, iMin);
        while (i10 != -1) {
            crc32.update(bArr, 0, i10);
            j10 -= (long) i10;
            if (j10 == 0) {
                break;
            }
            i10 = randomAccessFile.read(bArr, 0, (int) Math.min(16384L, j10));
        }
        return crc32.getValue();
    }
}
