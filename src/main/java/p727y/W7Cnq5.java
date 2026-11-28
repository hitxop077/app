package p727y;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class W7Cnq5 implements Closeable, AutoCloseable {
    public static final Logger vskcqLTQ = Logger.getLogger(W7Cnq5.class.getName());
    public final byte[] fdmP9GD = new byte[16];
    public int gmzPK;
    public final RandomAccessFile njNibPNp;
    public int vo5p9AUA;
    public AAnYcst xINpNt2d;
    public AAnYcst zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static final AAnYcst eLbhX59K = new AAnYcst(0, 0);
        public final int aXYSYCVY;
        public final int eszJ2B0a;

        public AAnYcst(int i10, int i11) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
        }

        public String toString() {
            return getClass().getSimpleName() + "[position = " + this.eszJ2B0a + ", length = " + this.aXYSYCVY + "]";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        void eszJ2B0a(InputStream inputStream, int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class MY3jR implements LNd998w {
        public final /* synthetic */ StringBuilder aXYSYCVY;
        public boolean eszJ2B0a = true;

        public MY3jR(StringBuilder sb2) {
            this.aXYSYCVY = sb2;
        }

        @Override // y.W7Cnq5.LNd998w
        public void eszJ2B0a(InputStream inputStream, int i10) {
            if (this.eszJ2B0a) {
                this.eszJ2B0a = false;
            } else {
                this.aXYSYCVY.append(", ");
            }
            this.aXYSYCVY.append(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 extends InputStream {
        public int njNibPNp;
        public int vo5p9AUA;

        public /* synthetic */ RFQ3AA8(W7Cnq5 w7Cnq5, AAnYcst aAnYcst, MY3jR mY3jR) {
            this(aAnYcst);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) throws IOException {
            W7Cnq5.yxejkub(bArr, "buffer");
            if ((i10 | i11) < 0 || i11 > bArr.length - i10) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i12 = this.vo5p9AUA;
            if (i12 <= 0) {
                return -1;
            }
            if (i11 > i12) {
                i11 = i12;
            }
            W7Cnq5.this.mK94T(this.njNibPNp, bArr, i10, i11);
            this.njNibPNp = W7Cnq5.this.z3luKc(this.njNibPNp + i11);
            this.vo5p9AUA -= i11;
            return i11;
        }

        public RFQ3AA8(AAnYcst aAnYcst) {
            this.njNibPNp = W7Cnq5.this.z3luKc(aAnYcst.eszJ2B0a + 4);
            this.vo5p9AUA = aAnYcst.aXYSYCVY;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.vo5p9AUA == 0) {
                return -1;
            }
            W7Cnq5.this.njNibPNp.seek(this.njNibPNp);
            int i10 = W7Cnq5.this.njNibPNp.read();
            this.njNibPNp = W7Cnq5.this.z3luKc(this.njNibPNp + 1);
            this.vo5p9AUA--;
            return i10;
        }
    }

    public W7Cnq5(File file) throws IOException {
        if (!file.exists()) {
            uTIfLNK0(file);
        }
        this.njNibPNp = rJCQt16(file);
        rtsRj();
    }

    public static void f4bPf(byte[] bArr, int i10, int i11) {
        bArr[i10] = (byte) (i11 >> 24);
        bArr[i10 + 1] = (byte) (i11 >> 16);
        bArr[i10 + 2] = (byte) (i11 >> 8);
        bArr[i10 + 3] = (byte) i11;
    }

    public static void fIz14cTt(byte[] bArr, int... iArr) {
        int i10 = 0;
        for (int i11 : iArr) {
            f4bPf(bArr, i10, i11);
            i10 += 4;
        }
    }

    public static int oyaOvpOs(byte[] bArr, int i10) {
        return ((bArr[i10] & UByte.MAX_VALUE) << 24) + ((bArr[i10 + 1] & UByte.MAX_VALUE) << 16) + ((bArr[i10 + 2] & UByte.MAX_VALUE) << 8) + (bArr[i10 + 3] & UByte.MAX_VALUE);
    }

    public static RandomAccessFile rJCQt16(File file) {
        return new RandomAccessFile(file, "rwd");
    }

    public static void uTIfLNK0(File file) throws IOException {
        File file2 = new File(file.getPath() + ".tmp");
        RandomAccessFile randomAccessFileRJCQt16 = rJCQt16(file2);
        try {
            randomAccessFileRJCQt16.setLength(4096L);
            randomAccessFileRJCQt16.seek(0L);
            byte[] bArr = new byte[16];
            fIz14cTt(bArr, 4096, 0, 0, 0);
            randomAccessFileRJCQt16.write(bArr);
            randomAccessFileRJCQt16.close();
            if (!file2.renameTo(file)) {
                throw new IOException("Rename failed!");
            }
        } catch (Throwable th2) {
            randomAccessFileRJCQt16.close();
            throw th2;
        }
    }

    public static Object yxejkub(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    public synchronized void bsO5Vo() {
        try {
            if (uYRSwDm()) {
                throw new NoSuchElementException();
            }
            if (this.gmzPK == 1) {
                zPJpxWz();
            } else {
                AAnYcst aAnYcst = this.zYD7SXW6;
                int iZ3luKc = z3luKc(aAnYcst.eszJ2B0a + 4 + aAnYcst.aXYSYCVY);
                mK94T(iZ3luKc, this.fdmP9GD, 0, 4);
                int iOyaOvpOs = oyaOvpOs(this.fdmP9GD, 0);
                egsKh(this.vo5p9AUA, this.gmzPK - 1, iZ3luKc, this.xINpNt2d.eszJ2B0a);
                this.gmzPK--;
                this.zYD7SXW6 = new AAnYcst(iZ3luKc, iOyaOvpOs);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.njNibPNp.close();
    }

    public final void eTQUrp(int i10, byte[] bArr, int i11, int i12) throws IOException {
        int iZ3luKc = z3luKc(i10);
        int i13 = iZ3luKc + i12;
        int i14 = this.vo5p9AUA;
        if (i13 <= i14) {
            this.njNibPNp.seek(iZ3luKc);
            this.njNibPNp.write(bArr, i11, i12);
            return;
        }
        int i15 = i14 - iZ3luKc;
        this.njNibPNp.seek(iZ3luKc);
        this.njNibPNp.write(bArr, i11, i15);
        this.njNibPNp.seek(16L);
        this.njNibPNp.write(bArr, i11 + i15, i12 - i15);
    }

    public final void egsKh(int i10, int i11, int i12, int i13) throws IOException {
        fIz14cTt(this.fdmP9GD, i10, i11, i12, i13);
        this.njNibPNp.seek(0L);
        this.njNibPNp.write(this.fdmP9GD);
    }

    public int gA0EO() {
        if (this.gmzPK == 0) {
            return 16;
        }
        AAnYcst aAnYcst = this.xINpNt2d;
        int i10 = aAnYcst.eszJ2B0a;
        int i11 = this.zYD7SXW6.eszJ2B0a;
        return i10 >= i11 ? (i10 - i11) + 4 + aAnYcst.aXYSYCVY + 16 : (((i10 + 4) + aAnYcst.aXYSYCVY) + this.vo5p9AUA) - i11;
    }

    public final AAnYcst jAM6dcNA(int i10) throws IOException {
        if (i10 == 0) {
            return AAnYcst.eLbhX59K;
        }
        this.njNibPNp.seek(i10);
        return new AAnYcst(i10, this.njNibPNp.readInt());
    }

    public final void jdF33N(int i10) throws IOException {
        this.njNibPNp.setLength(i10);
        this.njNibPNp.getChannel().force(true);
    }

    public final void mK94T(int i10, byte[] bArr, int i11, int i12) throws IOException {
        int iZ3luKc = z3luKc(i10);
        int i13 = iZ3luKc + i12;
        int i14 = this.vo5p9AUA;
        if (i13 <= i14) {
            this.njNibPNp.seek(iZ3luKc);
            this.njNibPNp.readFully(bArr, i11, i12);
            return;
        }
        int i15 = i14 - iZ3luKc;
        this.njNibPNp.seek(iZ3luKc);
        this.njNibPNp.readFully(bArr, i11, i15);
        this.njNibPNp.seek(16L);
        this.njNibPNp.readFully(bArr, i11 + i15, i12 - i15);
    }

    public final int n84TFkA9() {
        return this.vo5p9AUA - gA0EO();
    }

    public void oZ7qYn(byte[] bArr) {
        rjljd6i(bArr, 0, bArr.length);
    }

    public synchronized void q1ORKN(LNd998w lNd998w) {
        int iZ3luKc = this.zYD7SXW6.eszJ2B0a;
        for (int i10 = 0; i10 < this.gmzPK; i10++) {
            AAnYcst aAnYcstJAM6dcNA = jAM6dcNA(iZ3luKc);
            lNd998w.eszJ2B0a(new RFQ3AA8(this, aAnYcstJAM6dcNA, null), aAnYcstJAM6dcNA.aXYSYCVY);
            iZ3luKc = z3luKc(aAnYcstJAM6dcNA.eszJ2B0a + 4 + aAnYcstJAM6dcNA.aXYSYCVY);
        }
    }

    public final void qLLw0g(int i10) throws IOException {
        int i11 = i10 + 4;
        int iN84TFkA9 = n84TFkA9();
        if (iN84TFkA9 >= i11) {
            return;
        }
        int i12 = this.vo5p9AUA;
        do {
            iN84TFkA9 += i12;
            i12 <<= 1;
        } while (iN84TFkA9 < i11);
        jdF33N(i12);
        AAnYcst aAnYcst = this.xINpNt2d;
        int iZ3luKc = z3luKc(aAnYcst.eszJ2B0a + 4 + aAnYcst.aXYSYCVY);
        if (iZ3luKc < this.zYD7SXW6.eszJ2B0a) {
            FileChannel channel = this.njNibPNp.getChannel();
            channel.position(this.vo5p9AUA);
            long j10 = iZ3luKc - 4;
            if (channel.transferTo(16L, j10, channel) != j10) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i13 = this.xINpNt2d.eszJ2B0a;
        int i14 = this.zYD7SXW6.eszJ2B0a;
        if (i13 < i14) {
            int i15 = (this.vo5p9AUA + i13) - 16;
            egsKh(i12, this.gmzPK, i14, i15);
            this.xINpNt2d = new AAnYcst(i15, this.xINpNt2d.aXYSYCVY);
        } else {
            egsKh(i12, this.gmzPK, i14, i13);
        }
        this.vo5p9AUA = i12;
    }

    public synchronized void rjljd6i(byte[] bArr, int i10, int i11) {
        int iZ3luKc;
        try {
            yxejkub(bArr, "buffer");
            if ((i10 | i11) < 0 || i11 > bArr.length - i10) {
                throw new IndexOutOfBoundsException();
            }
            qLLw0g(i11);
            boolean zUYRSwDm = uYRSwDm();
            if (zUYRSwDm) {
                iZ3luKc = 16;
            } else {
                AAnYcst aAnYcst = this.xINpNt2d;
                iZ3luKc = z3luKc(aAnYcst.eszJ2B0a + 4 + aAnYcst.aXYSYCVY);
            }
            AAnYcst aAnYcst2 = new AAnYcst(iZ3luKc, i11);
            f4bPf(this.fdmP9GD, 0, i11);
            eTQUrp(aAnYcst2.eszJ2B0a, this.fdmP9GD, 0, 4);
            eTQUrp(aAnYcst2.eszJ2B0a + 4, bArr, i10, i11);
            egsKh(this.vo5p9AUA, this.gmzPK + 1, zUYRSwDm ? aAnYcst2.eszJ2B0a : this.zYD7SXW6.eszJ2B0a, aAnYcst2.eszJ2B0a);
            this.xINpNt2d = aAnYcst2;
            this.gmzPK++;
            if (zUYRSwDm) {
                this.zYD7SXW6 = aAnYcst2;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void rtsRj() throws IOException {
        this.njNibPNp.seek(0L);
        this.njNibPNp.readFully(this.fdmP9GD);
        int iOyaOvpOs = oyaOvpOs(this.fdmP9GD, 0);
        this.vo5p9AUA = iOyaOvpOs;
        if (iOyaOvpOs <= this.njNibPNp.length()) {
            this.gmzPK = oyaOvpOs(this.fdmP9GD, 4);
            int iOyaOvpOs2 = oyaOvpOs(this.fdmP9GD, 8);
            int iOyaOvpOs3 = oyaOvpOs(this.fdmP9GD, 12);
            this.zYD7SXW6 = jAM6dcNA(iOyaOvpOs2);
            this.xINpNt2d = jAM6dcNA(iOyaOvpOs3);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.vo5p9AUA + ", Actual length: " + this.njNibPNp.length());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append('[');
        sb2.append("fileLength=");
        sb2.append(this.vo5p9AUA);
        sb2.append(", size=");
        sb2.append(this.gmzPK);
        sb2.append(", first=");
        sb2.append(this.zYD7SXW6);
        sb2.append(", last=");
        sb2.append(this.xINpNt2d);
        sb2.append(", element lengths=[");
        try {
            q1ORKN(new MY3jR(sb2));
        } catch (IOException e10) {
            vskcqLTQ.log(Level.WARNING, "read error", (Throwable) e10);
        }
        sb2.append("]]");
        return sb2.toString();
    }

    public synchronized boolean uYRSwDm() {
        return this.gmzPK == 0;
    }

    public final int z3luKc(int i10) {
        int i11 = this.vo5p9AUA;
        return i10 < i11 ? i10 : (i10 + 16) - i11;
    }

    public synchronized void zPJpxWz() {
        try {
            egsKh(4096, 0, 0, 0);
            this.gmzPK = 0;
            AAnYcst aAnYcst = AAnYcst.eLbhX59K;
            this.zYD7SXW6 = aAnYcst;
            this.xINpNt2d = aAnYcst;
            if (this.vo5p9AUA > 4096) {
                jdF33N(4096);
            }
            this.vo5p9AUA = 4096;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
