package caylqlz;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 extends MediaCodec.Callback {
    public final HandlerThread aXYSYCVY;
    public Handler eLbhX59K;
    public MediaFormat oZ7qYn;
    public boolean q1ORKN;
    public long qLLw0g;
    public MediaFormat rjljd6i;
    public IllegalStateException uTIfLNK0;
    public MediaCodec.CodecException zPJpxWz;
    public final Object eszJ2B0a = new Object();
    public final Lx1jI zDWsfFRp = new Lx1jI();
    public final Lx1jI ivfTYNl = new Lx1jI();
    public final ArrayDeque osx7Pl0E = new ArrayDeque();
    public final ArrayDeque dUI84 = new ArrayDeque();

    public W7Cnq5(HandlerThread handlerThread) {
        this.aXYSYCVY = handlerThread;
    }

    public final void aXYSYCVY(MediaFormat mediaFormat) {
        this.ivfTYNl.eszJ2B0a(-2);
        this.dUI84.add(mediaFormat);
    }

    public MediaFormat dUI84() {
        MediaFormat mediaFormat;
        synchronized (this.eszJ2B0a) {
            try {
                mediaFormat = this.oZ7qYn;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return mediaFormat;
    }

    public int eLbhX59K() {
        synchronized (this.eszJ2B0a) {
            try {
                int iIvfTYNl = -1;
                if (rjljd6i()) {
                    return -1;
                }
                zPJpxWz();
                if (!this.zDWsfFRp.zDWsfFRp()) {
                    iIvfTYNl = this.zDWsfFRp.ivfTYNl();
                }
                return iIvfTYNl;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void ivfTYNl(final MediaCodec mediaCodec) {
        synchronized (this.eszJ2B0a) {
            this.qLLw0g++;
            ((Handler) YcaGN.zPJpxWz(this.eLbhX59K)).post(new Runnable() { // from class: caylqlz.XbU7b
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.uTIfLNK0(mediaCodec);
                }
            });
        }
    }

    public void oZ7qYn(MediaCodec mediaCodec) {
        t3jmd7k.MY3jR.osx7Pl0E(this.eLbhX59K == null);
        this.aXYSYCVY.start();
        Handler handler = new Handler(this.aXYSYCVY.getLooper());
        mediaCodec.setCallback(this, handler);
        this.eLbhX59K = handler;
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.eszJ2B0a) {
            this.zPJpxWz = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i10) {
        synchronized (this.eszJ2B0a) {
            this.zDWsfFRp.eszJ2B0a(i10);
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.eszJ2B0a) {
            try {
                MediaFormat mediaFormat = this.rjljd6i;
                if (mediaFormat != null) {
                    aXYSYCVY(mediaFormat);
                    this.rjljd6i = null;
                }
                this.ivfTYNl.eszJ2B0a(i10);
                this.osx7Pl0E.add(bufferInfo);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.eszJ2B0a) {
            aXYSYCVY(mediaFormat);
            this.rjljd6i = null;
        }
    }

    public final void osx7Pl0E() {
        if (!this.dUI84.isEmpty()) {
            this.rjljd6i = (MediaFormat) this.dUI84.getLast();
        }
        this.zDWsfFRp.aXYSYCVY();
        this.ivfTYNl.aXYSYCVY();
        this.osx7Pl0E.clear();
        this.dUI84.clear();
        this.zPJpxWz = null;
    }

    public final void q1ORKN() {
        MediaCodec.CodecException codecException = this.zPJpxWz;
        if (codecException == null) {
            return;
        }
        this.zPJpxWz = null;
        throw codecException;
    }

    public final void qLLw0g() {
        IllegalStateException illegalStateException = this.uTIfLNK0;
        if (illegalStateException == null) {
            return;
        }
        this.uTIfLNK0 = null;
        throw illegalStateException;
    }

    public final boolean rjljd6i() {
        return this.qLLw0g > 0 || this.q1ORKN;
    }

    public final void uTIfLNK0(MediaCodec mediaCodec) {
        synchronized (this.eszJ2B0a) {
            try {
                if (this.q1ORKN) {
                    return;
                }
                long j10 = this.qLLw0g - 1;
                this.qLLw0g = j10;
                if (j10 > 0) {
                    return;
                }
                if (j10 < 0) {
                    uYRSwDm(new IllegalStateException());
                    return;
                }
                osx7Pl0E();
                if (mediaCodec != null) {
                    try {
                        try {
                            mediaCodec.start();
                        } catch (Exception e10) {
                            uYRSwDm(new IllegalStateException(e10));
                        }
                    } catch (IllegalStateException e11) {
                        uYRSwDm(e11);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void uYRSwDm(IllegalStateException illegalStateException) {
        synchronized (this.eszJ2B0a) {
            this.uTIfLNK0 = illegalStateException;
        }
    }

    public void yxejkub() {
        synchronized (this.eszJ2B0a) {
            this.q1ORKN = true;
            this.aXYSYCVY.quit();
            osx7Pl0E();
        }
    }

    public int zDWsfFRp(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.eszJ2B0a) {
            try {
                if (rjljd6i()) {
                    return -1;
                }
                zPJpxWz();
                if (this.ivfTYNl.zDWsfFRp()) {
                    return -1;
                }
                int iIvfTYNl = this.ivfTYNl.ivfTYNl();
                if (iIvfTYNl >= 0) {
                    t3jmd7k.MY3jR.oZ7qYn(this.oZ7qYn);
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) this.osx7Pl0E.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (iIvfTYNl == -2) {
                    this.oZ7qYn = (MediaFormat) this.dUI84.remove();
                }
                return iIvfTYNl;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void zPJpxWz() {
        qLLw0g();
        q1ORKN();
    }
}
