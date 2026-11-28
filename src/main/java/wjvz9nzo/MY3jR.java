package wjvz9nzo;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.UByte;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public static final AtomicReference eszJ2B0a = new AtomicReference();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst {
        public final int aXYSYCVY;
        public final byte[] eLbhX59K;
        public final int eszJ2B0a;

        public AAnYcst(byte[] bArr, int i10, int i11) {
            this.eLbhX59K = bArr;
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
        }
    }

    public static ByteBuffer aXYSYCVY(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
        byte[] bArr = (byte[]) eszJ2B0a.getAndSet(null);
        if (bArr == null) {
            bArr = new byte[SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE];
        }
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 < 0) {
                eszJ2B0a.set(bArr);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                return zDWsfFRp(ByteBuffer.allocateDirect(byteArray.length).put(byteArray));
            }
            byteArrayOutputStream.write(bArr, 0, i10);
        }
    }

    public static InputStream dUI84(ByteBuffer byteBuffer) {
        return new C2321MY3jR(byteBuffer);
    }

    public static AAnYcst eLbhX59K(ByteBuffer byteBuffer) {
        if (byteBuffer.isReadOnly() || !byteBuffer.hasArray()) {
            return null;
        }
        return new AAnYcst(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
    }

    public static ByteBuffer eszJ2B0a(File file) throws Throwable {
        Throwable th2;
        RandomAccessFile randomAccessFile;
        FileChannel fileChannel = null;
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new IOException("File too large to map into memory");
            }
            if (length == 0) {
                throw new IOException("File unsuitable for memory mapping");
            }
            randomAccessFile = new RandomAccessFile(file, "r");
            try {
                FileChannel channel = randomAccessFile.getChannel();
                try {
                    MappedByteBuffer mappedByteBufferLoad = channel.map(FileChannel.MapMode.READ_ONLY, 0L, length).load();
                    try {
                        channel.close();
                    } catch (IOException unused) {
                    }
                    try {
                        randomAccessFile.close();
                    } catch (IOException unused2) {
                    }
                    return mappedByteBufferLoad;
                } catch (Throwable th3) {
                    th2 = th3;
                    fileChannel = channel;
                    if (fileChannel != null) {
                        try {
                            fileChannel.close();
                        } catch (IOException unused3) {
                        }
                    }
                    if (randomAccessFile == null) {
                        throw th2;
                    }
                    try {
                        randomAccessFile.close();
                        throw th2;
                    } catch (IOException unused4) {
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                th2 = th4;
            }
        } catch (Throwable th5) {
            th2 = th5;
            randomAccessFile = null;
        }
    }

    public static byte[] ivfTYNl(ByteBuffer byteBuffer) {
        AAnYcst aAnYcstELbhX59K = eLbhX59K(byteBuffer);
        if (aAnYcstELbhX59K != null && aAnYcstELbhX59K.eszJ2B0a == 0 && aAnYcstELbhX59K.aXYSYCVY == aAnYcstELbhX59K.eLbhX59K.length) {
            return byteBuffer.array();
        }
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        byte[] bArr = new byte[byteBufferAsReadOnlyBuffer.limit()];
        zDWsfFRp(byteBufferAsReadOnlyBuffer);
        byteBufferAsReadOnlyBuffer.get(bArr);
        return bArr;
    }

    public static void osx7Pl0E(ByteBuffer byteBuffer, File file) throws Throwable {
        RandomAccessFile randomAccessFile;
        zDWsfFRp(byteBuffer);
        FileChannel channel = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                channel = randomAccessFile.getChannel();
                channel.write(byteBuffer);
                channel.force(false);
                channel.close();
                randomAccessFile.close();
                try {
                    channel.close();
                } catch (IOException unused) {
                }
                try {
                    randomAccessFile.close();
                } catch (IOException unused2) {
                }
            } catch (Throwable th2) {
                th = th2;
                if (channel != null) {
                    try {
                        channel.close();
                    } catch (IOException unused3) {
                    }
                }
                if (randomAccessFile == null) {
                    throw th;
                }
                try {
                    randomAccessFile.close();
                    throw th;
                } catch (IOException unused4) {
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile = null;
        }
    }

    public static ByteBuffer zDWsfFRp(ByteBuffer byteBuffer) {
        return (ByteBuffer) byteBuffer.position(0);
    }

    /* JADX INFO: renamed from: wjvz9nzo.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C2321MY3jR extends InputStream {
        public final ByteBuffer njNibPNp;
        public int vo5p9AUA = -1;

        public C2321MY3jR(ByteBuffer byteBuffer) {
            this.njNibPNp = byteBuffer;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.njNibPNp.remaining();
        }

        @Override // java.io.InputStream
        public synchronized void mark(int i10) {
            this.vo5p9AUA = this.njNibPNp.position();
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.njNibPNp.hasRemaining()) {
                return this.njNibPNp.get() & UByte.MAX_VALUE;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            int i10 = this.vo5p9AUA;
            if (i10 == -1) {
                throw new IOException("Cannot reset to unset mark position");
            }
            this.njNibPNp.position(i10);
        }

        @Override // java.io.InputStream
        public long skip(long j10) {
            if (!this.njNibPNp.hasRemaining()) {
                return -1L;
            }
            long jMin = Math.min(j10, available());
            ByteBuffer byteBuffer = this.njNibPNp;
            byteBuffer.position((int) (((long) byteBuffer.position()) + jMin));
            return jMin;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) {
            if (!this.njNibPNp.hasRemaining()) {
                return -1;
            }
            int iMin = Math.min(i11, available());
            this.njNibPNp.get(bArr, i10, iMin);
            return iMin;
        }
    }
}
