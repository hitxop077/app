package caylqlz;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;
import t3jmd7k.UvR31Td;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AliKj1I implements Bv3FS {
    public ByteBuffer[] aXYSYCVY;
    public ByteBuffer[] eLbhX59K;
    public final MediaCodec eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements Bv3FS.AAnYcst {
        public MediaCodec aXYSYCVY(Bv3FS.MY3jR mY3jR) throws IOException {
            t3jmd7k.MY3jR.ivfTYNl(mY3jR.eszJ2B0a);
            String str = mY3jR.eszJ2B0a.eszJ2B0a;
            String strValueOf = String.valueOf(str);
            UvR31Td.eszJ2B0a(strValueOf.length() != 0 ? "createCodec:".concat(strValueOf) : new String("createCodec:"));
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            UvR31Td.eLbhX59K();
            return mediaCodecCreateByCodecName;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [caylqlz.AliKj1I$MY3jR] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3 */
        @Override // caylqlz.Bv3FS.AAnYcst
        public Bv3FS eszJ2B0a(Bv3FS.MY3jR mY3jR) throws Throwable {
            MediaCodec mediaCodec = 0;
            mediaCodec = 0;
            try {
                MediaCodec mediaCodecAXYSYCVY = aXYSYCVY(mY3jR);
                try {
                    UvR31Td.eszJ2B0a("configureCodec");
                    mediaCodecAXYSYCVY.configure(mY3jR.aXYSYCVY, mY3jR.zDWsfFRp, mY3jR.ivfTYNl, mY3jR.osx7Pl0E);
                    UvR31Td.eLbhX59K();
                    UvR31Td.eszJ2B0a("startCodec");
                    mediaCodecAXYSYCVY.start();
                    UvR31Td.eLbhX59K();
                    return new AliKj1I(mediaCodecAXYSYCVY);
                } catch (IOException | RuntimeException e10) {
                    e = e10;
                    mediaCodec = mediaCodecAXYSYCVY;
                    if (mediaCodec != 0) {
                        mediaCodec.release();
                    }
                    throw e;
                }
            } catch (IOException e11) {
                e = e11;
            } catch (RuntimeException e12) {
                e = e12;
            }
        }
    }

    public static /* synthetic */ void rjljd6i(AliKj1I aliKj1I, Bv3FS.RFQ3AA8 rfq3aa8, MediaCodec mediaCodec, long j10, long j11) {
        aliKj1I.getClass();
        rfq3aa8.eszJ2B0a(aliKj1I, j10, j11);
    }

    @Override // caylqlz.Bv3FS
    public boolean aXYSYCVY() {
        return false;
    }

    @Override // caylqlz.Bv3FS
    public void dUI84(Surface surface) {
        this.eszJ2B0a.setOutputSurface(surface);
    }

    @Override // caylqlz.Bv3FS
    public void eLbhX59K(int i10, long j10) {
        this.eszJ2B0a.releaseOutputBuffer(i10, j10);
    }

    @Override // caylqlz.Bv3FS
    public void eszJ2B0a(int i10) {
        this.eszJ2B0a.setVideoScalingMode(i10);
    }

    @Override // caylqlz.Bv3FS
    public void flush() {
        this.eszJ2B0a.flush();
    }

    @Override // caylqlz.Bv3FS
    public ByteBuffer getInputBuffer(int i10) {
        return YcaGN.eszJ2B0a >= 21 ? this.eszJ2B0a.getInputBuffer(i10) : ((ByteBuffer[]) YcaGN.zPJpxWz(this.aXYSYCVY))[i10];
    }

    @Override // caylqlz.Bv3FS
    public ByteBuffer getOutputBuffer(int i10) {
        return YcaGN.eszJ2B0a >= 21 ? this.eszJ2B0a.getOutputBuffer(i10) : ((ByteBuffer[]) YcaGN.zPJpxWz(this.eLbhX59K))[i10];
    }

    @Override // caylqlz.Bv3FS
    public MediaFormat getOutputFormat() {
        return this.eszJ2B0a.getOutputFormat();
    }

    @Override // caylqlz.Bv3FS
    public void ivfTYNl(final Bv3FS.RFQ3AA8 rfq3aa8, Handler handler) {
        this.eszJ2B0a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: caylqlz.PGzD6265
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                AliKj1I.rjljd6i(this.eszJ2B0a, rfq3aa8, mediaCodec, j10, j11);
            }
        }, handler);
    }

    @Override // caylqlz.Bv3FS
    public int oZ7qYn() {
        return this.eszJ2B0a.dequeueInputBuffer(0L);
    }

    @Override // caylqlz.Bv3FS
    public void osx7Pl0E(int i10, int i11, btej7.RFQ3AA8 rfq3aa8, long j10, int i12) {
        this.eszJ2B0a.queueSecureInputBuffer(i10, i11, rfq3aa8.eszJ2B0a(), j10, i12);
    }

    @Override // caylqlz.Bv3FS
    public void queueInputBuffer(int i10, int i11, int i12, long j10, int i13) {
        this.eszJ2B0a.queueInputBuffer(i10, i11, i12, j10, i13);
    }

    @Override // caylqlz.Bv3FS
    public void release() {
        this.aXYSYCVY = null;
        this.eLbhX59K = null;
        this.eszJ2B0a.release();
    }

    @Override // caylqlz.Bv3FS
    public void releaseOutputBuffer(int i10, boolean z10) {
        this.eszJ2B0a.releaseOutputBuffer(i10, z10);
    }

    @Override // caylqlz.Bv3FS
    public void setParameters(Bundle bundle) {
        this.eszJ2B0a.setParameters(bundle);
    }

    @Override // caylqlz.Bv3FS
    public int zDWsfFRp(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.eszJ2B0a.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer == -3 && YcaGN.eszJ2B0a < 21) {
                this.eLbhX59K = this.eszJ2B0a.getOutputBuffers();
            }
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    public AliKj1I(MediaCodec mediaCodec) {
        this.eszJ2B0a = mediaCodec;
        if (YcaGN.eszJ2B0a < 21) {
            this.aXYSYCVY = mediaCodec.getInputBuffers();
            this.eLbhX59K = mediaCodec.getOutputBuffers();
        }
    }
}
