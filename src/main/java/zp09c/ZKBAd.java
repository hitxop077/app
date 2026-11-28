package zp09c;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Range;
import android.util.Rational;
import android.view.Surface;
import androidx.camera.core.impl.DfHk7;
import androidx.camera.core.impl.Sk4GIh;
import androidx.camera.video.internal.compat.quirk.AudioEncoderIgnoresInputTimestampQuirk;
import androidx.camera.video.internal.compat.quirk.CameraUseInconsistentTimebaseQuirk;
import androidx.camera.video.internal.compat.quirk.CodecStuckOnFlushQuirk;
import androidx.camera.video.internal.compat.quirk.EncoderNotUsePersistentInputSurfaceQuirk;
import androidx.camera.video.internal.compat.quirk.PrematureEndOfStreamVideoQuirk;
import androidx.camera.video.internal.compat.quirk.PreviewFreezeAfterHighSpeedRecordingQuirk;
import androidx.camera.video.internal.compat.quirk.SignalEosOutputBufferNotComeQuirk;
import androidx.camera.video.internal.compat.quirk.StopCodecAfterSurfaceRemovalCrashMediaServerQuirk;
import androidx.camera.video.internal.compat.quirk.VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.LongCompanionObject;
import nuw20tz.BcXKTU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ZKBAd implements HicDZW {
    public static final Range egsKh;
    public final HicDZW.MY3jR dUI84;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;
    public final MediaFormat ivfTYNl;
    public final IJQvNt jAM6dcNA;
    public final AL02fFI oZ7qYn;
    public final MediaCodec osx7Pl0E;
    public final boolean oyaOvpOs;
    public final androidx.concurrent.futures.RFQ3AA8.MY3jR qLLw0g;
    public final DfHk7 rJCQt16;
    public final Executor rjljd6i;
    public final Rational rtsRj;
    public XbU7b sMxPLer;
    public Future z3luKc;
    public final Lx1jI zDWsfFRp;
    public final kh5243.N1vNRFSd zPJpxWz;
    public final Object aXYSYCVY = new Object();
    public final Queue q1ORKN = new ArrayDeque();
    public final Queue uTIfLNK0 = new ArrayDeque();
    public final Set uYRSwDm = new HashSet();
    public final Set yxejkub = new HashSet();
    public final Deque mTWLV = new ArrayDeque();
    public JQAVH n84TFkA9 = JQAVH.eszJ2B0a;
    public Executor bsO5Vo = dqrdahh.MY3jR.eszJ2B0a();
    public Range c1pvtY = egsKh;
    public long eImdmIyv = 0;
    public boolean mK94T = false;
    public Long eTQUrp = null;
    public Future nyeBEo = null;
    public W7Cnq5 wtGiK9b = null;
    public boolean jdF33N = false;
    public boolean gA0EO = false;
    public boolean fk0tr = false;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends B7egvu {
        public AAnYcst(MediaCodec mediaCodec, int i10) {
            super(mediaCodec, i10);
        }

        @Override // zp09c.B7egvu, zp09c.ZnYtB8l
        public void zDWsfFRp(long j10) {
            ZKBAd zKBAd = ZKBAd.this;
            if (!zKBAd.eLbhX59K) {
                j10 = zKBAd.dhljW(j10);
            }
            super.zDWsfFRp(j10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements HicDZW.AAnYcst {
        public Surface aXYSYCVY;
        public Executor ivfTYNl;
        public HicDZW.AAnYcst.MY3jR zDWsfFRp;
        public final Object eszJ2B0a = new Object();
        public final Set eLbhX59K = new HashSet();

        public GU39Hcg() {
        }

        public final void eLbhX59K(Executor executor, final HicDZW.AAnYcst.MY3jR mY3jR, final Surface surface) {
            try {
                executor.execute(new Runnable() { // from class: zp09c.ZQB7k
                    @Override // java.lang.Runnable
                    public final void run() {
                        mY3jR.eszJ2B0a(surface);
                    }
                });
            } catch (RejectedExecutionException e10) {
                BcXKTU.zDWsfFRp(ZKBAd.this.eszJ2B0a, "Unable to post to the supplied executor.", e10);
            }
        }

        @Override // zp09c.HicDZW.AAnYcst
        public void eszJ2B0a(Executor executor, HicDZW.AAnYcst.MY3jR mY3jR) {
            Surface surface;
            synchronized (this.eszJ2B0a) {
                this.zDWsfFRp = (HicDZW.AAnYcst.MY3jR) wodoxfe.HicDZW.dUI84(mY3jR);
                this.ivfTYNl = (Executor) wodoxfe.HicDZW.dUI84(executor);
                surface = this.aXYSYCVY;
            }
            if (surface != null) {
                eLbhX59K(executor, mY3jR, surface);
            }
        }

        public void ivfTYNl() {
            Surface surfaceCreateInputSurface;
            HicDZW.AAnYcst.MY3jR mY3jR;
            Executor executor;
            EncoderNotUsePersistentInputSurfaceQuirk encoderNotUsePersistentInputSurfaceQuirk = (EncoderNotUsePersistentInputSurfaceQuirk) pfa7axje.RFQ3AA8.aXYSYCVY(EncoderNotUsePersistentInputSurfaceQuirk.class);
            synchronized (this.eszJ2B0a) {
                try {
                    if (encoderNotUsePersistentInputSurfaceQuirk == null) {
                        if (this.aXYSYCVY == null) {
                            surfaceCreateInputSurface = LNd998w.eszJ2B0a();
                            this.aXYSYCVY = surfaceCreateInputSurface;
                        } else {
                            surfaceCreateInputSurface = null;
                        }
                        LNd998w.aXYSYCVY(ZKBAd.this.osx7Pl0E, this.aXYSYCVY);
                    } else {
                        Surface surface = this.aXYSYCVY;
                        if (surface != null) {
                            this.eLbhX59K.add(surface);
                        }
                        surfaceCreateInputSurface = ZKBAd.this.osx7Pl0E.createInputSurface();
                        this.aXYSYCVY = surfaceCreateInputSurface;
                    }
                    mY3jR = this.zDWsfFRp;
                    executor = this.ivfTYNl;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (surfaceCreateInputSurface == null || mY3jR == null || executor == null) {
                return;
            }
            eLbhX59K(executor, mY3jR, surfaceCreateInputSurface);
        }

        public void zDWsfFRp() {
            Surface surface;
            HashSet hashSet;
            synchronized (this.eszJ2B0a) {
                surface = this.aXYSYCVY;
                this.aXYSYCVY = null;
                hashSet = new HashSet(this.eLbhX59K);
                this.eLbhX59K.clear();
            }
            if (surface != null) {
                surface.release();
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                ((Surface) it2.next()).release();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {
        public static void aXYSYCVY(MediaCodec mediaCodec, Surface surface) {
            mediaCodec.setInputSurface(surface);
        }

        public static Surface eszJ2B0a() {
            return MediaCodec.createPersistentInputSurface();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements HicDZW.MY3jR, Sk4GIh {
        public final Map eszJ2B0a = new LinkedHashMap();
        public uek85m.RFQ3AA8 aXYSYCVY = uek85m.RFQ3AA8.INACTIVE;
        public final List eLbhX59K = new ArrayList();

        public N1vNRFSd() {
        }

        public static /* synthetic */ Object dUI84(final N1vNRFSd n1vNRFSd, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
            ZKBAd.this.rjljd6i.execute(new Runnable() { // from class: zp09c.I1KGSb0S
                @Override // java.lang.Runnable
                public final void run() {
                    mY3jR.eLbhX59K(this.njNibPNp.aXYSYCVY);
                }
            });
            return "fetchData";
        }

        public static /* synthetic */ void oZ7qYn(N1vNRFSd n1vNRFSd, final Sk4GIh.MY3jR mY3jR, Executor executor) {
            n1vNRFSd.eszJ2B0a.put((Sk4GIh.MY3jR) wodoxfe.HicDZW.dUI84(mY3jR), (Executor) wodoxfe.HicDZW.dUI84(executor));
            final uek85m.RFQ3AA8 rfq3aa8 = n1vNRFSd.aXYSYCVY;
            executor.execute(new Runnable() { // from class: zp09c.UjGBKKw
                @Override // java.lang.Runnable
                public final void run() {
                    mY3jR.eszJ2B0a(rfq3aa8);
                }
            });
        }

        @Override // androidx.camera.core.impl.Sk4GIh
        public kh5243.N1vNRFSd aXYSYCVY() {
            return androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: zp09c.Qq2TyU2J
                @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
                public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                    return ZKBAd.N1vNRFSd.dUI84(this.eszJ2B0a, mY3jR);
                }
            });
        }

        @Override // androidx.camera.core.impl.Sk4GIh
        public void eLbhX59K(final Executor executor, final Sk4GIh.MY3jR mY3jR) {
            ZKBAd.this.rjljd6i.execute(new Runnable() { // from class: zp09c.EY5bX
                @Override // java.lang.Runnable
                public final void run() {
                    ZKBAd.N1vNRFSd.oZ7qYn(this.njNibPNp, mY3jR, executor);
                }
            });
        }

        public void qLLw0g(boolean z10) {
            final uek85m.RFQ3AA8 rfq3aa8 = z10 ? uek85m.RFQ3AA8.ACTIVE : uek85m.RFQ3AA8.INACTIVE;
            if (this.aXYSYCVY == rfq3aa8) {
                return;
            }
            this.aXYSYCVY = rfq3aa8;
            if (rfq3aa8 == uek85m.RFQ3AA8.INACTIVE) {
                Iterator it2 = this.eLbhX59K.iterator();
                while (it2.hasNext()) {
                    ((kh5243.N1vNRFSd) it2.next()).cancel(true);
                }
                this.eLbhX59K.clear();
            }
            for (final Map.Entry entry : this.eszJ2B0a.entrySet()) {
                try {
                    ((Executor) entry.getValue()).execute(new Runnable() { // from class: zp09c.AfGFIA
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((Sk4GIh.MY3jR) entry.getKey()).eszJ2B0a(rfq3aa8);
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    BcXKTU.zDWsfFRp(ZKBAd.this.eszJ2B0a, "Unable to post to the supplied executor.", e10);
                }
            }
        }

        @Override // androidx.camera.core.impl.Sk4GIh
        public void zDWsfFRp(final Sk4GIh.MY3jR mY3jR) {
            ZKBAd.this.rjljd6i.execute(new Runnable() { // from class: zp09c.RNKsLmd
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.eszJ2B0a.remove(wodoxfe.HicDZW.dUI84(mY3jR));
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements IJQvNt {
        public final /* synthetic */ IJQvNt aXYSYCVY;
        public final /* synthetic */ cep38wc.MY3jR eszJ2B0a;

        public RFQ3AA8(cep38wc.MY3jR mY3jR, IJQvNt iJQvNt) {
            this.eszJ2B0a = mY3jR;
            this.aXYSYCVY = iJQvNt;
        }

        @Override // zp09c.IJQvNt
        public long aXYSYCVY() {
            return ((Long) this.eszJ2B0a.apply(Long.valueOf(this.aXYSYCVY.aXYSYCVY()))).longValue();
        }

        @Override // zp09c.IJQvNt
        public long eszJ2B0a() {
            return ((Long) this.eszJ2B0a.apply(Long.valueOf(this.aXYSYCVY.eszJ2B0a()))).longValue();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 extends MediaCodec.Callback {
        public boolean aXYSYCVY;
        public final nkz1yj2i.W7Cnq5 eszJ2B0a;
        public boolean qLLw0g;
        public boolean eLbhX59K = false;
        public boolean zDWsfFRp = false;
        public boolean ivfTYNl = false;
        public long osx7Pl0E = 0;
        public long dUI84 = 0;
        public boolean oZ7qYn = false;
        public boolean rjljd6i = false;
        public boolean zPJpxWz = false;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements z4yzqcs.RFQ3AA8 {
            public final /* synthetic */ zp09c.GU39Hcg eszJ2B0a;

            public MY3jR(zp09c.GU39Hcg gU39Hcg) {
                this.eszJ2B0a = gU39Hcg;
            }

            @Override // z4yzqcs.RFQ3AA8
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Void r10) {
                ZKBAd.this.yxejkub.remove(this.eszJ2B0a);
            }

            @Override // z4yzqcs.RFQ3AA8
            public void onFailure(Throwable th2) {
                ZKBAd.this.yxejkub.remove(this.eszJ2B0a);
                if (th2 instanceof MediaCodec.CodecException) {
                    ZKBAd.this.f4bPf((MediaCodec.CodecException) th2);
                } else {
                    ZKBAd.this.d3penA(0, th2.getMessage(), th2);
                }
            }
        }

        public W7Cnq5() {
            this.aXYSYCVY = true;
            boolean z10 = ZKBAd.this.eLbhX59K;
            this.qLLw0g = z10;
            if (z10) {
                this.eszJ2B0a = new nkz1yj2i.W7Cnq5(ZKBAd.this.jAM6dcNA, ZKBAd.this.rJCQt16, (CameraUseInconsistentTimebaseQuirk) pfa7axje.RFQ3AA8.aXYSYCVY(CameraUseInconsistentTimebaseQuirk.class));
            } else {
                this.eszJ2B0a = null;
            }
            CodecStuckOnFlushQuirk codecStuckOnFlushQuirk = (CodecStuckOnFlushQuirk) pfa7axje.RFQ3AA8.aXYSYCVY(CodecStuckOnFlushQuirk.class);
            if (codecStuckOnFlushQuirk == null || !codecStuckOnFlushQuirk.oZ7qYn(ZKBAd.this.ivfTYNl.getString("mime"))) {
                return;
            }
            this.aXYSYCVY = false;
        }

        public static /* synthetic */ void dUI84(W7Cnq5 w7Cnq5, MediaCodec.CodecException codecException) {
            switch (ZKBAd.this.sMxPLer) {
                case CONFIGURED:
                case ERROR:
                case RELEASED:
                    return;
                case STARTED:
                case PAUSED:
                case STOPPING:
                case PENDING_START:
                case PENDING_START_PAUSED:
                case PENDING_RELEASE:
                    ZKBAd.this.f4bPf(codecException);
                    return;
                default:
                    throw new IllegalStateException("Unknown state: " + ZKBAd.this.sMxPLer);
            }
        }

        public static /* synthetic */ void eszJ2B0a(W7Cnq5 w7Cnq5, Executor executor, final JQAVH jqavh) {
            if (ZKBAd.this.sMxPLer == XbU7b.ERROR) {
                return;
            }
            try {
                Objects.requireNonNull(jqavh);
                executor.execute(new Runnable() { // from class: zp09c.UvR31Td
                    @Override // java.lang.Runnable
                    public final void run() {
                        jqavh.ivfTYNl();
                    }
                });
            } catch (RejectedExecutionException e10) {
                BcXKTU.zDWsfFRp(ZKBAd.this.eszJ2B0a, "Unable to post to the supplied executor.", e10);
            }
        }

        public static /* synthetic */ void ivfTYNl(W7Cnq5 w7Cnq5, final MediaFormat mediaFormat) {
            final JQAVH jqavh;
            Executor executor;
            if (w7Cnq5.zPJpxWz) {
                BcXKTU.q1ORKN(ZKBAd.this.eszJ2B0a, "Receives onOutputFormatChanged after codec is reset.");
                return;
            }
            switch (ZKBAd.this.sMxPLer) {
                case CONFIGURED:
                case ERROR:
                case RELEASED:
                    return;
                case STARTED:
                case PAUSED:
                case STOPPING:
                case PENDING_START:
                case PENDING_START_PAUSED:
                case PENDING_RELEASE:
                    ZKBAd zKBAd = ZKBAd.this;
                    if (zKBAd.eLbhX59K && zKBAd.m7KrVcu()) {
                        mediaFormat.setInteger("time-lapse-enable", 1);
                        mediaFormat.setInteger("time-lapse-fps", ((D4KLUvX) ZKBAd.this.zDWsfFRp).osx7Pl0E());
                    }
                    synchronized (ZKBAd.this.aXYSYCVY) {
                        ZKBAd zKBAd2 = ZKBAd.this;
                        jqavh = zKBAd2.n84TFkA9;
                        executor = zKBAd2.bsO5Vo;
                        break;
                    }
                    try {
                        executor.execute(new Runnable() { // from class: zp09c.BgOcqi
                            @Override // java.lang.Runnable
                            public final void run() {
                                jqavh.eszJ2B0a(new TPlO3() { // from class: zp09c.ECK8f
                                });
                            }
                        });
                        return;
                    } catch (RejectedExecutionException e10) {
                        BcXKTU.zDWsfFRp(ZKBAd.this.eszJ2B0a, "Unable to post to the supplied executor.", e10);
                        return;
                    }
                default:
                    throw new IllegalStateException("Unknown state: " + ZKBAd.this.sMxPLer);
            }
        }

        public static /* synthetic */ void osx7Pl0E(W7Cnq5 w7Cnq5, int i10) {
            if (w7Cnq5.zPJpxWz) {
                BcXKTU.q1ORKN(ZKBAd.this.eszJ2B0a, "Receives input frame after codec is reset.");
                return;
            }
            switch (ZKBAd.this.sMxPLer) {
                case CONFIGURED:
                case ERROR:
                case RELEASED:
                    return;
                case STARTED:
                case PAUSED:
                case STOPPING:
                case PENDING_START:
                case PENDING_START_PAUSED:
                case PENDING_RELEASE:
                    ZKBAd.this.q1ORKN.offer(Integer.valueOf(i10));
                    ZKBAd.this.rrOpSI();
                    return;
                default:
                    throw new IllegalStateException("Unknown state: " + ZKBAd.this.sMxPLer);
            }
        }

        public static /* synthetic */ void zDWsfFRp(W7Cnq5 w7Cnq5, MediaCodec.BufferInfo bufferInfo, MediaCodec mediaCodec, int i10) {
            ZKBAd zKBAd;
            final JQAVH jqavh;
            Executor executor;
            if (w7Cnq5.zPJpxWz) {
                BcXKTU.q1ORKN(ZKBAd.this.eszJ2B0a, "Receives frame after codec is reset.");
                return;
            }
            switch (ZKBAd.this.sMxPLer) {
                case CONFIGURED:
                case ERROR:
                case RELEASED:
                    return;
                case STARTED:
                case PAUSED:
                case STOPPING:
                case PENDING_START:
                case PENDING_START_PAUSED:
                case PENDING_RELEASE:
                    synchronized (ZKBAd.this.aXYSYCVY) {
                        zKBAd = ZKBAd.this;
                        jqavh = zKBAd.n84TFkA9;
                        executor = zKBAd.bsO5Vo;
                        break;
                    }
                    if (zKBAd.eLbhX59K && zKBAd.m7KrVcu()) {
                        bufferInfo.presentationTimeUs = ZKBAd.this.dhljW(bufferInfo.presentationTimeUs);
                    }
                    if (!w7Cnq5.eLbhX59K) {
                        w7Cnq5.eLbhX59K = true;
                        try {
                            Objects.requireNonNull(jqavh);
                            executor.execute(new Runnable() { // from class: zp09c.CWlPQz9u
                                @Override // java.lang.Runnable
                                public final void run() {
                                    jqavh.eLbhX59K();
                                }
                            });
                        } catch (RejectedExecutionException e10) {
                            BcXKTU.zDWsfFRp(ZKBAd.this.eszJ2B0a, "Unable to post to the supplied executor.", e10);
                        }
                        break;
                    }
                    if (!w7Cnq5.oZ7qYn(bufferInfo)) {
                        try {
                            ZKBAd.this.osx7Pl0E.releaseOutputBuffer(i10, false);
                        } catch (MediaCodec.CodecException e11) {
                            ZKBAd.this.f4bPf(e11);
                            return;
                        }
                        break;
                    } else {
                        if (!w7Cnq5.zDWsfFRp) {
                            w7Cnq5.zDWsfFRp = true;
                            BcXKTU.eszJ2B0a(ZKBAd.this.eszJ2B0a, "data timestampUs = " + bufferInfo.presentationTimeUs + ", data timebase = " + ZKBAd.this.rJCQt16 + ", current system uptimeMs = " + SystemClock.uptimeMillis() + ", current system realtimeMs = " + SystemClock.elapsedRealtime());
                        }
                        MediaCodec.BufferInfo bufferInfoQ1ORKN = w7Cnq5.q1ORKN(bufferInfo);
                        w7Cnq5.dUI84 = bufferInfoQ1ORKN.presentationTimeUs;
                        try {
                            w7Cnq5.uTIfLNK0(new zp09c.GU39Hcg(mediaCodec, i10, bufferInfoQ1ORKN), jqavh, executor);
                        } catch (MediaCodec.CodecException e12) {
                            ZKBAd.this.f4bPf(e12);
                            return;
                        }
                        break;
                    }
                    if (!w7Cnq5.ivfTYNl && w7Cnq5.rjljd6i(bufferInfo)) {
                        w7Cnq5.qLLw0g();
                    }
                    if (w7Cnq5.qLLw0g) {
                        w7Cnq5.qLLw0g = false;
                        return;
                    }
                    return;
                default:
                    throw new IllegalStateException("Unknown state: " + ZKBAd.this.sMxPLer);
            }
        }

        public final boolean mTWLV(MediaCodec.BufferInfo bufferInfo) {
            Executor executor;
            final JQAVH jqavh;
            ZKBAd.this.baBvqf(bufferInfo.presentationTimeUs);
            boolean zANB31q = ZKBAd.this.aNB31q(bufferInfo.presentationTimeUs);
            boolean z10 = this.oZ7qYn;
            if (!z10 && zANB31q) {
                BcXKTU.eszJ2B0a(ZKBAd.this.eszJ2B0a, "Switch to pause state");
                this.oZ7qYn = true;
                synchronized (ZKBAd.this.aXYSYCVY) {
                    ZKBAd zKBAd = ZKBAd.this;
                    executor = zKBAd.bsO5Vo;
                    jqavh = zKBAd.n84TFkA9;
                }
                Objects.requireNonNull(jqavh);
                executor.execute(new Runnable() { // from class: zp09c.ZTkvew3
                    @Override // java.lang.Runnable
                    public final void run() {
                        jqavh.aXYSYCVY();
                    }
                });
                ZKBAd zKBAd2 = ZKBAd.this;
                if (zKBAd2.sMxPLer == XbU7b.PAUSED && ((zKBAd2.eLbhX59K || pfa7axje.RFQ3AA8.aXYSYCVY(AudioEncoderIgnoresInputTimestampQuirk.class) == null) && (!ZKBAd.this.eLbhX59K || pfa7axje.RFQ3AA8.aXYSYCVY(VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk.class) == null))) {
                    HicDZW.MY3jR mY3jR = ZKBAd.this.dUI84;
                    if (mY3jR instanceof N1vNRFSd) {
                        ((N1vNRFSd) mY3jR).qLLw0g(false);
                    }
                    ZKBAd.this.jNLC3lHE(true);
                }
                ZKBAd.this.eTQUrp = Long.valueOf(bufferInfo.presentationTimeUs);
                ZKBAd zKBAd3 = ZKBAd.this;
                if (zKBAd3.mK94T) {
                    Future future = zKBAd3.nyeBEo;
                    if (future != null) {
                        future.cancel(true);
                    }
                    ZKBAd.this.wZvYQ();
                    ZKBAd.this.mK94T = false;
                }
            } else if (z10 && !zANB31q) {
                BcXKTU.eszJ2B0a(ZKBAd.this.eszJ2B0a, "Switch to resume state");
                this.oZ7qYn = false;
                if (ZKBAd.this.eLbhX59K && !ZKBAd.fIz14cTt(bufferInfo)) {
                    this.rjljd6i = true;
                }
            }
            return this.oZ7qYn;
        }

        public final boolean oZ7qYn(MediaCodec.BufferInfo bufferInfo) {
            if (this.ivfTYNl) {
                BcXKTU.eszJ2B0a(ZKBAd.this.eszJ2B0a, "Drop buffer by already reach end of stream.");
                return false;
            }
            if (bufferInfo.size <= 0) {
                BcXKTU.eszJ2B0a(ZKBAd.this.eszJ2B0a, "Drop buffer by invalid buffer size.");
                return false;
            }
            if ((bufferInfo.flags & 2) != 0) {
                BcXKTU.eszJ2B0a(ZKBAd.this.eszJ2B0a, "Drop buffer by codec config.");
                return false;
            }
            nkz1yj2i.W7Cnq5 w7Cnq5 = this.eszJ2B0a;
            if (w7Cnq5 != null) {
                bufferInfo.presentationTimeUs = w7Cnq5.aXYSYCVY(bufferInfo.presentationTimeUs);
            }
            long j10 = bufferInfo.presentationTimeUs;
            if (j10 <= this.osx7Pl0E) {
                BcXKTU.eszJ2B0a(ZKBAd.this.eszJ2B0a, "Drop buffer by out of order buffer from MediaCodec.");
                return false;
            }
            this.osx7Pl0E = j10;
            if (!ZKBAd.this.c1pvtY.contains(Long.valueOf(j10))) {
                BcXKTU.eszJ2B0a(ZKBAd.this.eszJ2B0a, "Drop buffer by not in start-stop range.");
                ZKBAd zKBAd = ZKBAd.this;
                if (zKBAd.mK94T && bufferInfo.presentationTimeUs >= ((Long) zKBAd.c1pvtY.getUpper()).longValue()) {
                    Future future = ZKBAd.this.nyeBEo;
                    if (future != null) {
                        future.cancel(true);
                    }
                    ZKBAd.this.eTQUrp = Long.valueOf(bufferInfo.presentationTimeUs);
                    ZKBAd.this.wZvYQ();
                    ZKBAd.this.mK94T = false;
                }
                return false;
            }
            if (mTWLV(bufferInfo)) {
                BcXKTU.eszJ2B0a(ZKBAd.this.eszJ2B0a, "Drop buffer by pause.");
                return false;
            }
            if (ZKBAd.this.ceTXybVl(bufferInfo) <= this.dUI84) {
                BcXKTU.eszJ2B0a(ZKBAd.this.eszJ2B0a, "Drop buffer by adjusted time is less than the last sent time.");
                if (ZKBAd.this.eLbhX59K && ZKBAd.fIz14cTt(bufferInfo)) {
                    this.rjljd6i = true;
                }
                return false;
            }
            if (!this.zDWsfFRp && !this.rjljd6i && ZKBAd.this.eLbhX59K) {
                this.rjljd6i = true;
            }
            if (this.rjljd6i) {
                if (!ZKBAd.fIz14cTt(bufferInfo)) {
                    BcXKTU.eszJ2B0a(ZKBAd.this.eszJ2B0a, "Drop buffer by not a key frame.");
                    ZKBAd.this.gOqrBax();
                    return false;
                }
                this.rjljd6i = false;
            }
            return true;
        }

        @Override // android.media.MediaCodec.Callback
        public void onError(MediaCodec mediaCodec, final MediaCodec.CodecException codecException) {
            ZKBAd.this.rjljd6i.execute(new Runnable() { // from class: zp09c.QLaNltKD
                @Override // java.lang.Runnable
                public final void run() {
                    ZKBAd.W7Cnq5.dUI84(this.njNibPNp, codecException);
                }
            });
        }

        @Override // android.media.MediaCodec.Callback
        public void onInputBufferAvailable(MediaCodec mediaCodec, final int i10) {
            ZKBAd.this.rjljd6i.execute(new Runnable() { // from class: zp09c.QChIE25g
                @Override // java.lang.Runnable
                public final void run() {
                    ZKBAd.W7Cnq5.osx7Pl0E(this.njNibPNp, i10);
                }
            });
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputBufferAvailable(final MediaCodec mediaCodec, final int i10, final MediaCodec.BufferInfo bufferInfo) {
            ZKBAd.this.rjljd6i.execute(new Runnable() { // from class: zp09c.O0DWnU
                @Override // java.lang.Runnable
                public final void run() {
                    ZKBAd.W7Cnq5.zDWsfFRp(this.njNibPNp, bufferInfo, mediaCodec, i10);
                }
            });
        }

        @Override // android.media.MediaCodec.Callback
        public void onOutputFormatChanged(MediaCodec mediaCodec, final MediaFormat mediaFormat) {
            BcXKTU.eszJ2B0a(ZKBAd.this.eszJ2B0a, "onOutputFormatChanged: mediaFormat = " + mediaFormat + ", CSD data = " + uek85m.LNd998w.zDWsfFRp(mediaFormat));
            ZKBAd.this.rjljd6i.execute(new Runnable() { // from class: zp09c.YcaGN
                @Override // java.lang.Runnable
                public final void run() {
                    ZKBAd.W7Cnq5.ivfTYNl(this.njNibPNp, mediaFormat);
                }
            });
        }

        public final MediaCodec.BufferInfo q1ORKN(MediaCodec.BufferInfo bufferInfo) {
            long jCeTXybVl = ZKBAd.this.ceTXybVl(bufferInfo);
            if (bufferInfo.presentationTimeUs == jCeTXybVl) {
                return bufferInfo;
            }
            wodoxfe.HicDZW.rjljd6i(jCeTXybVl > this.dUI84);
            MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
            bufferInfo2.set(bufferInfo.offset, bufferInfo.size, jCeTXybVl, bufferInfo.flags);
            return bufferInfo2;
        }

        public void qLLw0g() {
            ZKBAd zKBAd;
            final JQAVH jqavh;
            final Executor executor;
            BcXKTU.eszJ2B0a(ZKBAd.this.eszJ2B0a, "reachEndData");
            if (this.ivfTYNl) {
                return;
            }
            this.ivfTYNl = true;
            if (ZKBAd.this.z3luKc != null) {
                ZKBAd.this.z3luKc.cancel(false);
                ZKBAd.this.z3luKc = null;
            }
            synchronized (ZKBAd.this.aXYSYCVY) {
                zKBAd = ZKBAd.this;
                jqavh = zKBAd.n84TFkA9;
                executor = zKBAd.bsO5Vo;
            }
            zKBAd.htsFy(new Runnable() { // from class: zp09c.FsJiNjAN
                @Override // java.lang.Runnable
                public final void run() {
                    ZKBAd.W7Cnq5.eszJ2B0a(this.njNibPNp, executor, jqavh);
                }
            });
        }

        public final boolean rjljd6i(MediaCodec.BufferInfo bufferInfo) {
            if (!ZKBAd.sgXstV(bufferInfo) || uYRSwDm()) {
                return this.aXYSYCVY && zPJpxWz(bufferInfo);
            }
            return true;
        }

        public final void uTIfLNK0(final zp09c.GU39Hcg gU39Hcg, final JQAVH jqavh, Executor executor) {
            ZKBAd.this.yxejkub.add(gU39Hcg);
            z4yzqcs.SFMiYa.zPJpxWz(gU39Hcg.ivfTYNl(), new MY3jR(gU39Hcg), ZKBAd.this.rjljd6i);
            try {
                executor.execute(new Runnable() { // from class: zp09c.Kuh1mAB7
                    @Override // java.lang.Runnable
                    public final void run() {
                        jqavh.osx7Pl0E(gU39Hcg);
                    }
                });
            } catch (RejectedExecutionException e10) {
                BcXKTU.zDWsfFRp(ZKBAd.this.eszJ2B0a, "Unable to post to the supplied executor.", e10);
                gU39Hcg.close();
            }
        }

        public final boolean uYRSwDm() {
            return this.qLLw0g && pfa7axje.RFQ3AA8.aXYSYCVY(PrematureEndOfStreamVideoQuirk.class) != null;
        }

        public void yxejkub() {
            this.zPJpxWz = true;
        }

        public final boolean zPJpxWz(MediaCodec.BufferInfo bufferInfo) {
            ZKBAd zKBAd = ZKBAd.this;
            return zKBAd.fk0tr && bufferInfo.presentationTimeUs > ((Long) zKBAd.c1pvtY.getUpper()).longValue();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum XbU7b {
        CONFIGURED,
        STARTED,
        PAUSED,
        STOPPING,
        PENDING_START,
        PENDING_START_PAUSED,
        PENDING_RELEASE,
        ERROR,
        RELEASED
    }

    static {
        Long lValueOf = Long.valueOf(LongCompanionObject.MAX_VALUE);
        egsKh = Range.create(lValueOf, lValueOf);
    }

    public ZKBAd(Executor executor, Lx1jI lx1jI, int i10) throws Db8eU7XV {
        boolean z10 = false;
        wodoxfe.HicDZW.dUI84(executor);
        this.zDWsfFRp = (Lx1jI) wodoxfe.HicDZW.dUI84(lx1jI);
        MediaCodec mediaCodecAXYSYCVY = xaz9o.MY3jR.aXYSYCVY(lx1jI);
        this.osx7Pl0E = mediaCodecAXYSYCVY;
        MediaCodecInfo codecInfo = mediaCodecAXYSYCVY.getCodecInfo();
        this.rjljd6i = dqrdahh.MY3jR.osx7Pl0E(executor);
        MediaFormat mediaFormatELbhX59K = lx1jI.eLbhX59K();
        this.ivfTYNl = mediaFormatELbhX59K;
        DfHk7 dfHk7AXYSYCVY = lx1jI.aXYSYCVY();
        this.rJCQt16 = dfHk7AXYSYCVY;
        this.jAM6dcNA = pXVfQS(new CuakH3s9(), new cep38wc.MY3jR() { // from class: zp09c.VI3TfJlk
            @Override // cep38wc.MY3jR
            public final Object apply(Object obj) {
                return Long.valueOf(this.eszJ2B0a.dhljW(((Long) obj).longValue()));
            }
        });
        if (lx1jI instanceof zp09c.MY3jR) {
            zp09c.MY3jR mY3jR = (zp09c.MY3jR) lx1jI;
            this.eszJ2B0a = "AudioEncoder";
            this.eLbhX59K = false;
            this.dUI84 = new N1vNRFSd();
            this.oZ7qYn = new zp09c.AAnYcst(codecInfo, lx1jI.eszJ2B0a());
            this.rtsRj = new Rational(mY3jR.zDWsfFRp(), mY3jR.ivfTYNl());
        } else {
            if (!(lx1jI instanceof D4KLUvX)) {
                throw new Db8eU7XV("Unknown encoder config type");
            }
            D4KLUvX d4KLUvX = (D4KLUvX) lx1jI;
            this.eszJ2B0a = "VideoEncoder";
            this.eLbhX59K = true;
            this.dUI84 = new GU39Hcg();
            VaiTyLF vaiTyLF = new VaiTyLF(codecInfo, lx1jI.eszJ2B0a());
            z3luKc(vaiTyLF, mediaFormatELbhX59K);
            this.oZ7qYn = vaiTyLF;
            this.rtsRj = new Rational(d4KLUvX.osx7Pl0E(), d4KLUvX.rjljd6i());
        }
        BcXKTU.eszJ2B0a(this.eszJ2B0a, "mInputTimebase = " + dfHk7AXYSYCVY);
        BcXKTU.eszJ2B0a(this.eszJ2B0a, "mMediaFormat = " + mediaFormatELbhX59K);
        BcXKTU.eszJ2B0a(this.eszJ2B0a, "mCaptureToEncodeFrameRateRatio = " + this.rtsRj);
        try {
            bzHsCEa();
            final AtomicReference atomicReference = new AtomicReference();
            this.zPJpxWz = z4yzqcs.SFMiYa.rtsRj(androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: zp09c.Gyx10a
                @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
                public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR2) {
                    return ZKBAd.n84TFkA9(atomicReference, mY3jR2);
                }
            }));
            this.qLLw0g = (androidx.concurrent.futures.RFQ3AA8.MY3jR) wodoxfe.HicDZW.dUI84((androidx.concurrent.futures.RFQ3AA8.MY3jR) atomicReference.get());
            if (this.eLbhX59K && i10 == 1 && pfa7axje.RFQ3AA8.aXYSYCVY(PreviewFreezeAfterHighSpeedRecordingQuirk.class) != null) {
                z10 = true;
            }
            this.oyaOvpOs = z10;
            kOOHmYh(XbU7b.CONFIGURED);
        } catch (MediaCodec.CodecException e10) {
            throw new Db8eU7XV(e10);
        }
    }

    public static /* synthetic */ void c1pvtY(ZKBAd zKBAd) {
        switch (zKBAd.sMxPLer) {
            case CONFIGURED:
            case STARTED:
            case PAUSED:
            case ERROR:
                zKBAd.yiLiUsMh();
                return;
            case STOPPING:
            case PENDING_START:
            case PENDING_START_PAUSED:
                zKBAd.kOOHmYh(XbU7b.PENDING_RELEASE);
                return;
            case PENDING_RELEASE:
            case RELEASED:
                return;
            default:
                throw new IllegalStateException("Unknown state: " + zKBAd.sMxPLer);
        }
    }

    public static /* synthetic */ Object eImdmIyv(AtomicReference atomicReference, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        atomicReference.set(mY3jR);
        return "acquireInputBuffer";
    }

    public static boolean fIz14cTt(MediaCodec.BufferInfo bufferInfo) {
        return (bufferInfo.flags & 1) != 0;
    }

    public static /* synthetic */ void jAM6dcNA(final ZKBAd zKBAd, long j10, long j11) {
        switch (zKBAd.sMxPLer) {
            case CONFIGURED:
            case STOPPING:
            case ERROR:
                return;
            case STARTED:
            case PAUSED:
                XbU7b xbU7b = zKBAd.sMxPLer;
                zKBAd.kOOHmYh(XbU7b.STOPPING);
                Long l10 = (Long) zKBAd.c1pvtY.getLower();
                long jLongValue = l10.longValue();
                if (jLongValue == LongCompanionObject.MAX_VALUE) {
                    throw new AssertionError("There should be a \"start\" before \"stop\"");
                }
                if (j10 == -1) {
                    j10 = j11;
                } else if (j10 < jLongValue) {
                    BcXKTU.q1ORKN(zKBAd.eszJ2B0a, "The expected stop time is less than the start time. Use current time as stop time.");
                    j10 = j11;
                }
                if (j10 < jLongValue) {
                    throw new AssertionError("The start time should be before the stop time.");
                }
                zKBAd.c1pvtY = Range.create(l10, Long.valueOf(j10));
                BcXKTU.eszJ2B0a(zKBAd.eszJ2B0a, "Stop on " + uek85m.LNd998w.osx7Pl0E(j10));
                if (xbU7b == XbU7b.PAUSED && zKBAd.eTQUrp != null) {
                    zKBAd.wZvYQ();
                    return;
                } else {
                    zKBAd.mK94T = true;
                    zKBAd.nyeBEo = dqrdahh.MY3jR.zDWsfFRp().schedule(new Runnable() { // from class: zp09c.XR9Xco
                        @Override // java.lang.Runnable
                        public final void run() {
                            ZKBAd zKBAd2 = this.njNibPNp;
                            zKBAd2.rjljd6i.execute(new Runnable() { // from class: zp09c.LksRT6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ZKBAd.oZ7qYn(this.njNibPNp);
                                }
                            });
                        }
                    }, 1000L, TimeUnit.MILLISECONDS);
                    return;
                }
            case PENDING_START:
            case PENDING_START_PAUSED:
                zKBAd.kOOHmYh(XbU7b.CONFIGURED);
                return;
            case PENDING_RELEASE:
            case RELEASED:
                throw new IllegalStateException("Encoder is released");
            default:
                throw new IllegalStateException("Unknown state: " + zKBAd.sMxPLer);
        }
    }

    public static /* synthetic */ void mTWLV(ZKBAd zKBAd) {
        zKBAd.gA0EO = true;
        if (zKBAd.jdF33N) {
            if (!zKBAd.oyaOvpOs) {
                BcXKTU.eszJ2B0a(zKBAd.eszJ2B0a, "mMediaCodec.stop()");
                zKBAd.osx7Pl0E.stop();
            }
            zKBAd.bzHsCEa();
        }
    }

    public static /* synthetic */ Object n84TFkA9(AtomicReference atomicReference, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        atomicReference.set(mY3jR);
        return "mReleasedFuture";
    }

    public static /* synthetic */ void oZ7qYn(ZKBAd zKBAd) {
        if (zKBAd.mK94T) {
            BcXKTU.q1ORKN(zKBAd.eszJ2B0a, "The data didn't reach the expected timestamp before timeout, stop the codec.");
            zKBAd.eTQUrp = null;
            zKBAd.wZvYQ();
            zKBAd.mK94T = false;
        }
    }

    public static IJQvNt pXVfQS(IJQvNt iJQvNt, cep38wc.MY3jR mY3jR) {
        return new RFQ3AA8(mY3jR, iJQvNt);
    }

    public static /* synthetic */ void q1ORKN(ZKBAd zKBAd, long j10) {
        switch (zKBAd.sMxPLer) {
            case CONFIGURED:
            case PAUSED:
            case STOPPING:
            case PENDING_START_PAUSED:
            case ERROR:
                return;
            case STARTED:
                BcXKTU.eszJ2B0a(zKBAd.eszJ2B0a, "Pause on " + uek85m.LNd998w.osx7Pl0E(j10));
                zKBAd.mTWLV.addLast(Range.create(Long.valueOf(j10), Long.valueOf(LongCompanionObject.MAX_VALUE)));
                zKBAd.kOOHmYh(XbU7b.PAUSED);
                return;
            case PENDING_START:
                zKBAd.kOOHmYh(XbU7b.PENDING_START_PAUSED);
                return;
            case PENDING_RELEASE:
            case RELEASED:
                throw new IllegalStateException("Encoder is released");
            default:
                throw new IllegalStateException("Unknown state: " + zKBAd.sMxPLer);
        }
    }

    public static /* synthetic */ void rtsRj(ZKBAd zKBAd, long j10) {
        switch (zKBAd.sMxPLer) {
            case CONFIGURED:
                zKBAd.eTQUrp = null;
                BcXKTU.eszJ2B0a(zKBAd.eszJ2B0a, "Start on " + uek85m.LNd998w.osx7Pl0E(j10));
                try {
                    if (zKBAd.jdF33N) {
                        zKBAd.bzHsCEa();
                    }
                    zKBAd.c1pvtY = Range.create(Long.valueOf(j10), Long.valueOf(LongCompanionObject.MAX_VALUE));
                    BcXKTU.eszJ2B0a(zKBAd.eszJ2B0a, "mMediaCodec.start()");
                    zKBAd.osx7Pl0E.start();
                    HicDZW.MY3jR mY3jR = zKBAd.dUI84;
                    if (mY3jR instanceof N1vNRFSd) {
                        ((N1vNRFSd) mY3jR).qLLw0g(true);
                    }
                    zKBAd.kOOHmYh(XbU7b.STARTED);
                    return;
                } catch (MediaCodec.CodecException e10) {
                    zKBAd.f4bPf(e10);
                    return;
                }
            case STARTED:
            case PENDING_START:
            case ERROR:
                return;
            case PAUSED:
                zKBAd.eTQUrp = null;
                Range range = (Range) zKBAd.mTWLV.removeLast();
                wodoxfe.HicDZW.zPJpxWz(range != null && ((Long) range.getUpper()).longValue() == LongCompanionObject.MAX_VALUE, "There should be a \"pause\" before \"resume\"");
                Long l10 = (Long) range.getLower();
                long jLongValue = l10.longValue();
                zKBAd.mTWLV.addLast(Range.create(l10, Long.valueOf(j10)));
                BcXKTU.eszJ2B0a(zKBAd.eszJ2B0a, "Resume on " + uek85m.LNd998w.osx7Pl0E(j10) + "\nPaused duration = " + uek85m.LNd998w.osx7Pl0E(j10 - jLongValue));
                if ((zKBAd.eLbhX59K || pfa7axje.RFQ3AA8.aXYSYCVY(AudioEncoderIgnoresInputTimestampQuirk.class) == null) && (!zKBAd.eLbhX59K || pfa7axje.RFQ3AA8.aXYSYCVY(VideoEncoderSuspendDoesNotIncludeSuspendTimeQuirk.class) == null)) {
                    zKBAd.jNLC3lHE(false);
                    HicDZW.MY3jR mY3jR2 = zKBAd.dUI84;
                    if (mY3jR2 instanceof N1vNRFSd) {
                        ((N1vNRFSd) mY3jR2).qLLw0g(true);
                    }
                }
                if (zKBAd.eLbhX59K) {
                    zKBAd.gOqrBax();
                }
                zKBAd.kOOHmYh(XbU7b.STARTED);
                return;
            case STOPPING:
            case PENDING_START_PAUSED:
                zKBAd.kOOHmYh(XbU7b.PENDING_START);
                return;
            case PENDING_RELEASE:
            case RELEASED:
                throw new IllegalStateException("Encoder is released");
            default:
                throw new IllegalStateException("Unknown state: " + zKBAd.sMxPLer);
        }
    }

    public static /* synthetic */ void sMxPLer(ZKBAd zKBAd, List list, Runnable runnable) {
        if (zKBAd.sMxPLer != XbU7b.ERROR) {
            if (!list.isEmpty()) {
                BcXKTU.eszJ2B0a(zKBAd.eszJ2B0a, "encoded data and input buffers are returned");
            }
            if (!(zKBAd.dUI84 instanceof GU39Hcg) || zKBAd.gA0EO || zKBAd.ydGaB1bU()) {
                BcXKTU.eszJ2B0a(zKBAd.eszJ2B0a, "mMediaCodec.stop()");
                zKBAd.osx7Pl0E.stop();
            } else {
                if (zKBAd.oyaOvpOs) {
                    BcXKTU.eszJ2B0a(zKBAd.eszJ2B0a, "mMediaCodec.stop()");
                    zKBAd.osx7Pl0E.stop();
                } else {
                    BcXKTU.eszJ2B0a(zKBAd.eszJ2B0a, "mMediaCodec.flush()");
                    zKBAd.osx7Pl0E.flush();
                }
                zKBAd.jdF33N = true;
            }
        }
        if (runnable != null) {
            runnable.run();
        }
        zKBAd.myMyVU();
    }

    public static boolean sVizei(Rational rational) {
        return rational != null && rational.getDenominator() == rational.getNumerator();
    }

    public static boolean sgXstV(MediaCodec.BufferInfo bufferInfo) {
        return (bufferInfo.flags & 4) != 0;
    }

    public static /* synthetic */ void uTIfLNK0(Executor executor, final W7Cnq5 w7Cnq5) {
        Objects.requireNonNull(w7Cnq5);
        executor.execute(new Runnable() { // from class: zp09c.U080F
            @Override // java.lang.Runnable
            public final void run() {
                w7Cnq5.qLLw0g();
            }
        });
    }

    public static /* synthetic */ void zPJpxWz(ZKBAd zKBAd) {
        int iOrdinal = zKBAd.sMxPLer.ordinal();
        if (iOrdinal == 1) {
            zKBAd.gOqrBax();
        } else if (iOrdinal == 6 || iOrdinal == 8) {
            throw new IllegalStateException("Encoder is released");
        }
    }

    public boolean aNB31q(long j10) {
        for (Range range : this.mTWLV) {
            if (range.contains(Long.valueOf(j10))) {
                return true;
            }
            if (j10 < ((Long) range.getLower()).longValue()) {
                break;
            }
        }
        return false;
    }

    @Override // zp09c.HicDZW
    public void aXYSYCVY(JQAVH jqavh, Executor executor) {
        synchronized (this.aXYSYCVY) {
            this.n84TFkA9 = jqavh;
            this.bsO5Vo = executor;
        }
    }

    public final void akPTh9t() {
        BcXKTU.eszJ2B0a(this.eszJ2B0a, "signalEndOfInputStream");
        z4yzqcs.SFMiYa.zPJpxWz(gA0EO(), new MY3jR(), this.rjljd6i);
    }

    public void baBvqf(long j10) {
        while (!this.mTWLV.isEmpty()) {
            Range range = (Range) this.mTWLV.getFirst();
            if (j10 <= ((Long) range.getUpper()).longValue()) {
                return;
            }
            this.mTWLV.removeFirst();
            this.eImdmIyv += ((Long) range.getUpper()).longValue() - ((Long) range.getLower()).longValue();
            BcXKTU.eszJ2B0a(this.eszJ2B0a, "Total paused duration = " + uek85m.LNd998w.osx7Pl0E(this.eImdmIyv));
        }
    }

    public final void bzHsCEa() {
        this.c1pvtY = egsKh;
        this.eImdmIyv = 0L;
        this.mTWLV.clear();
        this.q1ORKN.clear();
        Iterator it2 = this.uTIfLNK0.iterator();
        while (it2.hasNext()) {
            ((androidx.concurrent.futures.RFQ3AA8.MY3jR) it2.next()).zDWsfFRp();
        }
        this.uTIfLNK0.clear();
        BcXKTU.eszJ2B0a(this.eszJ2B0a, "mMediaCodec.reset()");
        this.osx7Pl0E.reset();
        this.jdF33N = false;
        this.gA0EO = false;
        this.fk0tr = false;
        this.mK94T = false;
        Future future = this.nyeBEo;
        if (future != null) {
            future.cancel(true);
            this.nyeBEo = null;
        }
        Future future2 = this.z3luKc;
        if (future2 != null) {
            future2.cancel(false);
            this.z3luKc = null;
        }
        W7Cnq5 w7Cnq5 = this.wtGiK9b;
        if (w7Cnq5 != null) {
            w7Cnq5.yxejkub();
        }
        this.wtGiK9b = new W7Cnq5();
        BcXKTU.eszJ2B0a(this.eszJ2B0a, "mMediaCodec.setCallback()");
        this.osx7Pl0E.setCallback(this.wtGiK9b);
        BcXKTU.eszJ2B0a(this.eszJ2B0a, "mMediaCodec.configure()");
        this.osx7Pl0E.configure(this.ivfTYNl, (Surface) null, (MediaCrypto) null, 1);
        HicDZW.MY3jR mY3jR = this.dUI84;
        if (mY3jR instanceof GU39Hcg) {
            ((GU39Hcg) mY3jR).ivfTYNl();
        }
    }

    public long ceTXybVl(MediaCodec.BufferInfo bufferInfo) {
        long j10 = this.eImdmIyv;
        return j10 > 0 ? bufferInfo.presentationTimeUs - j10 : bufferInfo.presentationTimeUs;
    }

    public void d3penA(final int i10, final String str, final Throwable th2) {
        switch (this.sMxPLer) {
            case CONFIGURED:
                hOK23P5(i10, str, th2);
                bzHsCEa();
                break;
            case STARTED:
            case PAUSED:
            case STOPPING:
            case PENDING_START:
            case PENDING_START_PAUSED:
            case PENDING_RELEASE:
                kOOHmYh(XbU7b.ERROR);
                htsFy(new Runnable() { // from class: zp09c.VVpVRy
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.hOK23P5(i10, str, th2);
                    }
                });
                break;
            case ERROR:
                BcXKTU.uTIfLNK0(this.eszJ2B0a, "Get more than one error: " + str + "(" + i10 + ")", th2);
                break;
        }
    }

    @Override // zp09c.HicDZW
    public int dUI84() {
        if (this.ivfTYNl.containsKey("bitrate")) {
            return this.ivfTYNl.getInteger("bitrate");
        }
        return 0;
    }

    public final long dhljW(long j10) {
        return m7KrVcu() ? Math.round(j10 * this.rtsRj.doubleValue()) : j10;
    }

    @Override // zp09c.HicDZW
    public void eLbhX59K(final long j10) {
        final long jEgsKh = egsKh();
        this.rjljd6i.execute(new Runnable() { // from class: zp09c.Jg4Z0Io9
            @Override // java.lang.Runnable
            public final void run() {
                ZKBAd.jAM6dcNA(this.njNibPNp, j10, jEgsKh);
            }
        });
    }

    public long egsKh() {
        return this.jAM6dcNA.aXYSYCVY();
    }

    @Override // zp09c.HicDZW
    public void eszJ2B0a() {
        final long jEgsKh = egsKh();
        this.rjljd6i.execute(new Runnable() { // from class: zp09c.NUIvmoc
            @Override // java.lang.Runnable
            public final void run() {
                ZKBAd.q1ORKN(this.njNibPNp, jEgsKh);
            }
        });
    }

    public void f4bPf(MediaCodec.CodecException codecException) {
        d3penA(1, codecException.getMessage(), codecException);
    }

    public final void fk0tr() {
        if (pfa7axje.RFQ3AA8.aXYSYCVY(SignalEosOutputBufferNotComeQuirk.class) != null) {
            final W7Cnq5 w7Cnq5 = this.wtGiK9b;
            final Executor executor = this.rjljd6i;
            Future future = this.z3luKc;
            if (future != null) {
                future.cancel(false);
            }
            this.z3luKc = dqrdahh.MY3jR.zDWsfFRp().schedule(new Runnable() { // from class: zp09c.AliKj1I
                @Override // java.lang.Runnable
                public final void run() {
                    ZKBAd.uTIfLNK0(executor, w7Cnq5);
                }
            }, 1000L, TimeUnit.MILLISECONDS);
        }
    }

    public kh5243.N1vNRFSd gA0EO() {
        switch (this.sMxPLer) {
            case CONFIGURED:
                return z4yzqcs.SFMiYa.uYRSwDm(new IllegalStateException("Encoder is not started yet."));
            case STARTED:
            case PAUSED:
            case STOPPING:
            case PENDING_START:
            case PENDING_START_PAUSED:
            case PENDING_RELEASE:
                final AtomicReference atomicReference = new AtomicReference();
                kh5243.N1vNRFSd n1vNRFSdEszJ2B0a = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: zp09c.ItX6BnZf
                    @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
                    public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                        return ZKBAd.eImdmIyv(atomicReference, mY3jR);
                    }
                });
                final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR = (androidx.concurrent.futures.RFQ3AA8.MY3jR) wodoxfe.HicDZW.dUI84((androidx.concurrent.futures.RFQ3AA8.MY3jR) atomicReference.get());
                this.uTIfLNK0.offer(mY3jR);
                mY3jR.eszJ2B0a(new Runnable() { // from class: zp09c.GMtmhHQ
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.uTIfLNK0.remove(mY3jR);
                    }
                }, this.rjljd6i);
                rrOpSI();
                return n1vNRFSdEszJ2B0a;
            case ERROR:
                return z4yzqcs.SFMiYa.uYRSwDm(new IllegalStateException("Encoder is in error state."));
            case RELEASED:
                return z4yzqcs.SFMiYa.uYRSwDm(new IllegalStateException("Encoder is released."));
            default:
                throw new IllegalStateException("Unknown state: " + this.sMxPLer);
        }
    }

    public void gOqrBax() {
        Bundle bundle = new Bundle();
        bundle.putInt("request-sync", 0);
        BcXKTU.eszJ2B0a(this.eszJ2B0a, "mMediaCodec.setParameters - requestKeyFrameToMediaCodec");
        this.osx7Pl0E.setParameters(bundle);
    }

    @Override // zp09c.HicDZW
    public AL02fFI getEncoderInfo() {
        return this.oZ7qYn;
    }

    public void hOK23P5(final int i10, final String str, final Throwable th2) {
        final JQAVH jqavh;
        Executor executor;
        synchronized (this.aXYSYCVY) {
            jqavh = this.n84TFkA9;
            executor = this.bsO5Vo;
        }
        try {
            executor.execute(new Runnable() { // from class: zp09c.H8UuVVi
                @Override // java.lang.Runnable
                public final void run() {
                    jqavh.zDWsfFRp(new N1vNRFSd(i10, str, th2));
                }
            });
        } catch (RejectedExecutionException e10) {
            BcXKTU.zDWsfFRp(this.eszJ2B0a, "Unable to post to the supplied executor.", e10);
        }
    }

    public void htsFy(final Runnable runnable) {
        BcXKTU.eszJ2B0a(this.eszJ2B0a, "stopMediaCodec");
        final ArrayList arrayList = new ArrayList();
        Iterator it2 = this.yxejkub.iterator();
        while (it2.hasNext()) {
            arrayList.add(((zp09c.GU39Hcg) it2.next()).ivfTYNl());
        }
        Iterator it3 = this.uYRSwDm.iterator();
        while (it3.hasNext()) {
            arrayList.add(((ZnYtB8l) it3.next()).eLbhX59K());
        }
        if (!arrayList.isEmpty()) {
            BcXKTU.eszJ2B0a(this.eszJ2B0a, "Waiting for resources to return. encoded data = " + this.yxejkub.size() + ", input buffers = " + this.uYRSwDm.size());
        }
        z4yzqcs.SFMiYa.sMxPLer(arrayList).yxejkub(new Runnable() { // from class: zp09c.RkdvoZ
            @Override // java.lang.Runnable
            public final void run() {
                ZKBAd.sMxPLer(this.njNibPNp, arrayList, runnable);
            }
        }, this.rjljd6i);
    }

    @Override // zp09c.HicDZW
    public kh5243.N1vNRFSd ivfTYNl() {
        return this.zPJpxWz;
    }

    public void jNLC3lHE(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putInt("drop-input-frames", z10 ? 1 : 0);
        BcXKTU.eszJ2B0a(this.eszJ2B0a, "mMediaCodec.setParameters - setMediaCodecPaused: " + z10);
        this.osx7Pl0E.setParameters(bundle);
    }

    public final void kOOHmYh(XbU7b xbU7b) {
        if (this.sMxPLer == xbU7b) {
            return;
        }
        BcXKTU.eszJ2B0a(this.eszJ2B0a, "Transitioning encoder internal state: " + this.sMxPLer + " --> " + xbU7b);
        this.sMxPLer = xbU7b;
    }

    public final boolean m7KrVcu() {
        return !sVizei(this.rtsRj);
    }

    public void myMyVU() {
        XbU7b xbU7b = this.sMxPLer;
        if (xbU7b == XbU7b.PENDING_RELEASE) {
            yiLiUsMh();
            return;
        }
        if (!this.jdF33N) {
            bzHsCEa();
        }
        kOOHmYh(XbU7b.CONFIGURED);
        if (xbU7b == XbU7b.PENDING_START || xbU7b == XbU7b.PENDING_START_PAUSED) {
            start();
            if (xbU7b == XbU7b.PENDING_START_PAUSED) {
                eszJ2B0a();
            }
        }
    }

    public void oqgjooY() {
        BcXKTU.eszJ2B0a(this.eszJ2B0a, "signalSourceStopped");
        this.rjljd6i.execute(new Runnable() { // from class: zp09c.AXWzg4r
            @Override // java.lang.Runnable
            public final void run() {
                ZKBAd.mTWLV(this.njNibPNp);
            }
        });
    }

    @Override // zp09c.HicDZW
    public void osx7Pl0E() {
        this.rjljd6i.execute(new Runnable() { // from class: zp09c.SFMiYa
            @Override // java.lang.Runnable
            public final void run() {
                ZKBAd.zPJpxWz(this.njNibPNp);
            }
        });
    }

    @Override // zp09c.HicDZW
    public void release() {
        this.rjljd6i.execute(new Runnable() { // from class: zp09c.O5Z56VT6
            @Override // java.lang.Runnable
            public final void run() {
                ZKBAd.c1pvtY(this.njNibPNp);
            }
        });
    }

    public void rrOpSI() {
        while (!this.uTIfLNK0.isEmpty() && !this.q1ORKN.isEmpty()) {
            androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR = (androidx.concurrent.futures.RFQ3AA8.MY3jR) this.uTIfLNK0.poll();
            Objects.requireNonNull(mY3jR);
            Integer num = (Integer) this.q1ORKN.poll();
            Objects.requireNonNull(num);
            try {
                final AAnYcst aAnYcst = new AAnYcst(this.osx7Pl0E, num.intValue());
                if (mY3jR.eLbhX59K(aAnYcst)) {
                    this.uYRSwDm.add(aAnYcst);
                    aAnYcst.eLbhX59K().yxejkub(new Runnable() { // from class: zp09c.PGzD6265
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.njNibPNp.uYRSwDm.remove(aAnYcst);
                        }
                    }, this.rjljd6i);
                } else {
                    aAnYcst.osx7Pl0E();
                }
            } catch (MediaCodec.CodecException e10) {
                f4bPf(e10);
                return;
            }
        }
    }

    @Override // zp09c.HicDZW
    public void start() {
        final long jEgsKh = egsKh();
        this.rjljd6i.execute(new Runnable() { // from class: zp09c.JmXmcSi
            @Override // java.lang.Runnable
            public final void run() {
                ZKBAd.rtsRj(this.njNibPNp, jEgsKh);
            }
        });
    }

    public void wZvYQ() {
        BcXKTU.eszJ2B0a(this.eszJ2B0a, "signalCodecStop");
        HicDZW.MY3jR mY3jR = this.dUI84;
        if (mY3jR instanceof N1vNRFSd) {
            ((N1vNRFSd) mY3jR).qLLw0g(false);
            ArrayList arrayList = new ArrayList();
            Iterator it2 = this.uYRSwDm.iterator();
            while (it2.hasNext()) {
                arrayList.add(((ZnYtB8l) it2.next()).eLbhX59K());
            }
            z4yzqcs.SFMiYa.sMxPLer(arrayList).yxejkub(new Runnable() { // from class: zp09c.IMpOqqn
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.akPTh9t();
                }
            }, this.rjljd6i);
            return;
        }
        if (mY3jR instanceof GU39Hcg) {
            try {
                fk0tr();
                BcXKTU.eszJ2B0a(this.eszJ2B0a, "mMediaCodec.signalEndOfInputStream()");
                this.osx7Pl0E.signalEndOfInputStream();
                this.fk0tr = true;
            } catch (MediaCodec.CodecException e10) {
                f4bPf(e10);
            }
        }
    }

    public final boolean ydGaB1bU() {
        return pfa7axje.RFQ3AA8.aXYSYCVY(StopCodecAfterSurfaceRemovalCrashMediaServerQuirk.class) != null;
    }

    public final void yiLiUsMh() {
        BcXKTU.eszJ2B0a(this.eszJ2B0a, "releaseInternal");
        if (this.jdF33N) {
            if (!this.oyaOvpOs) {
                BcXKTU.eszJ2B0a(this.eszJ2B0a, "mMediaCodec.stop()");
                this.osx7Pl0E.stop();
            }
            this.jdF33N = false;
        }
        BcXKTU.eszJ2B0a(this.eszJ2B0a, "mMediaCodec.release()");
        this.osx7Pl0E.release();
        HicDZW.MY3jR mY3jR = this.dUI84;
        if (mY3jR instanceof GU39Hcg) {
            ((GU39Hcg) mY3jR).zDWsfFRp();
        }
        kOOHmYh(XbU7b.RELEASED);
        this.qLLw0g.eLbhX59K(null);
    }

    public final void z3luKc(FtRxP0tp ftRxP0tp, MediaFormat mediaFormat) {
        wodoxfe.HicDZW.rjljd6i(this.eLbhX59K);
        if (mediaFormat.containsKey("bitrate")) {
            int integer = mediaFormat.getInteger("bitrate");
            int iIntValue = ((Integer) ftRxP0tp.eLbhX59K().clamp(Integer.valueOf(integer))).intValue();
            if (integer != iIntValue) {
                mediaFormat.setInteger("bitrate", iIntValue);
                BcXKTU.eszJ2B0a(this.eszJ2B0a, "updated bitrate from " + integer + " to " + iIntValue);
            }
        }
    }

    @Override // zp09c.HicDZW
    public HicDZW.MY3jR zDWsfFRp() {
        return this.dUI84;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements z4yzqcs.RFQ3AA8 {
        public MY3jR() {
        }

        @Override // z4yzqcs.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(ZnYtB8l znYtB8l) {
            znYtB8l.zDWsfFRp(ZKBAd.this.egsKh());
            znYtB8l.eszJ2B0a(true);
            znYtB8l.aXYSYCVY();
            z4yzqcs.SFMiYa.zPJpxWz(znYtB8l.eLbhX59K(), new C2407MY3jR(), ZKBAd.this.rjljd6i);
        }

        @Override // z4yzqcs.RFQ3AA8
        public void onFailure(Throwable th2) {
            ZKBAd.this.d3penA(0, "Unable to acquire InputBuffer.", th2);
        }

        /* JADX INFO: renamed from: zp09c.ZKBAd$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C2407MY3jR implements z4yzqcs.RFQ3AA8 {
            public C2407MY3jR() {
            }

            @Override // z4yzqcs.RFQ3AA8
            public void onFailure(Throwable th2) {
                if (th2 instanceof MediaCodec.CodecException) {
                    ZKBAd.this.f4bPf((MediaCodec.CodecException) th2);
                } else {
                    ZKBAd.this.d3penA(0, th2.getMessage(), th2);
                }
            }

            @Override // z4yzqcs.RFQ3AA8
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Void r10) {
            }
        }
    }
}
