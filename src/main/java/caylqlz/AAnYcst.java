package caylqlz;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.nio.ByteBuffer;
import t3jmd7k.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements Bv3FS {
    public final W7Cnq5 aXYSYCVY;
    public int dUI84;
    public final N1vNRFSd eLbhX59K;
    public final MediaCodec eszJ2B0a;
    public final boolean ivfTYNl;
    public boolean osx7Pl0E;
    public final boolean zDWsfFRp;

    /* JADX INFO: renamed from: caylqlz.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0785AAnYcst implements Bv3FS.AAnYcst {
        public final com.google.common.base.RkdvoZ aXYSYCVY;
        public final boolean eLbhX59K;
        public final com.google.common.base.RkdvoZ eszJ2B0a;
        public final boolean zDWsfFRp;

        public C0785AAnYcst(final int i10, boolean z10, boolean z11) {
            this(new com.google.common.base.RkdvoZ() { // from class: caylqlz.RFQ3AA8
                @Override // com.google.common.base.RkdvoZ
                public final Object get() {
                    return AAnYcst.C0785AAnYcst.aXYSYCVY(i10);
                }
            }, new com.google.common.base.RkdvoZ() { // from class: caylqlz.LNd998w
                @Override // com.google.common.base.RkdvoZ
                public final Object get() {
                    return AAnYcst.C0785AAnYcst.eLbhX59K(i10);
                }
            }, z10, z11);
        }

        public static /* synthetic */ HandlerThread aXYSYCVY(int i10) {
            return new HandlerThread(AAnYcst.uTIfLNK0(i10));
        }

        public static /* synthetic */ HandlerThread eLbhX59K(int i10) {
            return new HandlerThread(AAnYcst.uYRSwDm(i10));
        }

        @Override // caylqlz.Bv3FS.AAnYcst
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public AAnYcst eszJ2B0a(Bv3FS.MY3jR mY3jR) throws Exception {
            Exception exc;
            MediaCodec mediaCodecCreateByCodecName;
            String str = mY3jR.eszJ2B0a.eszJ2B0a;
            AAnYcst aAnYcst = null;
            try {
                String strValueOf = String.valueOf(str);
                UvR31Td.eszJ2B0a(strValueOf.length() != 0 ? "createCodec:".concat(strValueOf) : new String("createCodec:"));
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    AAnYcst aAnYcst2 = new AAnYcst(mediaCodecCreateByCodecName, (HandlerThread) this.eszJ2B0a.get(), (HandlerThread) this.aXYSYCVY.get(), this.eLbhX59K, this.zDWsfFRp);
                    try {
                        UvR31Td.eLbhX59K();
                        aAnYcst2.mTWLV(mY3jR.aXYSYCVY, mY3jR.zDWsfFRp, mY3jR.ivfTYNl, mY3jR.osx7Pl0E);
                        return aAnYcst2;
                    } catch (Exception e10) {
                        exc = e10;
                        aAnYcst = aAnYcst2;
                        if (aAnYcst != null) {
                            aAnYcst.release();
                            throw exc;
                        }
                        if (mediaCodecCreateByCodecName == null) {
                            throw exc;
                        }
                        mediaCodecCreateByCodecName.release();
                        throw exc;
                    }
                } catch (Exception e11) {
                    exc = e11;
                }
            } catch (Exception e12) {
                exc = e12;
                mediaCodecCreateByCodecName = null;
            }
        }

        public C0785AAnYcst(com.google.common.base.RkdvoZ rkdvoZ, com.google.common.base.RkdvoZ rkdvoZ2, boolean z10, boolean z11) {
            this.eszJ2B0a = rkdvoZ;
            this.aXYSYCVY = rkdvoZ2;
            this.eLbhX59K = z10;
            this.zDWsfFRp = z11;
        }
    }

    public static /* synthetic */ void rjljd6i(AAnYcst aAnYcst, Bv3FS.RFQ3AA8 rfq3aa8, MediaCodec mediaCodec, long j10, long j11) {
        aAnYcst.getClass();
        rfq3aa8.eszJ2B0a(aAnYcst, j10, j11);
    }

    public static String uTIfLNK0(int i10) {
        return yxejkub(i10, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    public static String uYRSwDm(int i10) {
        return yxejkub(i10, "ExoPlayer:MediaCodecQueueingThread:");
    }

    public static String yxejkub(int i10, String str) {
        StringBuilder sb2 = new StringBuilder(str);
        if (i10 == 1) {
            sb2.append("Audio");
        } else if (i10 == 2) {
            sb2.append("Video");
        } else {
            sb2.append("Unknown(");
            sb2.append(i10);
            sb2.append(")");
        }
        return sb2.toString();
    }

    @Override // caylqlz.Bv3FS
    public boolean aXYSYCVY() {
        return false;
    }

    @Override // caylqlz.Bv3FS
    public void dUI84(Surface surface) {
        rJCQt16();
        this.eszJ2B0a.setOutputSurface(surface);
    }

    @Override // caylqlz.Bv3FS
    public void eLbhX59K(int i10, long j10) {
        this.eszJ2B0a.releaseOutputBuffer(i10, j10);
    }

    @Override // caylqlz.Bv3FS
    public void eszJ2B0a(int i10) {
        rJCQt16();
        this.eszJ2B0a.setVideoScalingMode(i10);
    }

    @Override // caylqlz.Bv3FS
    public void flush() {
        this.eLbhX59K.rjljd6i();
        this.eszJ2B0a.flush();
        if (!this.ivfTYNl) {
            this.aXYSYCVY.ivfTYNl(this.eszJ2B0a);
        } else {
            this.aXYSYCVY.ivfTYNl(null);
            this.eszJ2B0a.start();
        }
    }

    @Override // caylqlz.Bv3FS
    public ByteBuffer getInputBuffer(int i10) {
        return this.eszJ2B0a.getInputBuffer(i10);
    }

    @Override // caylqlz.Bv3FS
    public ByteBuffer getOutputBuffer(int i10) {
        return this.eszJ2B0a.getOutputBuffer(i10);
    }

    @Override // caylqlz.Bv3FS
    public MediaFormat getOutputFormat() {
        return this.aXYSYCVY.dUI84();
    }

    @Override // caylqlz.Bv3FS
    public void ivfTYNl(final Bv3FS.RFQ3AA8 rfq3aa8, Handler handler) {
        rJCQt16();
        this.eszJ2B0a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: caylqlz.MY3jR
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                AAnYcst.rjljd6i(this.eszJ2B0a, rfq3aa8, mediaCodec, j10, j11);
            }
        }, handler);
    }

    public final void mTWLV(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i10) {
        this.aXYSYCVY.oZ7qYn(this.eszJ2B0a);
        UvR31Td.eszJ2B0a("configureCodec");
        this.eszJ2B0a.configure(mediaFormat, surface, mediaCrypto, i10);
        UvR31Td.eLbhX59K();
        this.eLbhX59K.rJCQt16();
        UvR31Td.eszJ2B0a("startCodec");
        this.eszJ2B0a.start();
        UvR31Td.eLbhX59K();
        this.dUI84 = 1;
    }

    @Override // caylqlz.Bv3FS
    public int oZ7qYn() {
        return this.aXYSYCVY.eLbhX59K();
    }

    @Override // caylqlz.Bv3FS
    public void osx7Pl0E(int i10, int i11, btej7.RFQ3AA8 rfq3aa8, long j10, int i12) {
        this.eLbhX59K.uYRSwDm(i10, i11, rfq3aa8, j10, i12);
    }

    @Override // caylqlz.Bv3FS
    public void queueInputBuffer(int i10, int i11, int i12, long j10, int i13) {
        this.eLbhX59K.uTIfLNK0(i10, i11, i12, j10, i13);
    }

    public final void rJCQt16() {
        if (this.zDWsfFRp) {
            try {
                this.eLbhX59K.jAM6dcNA();
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e10);
            }
        }
    }

    @Override // caylqlz.Bv3FS
    public void release() {
        try {
            if (this.dUI84 == 1) {
                this.eLbhX59K.mTWLV();
                this.aXYSYCVY.yxejkub();
            }
            this.dUI84 = 2;
        } finally {
            if (!this.osx7Pl0E) {
                this.eszJ2B0a.release();
                this.osx7Pl0E = true;
            }
        }
    }

    @Override // caylqlz.Bv3FS
    public void releaseOutputBuffer(int i10, boolean z10) {
        this.eszJ2B0a.releaseOutputBuffer(i10, z10);
    }

    @Override // caylqlz.Bv3FS
    public void setParameters(Bundle bundle) {
        rJCQt16();
        this.eszJ2B0a.setParameters(bundle);
    }

    @Override // caylqlz.Bv3FS
    public int zDWsfFRp(MediaCodec.BufferInfo bufferInfo) {
        return this.aXYSYCVY.zDWsfFRp(bufferInfo);
    }

    public AAnYcst(MediaCodec mediaCodec, HandlerThread handlerThread, HandlerThread handlerThread2, boolean z10, boolean z11) {
        this.eszJ2B0a = mediaCodec;
        this.aXYSYCVY = new W7Cnq5(handlerThread);
        this.eLbhX59K = new N1vNRFSd(mediaCodec, handlerThread2);
        this.zDWsfFRp = z10;
        this.ivfTYNl = z11;
        this.dUI84 = 0;
    }
}
