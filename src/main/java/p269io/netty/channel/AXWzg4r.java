package p269io.netty.channel;

import Aa.QLaNltKD;
import Aa.SFMiYa;
import Ia.Gyx10a;
import com.paytm.network.utils.RedirectTrail;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import p269io.netty.util.ReferenceCountUtil;
import p269io.netty.util.internal.Bv3FS;
import p269io.netty.util.internal.LksRT6;
import p269io.netty.util.internal.O5Z56VT6;
import p269io.netty.util.internal.logging.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AXWzg4r {
    public LNd998w aXYSYCVY;
    public boolean dUI84;
    public LNd998w eLbhX59K;
    public final N1vNRFSd eszJ2B0a;
    public int ivfTYNl;
    public volatile long oZ7qYn;
    public int osx7Pl0E;
    public volatile int rjljd6i;
    public LNd998w zDWsfFRp;
    public volatile Runnable zPJpxWz;
    public static final int qLLw0g = LksRT6.ivfTYNl("io.netty.transport.outboundBufferEntrySizeOverhead", 96);
    public static final p269io.netty.util.internal.logging.LNd998w q1ORKN = N1vNRFSd.aXYSYCVY(AXWzg4r.class);
    public static final Gyx10a uTIfLNK0 = new MY3jR();
    public static final AtomicLongFieldUpdater uYRSwDm = AtomicLongFieldUpdater.newUpdater(AXWzg4r.class, "oZ7qYn");
    public static final AtomicIntegerFieldUpdater yxejkub = AtomicIntegerFieldUpdater.newUpdater(AXWzg4r.class, "rjljd6i");

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public final /* synthetic */ H8UuVVi njNibPNp;

        public AAnYcst(H8UuVVi h8UuVVi) {
            this.njNibPNp = h8UuVVi;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.njNibPNp.jdF33N();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public static final Bv3FS q1ORKN = Bv3FS.aXYSYCVY(new MY3jR());
        public LNd998w aXYSYCVY;
        public long dUI84;
        public Object eLbhX59K;
        public final io.netty.util.AXWzg4r.N1vNRFSd eszJ2B0a;
        public ByteBuffer ivfTYNl;
        public long oZ7qYn;
        public IMpOqqn osx7Pl0E;
        public boolean qLLw0g;
        public int rjljd6i;
        public ByteBuffer[] zDWsfFRp;
        public int zPJpxWz;

        /* JADX INFO: compiled from: Obfuscated */
        public static class MY3jR implements Bv3FS.AAnYcst {
            @Override // io.netty.util.internal.Bv3FS.AAnYcst
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public LNd998w eszJ2B0a(Bv3FS.MY3jR mY3jR) {
                return new LNd998w(mY3jR, null);
            }
        }

        public /* synthetic */ LNd998w(Bv3FS.MY3jR mY3jR, MY3jR mY3jR2) {
            this(mY3jR);
        }

        public static LNd998w aXYSYCVY(Object obj, int i10, long j10, IMpOqqn iMpOqqn) {
            LNd998w lNd998w = (LNd998w) q1ORKN.eszJ2B0a();
            lNd998w.eLbhX59K = obj;
            lNd998w.rjljd6i = i10 + AXWzg4r.qLLw0g;
            lNd998w.oZ7qYn = j10;
            lNd998w.osx7Pl0E = iMpOqqn;
            return lNd998w;
        }

        public void eLbhX59K() {
            this.aXYSYCVY = null;
            this.zDWsfFRp = null;
            this.ivfTYNl = null;
            this.eLbhX59K = null;
            this.osx7Pl0E = null;
            this.dUI84 = 0L;
            this.oZ7qYn = 0L;
            this.rjljd6i = 0;
            this.zPJpxWz = -1;
            this.qLLw0g = false;
            this.eszJ2B0a.eszJ2B0a(this);
        }

        public int eszJ2B0a() {
            if (this.qLLw0g) {
                return 0;
            }
            this.qLLw0g = true;
            int i10 = this.rjljd6i;
            ReferenceCountUtil.safeRelease(this.eLbhX59K);
            this.eLbhX59K = QLaNltKD.zDWsfFRp;
            this.rjljd6i = 0;
            this.oZ7qYn = 0L;
            this.dUI84 = 0L;
            this.zDWsfFRp = null;
            this.ivfTYNl = null;
            return i10;
        }

        public LNd998w zDWsfFRp() {
            LNd998w lNd998w = this.aXYSYCVY;
            eLbhX59K();
            return lNd998w;
        }

        public LNd998w(Bv3FS.MY3jR mY3jR) {
            this.zPJpxWz = -1;
            this.eszJ2B0a = (io.netty.util.AXWzg4r.N1vNRFSd) mY3jR;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends Gyx10a {
        @Override // Ia.Gyx10a
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public ByteBuffer[] ivfTYNl() {
            return new ByteBuffer[RedirectTrail.MAX_SERIALIZED_LEN];
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Runnable {
        public final /* synthetic */ Throwable njNibPNp;
        public final /* synthetic */ boolean vo5p9AUA;

        public RFQ3AA8(Throwable th2, boolean z10) {
            this.njNibPNp = th2;
            this.vo5p9AUA = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            AXWzg4r.this.osx7Pl0E(this.njNibPNp, this.vo5p9AUA);
        }
    }

    public AXWzg4r(p269io.netty.channel.MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    public static void bsO5Vo(IMpOqqn iMpOqqn) {
        O5Z56VT6.eLbhX59K(iMpOqqn, null, iMpOqqn instanceof TPlO3 ? null : q1ORKN);
    }

    public static long eImdmIyv(Object obj) {
        int i10;
        if (obj instanceof Aa.Bv3FS) {
            i10 = ((Aa.Bv3FS) obj).readableBytes();
        } else {
            if (!(obj instanceof SFMiYa)) {
                return -1L;
            }
            i10 = ((SFMiYa) obj).q1ORKN().readableBytes();
        }
        return i10;
    }

    public static void n84TFkA9(IMpOqqn iMpOqqn, Throwable th2) {
        O5Z56VT6.aXYSYCVY(iMpOqqn, th2, iMpOqqn instanceof TPlO3 ? null : q1ORKN);
    }

    public void aXYSYCVY(Object obj, int i10, IMpOqqn iMpOqqn) {
        LNd998w lNd998wAXYSYCVY = LNd998w.aXYSYCVY(obj, i10, eImdmIyv(obj), iMpOqqn);
        LNd998w lNd998w = this.zDWsfFRp;
        if (lNd998w == null) {
            this.aXYSYCVY = null;
        } else {
            lNd998w.aXYSYCVY = lNd998wAXYSYCVY;
        }
        this.zDWsfFRp = lNd998wAXYSYCVY;
        if (this.eLbhX59K == null) {
            this.eLbhX59K = lNd998wAXYSYCVY;
        }
        if (obj instanceof Aa.N1vNRFSd) {
            ((Aa.N1vNRFSd) obj).touch();
        } else {
            ReferenceCountUtil.touch(obj);
        }
        uYRSwDm(lNd998wAXYSYCVY.rjljd6i, false);
    }

    public final void c1pvtY(boolean z10) {
        int i10;
        int i11;
        do {
            i10 = this.rjljd6i;
            i11 = i10 & (-2);
        } while (!yxejkub.compareAndSet(this, i10, i11));
        if (i10 == 0 || i11 != 0) {
            return;
        }
        q1ORKN(z10);
    }

    public void dUI84(ClosedChannelException closedChannelException) {
        osx7Pl0E(closedChannelException, false);
    }

    public long eLbhX59K() {
        long jZPJpxWz = (((long) this.eszJ2B0a.config().zPJpxWz()) - this.oZ7qYn) + 1;
        if (jZPJpxWz <= 0 || !mTWLV()) {
            return 0L;
        }
        return jZPJpxWz;
    }

    public void eszJ2B0a() {
        LNd998w lNd998w = this.eLbhX59K;
        if (lNd998w != null) {
            if (this.aXYSYCVY == null) {
                this.aXYSYCVY = lNd998w;
            }
            do {
                this.ivfTYNl++;
                if (!lNd998w.osx7Pl0E.rtsRj()) {
                    zPJpxWz(lNd998w.eszJ2B0a(), false, true);
                }
                lNd998w = lNd998w.aXYSYCVY;
            } while (lNd998w != null);
            this.eLbhX59K = null;
        }
    }

    public final void ivfTYNl() {
        int i10 = this.osx7Pl0E;
        if (i10 > 0) {
            this.osx7Pl0E = 0;
            Arrays.fill((Object[]) uTIfLNK0.aXYSYCVY(), 0, i10, (Object) null);
        }
    }

    public boolean jAM6dcNA(Throwable th2) {
        return rtsRj(th2, true);
    }

    public boolean mTWLV() {
        return this.rjljd6i == 0;
    }

    public Object oZ7qYn() {
        LNd998w lNd998w = this.aXYSYCVY;
        if (lNd998w == null) {
            return null;
        }
        return lNd998w.eLbhX59K;
    }

    public void osx7Pl0E(Throwable th2, boolean z10) {
        if (this.dUI84) {
            this.eszJ2B0a.eventLoop().execute(new RFQ3AA8(th2, z10));
            return;
        }
        this.dUI84 = true;
        if (!z10 && this.eszJ2B0a.isOpen()) {
            throw new IllegalStateException("close() must be invoked after the channel is closed.");
        }
        if (!yxejkub()) {
            throw new IllegalStateException("close() must be invoked after all flushed writes are handled.");
        }
        try {
            for (LNd998w lNd998wZDWsfFRp = this.eLbhX59K; lNd998wZDWsfFRp != null; lNd998wZDWsfFRp = lNd998wZDWsfFRp.zDWsfFRp()) {
                uYRSwDm.addAndGet(this, -lNd998wZDWsfFRp.rjljd6i);
                if (!lNd998wZDWsfFRp.qLLw0g) {
                    ReferenceCountUtil.safeRelease(lNd998wZDWsfFRp.eLbhX59K);
                    n84TFkA9(lNd998wZDWsfFRp.osx7Pl0E, th2);
                }
            }
            this.dUI84 = false;
            ivfTYNl();
        } catch (Throwable th3) {
            this.dUI84 = false;
            throw th3;
        }
    }

    public final void oyaOvpOs(LNd998w lNd998w) {
        int i10 = this.ivfTYNl - 1;
        this.ivfTYNl = i10;
        if (i10 != 0) {
            this.aXYSYCVY = lNd998w.aXYSYCVY;
            return;
        }
        this.aXYSYCVY = null;
        if (lNd998w == this.zDWsfFRp) {
            this.zDWsfFRp = null;
            this.eLbhX59K = null;
        }
    }

    public final void q1ORKN(boolean z10) {
        H8UuVVi h8UuVViPipeline = this.eszJ2B0a.pipeline();
        if (!z10) {
            h8UuVViPipeline.jdF33N();
            return;
        }
        Runnable aAnYcst = this.zPJpxWz;
        if (aAnYcst == null) {
            aAnYcst = new AAnYcst(h8UuVViPipeline);
            this.zPJpxWz = aAnYcst;
        }
        this.eszJ2B0a.eventLoop().execute(aAnYcst);
    }

    public void qLLw0g(Throwable th2, boolean z10) {
        if (this.dUI84) {
            return;
        }
        try {
            this.dUI84 = true;
            do {
            } while (rtsRj(th2, z10));
        } finally {
            this.dUI84 = false;
        }
    }

    public boolean rJCQt16() {
        LNd998w lNd998w = this.aXYSYCVY;
        if (lNd998w == null) {
            ivfTYNl();
            return false;
        }
        Object obj = lNd998w.eLbhX59K;
        IMpOqqn iMpOqqn = lNd998w.osx7Pl0E;
        int i10 = lNd998w.rjljd6i;
        oyaOvpOs(lNd998w);
        if (!lNd998w.qLLw0g) {
            if (obj instanceof Aa.N1vNRFSd) {
                try {
                    ((Aa.N1vNRFSd) obj).release();
                } catch (Throwable th2) {
                    q1ORKN.warn("Failed to release a ByteBuf: {}", obj, th2);
                }
            } else {
                ReferenceCountUtil.safeRelease(obj);
            }
            bsO5Vo(iMpOqqn);
            zPJpxWz(i10, false, true);
        }
        lNd998w.eLbhX59K();
        return true;
    }

    public void rjljd6i(long j10) {
        zPJpxWz(j10, true, true);
    }

    public final boolean rtsRj(Throwable th2, boolean z10) {
        LNd998w lNd998w = this.aXYSYCVY;
        if (lNd998w == null) {
            ivfTYNl();
            return false;
        }
        Object obj = lNd998w.eLbhX59K;
        IMpOqqn iMpOqqn = lNd998w.osx7Pl0E;
        int i10 = lNd998w.rjljd6i;
        oyaOvpOs(lNd998w);
        if (!lNd998w.qLLw0g) {
            ReferenceCountUtil.safeRelease(obj);
            n84TFkA9(iMpOqqn, th2);
            zPJpxWz(i10, false, z10);
        }
        lNd998w.eLbhX59K();
        return true;
    }

    public final void sMxPLer(boolean z10) {
        int i10;
        do {
            i10 = this.rjljd6i;
        } while (!yxejkub.compareAndSet(this, i10, i10 | 1));
        if (i10 == 0) {
            q1ORKN(z10);
        }
    }

    public void uTIfLNK0(long j10) {
        uYRSwDm(j10, true);
    }

    public final void uYRSwDm(long j10, boolean z10) {
        if (j10 != 0 && uYRSwDm.addAndGet(this, j10) > this.eszJ2B0a.config().zPJpxWz()) {
            sMxPLer(z10);
        }
    }

    public boolean yxejkub() {
        return this.ivfTYNl == 0;
    }

    public long zDWsfFRp() {
        long jAXYSYCVY = (this.oZ7qYn - ((long) this.eszJ2B0a.config().aXYSYCVY())) + 1;
        if (jAXYSYCVY <= 0 || mTWLV()) {
            return 0L;
        }
        return jAXYSYCVY;
    }

    public final void zPJpxWz(long j10, boolean z10, boolean z11) {
        if (j10 == 0) {
            return;
        }
        long jAddAndGet = uYRSwDm.addAndGet(this, -j10);
        if (!z11 || jAddAndGet >= this.eszJ2B0a.config().aXYSYCVY()) {
            return;
        }
        c1pvtY(z10);
    }
}
