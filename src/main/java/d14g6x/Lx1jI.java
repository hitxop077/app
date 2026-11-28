package d14g6x;

import android.util.Log;
import easypay.manager.Constants;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Lx1jI implements VVpVRy, t113bffj.GU39Hcg.MY3jR, VI3TfJlk.MY3jR {
    public static final boolean rjljd6i = Log.isLoggable("Engine", 2);
    public final U080F aXYSYCVY;
    public final MY3jR dUI84;
    public final t113bffj.GU39Hcg eLbhX59K;
    public final O5Z56VT6 eszJ2B0a;
    public final LksRT6 ivfTYNl;
    public final d14g6x.MY3jR oZ7qYn;
    public final RFQ3AA8 osx7Pl0E;
    public final AAnYcst zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public final i050z.MY3jR aXYSYCVY;
        public final wodoxfe.XbU7b dUI84 = ujcld.MY3jR.zDWsfFRp(Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN, new MY3jR());
        public final i050z.MY3jR eLbhX59K;
        public final i050z.MY3jR eszJ2B0a;
        public final VVpVRy ivfTYNl;
        public final VI3TfJlk.MY3jR osx7Pl0E;
        public final i050z.MY3jR zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements ujcld.MY3jR.LNd998w {
            public MY3jR() {
            }

            @Override // ujcld.MY3jR.LNd998w
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public Bv3FS create() {
                AAnYcst aAnYcst = AAnYcst.this;
                return new Bv3FS(aAnYcst.eszJ2B0a, aAnYcst.aXYSYCVY, aAnYcst.eLbhX59K, aAnYcst.zDWsfFRp, aAnYcst.ivfTYNl, aAnYcst.osx7Pl0E, aAnYcst.dUI84);
            }
        }

        public AAnYcst(i050z.MY3jR mY3jR, i050z.MY3jR mY3jR2, i050z.MY3jR mY3jR3, i050z.MY3jR mY3jR4, VVpVRy vVpVRy, VI3TfJlk.MY3jR mY3jR5) {
            this.eszJ2B0a = mY3jR;
            this.aXYSYCVY = mY3jR2;
            this.eLbhX59K = mY3jR3;
            this.zDWsfFRp = mY3jR4;
            this.ivfTYNl = vVpVRy;
            this.osx7Pl0E = mY3jR5;
        }

        public Bv3FS eszJ2B0a(wtq3v5k.XbU7b xbU7b, boolean z10, boolean z11, boolean z12, boolean z13) {
            return ((Bv3FS) wjvz9nzo.Lx1jI.zDWsfFRp((Bv3FS) this.dUI84.acquire())).q1ORKN(xbU7b, z10, z11, z12, z13);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w {
        public final m4vzy.HicDZW aXYSYCVY;
        public final Bv3FS eszJ2B0a;

        public LNd998w(m4vzy.HicDZW hicDZW, Bv3FS bv3FS) {
            this.aXYSYCVY = hicDZW;
            this.eszJ2B0a = bv3FS;
        }

        public void eszJ2B0a() {
            synchronized (Lx1jI.this) {
                this.eszJ2B0a.jAM6dcNA(this.aXYSYCVY);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final wodoxfe.XbU7b aXYSYCVY = ujcld.MY3jR.zDWsfFRp(Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN, new C1310MY3jR());
        public int eLbhX59K;
        public final GU39Hcg.N1vNRFSd eszJ2B0a;

        /* JADX INFO: renamed from: d14g6x.Lx1jI$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C1310MY3jR implements ujcld.MY3jR.LNd998w {
            public C1310MY3jR() {
            }

            @Override // ujcld.MY3jR.LNd998w
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public GU39Hcg create() {
                MY3jR mY3jR = MY3jR.this;
                return new GU39Hcg(mY3jR.eszJ2B0a, mY3jR.aXYSYCVY);
            }
        }

        public MY3jR(GU39Hcg.N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a = n1vNRFSd;
        }

        public GU39Hcg eszJ2B0a(com.bumptech.glide.N1vNRFSd n1vNRFSd, Object obj, SFMiYa sFMiYa, wtq3v5k.XbU7b xbU7b, int i10, int i11, Class cls, Class cls2, com.bumptech.glide.GU39Hcg gU39Hcg, JQAVH jqavh, Map map, boolean z10, boolean z11, boolean z12, wtq3v5k.HicDZW hicDZW, GU39Hcg.AAnYcst aAnYcst) {
            GU39Hcg gU39Hcg2 = (GU39Hcg) wjvz9nzo.Lx1jI.zDWsfFRp((GU39Hcg) this.aXYSYCVY.acquire());
            int i12 = this.eLbhX59K;
            this.eLbhX59K = i12 + 1;
            return gU39Hcg2.rtsRj(n1vNRFSd, obj, sFMiYa, xbU7b, i10, i11, cls, cls2, gU39Hcg, jqavh, map, z10, z11, z12, hicDZW, aAnYcst, i12);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements GU39Hcg.N1vNRFSd {
        public volatile t113bffj.MY3jR aXYSYCVY;
        public final t113bffj.MY3jR.InterfaceC2253MY3jR eszJ2B0a;

        public RFQ3AA8(t113bffj.MY3jR.InterfaceC2253MY3jR interfaceC2253MY3jR) {
            this.eszJ2B0a = interfaceC2253MY3jR;
        }

        @Override // d14g6x.GU39Hcg.N1vNRFSd
        public t113bffj.MY3jR eszJ2B0a() {
            if (this.aXYSYCVY == null) {
                synchronized (this) {
                    try {
                        if (this.aXYSYCVY == null) {
                            this.aXYSYCVY = this.eszJ2B0a.build();
                        }
                        if (this.aXYSYCVY == null) {
                            this.aXYSYCVY = new t113bffj.AAnYcst();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return this.aXYSYCVY;
        }
    }

    public Lx1jI(t113bffj.GU39Hcg gU39Hcg, t113bffj.MY3jR.InterfaceC2253MY3jR interfaceC2253MY3jR, i050z.MY3jR mY3jR, i050z.MY3jR mY3jR2, i050z.MY3jR mY3jR3, i050z.MY3jR mY3jR4, boolean z10) {
        this(gU39Hcg, interfaceC2253MY3jR, mY3jR, mY3jR2, mY3jR3, mY3jR4, null, null, null, null, null, null, z10);
    }

    public static void zPJpxWz(String str, long j10, wtq3v5k.XbU7b xbU7b) {
        wjvz9nzo.W7Cnq5.eszJ2B0a(j10);
        Objects.toString(xbU7b);
    }

    @Override // d14g6x.VVpVRy
    public synchronized void aXYSYCVY(Bv3FS bv3FS, wtq3v5k.XbU7b xbU7b, VI3TfJlk vI3TfJlk) {
        if (vI3TfJlk != null) {
            try {
                if (vI3TfJlk.osx7Pl0E()) {
                    this.oZ7qYn.eszJ2B0a(xbU7b, vI3TfJlk);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.eszJ2B0a.zDWsfFRp(xbU7b, bv3FS);
    }

    public final VI3TfJlk dUI84(wtq3v5k.XbU7b xbU7b) {
        VI3TfJlk vI3TfJlkIvfTYNl = this.oZ7qYn.ivfTYNl(xbU7b);
        if (vI3TfJlkIvfTYNl != null) {
            vI3TfJlkIvfTYNl.zDWsfFRp();
        }
        return vI3TfJlkIvfTYNl;
    }

    @Override // d14g6x.VVpVRy
    public synchronized void eLbhX59K(Bv3FS bv3FS, wtq3v5k.XbU7b xbU7b) {
        this.eszJ2B0a.zDWsfFRp(xbU7b, bv3FS);
    }

    @Override // t113bffj.GU39Hcg.MY3jR
    public void eszJ2B0a(Jg4Z0Io9 jg4Z0Io9) {
        this.ivfTYNl.eszJ2B0a(jg4Z0Io9, true);
    }

    public final VI3TfJlk ivfTYNl(wtq3v5k.XbU7b xbU7b) {
        Jg4Z0Io9 jg4Z0Io9IvfTYNl = this.eLbhX59K.ivfTYNl(xbU7b);
        if (jg4Z0Io9IvfTYNl == null) {
            return null;
        }
        return jg4Z0Io9IvfTYNl instanceof VI3TfJlk ? (VI3TfJlk) jg4Z0Io9IvfTYNl : new VI3TfJlk(jg4Z0Io9IvfTYNl, true, true, xbU7b, this);
    }

    public final VI3TfJlk oZ7qYn(wtq3v5k.XbU7b xbU7b) {
        VI3TfJlk vI3TfJlkIvfTYNl = ivfTYNl(xbU7b);
        if (vI3TfJlkIvfTYNl != null) {
            vI3TfJlkIvfTYNl.zDWsfFRp();
            this.oZ7qYn.eszJ2B0a(xbU7b, vI3TfJlkIvfTYNl);
        }
        return vI3TfJlkIvfTYNl;
    }

    public LNd998w osx7Pl0E(com.bumptech.glide.N1vNRFSd n1vNRFSd, Object obj, wtq3v5k.XbU7b xbU7b, int i10, int i11, Class cls, Class cls2, com.bumptech.glide.GU39Hcg gU39Hcg, JQAVH jqavh, Map map, boolean z10, boolean z11, wtq3v5k.HicDZW hicDZW, boolean z12, boolean z13, boolean z14, boolean z15, m4vzy.HicDZW hicDZW2, Executor executor) {
        long jAXYSYCVY = rjljd6i ? wjvz9nzo.W7Cnq5.aXYSYCVY() : 0L;
        SFMiYa sFMiYaEszJ2B0a = this.aXYSYCVY.eszJ2B0a(obj, xbU7b, i10, i11, map, cls, cls2, hicDZW);
        synchronized (this) {
            try {
                VI3TfJlk vI3TfJlkRjljd6i = rjljd6i(sFMiYaEszJ2B0a, z12, jAXYSYCVY);
                if (vI3TfJlkRjljd6i == null) {
                    return q1ORKN(n1vNRFSd, obj, xbU7b, i10, i11, cls, cls2, gU39Hcg, jqavh, map, z10, z11, hicDZW, z12, z13, z14, z15, hicDZW2, executor, sFMiYaEszJ2B0a, jAXYSYCVY);
                }
                hicDZW2.zDWsfFRp(vI3TfJlkRjljd6i, wtq3v5k.MY3jR.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final LNd998w q1ORKN(com.bumptech.glide.N1vNRFSd n1vNRFSd, Object obj, wtq3v5k.XbU7b xbU7b, int i10, int i11, Class cls, Class cls2, com.bumptech.glide.GU39Hcg gU39Hcg, JQAVH jqavh, Map map, boolean z10, boolean z11, wtq3v5k.HicDZW hicDZW, boolean z12, boolean z13, boolean z14, boolean z15, m4vzy.HicDZW hicDZW2, Executor executor, SFMiYa sFMiYa, long j10) {
        Bv3FS bv3FSEszJ2B0a = this.eszJ2B0a.eszJ2B0a(sFMiYa, z15);
        if (bv3FSEszJ2B0a != null) {
            bv3FSEszJ2B0a.eszJ2B0a(hicDZW2, executor);
            if (rjljd6i) {
                zPJpxWz("Added to existing load", j10, sFMiYa);
            }
            return new LNd998w(hicDZW2, bv3FSEszJ2B0a);
        }
        Bv3FS bv3FSEszJ2B0a2 = this.zDWsfFRp.eszJ2B0a(sFMiYa, z12, z13, z14, z15);
        GU39Hcg gU39HcgEszJ2B0a = this.dUI84.eszJ2B0a(n1vNRFSd, obj, sFMiYa, xbU7b, i10, i11, cls, cls2, gU39Hcg, jqavh, map, z10, z11, z15, hicDZW, bv3FSEszJ2B0a2);
        this.eszJ2B0a.eLbhX59K(sFMiYa, bv3FSEszJ2B0a2);
        bv3FSEszJ2B0a2.eszJ2B0a(hicDZW2, executor);
        bv3FSEszJ2B0a2.rtsRj(gU39HcgEszJ2B0a);
        if (rjljd6i) {
            zPJpxWz("Started new load", j10, sFMiYa);
        }
        return new LNd998w(hicDZW2, bv3FSEszJ2B0a2);
    }

    public void qLLw0g(Jg4Z0Io9 jg4Z0Io9) {
        if (!(jg4Z0Io9 instanceof VI3TfJlk)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((VI3TfJlk) jg4Z0Io9).dUI84();
    }

    public final VI3TfJlk rjljd6i(SFMiYa sFMiYa, boolean z10, long j10) {
        if (!z10) {
            return null;
        }
        VI3TfJlk vI3TfJlkDUI84 = dUI84(sFMiYa);
        if (vI3TfJlkDUI84 != null) {
            if (rjljd6i) {
                zPJpxWz("Loaded resource from active resources", j10, sFMiYa);
            }
            return vI3TfJlkDUI84;
        }
        VI3TfJlk vI3TfJlkOZ7qYn = oZ7qYn(sFMiYa);
        if (vI3TfJlkOZ7qYn == null) {
            return null;
        }
        if (rjljd6i) {
            zPJpxWz("Loaded resource from cache", j10, sFMiYa);
        }
        return vI3TfJlkOZ7qYn;
    }

    @Override // d14g6x.VI3TfJlk.MY3jR
    public void zDWsfFRp(wtq3v5k.XbU7b xbU7b, VI3TfJlk vI3TfJlk) {
        this.oZ7qYn.zDWsfFRp(xbU7b);
        if (vI3TfJlk.osx7Pl0E()) {
            this.eLbhX59K.eLbhX59K(xbU7b, vI3TfJlk);
        } else {
            this.ivfTYNl.eszJ2B0a(vI3TfJlk, false);
        }
    }

    public Lx1jI(t113bffj.GU39Hcg gU39Hcg, t113bffj.MY3jR.InterfaceC2253MY3jR interfaceC2253MY3jR, i050z.MY3jR mY3jR, i050z.MY3jR mY3jR2, i050z.MY3jR mY3jR3, i050z.MY3jR mY3jR4, O5Z56VT6 o5z56vt6, U080F u080f, d14g6x.MY3jR mY3jR5, AAnYcst aAnYcst, MY3jR mY3jR6, LksRT6 lksRT6, boolean z10) {
        this.eLbhX59K = gU39Hcg;
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(interfaceC2253MY3jR);
        this.osx7Pl0E = rfq3aa8;
        d14g6x.MY3jR mY3jR7 = mY3jR5 == null ? new d14g6x.MY3jR(z10) : mY3jR5;
        this.oZ7qYn = mY3jR7;
        mY3jR7.osx7Pl0E(this);
        this.aXYSYCVY = u080f == null ? new U080F() : u080f;
        this.eszJ2B0a = o5z56vt6 == null ? new O5Z56VT6() : o5z56vt6;
        this.zDWsfFRp = aAnYcst == null ? new AAnYcst(mY3jR, mY3jR2, mY3jR3, mY3jR4, this, this) : aAnYcst;
        this.dUI84 = mY3jR6 == null ? new MY3jR(rfq3aa8) : mY3jR6;
        this.ivfTYNl = lksRT6 == null ? new LksRT6() : lksRT6;
        gU39Hcg.zDWsfFRp(this);
    }
}
