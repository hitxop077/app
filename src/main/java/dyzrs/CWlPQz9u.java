package dyzrs;

import android.graphics.Rect;
import android.media.MediaCodec;
import android.os.SystemClock;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.B7jyquGm;
import androidx.camera.core.impl.BcXKTU;
import androidx.camera.core.impl.CkUmZ9;
import androidx.camera.core.impl.D4KLUvX;
import androidx.camera.core.impl.DfHk7;
import androidx.camera.core.impl.EzDLb;
import androidx.camera.core.impl.GAJbYy;
import androidx.camera.core.impl.IDClkQ0;
import androidx.camera.core.impl.MkXy0K3;
import androidx.camera.core.impl.Ncz6mJ;
import androidx.camera.core.impl.OTtpwH;
import androidx.camera.core.impl.OhhnIqrf;
import androidx.camera.core.impl.PI2oT3rO;
import androidx.camera.core.impl.PxxW8Q1;
import androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk;
import androidx.camera.video.internal.compat.quirk.HdrRepeatingRequestFailureQuirk;
import androidx.camera.video.internal.compat.quirk.SizeCannotEncodeVideoQuirk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import nuw20tz.Sk4GIh;
import nuw20tz.Wl27nX2;
import p176fn.XDu.zkhTrzmEWKTQ;
import zp09c.FtRxP0tp;
import zp09c.Q5YIo;
import zp09c.VaiTyLF;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class CWlPQz9u extends Sk4GIh {
    public static final N1vNRFSd z3luKc = new N1vNRFSd();
    public kh5243.N1vNRFSd bsO5Vo;
    public B7egvu.MY3jR c1pvtY;
    public nhyo99.FsJiNjAN eImdmIyv;
    public int eTQUrp;
    public final androidx.camera.core.impl.Sk4GIh.MY3jR fk0tr;
    public Map gA0EO;
    public BcXKTU jAM6dcNA;
    public EzDLb.RFQ3AA8 jdF33N;
    public Rect mK94T;
    public EzDLb.AAnYcst n84TFkA9;
    public boolean nyeBEo;
    public AfGFIA oyaOvpOs;
    public nhyo99.UjGBKKw rtsRj;
    public Wl27nX2 sMxPLer;
    public XbU7b wtGiK9b;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class AAnYcst extends androidx.camera.core.impl.NUIvmoc {
        public final /* synthetic */ AtomicBoolean aXYSYCVY;
        public final /* synthetic */ androidx.concurrent.futures.RFQ3AA8.MY3jR eLbhX59K;
        public boolean eszJ2B0a = true;
        public final /* synthetic */ EzDLb.AAnYcst zDWsfFRp;

        public AAnYcst(AtomicBoolean atomicBoolean, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR, EzDLb.AAnYcst aAnYcst) {
            this.aXYSYCVY = atomicBoolean;
            this.eLbhX59K = mY3jR;
            this.zDWsfFRp = aAnYcst;
        }

        public static /* synthetic */ void ivfTYNl(AAnYcst aAnYcst, EzDLb.AAnYcst aAnYcst2) {
            aAnYcst.getClass();
            aAnYcst2.oyaOvpOs(aAnYcst);
        }

        @Override // androidx.camera.core.impl.NUIvmoc
        public void aXYSYCVY(int i10, androidx.camera.core.impl.PGzD6265 pGzD6265) {
            Object objZDWsfFRp;
            super.aXYSYCVY(i10, pGzD6265);
            if (this.eszJ2B0a) {
                this.eszJ2B0a = false;
                nuw20tz.BcXKTU.eszJ2B0a("VideoCapture", "cameraCaptureResult timestampNs = " + pGzD6265.eszJ2B0a() + ", current system uptimeMs = " + SystemClock.uptimeMillis() + ", current system realtimeMs = " + SystemClock.elapsedRealtime());
            }
            if (this.aXYSYCVY.get() || (objZDWsfFRp = pGzD6265.aXYSYCVY().zDWsfFRp("androidx.camera.video.VideoCapture.streamUpdate")) == null || ((Integer) objZDWsfFRp).intValue() != this.eLbhX59K.hashCode() || !this.eLbhX59K.eLbhX59K(null) || this.aXYSYCVY.getAndSet(true)) {
                return;
            }
            ScheduledExecutorService scheduledExecutorServiceZDWsfFRp = dqrdahh.MY3jR.zDWsfFRp();
            final EzDLb.AAnYcst aAnYcst = this.zDWsfFRp;
            scheduledExecutorServiceZDWsfFRp.execute(new Runnable() { // from class: dyzrs.BgOcqi
                @Override // java.lang.Runnable
                public final void run() {
                    CWlPQz9u.AAnYcst.ivfTYNl(this.njNibPNp, aAnYcst);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Ncz6mJ.AAnYcst, PI2oT3rO.MY3jR {
        public final B7jyquGm eszJ2B0a;

        public LNd998w(B7egvu b7egvu) {
            this(oZ7qYn(b7egvu));
        }

        public static B7jyquGm oZ7qYn(B7egvu b7egvu) {
            B7jyquGm b7jyquGmZlPyDfl = B7jyquGm.zlPyDfl();
            b7jyquGmZlPyDfl.f4bPf(fe7pvu7u.MY3jR.sVizei, b7egvu);
            return b7jyquGmZlPyDfl;
        }

        public static LNd998w rjljd6i(D4KLUvX d4KLUvX) {
            return new LNd998w(B7jyquGm.oFBLnx7(d4KLUvX));
        }

        @Override // nuw20tz.I1KGSb0S
        public MkXy0K3 aXYSYCVY() {
            return this.eszJ2B0a;
        }

        @Override // androidx.camera.core.impl.PI2oT3rO.MY3jR
        /* JADX INFO: renamed from: bsO5Vo, reason: merged with bridge method [inline-methods] */
        public LNd998w eszJ2B0a(int i10) {
            aXYSYCVY().f4bPf(PI2oT3rO.uYRSwDm, Integer.valueOf(i10));
            return this;
        }

        public CWlPQz9u dUI84() {
            return new CWlPQz9u(ivfTYNl());
        }

        public LNd998w jAM6dcNA(Class cls) {
            aXYSYCVY().f4bPf(o6e1e5.Gyx10a.ydGaB1bU, cls);
            if (aXYSYCVY().zDWsfFRp(o6e1e5.Gyx10a.sgXstV, null) == null) {
                oyaOvpOs(cls.getCanonicalName() + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + UUID.randomUUID());
            }
            return this;
        }

        public LNd998w mTWLV(int i10) {
            aXYSYCVY().f4bPf(Ncz6mJ.eTQUrp, Integer.valueOf(i10));
            return this;
        }

        @Override // androidx.camera.core.impl.PI2oT3rO.MY3jR
        /* JADX INFO: renamed from: n84TFkA9, reason: merged with bridge method [inline-methods] */
        public LNd998w eLbhX59K(Size size) {
            throw new UnsupportedOperationException("setTargetResolution is not supported.");
        }

        public LNd998w oyaOvpOs(String str) {
            aXYSYCVY().f4bPf(o6e1e5.Gyx10a.sgXstV, str);
            return this;
        }

        public LNd998w q1ORKN(nuw20tz.AfGFIA afGFIA) {
            aXYSYCVY().f4bPf(IDClkQ0.q1ORKN, afGFIA);
            return this;
        }

        public LNd998w qLLw0g(CkUmZ9.AAnYcst aAnYcst) {
            aXYSYCVY().f4bPf(Ncz6mJ.z3luKc, aAnYcst);
            return this;
        }

        @Override // androidx.camera.core.impl.PI2oT3rO.MY3jR
        /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
        public LNd998w zDWsfFRp(int i10) {
            throw new UnsupportedOperationException("setTargetAspectRatio is not supported.");
        }

        public LNd998w rtsRj(Range range) {
            aXYSYCVY().f4bPf(Ncz6mJ.wtGiK9b, range);
            return this;
        }

        public LNd998w sMxPLer(FtRxP0tp.MY3jR mY3jR) {
            aXYSYCVY().f4bPf(fe7pvu7u.MY3jR.m7KrVcu, mY3jR);
            return this;
        }

        public LNd998w uTIfLNK0(int i10) {
            aXYSYCVY().f4bPf(PI2oT3rO.mTWLV, Integer.valueOf(i10));
            return this;
        }

        @Override // androidx.camera.core.impl.PI2oT3rO.MY3jR
        /* JADX INFO: renamed from: uYRSwDm, reason: merged with bridge method [inline-methods] */
        public LNd998w osx7Pl0E(v2muo1.RFQ3AA8 rfq3aa8) {
            aXYSYCVY().f4bPf(PI2oT3rO.n84TFkA9, rfq3aa8);
            return this;
        }

        public LNd998w yxejkub(PxxW8Q1 pxxW8Q1) {
            aXYSYCVY().f4bPf(Ncz6mJ.f4bPf, pxxW8Q1);
            return this;
        }

        @Override // androidx.camera.core.impl.Ncz6mJ.AAnYcst
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public fe7pvu7u.MY3jR ivfTYNl() {
            return new fe7pvu7u.MY3jR(OTtpwH.baBvqf(this.eszJ2B0a));
        }

        public LNd998w(B7jyquGm b7jyquGm) {
            this.eszJ2B0a = b7jyquGm;
            if (!b7jyquGm.ivfTYNl(fe7pvu7u.MY3jR.sVizei)) {
                throw new IllegalArgumentException("VideoOutput is required");
            }
            Class cls = (Class) b7jyquGm.zDWsfFRp(o6e1e5.Gyx10a.ydGaB1bU, null);
            if (cls == null || cls.equals(CWlPQz9u.class)) {
                qLLw0g(CkUmZ9.AAnYcst.VIDEO_CAPTURE);
                jAM6dcNA(CWlPQz9u.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public class MY3jR implements androidx.camera.core.impl.Sk4GIh.MY3jR {
        public MY3jR() {
        }

        @Override // androidx.camera.core.impl.Sk4GIh.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(AfGFIA afGFIA) {
            if (afGFIA == null) {
                throw new IllegalArgumentException("StreamInfo can't be null");
            }
            if (CWlPQz9u.this.c1pvtY == B7egvu.MY3jR.INACTIVE) {
                return;
            }
            nuw20tz.BcXKTU.eszJ2B0a("VideoCapture", "Stream info update: old: " + CWlPQz9u.this.oyaOvpOs + " new: " + afGFIA);
            CWlPQz9u cWlPQz9u = CWlPQz9u.this;
            AfGFIA afGFIA2 = cWlPQz9u.oyaOvpOs;
            cWlPQz9u.oyaOvpOs = afGFIA;
            GAJbYy gAJbYy = (GAJbYy) wodoxfe.HicDZW.dUI84(cWlPQz9u.dUI84());
            if (CWlPQz9u.this.hFmLjv(afGFIA2.eszJ2B0a(), afGFIA.eszJ2B0a()) || CWlPQz9u.this.k3b39g5(afGFIA2, afGFIA)) {
                CWlPQz9u.this.rxiMtKDl();
                return;
            }
            if ((afGFIA2.eszJ2B0a() != -1 && afGFIA.eszJ2B0a() == -1) || (afGFIA2.eszJ2B0a() == -1 && afGFIA.eszJ2B0a() != -1)) {
                CWlPQz9u cWlPQz9u2 = CWlPQz9u.this;
                cWlPQz9u2.aB0u11(cWlPQz9u2.n84TFkA9, afGFIA, gAJbYy);
                CWlPQz9u cWlPQz9u3 = CWlPQz9u.this;
                cWlPQz9u3.dhljW(vtiwnr1.W7Cnq5.eszJ2B0a(new Object[]{cWlPQz9u3.n84TFkA9.mTWLV()}));
                CWlPQz9u.this.myMyVU();
                return;
            }
            if (afGFIA2.eLbhX59K() != afGFIA.eLbhX59K()) {
                CWlPQz9u cWlPQz9u4 = CWlPQz9u.this;
                cWlPQz9u4.aB0u11(cWlPQz9u4.n84TFkA9, afGFIA, gAJbYy);
                CWlPQz9u cWlPQz9u5 = CWlPQz9u.this;
                cWlPQz9u5.dhljW(vtiwnr1.W7Cnq5.eszJ2B0a(new Object[]{cWlPQz9u5.n84TFkA9.mTWLV()}));
                CWlPQz9u.this.ydGaB1bU();
            }
        }

        @Override // androidx.camera.core.impl.Sk4GIh.MY3jR
        public void onError(Throwable th2) {
            nuw20tz.BcXKTU.uTIfLNK0("VideoCapture", zkhTrzmEWKTQ.eFANKpKspbyQWPw, th2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd {
        public static final B7egvu aXYSYCVY;
        public static final nuw20tz.AfGFIA dUI84;
        public static final fe7pvu7u.MY3jR eLbhX59K;
        public static final PxxW8Q1 eszJ2B0a;
        public static final Range ivfTYNl;
        public static final Range osx7Pl0E;
        public static final FtRxP0tp.MY3jR zDWsfFRp;

        static {
            PxxW8Q1 pxxW8Q1 = PxxW8Q1.VIDEO_RECORD;
            eszJ2B0a = pxxW8Q1;
            B7egvu b7egvu = new B7egvu() { // from class: dyzrs.FsJiNjAN
                @Override // dyzrs.B7egvu
                public final void eszJ2B0a(Wl27nX2 wl27nX2) {
                    wl27nX2.mK94T();
                }
            };
            aXYSYCVY = b7egvu;
            FtRxP0tp.MY3jR mY3jR = VaiTyLF.zDWsfFRp;
            zDWsfFRp = mY3jR;
            ivfTYNl = new Range(30, 30);
            osx7Pl0E = new Range(120, 120);
            nuw20tz.AfGFIA afGFIA = nuw20tz.AfGFIA.zDWsfFRp;
            dUI84 = afGFIA;
            eLbhX59K = new LNd998w(b7egvu).mTWLV(5).yxejkub(pxxW8Q1).sMxPLer(mY3jR).q1ORKN(afGFIA).ivfTYNl();
        }

        public fe7pvu7u.MY3jR eszJ2B0a() {
            return eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class RFQ3AA8 implements z4yzqcs.RFQ3AA8 {
        public final /* synthetic */ boolean aXYSYCVY;
        public final /* synthetic */ kh5243.N1vNRFSd eszJ2B0a;

        public RFQ3AA8(kh5243.N1vNRFSd n1vNRFSd, boolean z10) {
            this.eszJ2B0a = n1vNRFSd;
            this.aXYSYCVY = z10;
        }

        @Override // z4yzqcs.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            kh5243.N1vNRFSd n1vNRFSd = this.eszJ2B0a;
            CWlPQz9u cWlPQz9u = CWlPQz9u.this;
            if (n1vNRFSd != cWlPQz9u.bsO5Vo || cWlPQz9u.c1pvtY == B7egvu.MY3jR.INACTIVE) {
                return;
            }
            cWlPQz9u.nCkWf(this.aXYSYCVY ? B7egvu.MY3jR.ACTIVE_STREAMING : B7egvu.MY3jR.ACTIVE_NON_STREAMING);
        }

        @Override // z4yzqcs.RFQ3AA8
        public void onFailure(Throwable th2) {
            if (th2 instanceof CancellationException) {
                return;
            }
            nuw20tz.BcXKTU.zDWsfFRp("VideoCapture", "Surface update completed with unexpected exception", th2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class XbU7b implements androidx.camera.core.impl.Sk4GIh.MY3jR {
        public boolean aXYSYCVY = false;
        public androidx.camera.core.impl.AfGFIA eszJ2B0a;

        public XbU7b(androidx.camera.core.impl.AfGFIA afGFIA) {
            this.eszJ2B0a = afGFIA;
        }

        public void aXYSYCVY() {
            wodoxfe.HicDZW.zPJpxWz(irvr1b.LksRT6.zDWsfFRp(), "SourceStreamRequirementObserver can be closed from main thread only");
            nuw20tz.BcXKTU.eszJ2B0a("VideoCapture", "SourceStreamRequirementObserver#close: mIsSourceStreamRequired = " + this.aXYSYCVY);
            if (this.eszJ2B0a == null) {
                nuw20tz.BcXKTU.eszJ2B0a("VideoCapture", "SourceStreamRequirementObserver#close: Already closed!");
            } else {
                zDWsfFRp(false);
                this.eszJ2B0a = null;
            }
        }

        @Override // androidx.camera.core.impl.Sk4GIh.MY3jR
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(Boolean bool) {
            wodoxfe.HicDZW.zPJpxWz(irvr1b.LksRT6.zDWsfFRp(), "SourceStreamRequirementObserver can be updated from main thread only");
            zDWsfFRp(Boolean.TRUE.equals(bool));
        }

        @Override // androidx.camera.core.impl.Sk4GIh.MY3jR
        public void onError(Throwable th2) {
            nuw20tz.BcXKTU.uTIfLNK0("VideoCapture", "SourceStreamRequirementObserver#onError", th2);
        }

        public final void zDWsfFRp(boolean z10) {
            if (this.aXYSYCVY == z10) {
                return;
            }
            this.aXYSYCVY = z10;
            androidx.camera.core.impl.AfGFIA afGFIA = this.eszJ2B0a;
            if (afGFIA == null) {
                nuw20tz.BcXKTU.eszJ2B0a("VideoCapture", "SourceStreamRequirementObserver#isSourceStreamRequired: Received new data despite being closed already");
            } else if (z10) {
                afGFIA.dUI84();
            } else {
                afGFIA.eLbhX59K();
            }
        }
    }

    public CWlPQz9u(fe7pvu7u.MY3jR mY3jR) {
        super(mY3jR);
        this.oyaOvpOs = AfGFIA.eszJ2B0a;
        this.n84TFkA9 = new EzDLb.AAnYcst();
        this.bsO5Vo = null;
        this.c1pvtY = B7egvu.MY3jR.INACTIVE;
        this.nyeBEo = false;
        this.gA0EO = Collections.EMPTY_MAP;
        this.fk0tr = new MY3jR();
    }

    public static Rect ax4dV(final Rect rect, Size size, FtRxP0tp ftRxP0tp) {
        nuw20tz.BcXKTU.eszJ2B0a("VideoCapture", String.format("Adjust cropRect %s by width/height alignment %d/%d and supported widths %s / supported heights %s", irvr1b.RkdvoZ.uYRSwDm(rect), Integer.valueOf(ftRxP0tp.zPJpxWz()), Integer.valueOf(ftRxP0tp.oZ7qYn()), ftRxP0tp.ivfTYNl(), ftRxP0tp.osx7Pl0E()));
        if ((!ftRxP0tp.ivfTYNl().contains(Integer.valueOf(rect.width())) || !ftRxP0tp.osx7Pl0E().contains(Integer.valueOf(rect.height()))) && ftRxP0tp.dUI84() && ftRxP0tp.osx7Pl0E().contains(Integer.valueOf(rect.width())) && ftRxP0tp.ivfTYNl().contains(Integer.valueOf(rect.height()))) {
            ftRxP0tp = new Q5YIo(ftRxP0tp);
        }
        int iZPJpxWz = ftRxP0tp.zPJpxWz();
        int iOZ7qYn = ftRxP0tp.oZ7qYn();
        Range rangeIvfTYNl = ftRxP0tp.ivfTYNl();
        Range rangeOsx7Pl0E = ftRxP0tp.osx7Pl0E();
        int iCNOKsX = cNOKsX(rect.width(), iZPJpxWz, rangeIvfTYNl);
        int iU4hrVG5i = u4hrVG5i(rect.width(), iZPJpxWz, rangeIvfTYNl);
        int iCNOKsX2 = cNOKsX(rect.height(), iOZ7qYn, rangeOsx7Pl0E);
        int iU4hrVG5i2 = u4hrVG5i(rect.height(), iOZ7qYn, rangeOsx7Pl0E);
        HashSet hashSet = new HashSet();
        pGHyP(hashSet, iCNOKsX, iCNOKsX2, size, ftRxP0tp);
        pGHyP(hashSet, iCNOKsX, iU4hrVG5i2, size, ftRxP0tp);
        pGHyP(hashSet, iU4hrVG5i, iCNOKsX2, size, ftRxP0tp);
        pGHyP(hashSet, iU4hrVG5i, iU4hrVG5i2, size, ftRxP0tp);
        if (hashSet.isEmpty()) {
            nuw20tz.BcXKTU.q1ORKN("VideoCapture", "Can't find valid cropped size");
            return rect;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        nuw20tz.BcXKTU.eszJ2B0a("VideoCapture", "candidatesList = " + arrayList);
        Collections.sort(arrayList, new Comparator() { // from class: dyzrs.YcaGN
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return CWlPQz9u.gbFHS2(rect, (Size) obj, (Size) obj2);
            }
        });
        nuw20tz.BcXKTU.eszJ2B0a("VideoCapture", "sorted candidatesList = " + arrayList);
        Size size2 = (Size) arrayList.get(0);
        int width = size2.getWidth();
        int height = size2.getHeight();
        if (width == rect.width() && height == rect.height()) {
            nuw20tz.BcXKTU.eszJ2B0a("VideoCapture", "No need to adjust cropRect because crop size is valid.");
            return rect;
        }
        wodoxfe.HicDZW.rjljd6i(width % 2 == 0 && height % 2 == 0 && width <= size.getWidth() && height <= size.getHeight());
        Rect rect2 = new Rect(rect);
        if (width != rect.width()) {
            int iMax = Math.max(0, rect.centerX() - (width / 2));
            rect2.left = iMax;
            int i10 = iMax + width;
            rect2.right = i10;
            if (i10 > size.getWidth()) {
                int width2 = size.getWidth();
                rect2.right = width2;
                rect2.left = width2 - width;
            }
        }
        if (height != rect.height()) {
            int iMax2 = Math.max(0, rect.centerY() - (height / 2));
            rect2.top = iMax2;
            int i11 = iMax2 + height;
            rect2.bottom = i11;
            if (i11 > size.getHeight()) {
                int height2 = size.getHeight();
                rect2.bottom = height2;
                rect2.top = height2 - height;
            }
        }
        nuw20tz.BcXKTU.eszJ2B0a("VideoCapture", String.format("Adjust cropRect from %s to %s", irvr1b.RkdvoZ.uYRSwDm(rect), irvr1b.RkdvoZ.uYRSwDm(rect2)));
        return rect2;
    }

    public static int cNOKsX(int i10, int i11, Range range) {
        return pIeOLUO0(true, i10, i11, range);
    }

    public static boolean e0iijGfH(androidx.camera.core.impl.QChIE25g qChIE25g, nuw20tz.AfGFIA afGFIA) {
        HdrRepeatingRequestFailureQuirk hdrRepeatingRequestFailureQuirk = (HdrRepeatingRequestFailureQuirk) pfa7axje.RFQ3AA8.aXYSYCVY(HdrRepeatingRequestFailureQuirk.class);
        return qChIE25g.jAM6dcNA() && hdrRepeatingRequestFailureQuirk != null && hdrRepeatingRequestFailureQuirk.rjljd6i(afGFIA);
    }

    public static /* synthetic */ Object e13FQ6(CWlPQz9u cWlPQz9u, final EzDLb.AAnYcst aAnYcst, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        cWlPQz9u.getClass();
        aAnYcst.yxejkub("androidx.camera.video.VideoCapture.streamUpdate", Integer.valueOf(mY3jR.hashCode()));
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final AAnYcst aAnYcst2 = cWlPQz9u.new AAnYcst(atomicBoolean, mY3jR, aAnYcst);
        mY3jR.eszJ2B0a(new Runnable() { // from class: dyzrs.QLaNltKD
            @Override // java.lang.Runnable
            public final void run() {
                CWlPQz9u.qCP0O(atomicBoolean, aAnYcst, aAnYcst2);
            }
        }, dqrdahh.MY3jR.eszJ2B0a());
        aAnYcst.zPJpxWz(aAnYcst2);
        return String.format("%s[0x%x]", "androidx.camera.video.VideoCapture.streamUpdate", Integer.valueOf(mY3jR.hashCode()));
    }

    public static boolean fDw2PHn(Rect rect, Size size) {
        return (size.getWidth() == rect.width() && size.getHeight() == rect.height()) ? false : true;
    }

    public static boolean fJF5ikJ(androidx.camera.core.impl.QChIE25g qChIE25g, fe7pvu7u.MY3jR mY3jR) {
        return qChIE25g.jAM6dcNA() && mY3jR.baBvqf();
    }

    public static Object gGesuy64(androidx.camera.core.impl.Sk4GIh sk4GIh, Object obj) {
        kh5243.N1vNRFSd n1vNRFSdAXYSYCVY = sk4GIh.aXYSYCVY();
        if (!n1vNRFSdAXYSYCVY.isDone()) {
            return obj;
        }
        try {
            return n1vNRFSdAXYSYCVY.get();
        } catch (InterruptedException | ExecutionException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static /* synthetic */ int gbFHS2(Rect rect, Size size, Size size2) {
        return (Math.abs(size.getWidth() - rect.width()) + Math.abs(size.getHeight() - rect.height())) - (Math.abs(size2.getWidth() - rect.width()) + Math.abs(size2.getHeight() - rect.height()));
    }

    private void ixFdeR() {
        androidx.camera.core.impl.QChIE25g qChIE25gRjljd6i = rjljd6i();
        nhyo99.UjGBKKw ujGBKKw = this.rtsRj;
        if (qChIE25gRjljd6i == null || ujGBKKw == null) {
            return;
        }
        int iPfHToxF = pfHToxF(qChIE25gRjljd6i);
        this.eTQUrp = iPfHToxF;
        ujGBKKw.mK94T(iPfHToxF, osx7Pl0E());
    }

    public static Range jQ1un5PA(GAJbYy gAJbYy) {
        Range rangeELbhX59K = gAJbYy.eLbhX59K();
        if (Objects.equals(rangeELbhX59K, GAJbYy.eszJ2B0a)) {
            return gAJbYy.dUI84() == 1 ? N1vNRFSd.osx7Pl0E : N1vNRFSd.ivfTYNl;
        }
        return rangeELbhX59K;
    }

    public static LinkedHashMap jwHWK(FtRxP0tp.MY3jR mY3jR, Lx1jI lx1jI, nuw20tz.AfGFIA afGFIA, RNKsLmd rNKsLmd, LinkedHashMap linkedHashMap, Map map) {
        uek85m.GU39Hcg gU39HcgEszJ2B0a;
        FtRxP0tp ftRxP0tpR5PETn;
        if (linkedHashMap.isEmpty()) {
            return new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ArrayList arrayList = new ArrayList((Collection) entry.getValue());
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Size size = (Size) it2.next();
                if (!map.containsValue(size) && (gU39HcgEszJ2B0a = rNKsLmd.eszJ2B0a(size, afGFIA)) != null && (ftRxP0tpR5PETn = r5PETn(mY3jR, gU39HcgEszJ2B0a, afGFIA, lx1jI)) != null && !ftRxP0tpR5PETn.aXYSYCVY(size.getWidth(), size.getHeight())) {
                    it2.remove();
                }
            }
            if (!arrayList.isEmpty()) {
                linkedHashMap2.put((Bv3FS) entry.getKey(), arrayList);
            }
        }
        return linkedHashMap2;
    }

    public static DfHk7 k85yoboL(androidx.camera.core.impl.QChIE25g qChIE25g, nhyo99.FsJiNjAN fsJiNjAN) {
        return (fsJiNjAN == null && qChIE25g.jAM6dcNA()) ? DfHk7.UPTIME : qChIE25g.osx7Pl0E().mK94T();
    }

    private boolean kuaYnerb(androidx.camera.core.impl.QChIE25g qChIE25g) {
        return qChIE25g.jAM6dcNA() && egsKh(qChIE25g);
    }

    public static void pGHyP(Set set, int i10, int i11, Size size, FtRxP0tp ftRxP0tp) {
        if (i10 > size.getWidth() || i11 > size.getHeight()) {
            return;
        }
        try {
            set.add(new Size(i10, ((Integer) ftRxP0tp.zDWsfFRp(i10).clamp(Integer.valueOf(i11))).intValue()));
        } catch (IllegalArgumentException e10) {
            nuw20tz.BcXKTU.uTIfLNK0("VideoCapture", "No supportedHeights for width: " + i10, e10);
        }
        try {
            set.add(new Size(((Integer) ftRxP0tp.eszJ2B0a(i11).clamp(Integer.valueOf(i10))).intValue(), i11));
        } catch (IllegalArgumentException e11) {
            nuw20tz.BcXKTU.uTIfLNK0("VideoCapture", "No supportedWidths for height: " + i11, e11);
        }
    }

    public static int pIeOLUO0(boolean z10, int i10, int i11, Range range) {
        int i12 = i10 % i11;
        if (i12 != 0) {
            i10 = z10 ? i10 - i12 : i10 + (i11 - i12);
        }
        return ((Integer) range.clamp(Integer.valueOf(i10))).intValue();
    }

    public static FtRxP0tp pjLCAo(FtRxP0tp.MY3jR mY3jR, uek85m.GU39Hcg gU39Hcg, Lx1jI lx1jI, nuw20tz.AfGFIA afGFIA) {
        FtRxP0tp ftRxP0tpEszJ2B0a = mY3jR.eszJ2B0a(ev8eggfg.LNd998w.ivfTYNl(lx1jI, afGFIA, gU39Hcg).eszJ2B0a());
        if (ftRxP0tpEszJ2B0a != null) {
            return nkz1yj2i.XbU7b.q1ORKN(ftRxP0tpEszJ2B0a, gU39Hcg != null ? gU39Hcg.qLLw0g().qLLw0g() : null);
        }
        nuw20tz.BcXKTU.q1ORKN("VideoCapture", "Can't find videoEncoderInfo");
        return null;
    }

    private void pv6OM() {
        irvr1b.LksRT6.aXYSYCVY();
        EzDLb.RFQ3AA8 rfq3aa8 = this.jdF33N;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY();
            this.jdF33N = null;
        }
        BcXKTU bcXKTU = this.jAM6dcNA;
        if (bcXKTU != null) {
            bcXKTU.zDWsfFRp();
            this.jAM6dcNA = null;
        }
        nhyo99.FsJiNjAN fsJiNjAN = this.eImdmIyv;
        if (fsJiNjAN != null) {
            fsJiNjAN.osx7Pl0E();
            this.eImdmIyv = null;
        }
        nhyo99.UjGBKKw ujGBKKw = this.rtsRj;
        if (ujGBKKw != null) {
            ujGBKKw.rjljd6i();
            this.rtsRj = null;
        }
        this.mK94T = null;
        this.sMxPLer = null;
        this.oyaOvpOs = AfGFIA.eszJ2B0a;
        this.eTQUrp = 0;
        this.nyeBEo = false;
    }

    public static /* synthetic */ void qCP0O(AtomicBoolean atomicBoolean, EzDLb.AAnYcst aAnYcst, androidx.camera.core.impl.NUIvmoc nUIvmoc) {
        wodoxfe.HicDZW.zPJpxWz(irvr1b.LksRT6.zDWsfFRp(), "Surface update cancellation should only occur on main thread.");
        atomicBoolean.set(true);
        aAnYcst.oyaOvpOs(nUIvmoc);
    }

    public static FtRxP0tp r5PETn(FtRxP0tp.MY3jR mY3jR, uek85m.GU39Hcg gU39Hcg, nuw20tz.AfGFIA afGFIA, Lx1jI lx1jI) {
        FtRxP0tp ftRxP0tpPjLCAo;
        int iAXYSYCVY;
        if (afGFIA.ivfTYNl()) {
            return pjLCAo(mY3jR, gU39Hcg, lx1jI, afGFIA);
        }
        FtRxP0tp ftRxP0tp = null;
        int i10 = Integer.MIN_VALUE;
        for (OhhnIqrf.RFQ3AA8 rfq3aa8 : gU39Hcg.ivfTYNl()) {
            if (xaz9o.AAnYcst.osx7Pl0E(rfq3aa8, afGFIA) && (ftRxP0tpPjLCAo = pjLCAo(mY3jR, gU39Hcg, lx1jI, new nuw20tz.AfGFIA(xaz9o.AAnYcst.oZ7qYn(rfq3aa8.dUI84()), xaz9o.AAnYcst.dUI84(rfq3aa8.aXYSYCVY())))) != null && (iAXYSYCVY = jo3h9.LNd998w.aXYSYCVY(((Integer) ftRxP0tpPjLCAo.ivfTYNl().getUpper()).intValue(), ((Integer) ftRxP0tpPjLCAo.osx7Pl0E().getUpper()).intValue())) > i10) {
                ftRxP0tp = ftRxP0tpPjLCAo;
                i10 = iAXYSYCVY;
            }
        }
        return ftRxP0tp;
    }

    public static /* synthetic */ void supclA(CWlPQz9u cWlPQz9u, BcXKTU bcXKTU) {
        if (bcXKTU == cWlPQz9u.jAM6dcNA) {
            cWlPQz9u.pv6OM();
        }
    }

    public static int u4hrVG5i(int i10, int i11, Range range) {
        return pIeOLUO0(false, i10, i11, range);
    }

    public static boolean xtDvlagA(androidx.camera.core.impl.QChIE25g qChIE25g) {
        if (qChIE25g.jAM6dcNA()) {
            return SurfaceProcessingQuirk.eLbhX59K(pfa7axje.RFQ3AA8.eLbhX59K()) || SurfaceProcessingQuirk.eLbhX59K(qChIE25g.osx7Pl0E().rtsRj());
        }
        return false;
    }

    public static Rect zgyCN88q(Rect rect, int i10, boolean z10, FtRxP0tp ftRxP0tp) {
        SizeCannotEncodeVideoQuirk sizeCannotEncodeVideoQuirk = (SizeCannotEncodeVideoQuirk) pfa7axje.RFQ3AA8.aXYSYCVY(SizeCannotEncodeVideoQuirk.class);
        if (sizeCannotEncodeVideoQuirk == null) {
            return rect;
        }
        if (!z10) {
            i10 = 0;
        }
        return sizeCannotEncodeVideoQuirk.dUI84(rect, i10, ftRxP0tp);
    }

    public void aB0u11(EzDLb.AAnYcst aAnYcst, AfGFIA afGFIA, GAJbYy gAJbYy) {
        BcXKTU bcXKTU;
        boolean z10 = afGFIA.eszJ2B0a() == -1;
        boolean z11 = afGFIA.eLbhX59K() == AfGFIA.MY3jR.ACTIVE;
        if (z10 && z11) {
            throw new IllegalStateException("Unexpected stream state, stream is error but active");
        }
        aAnYcst.rJCQt16();
        nuw20tz.AfGFIA afGFIAAXYSYCVY = gAJbYy.aXYSYCVY();
        if (!z10 && (bcXKTU = this.jAM6dcNA) != null) {
            if (z11) {
                aAnYcst.uYRSwDm(bcXKTU, afGFIAAXYSYCVY, null, -1);
            } else {
                aAnYcst.rjljd6i(bcXKTU, afGFIAAXYSYCVY);
            }
        }
        g6RGH0(aAnYcst, z11);
    }

    public final Rect asrpyB(Rect rect, int i10) {
        return bYzRfh() ? irvr1b.RkdvoZ.rJCQt16(irvr1b.RkdvoZ.osx7Pl0E(((Wl27nX2.GU39Hcg) wodoxfe.HicDZW.dUI84(this.oyaOvpOs.aXYSYCVY())).eszJ2B0a(), i10)) : rect;
    }

    public B7egvu bJd1xA() {
        return ((fe7pvu7u.MY3jR) q1ORKN()).pXVfQS();
    }

    public final boolean bYzRfh() {
        return this.oyaOvpOs.aXYSYCVY() != null;
    }

    public final Lx1jI cSo0B() {
        Lx1jI lx1jIO2Yc6s8 = o2Yc6s8();
        if (lx1jIO2Yc6s8 != null) {
            return lx1jIO2Yc6s8;
        }
        throw new IllegalArgumentException("MediaSpec can't be null");
    }

    @Override // nuw20tz.Sk4GIh
    public Set eTQUrp(androidx.camera.core.impl.UjGBKKw ujGBKKw) {
        return tV9jQB5(ujGBKKw, 0).aXYSYCVY();
    }

    public final void elpzZmY(nhyo99.UjGBKKw ujGBKKw, androidx.camera.core.impl.QChIE25g qChIE25g, fe7pvu7u.MY3jR mY3jR, DfHk7 dfHk7, boolean z10) {
        if (qChIE25g == rjljd6i()) {
            this.sMxPLer = ujGBKKw.qLLw0g(qChIE25g);
            mY3jR.pXVfQS().osx7Pl0E(this.sMxPLer, dfHk7, z10);
            ixFdeR();
        }
    }

    public final void g6RGH0(final EzDLb.AAnYcst aAnYcst, boolean z10) {
        kh5243.N1vNRFSd n1vNRFSd = this.bsO5Vo;
        if (n1vNRFSd != null && n1vNRFSd.cancel(false)) {
            nuw20tz.BcXKTU.eszJ2B0a("VideoCapture", "A newer surface update is requested. Previous surface update cancelled.");
        }
        kh5243.N1vNRFSd n1vNRFSdEszJ2B0a = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: dyzrs.I1KGSb0S
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return CWlPQz9u.e13FQ6(this.eszJ2B0a, aAnYcst, mY3jR);
            }
        });
        this.bsO5Vo = n1vNRFSdEszJ2B0a;
        z4yzqcs.SFMiYa.zPJpxWz(n1vNRFSdEszJ2B0a, new RFQ3AA8(n1vNRFSdEszJ2B0a, z10), dqrdahh.MY3jR.zDWsfFRp());
    }

    public final List h50zL1N(androidx.camera.core.impl.UjGBKKw ujGBKKw, int i10, Range range) {
        if (i10 == 1) {
            return GAJbYy.eszJ2B0a.equals(range) ? ujGBKKw.nyeBEo() : ujGBKKw.zPJpxWz(range);
        }
        return ujGBKKw.oyaOvpOs(mTWLV());
    }

    public boolean hFmLjv(int i10, int i11) {
        Set set = AfGFIA.aXYSYCVY;
        return (set.contains(Integer.valueOf(i10)) || set.contains(Integer.valueOf(i11)) || i10 == i11) ? false : true;
    }

    @Override // nuw20tz.Sk4GIh
    public GAJbYy hOK23P5(D4KLUvX d4KLUvX) {
        this.n84TFkA9.dUI84(d4KLUvX);
        dhljW(vtiwnr1.W7Cnq5.eszJ2B0a(new Object[]{this.n84TFkA9.mTWLV()}));
        GAJbYy gAJbYyDUI84 = dUI84();
        Objects.requireNonNull(gAJbYyDUI84);
        return gAJbYyDUI84.rjljd6i().zDWsfFRp(d4KLUvX).eszJ2B0a();
    }

    @Override // nuw20tz.Sk4GIh
    public Ncz6mJ.AAnYcst jdF33N(D4KLUvX d4KLUvX) {
        return LNd998w.rjljd6i(d4KLUvX);
    }

    public final Size k1RnCK1W(Size size, Rect rect, Rect rect2) {
        if (!bYzRfh() || rect2.equals(rect)) {
            return size;
        }
        float fHeight = rect2.height() / rect.height();
        return new Size((int) Math.ceil(size.getWidth() * fHeight), (int) Math.ceil(size.getHeight() * fHeight));
    }

    public boolean k3b39g5(AfGFIA afGFIA, AfGFIA afGFIA2) {
        return this.nyeBEo && afGFIA.aXYSYCVY() != null && afGFIA2.aXYSYCVY() == null;
    }

    @Override // nuw20tz.Sk4GIh
    public void m7KrVcu() {
        super.m7KrVcu();
        nuw20tz.BcXKTU.eszJ2B0a("VideoCapture", "VideoCapture#onStateAttached: cameraID = " + qLLw0g());
        if (dUI84() == null || this.sMxPLer != null) {
            return;
        }
        GAJbYy gAJbYy = (GAJbYy) wodoxfe.HicDZW.dUI84(dUI84());
        this.oyaOvpOs = (AfGFIA) gGesuy64(bJd1xA().eLbhX59K(), AfGFIA.eszJ2B0a);
        EzDLb.AAnYcst aAnYcstOG3PNj = oG3PNj((fe7pvu7u.MY3jR) q1ORKN(), gAJbYy);
        this.n84TFkA9 = aAnYcstOG3PNj;
        aB0u11(aAnYcstOG3PNj, this.oyaOvpOs, gAJbYy);
        dhljW(vtiwnr1.W7Cnq5.eszJ2B0a(new Object[]{this.n84TFkA9.mTWLV()}));
        d3penA();
        bJd1xA().eLbhX59K().eLbhX59K(dqrdahh.MY3jR.zDWsfFRp(), this.fk0tr);
        XbU7b xbU7b = this.wtGiK9b;
        if (xbU7b != null) {
            xbU7b.aXYSYCVY();
        }
        this.wtGiK9b = new XbU7b(zPJpxWz());
        bJd1xA().dUI84().eLbhX59K(dqrdahh.MY3jR.zDWsfFRp(), this.wtGiK9b);
        nCkWf(B7egvu.MY3jR.ACTIVE_NON_STREAMING);
    }

    public void nCkWf(B7egvu.MY3jR mY3jR) {
        if (mY3jR != this.c1pvtY) {
            this.c1pvtY = mY3jR;
            bJd1xA().ivfTYNl(mY3jR);
        }
    }

    public final nhyo99.FsJiNjAN nZaGFW(androidx.camera.core.impl.QChIE25g qChIE25g, fe7pvu7u.MY3jR mY3jR, int i10, Rect rect, Size size, nuw20tz.AfGFIA afGFIA) {
        if (!sxIF4R1(qChIE25g, mY3jR, i10, rect, size, afGFIA)) {
            return null;
        }
        nuw20tz.BcXKTU.eszJ2B0a("VideoCapture", "Surface processing is enabled.");
        androidx.camera.core.impl.QChIE25g qChIE25gRjljd6i = rjljd6i();
        Objects.requireNonNull(qChIE25gRjljd6i);
        uYRSwDm();
        return new nhyo99.FsJiNjAN(qChIE25gRjljd6i, nhyo99.AXWzg4r.MY3jR.eszJ2B0a(afGFIA));
    }

    @Override // nuw20tz.Sk4GIh
    public Set nyeBEo() {
        HashSet hashSet = new HashSet();
        hashSet.add(2);
        return hashSet;
    }

    public final Lx1jI o2Yc6s8() {
        return (Lx1jI) gGesuy64(bJd1xA().aXYSYCVY(), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final EzDLb.AAnYcst oG3PNj(final fe7pvu7u.MY3jR mY3jR, GAJbYy gAJbYy) {
        final CWlPQz9u cWlPQz9u = this;
        irvr1b.LksRT6.aXYSYCVY();
        final androidx.camera.core.impl.QChIE25g qChIE25g = (androidx.camera.core.impl.QChIE25g) wodoxfe.HicDZW.dUI84(cWlPQz9u.rjljd6i());
        Size sizeOsx7Pl0E = gAJbYy.osx7Pl0E();
        Runnable runnable = new Runnable() { // from class: dyzrs.UjGBKKw
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.myMyVU();
            }
        };
        Range rangeJQ1un5PA = jQ1un5PA(gAJbYy);
        Lx1jI lx1jIO2Yc6s8 = cWlPQz9u.o2Yc6s8();
        Objects.requireNonNull(lx1jIO2Yc6s8);
        int iDUI84 = gAJbYy.dUI84();
        RNKsLmd rNKsLmdTV9jQB5 = cWlPQz9u.tV9jQB5(qChIE25g.aXYSYCVY(), iDUI84);
        nuw20tz.AfGFIA afGFIAAXYSYCVY = gAJbYy.aXYSYCVY();
        FtRxP0tp ftRxP0tpPjLCAo = pjLCAo(mY3jR.dhljW(), rNKsLmdTV9jQB5.eszJ2B0a(sizeOsx7Pl0E, afGFIAAXYSYCVY), lx1jIO2Yc6s8, afGFIAAXYSYCVY);
        cWlPQz9u.eTQUrp = cWlPQz9u.pfHToxF(qChIE25g);
        Rect rectSgCXktTD = cWlPQz9u.sgCXktTD(sizeOsx7Pl0E, ftRxP0tpPjLCAo);
        Rect rectAsrpyB = cWlPQz9u.asrpyB(rectSgCXktTD, cWlPQz9u.eTQUrp);
        cWlPQz9u.mK94T = rectAsrpyB;
        Size sizeK1RnCK1W = cWlPQz9u.k1RnCK1W(sizeOsx7Pl0E, rectSgCXktTD, rectAsrpyB);
        if (cWlPQz9u.bYzRfh()) {
            cWlPQz9u.nyeBEo = true;
        }
        Rect rect = cWlPQz9u.mK94T;
        Rect rectZgyCN88q = zgyCN88q(rect, cWlPQz9u.eTQUrp, cWlPQz9u.sxIF4R1(qChIE25g, mY3jR, iDUI84, rect, sizeOsx7Pl0E, afGFIAAXYSYCVY), ftRxP0tpPjLCAo);
        cWlPQz9u.mK94T = rectZgyCN88q;
        cWlPQz9u.eImdmIyv = cWlPQz9u.nZaGFW(qChIE25g, mY3jR, iDUI84, rectZgyCN88q, sizeOsx7Pl0E, afGFIAAXYSYCVY);
        final boolean z10 = (qChIE25g.jAM6dcNA() && cWlPQz9u.eImdmIyv == null) ? false : true;
        final DfHk7 dfHk7K85yoboL = k85yoboL(qChIE25g, cWlPQz9u.eImdmIyv);
        nuw20tz.BcXKTU.eszJ2B0a("VideoCapture", "camera timebase = " + qChIE25g.osx7Pl0E().mK94T() + ", processing timebase = " + dfHk7K85yoboL);
        GAJbYy gAJbYyEszJ2B0a = gAJbYy.rjljd6i().osx7Pl0E(sizeK1RnCK1W).eLbhX59K(rangeJQ1un5PA).eszJ2B0a();
        wodoxfe.HicDZW.rjljd6i(cWlPQz9u.rtsRj == null);
        nhyo99.UjGBKKw ujGBKKw = new nhyo99.UjGBKKw(2, 34, gAJbYyEszJ2B0a, cWlPQz9u.eImdmIyv(), qChIE25g.jAM6dcNA(), cWlPQz9u.mK94T, cWlPQz9u.eTQUrp, cWlPQz9u.osx7Pl0E(), cWlPQz9u.kuaYnerb(qChIE25g));
        cWlPQz9u.rtsRj = ujGBKKw;
        ujGBKKw.ivfTYNl(runnable);
        if (cWlPQz9u.eImdmIyv != null) {
            seuo101j.XbU7b xbU7bZPJpxWz = seuo101j.XbU7b.zPJpxWz(cWlPQz9u.rtsRj);
            final nhyo99.UjGBKKw ujGBKKw2 = (nhyo99.UjGBKKw) cWlPQz9u.eImdmIyv.zPJpxWz(nhyo99.FsJiNjAN.AAnYcst.eLbhX59K(cWlPQz9u.rtsRj, Collections.singletonList(xbU7bZPJpxWz))).get(xbU7bZPJpxWz);
            Objects.requireNonNull(ujGBKKw2);
            cWlPQz9u = this;
            ujGBKKw2.ivfTYNl(new Runnable() { // from class: dyzrs.QChIE25g
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.elpzZmY(ujGBKKw2, qChIE25g, mY3jR, dfHk7K85yoboL, z10);
                }
            });
            cWlPQz9u.sMxPLer = ujGBKKw2.qLLw0g(qChIE25g);
            final BcXKTU bcXKTUYxejkub = cWlPQz9u.rtsRj.yxejkub();
            cWlPQz9u.jAM6dcNA = bcXKTUYxejkub;
            bcXKTUYxejkub.qLLw0g().yxejkub(new Runnable() { // from class: dyzrs.UvR31Td
                @Override // java.lang.Runnable
                public final void run() {
                    CWlPQz9u.supclA(this.njNibPNp, bcXKTUYxejkub);
                }
            }, dqrdahh.MY3jR.zDWsfFRp());
        } else {
            Wl27nX2 wl27nX2QLLw0g = cWlPQz9u.rtsRj.qLLw0g(qChIE25g);
            cWlPQz9u.sMxPLer = wl27nX2QLLw0g;
            cWlPQz9u.jAM6dcNA = wl27nX2QLLw0g.uYRSwDm();
        }
        mY3jR.pXVfQS().osx7Pl0E(cWlPQz9u.sMxPLer, dfHk7K85yoboL, z10);
        cWlPQz9u.ixFdeR();
        cWlPQz9u.jAM6dcNA.mTWLV(MediaCodec.class);
        EzDLb.AAnYcst aAnYcstJAM6dcNA = EzDLb.AAnYcst.jAM6dcNA(mY3jR, gAJbYy.osx7Pl0E());
        aAnYcstJAM6dcNA.eTQUrp(iDUI84);
        cWlPQz9u.aXYSYCVY(aAnYcstJAM6dcNA, gAJbYy);
        aAnYcstJAM6dcNA.wtGiK9b(mY3jR.rtsRj());
        EzDLb.RFQ3AA8 rfq3aa8 = cWlPQz9u.jdF33N;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY();
        }
        EzDLb.RFQ3AA8 rfq3aa9 = new EzDLb.RFQ3AA8(new EzDLb.LNd998w() { // from class: dyzrs.O0DWnU
            @Override // androidx.camera.core.impl.EzDLb.LNd998w
            public final void eszJ2B0a(EzDLb ezDLb, EzDLb.W7Cnq5 w7Cnq5) {
                this.eszJ2B0a.rxiMtKDl();
            }
        });
        cWlPQz9u.jdF33N = rfq3aa9;
        aAnYcstJAM6dcNA.n84TFkA9(rfq3aa9);
        if (gAJbYy.zDWsfFRp() != null) {
            aAnYcstJAM6dcNA.dUI84(gAJbYy.zDWsfFRp());
        }
        return aAnYcstJAM6dcNA;
    }

    public final List oZuW0(List list, U080F u080f) {
        List listZDWsfFRp = u080f.zDWsfFRp(list);
        nuw20tz.BcXKTU.eszJ2B0a("VideoCapture", "Found selectedQualities " + listZDWsfFRp + " by " + u080f);
        if (listZDWsfFRp.isEmpty()) {
            throw new IllegalArgumentException("Unable to find selected quality");
        }
        return listZDWsfFRp;
    }

    @Override // nuw20tz.Sk4GIh
    public void oqgjooY(Rect rect) {
        super.oqgjooY(rect);
        ixFdeR();
    }

    public final int pfHToxF(androidx.camera.core.impl.QChIE25g qChIE25g) {
        boolean zEgsKh = egsKh(qChIE25g);
        int iN84TFkA9 = n84TFkA9(qChIE25g, zEgsKh);
        if (!bYzRfh()) {
            return iN84TFkA9;
        }
        Wl27nX2.GU39Hcg gU39HcgAXYSYCVY = this.oyaOvpOs.aXYSYCVY();
        Objects.requireNonNull(gU39HcgAXYSYCVY);
        int iAXYSYCVY = gU39HcgAXYSYCVY.aXYSYCVY();
        if (zEgsKh != gU39HcgAXYSYCVY.osx7Pl0E()) {
            iAXYSYCVY = -iAXYSYCVY;
        }
        return irvr1b.RkdvoZ.bsO5Vo(iN84TFkA9 - iAXYSYCVY);
    }

    public final List pwNLHN6(nuw20tz.AfGFIA afGFIA, RNKsLmd rNKsLmd, int i10) {
        List listIvfTYNl = rNKsLmd.ivfTYNl(afGFIA);
        nuw20tz.BcXKTU.eszJ2B0a("VideoCapture", "supportedQualities = " + listIvfTYNl);
        if (listIvfTYNl.isEmpty() && i10 == 1) {
            throw new IllegalArgumentException("No supported quality on the device for high-speed capture.");
        }
        return listIvfTYNl;
    }

    public final void r1Qlf(androidx.camera.core.impl.UjGBKKw ujGBKKw, Ncz6mJ.AAnYcst aAnYcst) {
        Lx1jI lx1jICSo0B = cSo0B();
        U080F u080fIvfTYNl = lx1jICSo0B.zDWsfFRp().ivfTYNl();
        fe7pvu7u.MY3jR mY3jR = (fe7pvu7u.MY3jR) aAnYcst.ivfTYNl();
        if (mY3jR.ivfTYNl(PI2oT3rO.bsO5Vo)) {
            wodoxfe.HicDZW.aXYSYCVY(u080fIvfTYNl == Db8eU7XV.aXYSYCVY, "Custom ordered resolutions and QualitySelector can't both be set");
            return;
        }
        nuw20tz.AfGFIA afGFIAC1pvtY = mY3jR.c1pvtY();
        int iRD35B = rD35B(mY3jR);
        Range rangeXAepMXB = xAepMXB(mY3jR);
        RNKsLmd rNKsLmdTV9jQB5 = tV9jQB5(ujGBKKw, iRD35B);
        nuw20tz.BcXKTU.eszJ2B0a("VideoCapture", "Update custom order resolutions: requestedDynamicRange = " + afGFIAC1pvtY + ", sessionType = " + iRD35B + ", targetFrameRate = " + rangeXAepMXB);
        List listPwNLHN6 = pwNLHN6(afGFIAC1pvtY, rNKsLmdTV9jQB5, iRD35B);
        if (listPwNLHN6.isEmpty()) {
            nuw20tz.BcXKTU.q1ORKN("VideoCapture", "Can't find any supported quality on the device.");
        } else {
            yeAakhkZ(aAnYcst, rE2D9ww(ujGBKKw, lx1jICSo0B, afGFIAC1pvtY, rNKsLmdTV9jQB5, iRD35B, rangeXAepMXB, mY3jR.dhljW(), oZuW0(listPwNLHN6, u080fIvfTYNl)));
        }
    }

    public final int rD35B(fe7pvu7u.MY3jR mY3jR) {
        return mY3jR.q1ORKN(0);
    }

    public final LinkedHashMap rE2D9ww(androidx.camera.core.impl.UjGBKKw ujGBKKw, Lx1jI lx1jI, nuw20tz.AfGFIA afGFIA, RNKsLmd rNKsLmd, int i10, Range range, FtRxP0tp.MY3jR mY3jR, List list) {
        int iAXYSYCVY = lx1jI.zDWsfFRp().aXYSYCVY();
        Map mapOsx7Pl0E = U080F.osx7Pl0E(rNKsLmd, afGFIA);
        SFMiYa sFMiYa = new SFMiYa(h50zL1N(ujGBKKw, i10, range), mapOsx7Pl0E);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Bv3FS bv3FS = (Bv3FS) it2.next();
            linkedHashMap.put(bv3FS, sFMiYa.dUI84(bv3FS, iAXYSYCVY));
        }
        return jwHWK(mY3jR, lx1jI, afGFIA, rNKsLmd, linkedHashMap, mapOsx7Pl0E);
    }

    @Override // nuw20tz.Sk4GIh
    public void rrOpSI() {
        nuw20tz.BcXKTU.eszJ2B0a("VideoCapture", "VideoCapture#onStateDetached");
        wodoxfe.HicDZW.zPJpxWz(irvr1b.LksRT6.zDWsfFRp(), "VideoCapture can only be detached on the main thread.");
        if (this.wtGiK9b != null) {
            bJd1xA().dUI84().zDWsfFRp(this.wtGiK9b);
            this.wtGiK9b.aXYSYCVY();
            this.wtGiK9b = null;
        }
        nCkWf(B7egvu.MY3jR.INACTIVE);
        bJd1xA().eLbhX59K().zDWsfFRp(this.fk0tr);
        kh5243.N1vNRFSd n1vNRFSd = this.bsO5Vo;
        if (n1vNRFSd != null && n1vNRFSd.cancel(false)) {
            nuw20tz.BcXKTU.eszJ2B0a("VideoCapture", "VideoCapture is detached from the camera. Surface update cancelled.");
        }
        pv6OM();
    }

    public void rxiMtKDl() {
        if (rjljd6i() == null) {
            return;
        }
        pv6OM();
        EzDLb.AAnYcst aAnYcstOG3PNj = oG3PNj((fe7pvu7u.MY3jR) q1ORKN(), (GAJbYy) wodoxfe.HicDZW.dUI84(dUI84()));
        this.n84TFkA9 = aAnYcstOG3PNj;
        aB0u11(aAnYcstOG3PNj, this.oyaOvpOs, dUI84());
        dhljW(vtiwnr1.W7Cnq5.eszJ2B0a(new Object[]{this.n84TFkA9.mTWLV()}));
        myMyVU();
    }

    @Override // nuw20tz.Sk4GIh
    public Ncz6mJ sVizei(androidx.camera.core.impl.UjGBKKw ujGBKKw, Ncz6mJ.AAnYcst aAnYcst) {
        r1Qlf(ujGBKKw, aAnYcst);
        return aAnYcst.ivfTYNl();
    }

    public final Rect sgCXktTD(Size size, FtRxP0tp ftRxP0tp) {
        Rect rectGA0EO = gA0EO() != null ? gA0EO() : new Rect(0, 0, size.getWidth(), size.getHeight());
        return (ftRxP0tp == null || ftRxP0tp.aXYSYCVY(rectGA0EO.width(), rectGA0EO.height())) ? rectGA0EO : ax4dV(rectGA0EO, size, ftRxP0tp);
    }

    public final boolean sxIF4R1(androidx.camera.core.impl.QChIE25g qChIE25g, fe7pvu7u.MY3jR mY3jR, int i10, Rect rect, Size size, nuw20tz.AfGFIA afGFIA) {
        if (i10 == 1) {
            return false;
        }
        uYRSwDm();
        return fJF5ikJ(qChIE25g, mY3jR) || xtDvlagA(qChIE25g) || e0iijGfH(qChIE25g, afGFIA) || fDw2PHn(rect, size) || kuaYnerb(qChIE25g) || bYzRfh();
    }

    public final RNKsLmd tV9jQB5(nuw20tz.AXWzg4r aXWzg4r, int i10) {
        return bJd1xA().zDWsfFRp(aXWzg4r, i10);
    }

    public String toString() {
        return "VideoCapture:" + jAM6dcNA();
    }

    @Override // nuw20tz.Sk4GIh
    public Ncz6mJ uTIfLNK0(boolean z10, CkUmZ9 ckUmZ9) {
        N1vNRFSd n1vNRFSd = z3luKc;
        D4KLUvX d4KLUvXEszJ2B0a = ckUmZ9.eszJ2B0a(n1vNRFSd.eszJ2B0a().jNLC3lHE(), 1);
        if (z10) {
            d4KLUvXEszJ2B0a = D4KLUvX.kOOHmYh(d4KLUvXEszJ2B0a, n1vNRFSd.eszJ2B0a());
        }
        if (d4KLUvXEszJ2B0a == null) {
            return null;
        }
        return jdF33N(d4KLUvXEszJ2B0a).ivfTYNl();
    }

    public void wzitIAJ8(int i10) {
        if (akPTh9t(i10)) {
            ixFdeR();
        }
    }

    public final Range xAepMXB(fe7pvu7u.MY3jR mY3jR) {
        Range rangeFIz14cTt = mY3jR.fIz14cTt(GAJbYy.eszJ2B0a);
        Objects.requireNonNull(rangeFIz14cTt);
        return rangeFIz14cTt;
    }

    public final void yeAakhkZ(Ncz6mJ.AAnYcst aAnYcst, LinkedHashMap linkedHashMap) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = linkedHashMap.values().iterator();
        while (it2.hasNext()) {
            arrayList.addAll((List) it2.next());
        }
        nuw20tz.BcXKTU.eszJ2B0a("VideoCapture", "Set custom ordered resolutions = " + arrayList);
        aAnYcst.aXYSYCVY().f4bPf(PI2oT3rO.bsO5Vo, arrayList);
        this.gA0EO = linkedHashMap;
    }

    @Override // nuw20tz.Sk4GIh
    public GAJbYy yiLiUsMh(GAJbYy gAJbYy, GAJbYy gAJbYy2) {
        nuw20tz.BcXKTU.eszJ2B0a("VideoCapture", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + gAJbYy + ", secondaryStreamSpec " + gAJbYy2);
        List listEImdmIyv = ((fe7pvu7u.MY3jR) q1ORKN()).eImdmIyv(null);
        if (listEImdmIyv != null && !listEImdmIyv.contains(gAJbYy.osx7Pl0E())) {
            nuw20tz.BcXKTU.q1ORKN("VideoCapture", "suggested resolution " + gAJbYy.osx7Pl0E() + " is not in custom ordered resolutions " + listEImdmIyv);
        }
        return gAJbYy;
    }
}
