package Dt;

import android.os.ParcelFileDescriptor;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements LNd998w {
        public final /* synthetic */ ParcelFileDescriptor eszJ2B0a;

        public AAnYcst(ParcelFileDescriptor parcelFileDescriptor) {
            this.eszJ2B0a = parcelFileDescriptor;
        }

        @Override // Dt.MY3jR.LNd998w
        public FileChannel getChannel() throws IOException {
            if (this.eszJ2B0a.getStatSize() != -1) {
                return new ParcelFileDescriptor.AutoCloseInputStream(this.eszJ2B0a).getChannel();
            }
            this.eszJ2B0a.close();
            throw new IllegalArgumentException("Not a file: " + String.valueOf(this.eszJ2B0a));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        FileChannel getChannel();
    }

    /* JADX INFO: renamed from: Dt.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C0033MY3jR implements LNd998w {
        public final /* synthetic */ File eszJ2B0a;

        public C0033MY3jR(File file) {
            this.eszJ2B0a = file;
        }

        @Override // Dt.MY3jR.LNd998w
        public FileChannel getChannel() {
            return new FileInputStream(this.eszJ2B0a).getChannel();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends UploadDataProvider {
        public final Object gmzPK;
        public volatile FileChannel njNibPNp;
        public final LNd998w vo5p9AUA;

        @Override // org.chromium.net.UploadDataProvider, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            FileChannel fileChannel = this.njNibPNp;
            if (fileChannel != null) {
                fileChannel.close();
            }
        }

        public final FileChannel eszJ2B0a() {
            if (this.njNibPNp == null) {
                synchronized (this.gmzPK) {
                    try {
                        if (this.njNibPNp == null) {
                            this.njNibPNp = this.vo5p9AUA.getChannel();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return this.njNibPNp;
        }

        @Override // org.chromium.net.UploadDataProvider
        public long getLength() {
            return eszJ2B0a().size();
        }

        @Override // org.chromium.net.UploadDataProvider
        public void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) throws IOException {
            if (!byteBuffer.hasRemaining()) {
                throw new IllegalStateException("Cronet passed a buffer with no bytes remaining");
            }
            FileChannel fileChannelEszJ2B0a = eszJ2B0a();
            int i10 = 0;
            while (i10 == 0) {
                int i11 = fileChannelEszJ2B0a.read(byteBuffer);
                if (i11 == -1) {
                    break;
                } else {
                    i10 += i11;
                }
            }
            uploadDataSink.onReadSucceeded(false);
        }

        @Override // org.chromium.net.UploadDataProvider
        public void rewind(UploadDataSink uploadDataSink) throws IOException {
            eszJ2B0a().position(0L);
            uploadDataSink.onRewindSucceeded();
        }

        public N1vNRFSd(LNd998w lNd998w) {
            this.gmzPK = new Object();
            this.vo5p9AUA = lNd998w;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends UploadDataProvider {
        public final ByteBuffer njNibPNp;

        @Override // org.chromium.net.UploadDataProvider
        public long getLength() {
            return this.njNibPNp.limit();
        }

        @Override // org.chromium.net.UploadDataProvider
        public void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) {
            if (!byteBuffer.hasRemaining()) {
                throw new IllegalStateException("Cronet passed a buffer with no bytes remaining");
            }
            if (byteBuffer.remaining() >= this.njNibPNp.remaining()) {
                byteBuffer.put(this.njNibPNp);
            } else {
                int iLimit = this.njNibPNp.limit();
                ByteBuffer byteBuffer2 = this.njNibPNp;
                byteBuffer.put(this.njNibPNp);
            }
            uploadDataSink.onReadSucceeded(false);
        }

        @Override // org.chromium.net.UploadDataProvider
        public void rewind(UploadDataSink uploadDataSink) {
            uploadDataSink.onRewindSucceeded();
        }

        public RFQ3AA8(ByteBuffer byteBuffer) {
            this.njNibPNp = byteBuffer;
        }
    }

    public static UploadDataProvider aXYSYCVY(File file) {
        return new N1vNRFSd(new C0033MY3jR(file));
    }

    public static UploadDataProvider eLbhX59K(ByteBuffer byteBuffer) {
        return new RFQ3AA8(byteBuffer.slice());
    }

    public static UploadDataProvider eszJ2B0a(ParcelFileDescriptor parcelFileDescriptor) {
        return new N1vNRFSd(new AAnYcst(parcelFileDescriptor));
    }

    public static UploadDataProvider ivfTYNl(byte[] bArr, int i10, int i11) {
        return new RFQ3AA8(ByteBuffer.wrap(bArr, i10, i11).slice());
    }

    public static UploadDataProvider zDWsfFRp(byte[] bArr) {
        return ivfTYNl(bArr, 0, bArr.length);
    }
}
