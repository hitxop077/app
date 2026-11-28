package Aa;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class PGzD6265 {
    public static final p269io.netty.util.internal.logging.LNd998w qLLw0g = p269io.netty.util.internal.logging.N1vNRFSd.aXYSYCVY(PGzD6265.class);
    public final Jg4Z0Io9 aXYSYCVY;
    public final int dUI84;
    public final RFQ3AA8[] eLbhX59K;
    public final Jg4Z0Io9 eszJ2B0a;
    public final RFQ3AA8[] ivfTYNl;
    public final AtomicBoolean oZ7qYn = new AtomicBoolean();
    public final RFQ3AA8[] osx7Pl0E;
    public final AAnYcst rjljd6i;
    public final RFQ3AA8[] zDWsfFRp;
    public int zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public volatile PGzD6265 eszJ2B0a;

        public /* synthetic */ AAnYcst(PGzD6265 pGzD6265, MY3jR mY3jR) {
            this(pGzD6265);
        }

        public void finalize() {
            try {
                super.finalize();
            } finally {
                PGzD6265 pGzD6265 = this.eszJ2B0a;
                this.eszJ2B0a = null;
                if (pGzD6265 != null) {
                    pGzD6265.uTIfLNK0(true);
                }
            }
        }

        public AAnYcst(PGzD6265 pGzD6265) {
            this.eszJ2B0a = pGzD6265;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends RFQ3AA8 {
        public LNd998w(int i10) {
            super(i10, Jg4Z0Io9.LNd998w.Normal);
        }

        @Override // Aa.PGzD6265.RFQ3AA8
        public void osx7Pl0E(XR9Xco xR9Xco, ByteBuffer byteBuffer, long j10, AliKj1I aliKj1I, int i10, PGzD6265 pGzD6265) {
            xR9Xco.yxejkub(aliKj1I, byteBuffer, j10, i10, pGzD6265);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Jg4Z0Io9.LNd998w.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[Jg4Z0Io9.LNd998w.Normal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[Jg4Z0Io9.LNd998w.Small.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends RFQ3AA8 {
        public N1vNRFSd(int i10) {
            super(i10, Jg4Z0Io9.LNd998w.Small);
        }

        @Override // Aa.PGzD6265.RFQ3AA8
        public void osx7Pl0E(XR9Xco xR9Xco, ByteBuffer byteBuffer, long j10, AliKj1I aliKj1I, int i10, PGzD6265 pGzD6265) {
            xR9Xco.mTWLV(aliKj1I, byteBuffer, j10, i10, pGzD6265);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class RFQ3AA8 {
        public static final p269io.netty.util.internal.Bv3FS ivfTYNl = p269io.netty.util.internal.Bv3FS.aXYSYCVY(new MY3jR());
        public final Queue aXYSYCVY;
        public final Jg4Z0Io9.LNd998w eLbhX59K;
        public final int eszJ2B0a;
        public int zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst {
            public XR9Xco aXYSYCVY;
            public ByteBuffer eLbhX59K;
            public final io.netty.util.AXWzg4r.N1vNRFSd eszJ2B0a;
            public int ivfTYNl;
            public long zDWsfFRp = -1;

            public AAnYcst(io.netty.util.internal.Bv3FS.MY3jR mY3jR) {
                this.eszJ2B0a = (io.netty.util.AXWzg4r.N1vNRFSd) mY3jR;
            }

            public void aXYSYCVY() {
                this.aXYSYCVY = null;
                this.eLbhX59K = null;
                this.zDWsfFRp = -1L;
                this.eszJ2B0a.eszJ2B0a(this);
            }

            public void eszJ2B0a() {
                this.aXYSYCVY = null;
                this.eLbhX59K = null;
                this.zDWsfFRp = -1L;
                this.eszJ2B0a.nyeBEo(this);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static class MY3jR implements io.netty.util.internal.Bv3FS.AAnYcst {
            @Override // io.netty.util.internal.Bv3FS.AAnYcst
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public AAnYcst eszJ2B0a(io.netty.util.internal.Bv3FS.MY3jR mY3jR) {
                return new AAnYcst(mY3jR);
            }
        }

        public RFQ3AA8(int i10, Jg4Z0Io9.LNd998w lNd998w) {
            int iELbhX59K = p269io.netty.util.internal.Lx1jI.eLbhX59K(i10);
            this.eszJ2B0a = iELbhX59K;
            this.aXYSYCVY = p269io.netty.util.internal.U080F.yRhi0ouT(iELbhX59K);
            this.eLbhX59K = lNd998w;
        }

        public static AAnYcst dUI84(XR9Xco xR9Xco, ByteBuffer byteBuffer, long j10, int i10) {
            AAnYcst aAnYcst = (AAnYcst) ivfTYNl.eszJ2B0a();
            aAnYcst.aXYSYCVY = xR9Xco;
            aAnYcst.eLbhX59K = byteBuffer;
            aAnYcst.zDWsfFRp = j10;
            aAnYcst.ivfTYNl = i10;
            return aAnYcst;
        }

        public final boolean aXYSYCVY(AliKj1I aliKj1I, int i10, PGzD6265 pGzD6265) {
            AAnYcst aAnYcst = (AAnYcst) this.aXYSYCVY.poll();
            if (aAnYcst == null) {
                return false;
            }
            osx7Pl0E(aAnYcst.aXYSYCVY, aAnYcst.eLbhX59K, aAnYcst.zDWsfFRp, aliKj1I, i10, pGzD6265);
            aAnYcst.aXYSYCVY();
            this.zDWsfFRp++;
            return true;
        }

        public final int eLbhX59K(int i10, boolean z10) {
            int i11 = 0;
            while (i11 < i10) {
                AAnYcst aAnYcst = (AAnYcst) this.aXYSYCVY.poll();
                if (aAnYcst == null) {
                    break;
                }
                ivfTYNl(aAnYcst, z10);
                i11++;
            }
            return i11;
        }

        public final boolean eszJ2B0a(XR9Xco xR9Xco, ByteBuffer byteBuffer, long j10, int i10) {
            AAnYcst aAnYcstDUI84 = dUI84(xR9Xco, byteBuffer, j10, i10);
            boolean zOffer = this.aXYSYCVY.offer(aAnYcstDUI84);
            if (!zOffer) {
                aAnYcstDUI84.aXYSYCVY();
            }
            return zOffer;
        }

        public final void ivfTYNl(AAnYcst aAnYcst, boolean z10) {
            XR9Xco xR9Xco = aAnYcst.aXYSYCVY;
            long j10 = aAnYcst.zDWsfFRp;
            ByteBuffer byteBuffer = aAnYcst.eLbhX59K;
            int i10 = aAnYcst.ivfTYNl;
            if (!z10) {
                aAnYcst.eszJ2B0a();
            }
            xR9Xco.eszJ2B0a.qLLw0g(xR9Xco, j10, i10, this.eLbhX59K, byteBuffer, z10);
        }

        public final void oZ7qYn() {
            int i10 = this.eszJ2B0a - this.zDWsfFRp;
            this.zDWsfFRp = 0;
            if (i10 > 0) {
                eLbhX59K(i10, false);
            }
        }

        public abstract void osx7Pl0E(XR9Xco xR9Xco, ByteBuffer byteBuffer, long j10, AliKj1I aliKj1I, int i10, PGzD6265 pGzD6265);

        public final int zDWsfFRp(boolean z10) {
            return eLbhX59K(IntCompanionObject.MAX_VALUE, z10);
        }
    }

    public PGzD6265(Jg4Z0Io9 jg4Z0Io9, Jg4Z0Io9 jg4Z0Io10, int i10, int i11, int i12, int i13, boolean z10) {
        p269io.netty.util.internal.VVpVRy.oZ7qYn(i12, "maxCachedBufferCapacity");
        this.dUI84 = i13;
        this.eszJ2B0a = jg4Z0Io9;
        this.aXYSYCVY = jg4Z0Io10;
        byte b10 = 0;
        if (jg4Z0Io10 != null) {
            this.zDWsfFRp = zPJpxWz(i10, jg4Z0Io10.rtsRj.osx7Pl0E);
            this.osx7Pl0E = rjljd6i(i11, i12, jg4Z0Io10);
            jg4Z0Io10.rJCQt16.getAndIncrement();
        } else {
            this.zDWsfFRp = null;
            this.osx7Pl0E = null;
        }
        if (jg4Z0Io9 != null) {
            this.eLbhX59K = zPJpxWz(i10, jg4Z0Io9.rtsRj.osx7Pl0E);
            this.ivfTYNl = rjljd6i(i11, i12, jg4Z0Io9);
            jg4Z0Io9.rJCQt16.getAndIncrement();
        } else {
            this.eLbhX59K = null;
            this.ivfTYNl = null;
        }
        if ((this.zDWsfFRp == null && this.osx7Pl0E == null && this.eLbhX59K == null && this.ivfTYNl == null) || i13 >= 1) {
            this.rjljd6i = z10 ? new AAnYcst(this, b10 == true ? 1 : 0) : null;
            return;
        }
        throw new IllegalArgumentException("freeSweepAllocationThreshold: " + i13 + " (expected: > 0)");
    }

    public static void mTWLV(RFQ3AA8 rfq3aa8) {
        if (rfq3aa8 == null) {
            return;
        }
        rfq3aa8.oZ7qYn();
    }

    public static RFQ3AA8 osx7Pl0E(RFQ3AA8[] rfq3aa8Arr, int i10) {
        if (rfq3aa8Arr == null || i10 > rfq3aa8Arr.length - 1) {
            return null;
        }
        return rfq3aa8Arr[i10];
    }

    public static int q1ORKN(RFQ3AA8[] rfq3aa8Arr, boolean z10) {
        if (rfq3aa8Arr == null) {
            return 0;
        }
        int iQLLw0g = 0;
        for (RFQ3AA8 rfq3aa8 : rfq3aa8Arr) {
            iQLLw0g += qLLw0g(rfq3aa8, z10);
        }
        return iQLLw0g;
    }

    public static int qLLw0g(RFQ3AA8 rfq3aa8, boolean z10) {
        if (rfq3aa8 == null) {
            return 0;
        }
        return rfq3aa8.zDWsfFRp(z10);
    }

    public static void rJCQt16(RFQ3AA8[] rfq3aa8Arr) {
        if (rfq3aa8Arr == null) {
            return;
        }
        for (RFQ3AA8 rfq3aa8 : rfq3aa8Arr) {
            mTWLV(rfq3aa8);
        }
    }

    public static RFQ3AA8[] rjljd6i(int i10, int i11, Jg4Z0Io9 jg4Z0Io9) {
        if (i10 <= 0 || i11 <= 0) {
            return null;
        }
        int iMin = Math.min(jg4Z0Io9.rtsRj.eLbhX59K, i11);
        ArrayList arrayList = new ArrayList();
        int i12 = jg4Z0Io9.rtsRj.osx7Pl0E;
        while (true) {
            UvR31Td uvR31Td = jg4Z0Io9.rtsRj;
            if (i12 >= uvR31Td.ivfTYNl || uvR31Td.uTIfLNK0(i12) > iMin) {
                break;
            }
            arrayList.add(new LNd998w(i10));
            i12++;
        }
        return (RFQ3AA8[]) arrayList.toArray(new RFQ3AA8[0]);
    }

    public static int uYRSwDm(int i10) {
        return 31 - Integer.numberOfLeadingZeros(i10);
    }

    public static RFQ3AA8[] zPJpxWz(int i10, int i11) {
        if (i10 <= 0 || i11 <= 0) {
            return null;
        }
        RFQ3AA8[] rfq3aa8Arr = new RFQ3AA8[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            rfq3aa8Arr[i12] = new N1vNRFSd(i10);
        }
        return rfq3aa8Arr;
    }

    public final boolean aXYSYCVY(RFQ3AA8 rfq3aa8, AliKj1I aliKj1I, int i10) {
        if (rfq3aa8 == null) {
            return false;
        }
        boolean zAXYSYCVY = rfq3aa8.aXYSYCVY(aliKj1I, i10, this);
        int i11 = this.zPJpxWz + 1;
        this.zPJpxWz = i11;
        if (i11 >= this.dUI84) {
            this.zPJpxWz = 0;
            yxejkub();
        }
        return zAXYSYCVY;
    }

    public final RFQ3AA8 dUI84(Jg4Z0Io9 jg4Z0Io9, int i10) {
        int i11 = i10 - jg4Z0Io9.rtsRj.osx7Pl0E;
        return jg4Z0Io9.uTIfLNK0() ? osx7Pl0E(this.osx7Pl0E, i11) : osx7Pl0E(this.ivfTYNl, i11);
    }

    public boolean eLbhX59K(Jg4Z0Io9 jg4Z0Io9, AliKj1I aliKj1I, int i10, int i11) {
        return aXYSYCVY(dUI84(jg4Z0Io9, i11), aliKj1I, i10);
    }

    public boolean eszJ2B0a(Jg4Z0Io9 jg4Z0Io9, XR9Xco xR9Xco, ByteBuffer byteBuffer, long j10, int i10, Jg4Z0Io9.LNd998w lNd998w) {
        RFQ3AA8 rfq3aa8IvfTYNl = ivfTYNl(jg4Z0Io9, jg4Z0Io9.rtsRj.q1ORKN(i10), lNd998w);
        if (rfq3aa8IvfTYNl == null || this.oZ7qYn.get()) {
            return false;
        }
        return rfq3aa8IvfTYNl.eszJ2B0a(xR9Xco, byteBuffer, j10, i10);
    }

    public final RFQ3AA8 ivfTYNl(Jg4Z0Io9 jg4Z0Io9, int i10, Jg4Z0Io9.LNd998w lNd998w) {
        int i11 = MY3jR.eszJ2B0a[lNd998w.ordinal()];
        if (i11 == 1) {
            return dUI84(jg4Z0Io9, i10);
        }
        if (i11 == 2) {
            return oZ7qYn(jg4Z0Io9, i10);
        }
        throw new Error();
    }

    public final RFQ3AA8 oZ7qYn(Jg4Z0Io9 jg4Z0Io9, int i10) {
        return jg4Z0Io9.uTIfLNK0() ? osx7Pl0E(this.zDWsfFRp, i10) : osx7Pl0E(this.eLbhX59K, i10);
    }

    public void uTIfLNK0(boolean z10) {
        if (this.oZ7qYn.compareAndSet(false, true)) {
            AAnYcst aAnYcst = this.rjljd6i;
            if (aAnYcst != null) {
                aAnYcst.eszJ2B0a = null;
            }
            int iQ1ORKN = q1ORKN(this.zDWsfFRp, z10) + q1ORKN(this.osx7Pl0E, z10) + q1ORKN(this.eLbhX59K, z10) + q1ORKN(this.ivfTYNl, z10);
            if (iQ1ORKN > 0) {
                p269io.netty.util.internal.logging.LNd998w lNd998w = qLLw0g;
                if (lNd998w.isDebugEnabled()) {
                    lNd998w.debug("Freed {} thread-local buffer(s) from thread: {}", Integer.valueOf(iQ1ORKN), Thread.currentThread().getName());
                }
            }
            Jg4Z0Io9 jg4Z0Io9 = this.aXYSYCVY;
            if (jg4Z0Io9 != null) {
                jg4Z0Io9.rJCQt16.getAndDecrement();
            }
            Jg4Z0Io9 jg4Z0Io10 = this.eszJ2B0a;
            if (jg4Z0Io10 != null) {
                jg4Z0Io10.rJCQt16.getAndDecrement();
            }
        }
    }

    public void yxejkub() {
        rJCQt16(this.zDWsfFRp);
        rJCQt16(this.osx7Pl0E);
        rJCQt16(this.eLbhX59K);
        rJCQt16(this.ivfTYNl);
    }

    public boolean zDWsfFRp(Jg4Z0Io9 jg4Z0Io9, AliKj1I aliKj1I, int i10, int i11) {
        return aXYSYCVY(oZ7qYn(jg4Z0Io9, i11), aliKj1I, i10);
    }
}
