package caylqlz;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import com.google.android.exoplayer2.LzHtV;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface Bv3FS {

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        Bv3FS eszJ2B0a(MY3jR mY3jR);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final MediaFormat aXYSYCVY;
        public final LzHtV eLbhX59K;
        public final SFMiYa eszJ2B0a;
        public final MediaCrypto ivfTYNl;
        public final int osx7Pl0E;
        public final Surface zDWsfFRp;

        public MY3jR(SFMiYa sFMiYa, MediaFormat mediaFormat, LzHtV lzHtV, Surface surface, MediaCrypto mediaCrypto, int i10) {
            this.eszJ2B0a = sFMiYa;
            this.aXYSYCVY = mediaFormat;
            this.eLbhX59K = lzHtV;
            this.zDWsfFRp = surface;
            this.ivfTYNl = mediaCrypto;
            this.osx7Pl0E = i10;
        }

        public static MY3jR aXYSYCVY(SFMiYa sFMiYa, MediaFormat mediaFormat, LzHtV lzHtV, Surface surface, MediaCrypto mediaCrypto) {
            return new MY3jR(sFMiYa, mediaFormat, lzHtV, surface, mediaCrypto, 0);
        }

        public static MY3jR eszJ2B0a(SFMiYa sFMiYa, MediaFormat mediaFormat, LzHtV lzHtV, MediaCrypto mediaCrypto) {
            return new MY3jR(sFMiYa, mediaFormat, lzHtV, null, mediaCrypto, 0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void eszJ2B0a(Bv3FS bv3FS, long j10, long j11);
    }

    boolean aXYSYCVY();

    void dUI84(Surface surface);

    void eLbhX59K(int i10, long j10);

    void eszJ2B0a(int i10);

    void flush();

    ByteBuffer getInputBuffer(int i10);

    ByteBuffer getOutputBuffer(int i10);

    MediaFormat getOutputFormat();

    void ivfTYNl(RFQ3AA8 rfq3aa8, Handler handler);

    int oZ7qYn();

    void osx7Pl0E(int i10, int i11, btej7.RFQ3AA8 rfq3aa8, long j10, int i12);

    void queueInputBuffer(int i10, int i11, int i12, long j10, int i13);

    void release();

    void releaseOutputBuffer(int i10, boolean z10);

    void setParameters(Bundle bundle);

    int zDWsfFRp(MediaCodec.BufferInfo bufferInfo);
}
