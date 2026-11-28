package d14g6x;

import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class GU39Hcg implements d14g6x.XbU7b.MY3jR, Runnable, Comparable, ujcld.MY3jR.XbU7b {
    public Thread aunfN;
    public int bBHqyf;
    public wtq3v5k.XbU7b c7YX1WU9;
    public wtq3v5k.HicDZW cOkM2;
    public int ca3iT;
    public wtq3v5k.XbU7b dNE3s;
    public com.bumptech.glide.load.data.LNd998w egwiL;
    public Object gzG2nSGx;
    public volatile d14g6x.XbU7b hPPIn;
    public com.bumptech.glide.GU39Hcg i2VlO;
    public wtq3v5k.MY3jR jac3rpKK;
    public long kEFka3;
    public EnumC1309GU39Hcg lw3QOa;
    public wtq3v5k.XbU7b lxTJQA;
    public boolean nhkrxQ;
    public com.bumptech.glide.N1vNRFSd pz7TsV;
    public W7Cnq5 qLTwSRg;
    public AAnYcst sRtu3PUY;
    public volatile boolean tEbMphw;
    public boolean tsE7SX;
    public Object unpHX;
    public volatile boolean vzUOf;
    public final wodoxfe.XbU7b xINpNt2d;
    public JQAVH xnFvJEz;
    public int ytgMq;
    public final N1vNRFSd zYD7SXW6;
    public SFMiYa zigsCJW;
    public final d14g6x.W7Cnq5 njNibPNp = new d14g6x.W7Cnq5();
    public final List vo5p9AUA = new ArrayList();
    public final ujcld.RFQ3AA8 gmzPK = ujcld.RFQ3AA8.eszJ2B0a();
    public final LNd998w fdmP9GD = new LNd998w();
    public final XbU7b vskcqLTQ = new XbU7b();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface AAnYcst {
        void eLbhX59K(Gyx10a gyx10a);

        void ivfTYNl(GU39Hcg gU39Hcg);

        void zDWsfFRp(Jg4Z0Io9 jg4Z0Io9, wtq3v5k.MY3jR mY3jR, boolean z10);
    }

    /* JADX INFO: renamed from: d14g6x.GU39Hcg$GU39Hcg, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public enum EnumC1309GU39Hcg {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {
        public wtq3v5k.Bv3FS aXYSYCVY;
        public JmXmcSi eLbhX59K;
        public wtq3v5k.XbU7b eszJ2B0a;

        public void aXYSYCVY(N1vNRFSd n1vNRFSd, wtq3v5k.HicDZW hicDZW) {
            ujcld.AAnYcst.eszJ2B0a("DecodeJob.encode");
            try {
                n1vNRFSd.eszJ2B0a().eszJ2B0a(this.eszJ2B0a, new d14g6x.N1vNRFSd(this.aXYSYCVY, this.eLbhX59K, hicDZW));
            } finally {
                this.eLbhX59K.oZ7qYn();
                ujcld.AAnYcst.ivfTYNl();
            }
        }

        public boolean eLbhX59K() {
            return this.eLbhX59K != null;
        }

        public void eszJ2B0a() {
            this.eszJ2B0a = null;
            this.aXYSYCVY = null;
            this.eLbhX59K = null;
        }

        public void zDWsfFRp(wtq3v5k.XbU7b xbU7b, wtq3v5k.Bv3FS bv3FS, JmXmcSi jmXmcSi) {
            this.eszJ2B0a = xbU7b;
            this.aXYSYCVY = bv3FS;
            this.eLbhX59K = jmXmcSi;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eLbhX59K;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[wtq3v5k.RFQ3AA8.values().length];
            eLbhX59K = iArr;
            try {
                iArr[wtq3v5k.RFQ3AA8.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eLbhX59K[wtq3v5k.RFQ3AA8.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[EnumC1309GU39Hcg.values().length];
            aXYSYCVY = iArr2;
            try {
                iArr2[EnumC1309GU39Hcg.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                aXYSYCVY[EnumC1309GU39Hcg.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                aXYSYCVY[EnumC1309GU39Hcg.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                aXYSYCVY[EnumC1309GU39Hcg.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                aXYSYCVY[EnumC1309GU39Hcg.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[W7Cnq5.values().length];
            eszJ2B0a = iArr3;
            try {
                iArr3[W7Cnq5.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                eszJ2B0a[W7Cnq5.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                eszJ2B0a[W7Cnq5.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface N1vNRFSd {
        t113bffj.MY3jR eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 implements HicDZW.MY3jR {
        public final wtq3v5k.MY3jR eszJ2B0a;

        public RFQ3AA8(wtq3v5k.MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // d14g6x.HicDZW.MY3jR
        public Jg4Z0Io9 eszJ2B0a(Jg4Z0Io9 jg4Z0Io9) {
            return GU39Hcg.this.nyeBEo(this.eszJ2B0a, jg4Z0Io9);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum W7Cnq5 {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b {
        public boolean aXYSYCVY;
        public boolean eLbhX59K;
        public boolean eszJ2B0a;

        public synchronized boolean aXYSYCVY() {
            this.aXYSYCVY = true;
            return eszJ2B0a(false);
        }

        public synchronized boolean eLbhX59K() {
            this.eLbhX59K = true;
            return eszJ2B0a(false);
        }

        public final boolean eszJ2B0a(boolean z10) {
            return (this.eLbhX59K || z10 || this.aXYSYCVY) && this.eszJ2B0a;
        }

        public synchronized void ivfTYNl() {
            this.aXYSYCVY = false;
            this.eszJ2B0a = false;
            this.eLbhX59K = false;
        }

        public synchronized boolean zDWsfFRp(boolean z10) {
            this.eszJ2B0a = true;
            return eszJ2B0a(z10);
        }
    }

    public GU39Hcg(N1vNRFSd n1vNRFSd, wodoxfe.XbU7b xbU7b) {
        this.zYD7SXW6 = n1vNRFSd;
        this.xINpNt2d = xbU7b;
    }

    public final void bsO5Vo(Jg4Z0Io9 jg4Z0Io9, wtq3v5k.MY3jR mY3jR, boolean z10) {
        ceTXybVl();
        this.sRtu3PUY.zDWsfFRp(jg4Z0Io9, mY3jR, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c1pvtY(Jg4Z0Io9 jg4Z0Io9, wtq3v5k.MY3jR mY3jR, boolean z10) {
        JmXmcSi jmXmcSi;
        ujcld.AAnYcst.eszJ2B0a("DecodeJob.notifyEncodeAndRelease");
        try {
            if (jg4Z0Io9 instanceof NUIvmoc) {
                ((NUIvmoc) jg4Z0Io9).initialize();
            }
            if (this.fdmP9GD.eLbhX59K()) {
                jg4Z0Io9 = JmXmcSi.ivfTYNl(jg4Z0Io9);
                jmXmcSi = jg4Z0Io9;
            } else {
                jmXmcSi = 0;
            }
            bsO5Vo(jg4Z0Io9, mY3jR, z10);
            this.lw3QOa = EnumC1309GU39Hcg.ENCODE;
            try {
                if (this.fdmP9GD.eLbhX59K()) {
                    this.fdmP9GD.aXYSYCVY(this.zYD7SXW6, this.cOkM2);
                }
                if (jmXmcSi != 0) {
                    jmXmcSi.oZ7qYn();
                }
                mK94T();
                ujcld.AAnYcst.ivfTYNl();
            } catch (Throwable th2) {
                if (jmXmcSi != 0) {
                    jmXmcSi.oZ7qYn();
                }
                throw th2;
            }
        } catch (Throwable th3) {
            ujcld.AAnYcst.ivfTYNl();
            throw th3;
        }
    }

    public final void ceTXybVl() {
        Throwable th2;
        this.gmzPK.eLbhX59K();
        if (!this.tEbMphw) {
            this.tEbMphw = true;
            return;
        }
        if (this.vo5p9AUA.isEmpty()) {
            th2 = null;
        } else {
            List list = this.vo5p9AUA;
            th2 = (Throwable) list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th2);
    }

    public boolean d3penA() {
        EnumC1309GU39Hcg enumC1309GU39HcgYxejkub = yxejkub(EnumC1309GU39Hcg.INITIALIZE);
        return enumC1309GU39HcgYxejkub == EnumC1309GU39Hcg.RESOURCE_CACHE || enumC1309GU39HcgYxejkub == EnumC1309GU39Hcg.DATA_CACHE;
    }

    @Override // d14g6x.XbU7b.MY3jR
    public void dUI84(wtq3v5k.XbU7b xbU7b, Exception exc, com.bumptech.glide.load.data.LNd998w lNd998w, wtq3v5k.MY3jR mY3jR) {
        lNd998w.cleanup();
        Gyx10a gyx10a = new Gyx10a("Fetching data failed", exc);
        gyx10a.setLoggingDetails(xbU7b, mY3jR, lNd998w.eszJ2B0a());
        this.vo5p9AUA.add(gyx10a);
        if (Thread.currentThread() != this.aunfN) {
            gA0EO(W7Cnq5.SWITCH_TO_SOURCE_SERVICE);
        } else {
            fk0tr();
        }
    }

    public final void eImdmIyv() {
        ceTXybVl();
        this.sRtu3PUY.eLbhX59K(new Gyx10a("Failed to load resource", new ArrayList(this.vo5p9AUA)));
        eTQUrp();
    }

    public final void eTQUrp() {
        if (this.vskcqLTQ.eLbhX59K()) {
            jdF33N();
        }
    }

    public final void egsKh() {
        int i10 = MY3jR.eszJ2B0a[this.qLTwSRg.ordinal()];
        if (i10 == 1) {
            this.lw3QOa = yxejkub(EnumC1309GU39Hcg.INITIALIZE);
            this.hPPIn = uYRSwDm();
            fk0tr();
        } else if (i10 == 2) {
            fk0tr();
        } else {
            if (i10 == 3) {
                uTIfLNK0();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.qLTwSRg);
        }
    }

    public void eszJ2B0a() {
        this.vzUOf = true;
        d14g6x.XbU7b xbU7b = this.hPPIn;
        if (xbU7b != null) {
            xbU7b.cancel();
        }
    }

    public final void fk0tr() {
        this.aunfN = Thread.currentThread();
        this.kEFka3 = wjvz9nzo.W7Cnq5.aXYSYCVY();
        boolean zEszJ2B0a = false;
        while (!this.vzUOf && this.hPPIn != null && !(zEszJ2B0a = this.hPPIn.eszJ2B0a())) {
            this.lw3QOa = yxejkub(this.lw3QOa);
            this.hPPIn = uYRSwDm();
            if (this.lw3QOa == EnumC1309GU39Hcg.SOURCE) {
                gA0EO(W7Cnq5.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.lw3QOa == EnumC1309GU39Hcg.FINISHED || this.vzUOf) && !zEszJ2B0a) {
            eImdmIyv();
        }
    }

    public final void gA0EO(W7Cnq5 w7Cnq5) {
        this.qLTwSRg = w7Cnq5;
        this.sRtu3PUY.ivfTYNl(this);
    }

    public final int jAM6dcNA() {
        return this.i2VlO.ordinal();
    }

    public final void jdF33N() {
        this.vskcqLTQ.ivfTYNl();
        this.fdmP9GD.eszJ2B0a();
        this.njNibPNp.eszJ2B0a();
        this.tEbMphw = false;
        this.pz7TsV = null;
        this.dNE3s = null;
        this.cOkM2 = null;
        this.i2VlO = null;
        this.zigsCJW = null;
        this.sRtu3PUY = null;
        this.lw3QOa = null;
        this.hPPIn = null;
        this.aunfN = null;
        this.lxTJQA = null;
        this.unpHX = null;
        this.jac3rpKK = null;
        this.egwiL = null;
        this.kEFka3 = 0L;
        this.vzUOf = false;
        this.gzG2nSGx = null;
        this.vo5p9AUA.clear();
        this.xINpNt2d.eszJ2B0a(this);
    }

    public final void mK94T() {
        if (this.vskcqLTQ.aXYSYCVY()) {
            jdF33N();
        }
    }

    public final void n84TFkA9(String str, long j10, String str2) {
        wjvz9nzo.W7Cnq5.eszJ2B0a(j10);
        Objects.toString(this.zigsCJW);
        if (str2 != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(", ");
            sb2.append(str2);
        }
        Thread.currentThread().getName();
    }

    public Jg4Z0Io9 nyeBEo(wtq3v5k.MY3jR mY3jR, Jg4Z0Io9 jg4Z0Io9) {
        Jg4Z0Io9 jg4Z0Io9EszJ2B0a;
        wtq3v5k.VVpVRy vVpVRy;
        wtq3v5k.RFQ3AA8 encodeStrategy;
        wtq3v5k.XbU7b lNd998w;
        Class<?> cls = jg4Z0Io9.get().getClass();
        wtq3v5k.Bv3FS bv3FSUYRSwDm = null;
        if (mY3jR != wtq3v5k.MY3jR.RESOURCE_DISK_CACHE) {
            wtq3v5k.VVpVRy vVpVRyRtsRj = this.njNibPNp.rtsRj(cls);
            vVpVRy = vVpVRyRtsRj;
            jg4Z0Io9EszJ2B0a = vVpVRyRtsRj.eszJ2B0a(this.pz7TsV, jg4Z0Io9, this.ca3iT, this.bBHqyf);
        } else {
            jg4Z0Io9EszJ2B0a = jg4Z0Io9;
            vVpVRy = null;
        }
        if (!jg4Z0Io9.equals(jg4Z0Io9EszJ2B0a)) {
            jg4Z0Io9.eszJ2B0a();
        }
        if (this.njNibPNp.sMxPLer(jg4Z0Io9EszJ2B0a)) {
            bv3FSUYRSwDm = this.njNibPNp.uYRSwDm(jg4Z0Io9EszJ2B0a);
            encodeStrategy = bv3FSUYRSwDm.getEncodeStrategy(this.cOkM2);
        } else {
            encodeStrategy = wtq3v5k.RFQ3AA8.NONE;
        }
        wtq3v5k.Bv3FS bv3FS = bv3FSUYRSwDm;
        if (!this.xnFvJEz.zDWsfFRp(!this.njNibPNp.eImdmIyv(this.lxTJQA), mY3jR, encodeStrategy)) {
            return jg4Z0Io9EszJ2B0a;
        }
        if (bv3FS == null) {
            throw new com.bumptech.glide.JQAVH.LNd998w(jg4Z0Io9EszJ2B0a.get().getClass());
        }
        int i10 = MY3jR.eLbhX59K[encodeStrategy.ordinal()];
        if (i10 == 1) {
            lNd998w = new d14g6x.LNd998w(this.lxTJQA, this.dNE3s);
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException("Unknown strategy: " + encodeStrategy);
            }
            lNd998w = new H8UuVVi(this.njNibPNp.aXYSYCVY(), this.lxTJQA, this.dNE3s, this.ca3iT, this.bBHqyf, vVpVRy, cls, this.cOkM2);
        }
        JmXmcSi jmXmcSiIvfTYNl = JmXmcSi.ivfTYNl(jg4Z0Io9EszJ2B0a);
        this.fdmP9GD.zDWsfFRp(lNd998w, bv3FS, jmXmcSiIvfTYNl);
        return jmXmcSiIvfTYNl;
    }

    @Override // d14g6x.XbU7b.MY3jR
    public void oZ7qYn(wtq3v5k.XbU7b xbU7b, Object obj, com.bumptech.glide.load.data.LNd998w lNd998w, wtq3v5k.MY3jR mY3jR, wtq3v5k.XbU7b xbU7b2) {
        this.lxTJQA = xbU7b;
        this.unpHX = obj;
        this.egwiL = lNd998w;
        this.jac3rpKK = mY3jR;
        this.c7YX1WU9 = xbU7b2;
        this.tsE7SX = xbU7b != this.njNibPNp.eLbhX59K().get(0);
        if (Thread.currentThread() != this.aunfN) {
            gA0EO(W7Cnq5.DECODE_DATA);
            return;
        }
        ujcld.AAnYcst.eszJ2B0a("DecodeJob.decodeFromRetrievedData");
        try {
            uTIfLNK0();
        } finally {
            ujcld.AAnYcst.ivfTYNl();
        }
    }

    @Override // ujcld.MY3jR.XbU7b
    public ujcld.RFQ3AA8 osx7Pl0E() {
        return this.gmzPK;
    }

    public final void oyaOvpOs(String str, long j10) {
        n84TFkA9(str, j10, null);
    }

    public final Jg4Z0Io9 q1ORKN(Object obj, wtq3v5k.MY3jR mY3jR) {
        return z3luKc(obj, mY3jR, this.njNibPNp.oZ7qYn(obj.getClass()));
    }

    public final Jg4Z0Io9 qLLw0g(com.bumptech.glide.load.data.LNd998w lNd998w, Object obj, wtq3v5k.MY3jR mY3jR) {
        if (obj == null) {
            lNd998w.cleanup();
            return null;
        }
        try {
            long jAXYSYCVY = wjvz9nzo.W7Cnq5.aXYSYCVY();
            Jg4Z0Io9 jg4Z0Io9Q1ORKN = q1ORKN(obj, mY3jR);
            if (Log.isLoggable("DecodeJob", 2)) {
                oyaOvpOs("Decoded result " + jg4Z0Io9Q1ORKN, jAXYSYCVY);
            }
            return jg4Z0Io9Q1ORKN;
        } finally {
            lNd998w.cleanup();
        }
    }

    public final wtq3v5k.HicDZW rJCQt16(wtq3v5k.MY3jR mY3jR) {
        wtq3v5k.HicDZW hicDZW = this.cOkM2;
        if (Build.VERSION.SDK_INT < 26) {
            return hicDZW;
        }
        boolean z10 = mY3jR == wtq3v5k.MY3jR.RESOURCE_DISK_CACHE || this.njNibPNp.c1pvtY();
        wtq3v5k.GU39Hcg gU39Hcg = pswdyn.Gyx10a.zPJpxWz;
        Boolean bool = (Boolean) hicDZW.eLbhX59K(gU39Hcg);
        if (bool != null && (!bool.booleanValue() || z10)) {
            return hicDZW;
        }
        wtq3v5k.HicDZW hicDZW2 = new wtq3v5k.HicDZW();
        hicDZW2.zDWsfFRp(this.cOkM2);
        hicDZW2.ivfTYNl(gU39Hcg, Boolean.valueOf(z10));
        return hicDZW2;
    }

    @Override // d14g6x.XbU7b.MY3jR
    public void rjljd6i() {
        gA0EO(W7Cnq5.SWITCH_TO_SOURCE_SERVICE);
    }

    public GU39Hcg rtsRj(com.bumptech.glide.N1vNRFSd n1vNRFSd, Object obj, SFMiYa sFMiYa, wtq3v5k.XbU7b xbU7b, int i10, int i11, Class cls, Class cls2, com.bumptech.glide.GU39Hcg gU39Hcg, JQAVH jqavh, Map map, boolean z10, boolean z11, boolean z12, wtq3v5k.HicDZW hicDZW, AAnYcst aAnYcst, int i12) {
        this.njNibPNp.bsO5Vo(n1vNRFSd, obj, xbU7b, i10, i11, jqavh, cls, cls2, gU39Hcg, hicDZW, map, z10, z11, this.zYD7SXW6);
        this.pz7TsV = n1vNRFSd;
        this.dNE3s = xbU7b;
        this.i2VlO = gU39Hcg;
        this.zigsCJW = sFMiYa;
        this.ca3iT = i10;
        this.bBHqyf = i11;
        this.xnFvJEz = jqavh;
        this.nhkrxQ = z12;
        this.cOkM2 = hicDZW;
        this.sRtu3PUY = aAnYcst;
        this.ytgMq = i12;
        this.qLTwSRg = W7Cnq5.INITIALIZE;
        this.gzG2nSGx = obj;
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        ujcld.AAnYcst.eLbhX59K("DecodeJob#run(reason=%s, model=%s)", this.qLTwSRg, this.gzG2nSGx);
        com.bumptech.glide.load.data.LNd998w lNd998w = this.egwiL;
        try {
            try {
                if (this.vzUOf) {
                    eImdmIyv();
                    if (lNd998w != null) {
                        lNd998w.cleanup();
                    }
                    ujcld.AAnYcst.ivfTYNl();
                    return;
                }
                egsKh();
                if (lNd998w != null) {
                    lNd998w.cleanup();
                }
                ujcld.AAnYcst.ivfTYNl();
            } catch (d14g6x.AAnYcst e10) {
                throw e10;
            } catch (Throwable th2) {
                if (Log.isLoggable("DecodeJob", 3)) {
                    Objects.toString(this.lw3QOa);
                }
                if (this.lw3QOa != EnumC1309GU39Hcg.ENCODE) {
                    this.vo5p9AUA.add(th2);
                    eImdmIyv();
                }
                if (!this.vzUOf) {
                    throw th2;
                }
                throw th2;
            }
        } catch (Throwable th3) {
            if (lNd998w != null) {
                lNd998w.cleanup();
            }
            ujcld.AAnYcst.ivfTYNl();
            throw th3;
        }
    }

    public final void uTIfLNK0() {
        Jg4Z0Io9 jg4Z0Io9QLLw0g;
        if (Log.isLoggable("DecodeJob", 2)) {
            n84TFkA9("Retrieved data", this.kEFka3, "data: " + this.unpHX + ", cache key: " + this.lxTJQA + ", fetcher: " + this.egwiL);
        }
        try {
            jg4Z0Io9QLLw0g = qLLw0g(this.egwiL, this.unpHX, this.jac3rpKK);
        } catch (Gyx10a e10) {
            e10.setLoggingDetails(this.c7YX1WU9, this.jac3rpKK);
            this.vo5p9AUA.add(e10);
            jg4Z0Io9QLLw0g = null;
        }
        if (jg4Z0Io9QLLw0g != null) {
            c1pvtY(jg4Z0Io9QLLw0g, this.jac3rpKK, this.tsE7SX);
        } else {
            fk0tr();
        }
    }

    public final d14g6x.XbU7b uYRSwDm() {
        int i10 = MY3jR.aXYSYCVY[this.lw3QOa.ordinal()];
        if (i10 == 1) {
            return new XR9Xco(this.njNibPNp, this);
        }
        if (i10 == 2) {
            return new d14g6x.RFQ3AA8(this.njNibPNp, this);
        }
        if (i10 == 3) {
            return new RkdvoZ(this.njNibPNp, this);
        }
        if (i10 == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.lw3QOa);
    }

    public void wtGiK9b(boolean z10) {
        if (this.vskcqLTQ.zDWsfFRp(z10)) {
            jdF33N();
        }
    }

    public final EnumC1309GU39Hcg yxejkub(EnumC1309GU39Hcg enumC1309GU39Hcg) {
        int i10 = MY3jR.aXYSYCVY[enumC1309GU39Hcg.ordinal()];
        if (i10 == 1) {
            return this.xnFvJEz.eszJ2B0a() ? EnumC1309GU39Hcg.DATA_CACHE : yxejkub(EnumC1309GU39Hcg.DATA_CACHE);
        }
        if (i10 == 2) {
            return this.nhkrxQ ? EnumC1309GU39Hcg.FINISHED : EnumC1309GU39Hcg.SOURCE;
        }
        if (i10 == 3 || i10 == 4) {
            return EnumC1309GU39Hcg.FINISHED;
        }
        if (i10 == 5) {
            return this.xnFvJEz.aXYSYCVY() ? EnumC1309GU39Hcg.RESOURCE_CACHE : yxejkub(EnumC1309GU39Hcg.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + enumC1309GU39Hcg);
    }

    public final Jg4Z0Io9 z3luKc(Object obj, wtq3v5k.MY3jR mY3jR, AXWzg4r aXWzg4r) {
        wtq3v5k.HicDZW hicDZWRJCQt16 = rJCQt16(mY3jR);
        com.bumptech.glide.load.data.N1vNRFSd n1vNRFSdQ1ORKN = this.pz7TsV.rjljd6i().q1ORKN(obj);
        try {
            return aXWzg4r.eszJ2B0a(n1vNRFSdQ1ORKN, hicDZWRJCQt16, this.ca3iT, this.bBHqyf, new RFQ3AA8(mY3jR));
        } finally {
            n1vNRFSdQ1ORKN.cleanup();
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public int compareTo(GU39Hcg gU39Hcg) {
        int iJAM6dcNA = jAM6dcNA() - gU39Hcg.jAM6dcNA();
        return iJAM6dcNA == 0 ? this.ytgMq - gU39Hcg.ytgMq : iJAM6dcNA;
    }
}
