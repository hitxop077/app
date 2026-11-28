package Aa;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class ItX6BnZf extends Aa.AAnYcst {
    public static final boolean bsO5Vo;
    public static final int c1pvtY;
    public static final boolean eImdmIyv;
    public static final int jAM6dcNA;
    public static final ItX6BnZf mK94T;
    public static final int mTWLV;
    public static final long n84TFkA9;
    public static final int oyaOvpOs;
    public static final p269io.netty.util.internal.logging.LNd998w q1ORKN = p269io.netty.util.internal.logging.N1vNRFSd.aXYSYCVY(ItX6BnZf.class);
    public static final int rJCQt16;
    public static final int rtsRj;
    public static final int sMxPLer;
    public static final int uTIfLNK0;
    public static final int uYRSwDm;
    public static final int yxejkub;
    public final Runnable aXYSYCVY;
    public final List dUI84;
    public final Jg4Z0Io9[] eLbhX59K;
    public final int ivfTYNl;
    public final List oZ7qYn;
    public final int osx7Pl0E;
    public final GMtmhHQ qLLw0g;
    public final AAnYcst rjljd6i;
    public final Jg4Z0Io9[] zDWsfFRp;
    public final int zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends Ia.Gyx10a {
        public final boolean aXYSYCVY;

        public AAnYcst(boolean z10) {
            this.aXYSYCVY = z10;
        }

        @Override // Ia.Gyx10a
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public synchronized PGzD6265 ivfTYNl() {
            Jg4Z0Io9 jg4Z0Io9UYRSwDm = uYRSwDm(ItX6BnZf.this.eLbhX59K);
            Jg4Z0Io9 jg4Z0Io9UYRSwDm2 = uYRSwDm(ItX6BnZf.this.zDWsfFRp);
            Thread threadCurrentThread = Thread.currentThread();
            Ia.VVpVRy vVpVRyZDWsfFRp = p269io.netty.util.internal.RkdvoZ.zDWsfFRp();
            if (!this.aXYSYCVY && !(threadCurrentThread instanceof Ia.O5Z56VT6) && vVpVRyZDWsfFRp == null) {
                return new PGzD6265(jg4Z0Io9UYRSwDm, jg4Z0Io9UYRSwDm2, 0, 0, 0, 0, false);
            }
            PGzD6265 pGzD6265 = new PGzD6265(jg4Z0Io9UYRSwDm, jg4Z0Io9UYRSwDm2, ItX6BnZf.this.ivfTYNl, ItX6BnZf.this.osx7Pl0E, ItX6BnZf.rtsRj, ItX6BnZf.oyaOvpOs, ItX6BnZf.bsO5Vo(threadCurrentThread));
            if (ItX6BnZf.n84TFkA9 > 0 && vVpVRyZDWsfFRp != null) {
                vVpVRyZDWsfFRp.scheduleAtFixedRate(ItX6BnZf.this.aXYSYCVY, ItX6BnZf.n84TFkA9, ItX6BnZf.n84TFkA9, TimeUnit.MILLISECONDS);
            }
            return pGzD6265;
        }

        public final Jg4Z0Io9 uYRSwDm(Jg4Z0Io9[] jg4Z0Io9Arr) {
            if (jg4Z0Io9Arr == null || jg4Z0Io9Arr.length == 0) {
                return null;
            }
            Jg4Z0Io9 jg4Z0Io9 = jg4Z0Io9Arr[0];
            if (jg4Z0Io9.rJCQt16.get() == 0) {
                return jg4Z0Io9;
            }
            for (int i10 = 1; i10 < jg4Z0Io9Arr.length; i10++) {
                Jg4Z0Io9 jg4Z0Io10 = jg4Z0Io9Arr[i10];
                if (jg4Z0Io10.rJCQt16.get() < jg4Z0Io9.rJCQt16.get()) {
                    jg4Z0Io9 = jg4Z0Io10;
                }
            }
            return jg4Z0Io9;
        }

        @Override // Ia.Gyx10a
        /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
        public void dUI84(PGzD6265 pGzD6265) {
            pGzD6265.uTIfLNK0(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ItX6BnZf.this.n84TFkA9();
        }
    }

    static {
        Object obj;
        int i10;
        int iIvfTYNl = p269io.netty.util.internal.LksRT6.ivfTYNl("io.netty.allocator.directMemoryCacheAlignment", 0);
        int iIvfTYNl2 = p269io.netty.util.internal.LksRT6.ivfTYNl("io.netty.allocator.pageSize", 8192);
        Object obj2 = null;
        try {
            eTQUrp(iIvfTYNl2, iIvfTYNl);
            i10 = iIvfTYNl2;
            obj = null;
        } catch (Throwable th2) {
            obj = th2;
            iIvfTYNl = 0;
            i10 = 8192;
        }
        yxejkub = i10;
        sMxPLer = iIvfTYNl;
        int i11 = 9;
        int iIvfTYNl3 = p269io.netty.util.internal.LksRT6.ivfTYNl("io.netty.allocator.maxOrder", 9);
        try {
            mK94T(i10, iIvfTYNl3);
            i11 = iIvfTYNl3;
        } catch (Throwable th3) {
            obj2 = th3;
        }
        mTWLV = i11;
        Runtime runtime = Runtime.getRuntime();
        int iEszJ2B0a = p269io.netty.util.O5Z56VT6.eszJ2B0a() * 2;
        int i12 = yxejkub;
        long j10 = iEszJ2B0a;
        long j11 = i12 << i11;
        int iMax = Math.max(0, p269io.netty.util.internal.LksRT6.ivfTYNl("io.netty.allocator.numHeapArenas", (int) Math.min(j10, ((runtime.maxMemory() / j11) / 2) / 3)));
        uTIfLNK0 = iMax;
        int iMax2 = Math.max(0, p269io.netty.util.internal.LksRT6.ivfTYNl("io.netty.allocator.numDirectArenas", (int) Math.min(j10, ((p269io.netty.util.internal.U080F.supclA() / j11) / 2) / 3)));
        uYRSwDm = iMax2;
        int iIvfTYNl4 = p269io.netty.util.internal.LksRT6.ivfTYNl("io.netty.allocator.smallCacheSize", 256);
        rJCQt16 = iIvfTYNl4;
        int iIvfTYNl5 = p269io.netty.util.internal.LksRT6.ivfTYNl("io.netty.allocator.normalCacheSize", 64);
        jAM6dcNA = iIvfTYNl5;
        int iIvfTYNl6 = p269io.netty.util.internal.LksRT6.ivfTYNl("io.netty.allocator.maxCachedBufferCapacity", p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE);
        rtsRj = iIvfTYNl6;
        int iIvfTYNl7 = p269io.netty.util.internal.LksRT6.ivfTYNl("io.netty.allocator.cacheTrimInterval", 8192);
        oyaOvpOs = iIvfTYNl7;
        if (p269io.netty.util.internal.LksRT6.eszJ2B0a("io.netty.allocation.cacheTrimIntervalMillis")) {
            q1ORKN.warn("-Dio.netty.allocation.cacheTrimIntervalMillis is deprecated, use -Dio.netty.allocator.cacheTrimIntervalMillis");
            if (p269io.netty.util.internal.LksRT6.eszJ2B0a("io.netty.allocator.cacheTrimIntervalMillis")) {
                n84TFkA9 = p269io.netty.util.internal.LksRT6.osx7Pl0E("io.netty.allocator.cacheTrimIntervalMillis", 0L);
            } else {
                n84TFkA9 = p269io.netty.util.internal.LksRT6.osx7Pl0E("io.netty.allocation.cacheTrimIntervalMillis", 0L);
            }
        } else {
            n84TFkA9 = p269io.netty.util.internal.LksRT6.osx7Pl0E("io.netty.allocator.cacheTrimIntervalMillis", 0L);
        }
        boolean zZDWsfFRp = p269io.netty.util.internal.LksRT6.zDWsfFRp("io.netty.allocator.useCacheForAllThreads", false);
        bsO5Vo = zZDWsfFRp;
        boolean zZDWsfFRp2 = p269io.netty.util.internal.LksRT6.zDWsfFRp("io.netty.allocator.disableCacheFinalizersForFastThreadLocalThreads", false);
        eImdmIyv = zZDWsfFRp2;
        int iIvfTYNl8 = p269io.netty.util.internal.LksRT6.ivfTYNl("io.netty.allocator.maxCachedByteBuffersPerChunk", 1023);
        c1pvtY = iIvfTYNl8;
        p269io.netty.util.internal.logging.LNd998w lNd998w = q1ORKN;
        if (lNd998w.isDebugEnabled()) {
            lNd998w.debug("-Dio.netty.allocator.numHeapArenas: {}", Integer.valueOf(iMax));
            lNd998w.debug("-Dio.netty.allocator.numDirectArenas: {}", Integer.valueOf(iMax2));
            if (obj == null) {
                lNd998w.debug("-Dio.netty.allocator.pageSize: {}", Integer.valueOf(i12));
            } else {
                lNd998w.debug("-Dio.netty.allocator.pageSize: {}", Integer.valueOf(i12), obj);
            }
            if (obj2 == null) {
                lNd998w.debug("-Dio.netty.allocator.maxOrder: {}", Integer.valueOf(i11));
            } else {
                lNd998w.debug("-Dio.netty.allocator.maxOrder: {}", Integer.valueOf(i11), obj2);
            }
            lNd998w.debug("-Dio.netty.allocator.chunkSize: {}", Integer.valueOf(i12 << i11));
            lNd998w.debug("-Dio.netty.allocator.smallCacheSize: {}", Integer.valueOf(iIvfTYNl4));
            lNd998w.debug("-Dio.netty.allocator.normalCacheSize: {}", Integer.valueOf(iIvfTYNl5));
            lNd998w.debug("-Dio.netty.allocator.maxCachedBufferCapacity: {}", Integer.valueOf(iIvfTYNl6));
            lNd998w.debug("-Dio.netty.allocator.cacheTrimInterval: {}", Integer.valueOf(iIvfTYNl7));
            lNd998w.debug("-Dio.netty.allocator.cacheTrimIntervalMillis: {}", Long.valueOf(n84TFkA9));
            lNd998w.debug("-Dio.netty.allocator.useCacheForAllThreads: {}", Boolean.valueOf(zZDWsfFRp));
            lNd998w.debug("-Dio.netty.allocator.maxCachedByteBuffersPerChunk: {}", Integer.valueOf(iIvfTYNl8));
            lNd998w.debug("-Dio.netty.allocator.disableCacheFinalizersForFastThreadLocalThreads: {}", Boolean.valueOf(zZDWsfFRp2));
        }
        mK94T = new ItX6BnZf(!p269io.netty.util.internal.U080F.gOqrBax());
    }

    public ItX6BnZf(boolean z10) {
        this(z10, uTIfLNK0, uYRSwDm, yxejkub, mTWLV);
    }

    public static boolean bsO5Vo(Thread thread) {
        if (qLLw0g()) {
            return (thread instanceof Ia.O5Z56VT6) && ((Ia.O5Z56VT6) thread).eLbhX59K();
        }
        return true;
    }

    public static long eImdmIyv(Jg4Z0Io9[] jg4Z0Io9Arr) {
        if (jg4Z0Io9Arr == null) {
            return -1L;
        }
        long jN84TFkA9 = 0;
        for (Jg4Z0Io9 jg4Z0Io9 : jg4Z0Io9Arr) {
            jN84TFkA9 += jg4Z0Io9.n84TFkA9();
            if (jN84TFkA9 < 0) {
                return LongCompanionObject.MAX_VALUE;
            }
        }
        return jN84TFkA9;
    }

    public static int eTQUrp(int i10, int i11) {
        if (i10 < 4096) {
            throw new IllegalArgumentException("pageSize: " + i10 + " (expected: 4096)");
        }
        if (((i10 - 1) & i10) != 0) {
            throw new IllegalArgumentException("pageSize: " + i10 + " (expected: power of 2)");
        }
        if (i10 >= i11) {
            return 31 - Integer.numberOfLeadingZeros(i10);
        }
        throw new IllegalArgumentException("Alignment cannot be greater than page size. Alignment: " + i11 + ", page size: " + i10 + '.');
    }

    public static int jAM6dcNA(Jg4Z0Io9[] jg4Z0Io9Arr) {
        if (jg4Z0Io9Arr == null) {
            return 0;
        }
        int i10 = 0;
        for (Jg4Z0Io9 jg4Z0Io9 : jg4Z0Io9Arr) {
            i10 += jg4Z0Io9.rJCQt16.get();
        }
        return i10;
    }

    public static int mK94T(int i10, int i11) {
        if (i11 > 14) {
            throw new IllegalArgumentException("maxOrder: " + i11 + " (expected: 0-14)");
        }
        int i12 = i10;
        for (int i13 = i11; i13 > 0; i13--) {
            if (i12 > 536870912) {
                throw new IllegalArgumentException(String.format("pageSize (%d) << maxOrder (%d) must not exceed %d", Integer.valueOf(i10), Integer.valueOf(i11), 1073741824));
            }
            i12 <<= 1;
        }
        return i12;
    }

    public static boolean q1ORKN() {
        return p269io.netty.util.internal.U080F.sVizei();
    }

    public static boolean qLLw0g() {
        return eImdmIyv;
    }

    public static Jg4Z0Io9[] uTIfLNK0(int i10) {
        return new Jg4Z0Io9[i10];
    }

    public final long c1pvtY() {
        return eImdmIyv(this.eLbhX59K);
    }

    @Override // Aa.VVpVRy
    public boolean eszJ2B0a() {
        return this.zDWsfFRp != null;
    }

    public int mTWLV() {
        return this.dUI84.size();
    }

    public boolean n84TFkA9() {
        PGzD6265 pGzD6265 = (PGzD6265) this.rjljd6i.zDWsfFRp();
        if (pGzD6265 == null) {
            return false;
        }
        pGzD6265.yxejkub();
        return true;
    }

    @Override // Aa.AAnYcst
    public Bv3FS newDirectBuffer(int i10, int i11) {
        Bv3FS bv3FSRtsRj;
        PGzD6265 pGzD6265 = (PGzD6265) this.rjljd6i.aXYSYCVY();
        Jg4Z0Io9 jg4Z0Io9 = pGzD6265.aXYSYCVY;
        if (jg4Z0Io9 != null) {
            bv3FSRtsRj = jg4Z0Io9.aXYSYCVY(pGzD6265, i10, i11);
        } else {
            bv3FSRtsRj = p269io.netty.util.internal.U080F.sVizei() ? AL02fFI.rtsRj(this, i10, i11, true) : new CWlPQz9u(this, i10, i11, true);
        }
        return Aa.AAnYcst.toLeakAwareBuffer(bv3FSRtsRj);
    }

    @Override // Aa.AAnYcst
    public Bv3FS newHeapBuffer(int i10, int i11) {
        Bv3FS zTkvew3;
        PGzD6265 pGzD6265 = (PGzD6265) this.rjljd6i.aXYSYCVY();
        Jg4Z0Io9 jg4Z0Io9 = pGzD6265.eszJ2B0a;
        if (jg4Z0Io9 != null) {
            zTkvew3 = jg4Z0Io9.aXYSYCVY(pGzD6265, i10, i11);
        } else {
            zTkvew3 = p269io.netty.util.internal.U080F.sVizei() ? new ZTkvew3(this, i10, i11) : new FsJiNjAN(this, i10, i11);
        }
        return Aa.AAnYcst.toLeakAwareBuffer(zTkvew3);
    }

    public final PGzD6265 oyaOvpOs() {
        return (PGzD6265) this.rjljd6i.aXYSYCVY();
    }

    public int rJCQt16() {
        return Math.max(jAM6dcNA(this.eLbhX59K), jAM6dcNA(this.zDWsfFRp));
    }

    public int rtsRj() {
        return this.ivfTYNl;
    }

    public final long sMxPLer() {
        return eImdmIyv(this.zDWsfFRp);
    }

    public int uYRSwDm() {
        return this.osx7Pl0E;
    }

    public int yxejkub() {
        return this.oZ7qYn.size();
    }

    public final int zPJpxWz() {
        return this.zPJpxWz;
    }

    public ItX6BnZf(boolean z10, int i10, int i11, int i12, int i13) {
        this(z10, i10, i11, i12, i13, 0, rJCQt16, jAM6dcNA);
    }

    public ItX6BnZf(boolean z10, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this(z10, i10, i11, i12, i13, i15, i16, bsO5Vo, sMxPLer);
    }

    public ItX6BnZf(boolean z10, int i10, int i11, int i12, int i13, int i14, int i15, boolean z11, int i16) {
        super(z10);
        this.aXYSYCVY = new MY3jR();
        this.rjljd6i = new AAnYcst(z11);
        this.ivfTYNl = i14;
        this.osx7Pl0E = i15;
        if (i16 != 0) {
            if (p269io.netty.util.internal.U080F.aNB31q()) {
                i12 = (int) p269io.netty.util.internal.U080F.oZ7qYn(i12, i16);
            } else {
                throw new UnsupportedOperationException("Buffer alignment is not supported. Either Unsafe or ByteBuffer.alignSlice() must be available.");
            }
        }
        int iMK94T = mK94T(i12, i13);
        this.zPJpxWz = iMK94T;
        p269io.netty.util.internal.VVpVRy.oZ7qYn(i10, "nHeapArena");
        p269io.netty.util.internal.VVpVRy.oZ7qYn(i11, "nDirectArena");
        p269io.netty.util.internal.VVpVRy.oZ7qYn(i16, "directMemoryCacheAlignment");
        if (i16 > 0 && !q1ORKN()) {
            throw new IllegalArgumentException("directMemoryCacheAlignment is not supported");
        }
        if (((-i16) & i16) == i16) {
            int iETQUrp = eTQUrp(i12, i16);
            if (i10 > 0) {
                Jg4Z0Io9[] jg4Z0Io9ArrUTIfLNK0 = uTIfLNK0(i10);
                this.eLbhX59K = jg4Z0Io9ArrUTIfLNK0;
                ArrayList arrayList = new ArrayList(jg4Z0Io9ArrUTIfLNK0.length);
                UvR31Td uvR31Td = new UvR31Td(i12, iETQUrp, iMK94T, 0);
                for (int i17 = 0; i17 < this.eLbhX59K.length; i17++) {
                    Jg4Z0Io9.RFQ3AA8 rfq3aa8 = new Jg4Z0Io9.RFQ3AA8(this, uvR31Td);
                    this.eLbhX59K[i17] = rfq3aa8;
                    arrayList.add(rfq3aa8);
                }
                this.dUI84 = Collections.unmodifiableList(arrayList);
            } else {
                this.eLbhX59K = null;
                this.dUI84 = Collections.EMPTY_LIST;
            }
            if (i11 > 0) {
                Jg4Z0Io9[] jg4Z0Io9ArrUTIfLNK1 = uTIfLNK0(i11);
                this.zDWsfFRp = jg4Z0Io9ArrUTIfLNK1;
                ArrayList arrayList2 = new ArrayList(jg4Z0Io9ArrUTIfLNK1.length);
                UvR31Td uvR31Td2 = new UvR31Td(i12, iETQUrp, this.zPJpxWz, i16);
                for (int i18 = 0; i18 < this.zDWsfFRp.length; i18++) {
                    Jg4Z0Io9.AAnYcst aAnYcst = new Jg4Z0Io9.AAnYcst(this, uvR31Td2);
                    this.zDWsfFRp[i18] = aAnYcst;
                    arrayList2.add(aAnYcst);
                }
                this.oZ7qYn = Collections.unmodifiableList(arrayList2);
            } else {
                this.zDWsfFRp = null;
                this.oZ7qYn = Collections.EMPTY_LIST;
            }
            this.qLLw0g = new GMtmhHQ(this);
            return;
        }
        throw new IllegalArgumentException("directMemoryCacheAlignment: " + i16 + " (expected: power of two)");
    }
}
