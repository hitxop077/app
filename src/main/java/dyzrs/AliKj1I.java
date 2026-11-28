package dyzrs;

import android.media.MediaMuxer;
import android.net.Uri;
import android.os.Build;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.DfHk7;
import androidx.camera.core.impl.IGWlX;
import androidx.camera.core.impl.LV4CzgpJ;
import androidx.camera.core.impl.Sk4GIh;
import androidx.camera.video.internal.compat.quirk.DeactivateEncoderSurfaceBeforeStopEncoderQuirk;
import androidx.camera.video.internal.compat.quirk.EncoderNotUsePersistentInputSurfaceQuirk;
import com.paytm.network.download.FileDownloaderDefaultValues;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.LongCompanionObject;
import nuw20tz.BcXKTU;
import nuw20tz.Wl27nX2;
import zp09c.D4KLUvX;
import zp09c.FtRxP0tp;
import zp09c.TPlO3;
import zp09c.VaiTyLF;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AliKj1I implements B7egvu {
    public static final Executor asrpyB;
    public static final uek85m.XbU7b.MY3jR ax4dV;
    public static final Db8eU7XV iQPti;
    public static int k1RnCK1W;
    public static final Exception pGHyP;
    public static long pIeOLUO0;
    public static final Lx1jI rCZ0V;
    public static final U080F yRhi0ouT;
    public static final zp09c.Bv3FS zgyCN88q;
    public int aNB31q;
    public final IGWlX aXYSYCVY;
    public B7egvu.MY3jR akPTh9t;
    public DrXCNOo9 baBvqf;
    public final List bsO5Vo;
    public zp09c.XbU7b bzHsCEa;
    public Integer c1pvtY;
    public N1vNRFSd ceTXybVl;
    public long cn2fu;
    public Uri d3penA;
    public final zp09c.Bv3FS dUI84;
    public DrXCNOo9 dhljW;
    public Wl27nX2 eImdmIyv;
    public final Executor eLbhX59K;
    public Surface eTQUrp;
    public TPlO3 egsKh;
    public final IGWlX eszJ2B0a;
    public long f4bPf;
    public long fIz14cTt;
    public TPlO3 fk0tr;
    public zp09c.HicDZW gA0EO;
    public Throwable gOqrBax;
    public GU39Hcg gbFHS2;
    public long hOK23P5;
    public boolean htsFy;
    public final Executor ivfTYNl;
    public boolean jAM6dcNA;
    public final jo3h9.RFQ3AA8 jNLC3lHE;
    public final IGWlX jdF33N;
    public Throwable kOOHmYh;
    public long m7KrVcu;
    public DfHk7 mK94T;
    public int mTWLV;
    public long myMyVU;
    public uek85m.GU39Hcg n84TFkA9;
    public Surface nyeBEo;
    public boolean oFBLnx7;
    public final uek85m.XbU7b.MY3jR oZ7qYn;
    public ScheduledFuture oqgjooY;
    public final zp09c.Bv3FS osx7Pl0E;
    public Wl27nX2.GU39Hcg oyaOvpOs;
    public D4KLUvX pXVfQS;
    public final long q1ORKN;
    public boolean qCP0O;
    public final int qLLw0g;
    public long rJCQt16;
    public final Object rjljd6i = new Object();
    public long rrOpSI;
    public Wl27nX2.GU39Hcg rtsRj;
    public Integer sMxPLer;
    public long sVizei;
    public long sgXstV;
    public uek85m.XbU7b supclA;
    public final IGWlX uTIfLNK0;
    public HicDZW uYRSwDm;
    public boolean wZvYQ;
    public MediaMuxer wtGiK9b;
    public long ydGaB1bU;
    public int yiLiUsMh;
    public HicDZW yxejkub;
    public zp09c.HicDZW z3luKc;
    public final Executor zDWsfFRp;
    public final boolean zPJpxWz;
    public double zlPyDfl;
    public static final Set e13FQ6 = Collections.unmodifiableSet(EnumSet.of(HicDZW.PENDING_RECORDING, HicDZW.PENDING_PAUSED));
    public static final Set ajI4U = Collections.unmodifiableSet(EnumSet.of(HicDZW.CONFIGURING, HicDZW.IDLING, HicDZW.RESETTING, HicDZW.STOPPING, HicDZW.ERROR));

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class GU39Hcg {
        public final DfHk7 aXYSYCVY;
        public final int eLbhX59K;
        public final Wl27nX2 eszJ2B0a;
        public boolean zDWsfFRp = false;
        public int ivfTYNl = 0;
        public ScheduledFuture osx7Pl0E = null;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements z4yzqcs.RFQ3AA8 {
            public final /* synthetic */ DrXCNOo9 eszJ2B0a;

            public MY3jR(DrXCNOo9 drXCNOo9) {
                this.eszJ2B0a = drXCNOo9;
            }

            public static /* synthetic */ void eszJ2B0a(MY3jR mY3jR) {
                if (GU39Hcg.this.zDWsfFRp) {
                    return;
                }
                BcXKTU.eszJ2B0a("Recorder", "Retry setupVideo #" + GU39Hcg.this.ivfTYNl);
                GU39Hcg gU39Hcg = GU39Hcg.this;
                gU39Hcg.qLLw0g(gU39Hcg.eszJ2B0a, GU39Hcg.this.aXYSYCVY);
            }

            @Override // z4yzqcs.RFQ3AA8
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public void onSuccess(zp09c.HicDZW hicDZW) {
                BcXKTU.eszJ2B0a("Recorder", "VideoEncoder is created. " + hicDZW);
                if (hicDZW == null) {
                    return;
                }
                wodoxfe.HicDZW.rjljd6i(AliKj1I.this.dhljW == this.eszJ2B0a);
                wodoxfe.HicDZW.rjljd6i(AliKj1I.this.gA0EO == null);
                AliKj1I.this.rrOpSI(this.eszJ2B0a);
                AliKj1I.this.sgXstV();
            }

            @Override // z4yzqcs.RFQ3AA8
            public void onFailure(Throwable th2) {
                BcXKTU.uTIfLNK0("Recorder", "VideoEncoder Setup error: " + th2, th2);
                if (GU39Hcg.this.ivfTYNl >= GU39Hcg.this.eLbhX59K) {
                    AliKj1I.this.ydGaB1bU(th2);
                    return;
                }
                GU39Hcg.dUI84(GU39Hcg.this);
                GU39Hcg.this.osx7Pl0E = AliKj1I.kOOHmYh(new Runnable() { // from class: dyzrs.EY5bX
                    @Override // java.lang.Runnable
                    public final void run() {
                        AliKj1I.GU39Hcg.MY3jR.eszJ2B0a(this.njNibPNp);
                    }
                }, AliKj1I.this.ivfTYNl, AliKj1I.pIeOLUO0, TimeUnit.MILLISECONDS);
            }
        }

        public GU39Hcg(Wl27nX2 wl27nX2, DfHk7 dfHk7, boolean z10, int i10) {
            this.eszJ2B0a = wl27nX2;
            this.aXYSYCVY = dfHk7;
            AliKj1I.this.qCP0O = z10;
            this.eLbhX59K = i10;
        }

        public static /* synthetic */ int dUI84(GU39Hcg gU39Hcg) {
            int i10 = gU39Hcg.ivfTYNl;
            gU39Hcg.ivfTYNl = i10 + 1;
            return i10;
        }

        public static /* synthetic */ void eszJ2B0a(GU39Hcg gU39Hcg, Wl27nX2 wl27nX2, DfHk7 dfHk7) {
            gU39Hcg.getClass();
            if (wl27nX2.bsO5Vo() || (AliKj1I.this.dhljW.uYRSwDm(wl27nX2) && !AliKj1I.this.d3penA())) {
                BcXKTU.q1ORKN("Recorder", "Ignore the SurfaceRequest " + wl27nX2 + " isServiced: " + wl27nX2.bsO5Vo() + " VideoEncoderSession: " + AliKj1I.this.dhljW + " has been configured with a persistent in-progress recording.");
                return;
            }
            zp09c.Bv3FS bv3FS = AliKj1I.this.osx7Pl0E;
            AliKj1I aliKj1I = AliKj1I.this;
            DrXCNOo9 drXCNOo9 = new DrXCNOo9(bv3FS, aliKj1I.ivfTYNl, aliKj1I.zDWsfFRp);
            AliKj1I aliKj1I2 = AliKj1I.this;
            Lx1jI lx1jI = (Lx1jI) aliKj1I2.fk0tr(aliKj1I2.jdF33N);
            nuw20tz.AfGFIA afGFIAYxejkub = wl27nX2.yxejkub();
            D4KLUvX d4KLUvXDUI84 = ev8eggfg.LNd998w.dUI84(ev8eggfg.LNd998w.zDWsfFRp(ev8eggfg.LNd998w.ivfTYNl(lx1jI, afGFIAYxejkub, AliKj1I.this.n84TFkA9), dfHk7, lx1jI.zDWsfFRp(), wl27nX2.rJCQt16(), afGFIAYxejkub, wl27nX2.mTWLV()), AliKj1I.this.qCP0O);
            AliKj1I.this.pXVfQS = d4KLUvXDUI84;
            kh5243.N1vNRFSd n1vNRFSdRjljd6i = drXCNOo9.rjljd6i(wl27nX2, d4KLUvXDUI84);
            AliKj1I.this.dhljW = drXCNOo9;
            z4yzqcs.SFMiYa.zPJpxWz(n1vNRFSdRjljd6i, gU39Hcg.new MY3jR(drXCNOo9), AliKj1I.this.ivfTYNl);
        }

        public void q1ORKN() {
            qLLw0g(this.eszJ2B0a, this.aXYSYCVY);
        }

        public final void qLLw0g(final Wl27nX2 wl27nX2, final DfHk7 dfHk7) {
            AliKj1I.this.jNLC3lHE().yxejkub(new Runnable() { // from class: dyzrs.ZKBAd
                @Override // java.lang.Runnable
                public final void run() {
                    AliKj1I.GU39Hcg.eszJ2B0a(this.njNibPNp, wl27nX2, dfHk7);
                }
            }, AliKj1I.this.ivfTYNl);
        }

        public void zPJpxWz() {
            if (this.zDWsfFRp) {
                return;
            }
            this.zDWsfFRp = true;
            ScheduledFuture scheduledFuture = this.osx7Pl0E;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                this.osx7Pl0E = null;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum HicDZW {
        CONFIGURING,
        PENDING_RECORDING,
        PENDING_PAUSED,
        IDLING,
        RECORDING,
        PAUSED,
        STOPPING,
        RESETTING,
        ERROR
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class LNd998w implements z4yzqcs.RFQ3AA8 {
        public LNd998w() {
        }

        @Override // z4yzqcs.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List list) {
            BcXKTU.eszJ2B0a("Recorder", "Encodings end successfully.");
            AliKj1I aliKj1I = AliKj1I.this;
            aliKj1I.jdF33N(aliKj1I.yiLiUsMh, aliKj1I.gOqrBax);
        }

        @Override // z4yzqcs.RFQ3AA8
        public void onFailure(Throwable th2) {
            AliKj1I.this.getClass();
            wodoxfe.HicDZW.zPJpxWz(false, "In-progress recording shouldn't be null");
            AliKj1I.this.getClass();
            throw null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class MY3jR implements z4yzqcs.RFQ3AA8 {
        public final /* synthetic */ DrXCNOo9 eszJ2B0a;

        public MY3jR(DrXCNOo9 drXCNOo9) {
            this.eszJ2B0a = drXCNOo9;
        }

        @Override // z4yzqcs.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(zp09c.HicDZW hicDZW) {
            zp09c.HicDZW hicDZW2;
            BcXKTU.eszJ2B0a("Recorder", "VideoEncoder can be released: " + hicDZW);
            if (hicDZW == null) {
                return;
            }
            ScheduledFuture scheduledFuture = AliKj1I.this.oqgjooY;
            if (scheduledFuture != null && scheduledFuture.cancel(false) && (hicDZW2 = AliKj1I.this.gA0EO) != null && hicDZW2 == hicDZW) {
                AliKj1I.myMyVU(hicDZW2);
            }
            AliKj1I aliKj1I = AliKj1I.this;
            aliKj1I.baBvqf = this.eszJ2B0a;
            aliKj1I.akPTh9t(null);
            AliKj1I aliKj1I2 = AliKj1I.this;
            aliKj1I2.hOK23P5(4, null, aliKj1I2.d3penA());
        }

        @Override // z4yzqcs.RFQ3AA8
        public void onFailure(Throwable th2) {
            BcXKTU.eszJ2B0a("Recorder", "Error in ReadyToReleaseFuture: " + th2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum N1vNRFSd {
        INITIALIZING,
        IDLING,
        DISABLED,
        ENABLED,
        ERROR_ENCODER,
        ERROR_SOURCE
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class RFQ3AA8 {
        public final /* synthetic */ wodoxfe.MY3jR eszJ2B0a;

        public RFQ3AA8(wodoxfe.MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static abstract class W7Cnq5 implements AutoCloseable {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b {
        public long dUI84;
        public final Lx1jI.MY3jR eszJ2B0a;
        public zp09c.Bv3FS ivfTYNl;
        public uek85m.XbU7b.MY3jR osx7Pl0E;
        public zp09c.Bv3FS zDWsfFRp;
        public int aXYSYCVY = 0;
        public Executor eLbhX59K = null;

        public XbU7b() {
            zp09c.Bv3FS bv3FS = AliKj1I.zgyCN88q;
            this.zDWsfFRp = bv3FS;
            this.ivfTYNl = bv3FS;
            this.osx7Pl0E = AliKj1I.ax4dV;
            this.dUI84 = -1L;
            this.eszJ2B0a = Lx1jI.eszJ2B0a();
        }

        public AliKj1I eLbhX59K() {
            return new AliKj1I(this.eLbhX59K, this.eszJ2B0a.eszJ2B0a(), this.aXYSYCVY, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84);
        }

        public XbU7b ivfTYNl(final U080F u080f) {
            wodoxfe.HicDZW.oZ7qYn(u080f, "The specified quality selector can't be null.");
            this.eszJ2B0a.aXYSYCVY(new wodoxfe.MY3jR() { // from class: dyzrs.GMtmhHQ
                @Override // wodoxfe.MY3jR
                public final void accept(Object obj) {
                    ((Db8eU7XV.MY3jR) obj).ivfTYNl(u080f);
                }
            });
            return this;
        }

        public XbU7b zDWsfFRp(final int i10) {
            this.eszJ2B0a.aXYSYCVY(new wodoxfe.MY3jR() { // from class: dyzrs.ItX6BnZf
                @Override // wodoxfe.MY3jR
                public final void accept(Object obj) {
                    ((Db8eU7XV.MY3jR) obj).aXYSYCVY(i10);
                }
            });
            return this;
        }
    }

    static {
        U080F u080f = Db8eU7XV.aXYSYCVY;
        yRhi0ouT = u080f;
        Db8eU7XV db8eU7XVEszJ2B0a = Db8eU7XV.eszJ2B0a().ivfTYNl(u080f).aXYSYCVY(-1).eszJ2B0a();
        iQPti = db8eU7XVEszJ2B0a;
        rCZ0V = Lx1jI.eszJ2B0a().ivfTYNl(-1).osx7Pl0E(db8eU7XVEszJ2B0a).eszJ2B0a();
        pGHyP = new RuntimeException("The video frame producer became inactive before any data was received.");
        zgyCN88q = new zp09c.Bv3FS() { // from class: dyzrs.Jg4Z0Io9
            @Override // zp09c.Bv3FS
            public final zp09c.HicDZW eszJ2B0a(Executor executor, zp09c.Lx1jI lx1jI, int i10) {
                return new zp09c.ZKBAd(executor, lx1jI, i10);
            }
        };
        ax4dV = new uek85m.XbU7b.MY3jR() { // from class: dyzrs.XR9Xco
        };
        asrpyB = dqrdahh.MY3jR.osx7Pl0E(dqrdahh.MY3jR.eLbhX59K());
        k1RnCK1W = 3;
        pIeOLUO0 = 1000L;
    }

    public AliKj1I(Executor executor, Lx1jI lx1jI, int i10, zp09c.Bv3FS bv3FS, zp09c.Bv3FS bv3FS2, uek85m.XbU7b.MY3jR mY3jR, long j10) {
        this.zPJpxWz = pfa7axje.RFQ3AA8.aXYSYCVY(EncoderNotUsePersistentInputSurfaceQuirk.class) != null;
        this.uTIfLNK0 = IGWlX.oZ7qYn(null);
        this.uYRSwDm = HicDZW.CONFIGURING;
        this.yxejkub = null;
        this.mTWLV = 0;
        this.rJCQt16 = 0L;
        this.jAM6dcNA = false;
        this.rtsRj = null;
        this.oyaOvpOs = null;
        this.n84TFkA9 = null;
        this.bsO5Vo = new ArrayList();
        this.sMxPLer = null;
        this.c1pvtY = null;
        this.eTQUrp = null;
        this.nyeBEo = null;
        this.wtGiK9b = null;
        this.gA0EO = null;
        this.fk0tr = null;
        this.z3luKc = null;
        this.egsKh = null;
        this.ceTXybVl = N1vNRFSd.INITIALIZING;
        this.d3penA = Uri.EMPTY;
        this.f4bPf = 0L;
        this.myMyVU = 0L;
        this.sgXstV = 0L;
        this.ydGaB1bU = LongCompanionObject.MAX_VALUE;
        this.aNB31q = 0;
        this.fIz14cTt = LongCompanionObject.MAX_VALUE;
        this.sVizei = LongCompanionObject.MAX_VALUE;
        this.m7KrVcu = LongCompanionObject.MAX_VALUE;
        this.rrOpSI = 0L;
        this.hOK23P5 = 0L;
        this.yiLiUsMh = 1;
        this.gOqrBax = null;
        this.bzHsCEa = null;
        this.jNLC3lHE = new jo3h9.MY3jR(60);
        this.kOOHmYh = null;
        this.wZvYQ = false;
        this.akPTh9t = B7egvu.MY3jR.INACTIVE;
        this.oqgjooY = null;
        this.htsFy = false;
        this.pXVfQS = null;
        this.baBvqf = null;
        this.zlPyDfl = 0.0d;
        this.oFBLnx7 = false;
        this.gbFHS2 = null;
        this.supclA = null;
        this.cn2fu = LongCompanionObject.MAX_VALUE;
        this.qCP0O = false;
        this.eLbhX59K = executor;
        executor = executor == null ? dqrdahh.MY3jR.eLbhX59K() : executor;
        this.zDWsfFRp = executor;
        Executor executorOsx7Pl0E = dqrdahh.MY3jR.osx7Pl0E(executor);
        this.ivfTYNl = executorOsx7Pl0E;
        this.jdF33N = IGWlX.oZ7qYn(nyeBEo(lx1jI));
        this.qLLw0g = i10;
        this.eszJ2B0a = IGWlX.oZ7qYn(AfGFIA.zDWsfFRp(this.mTWLV, egsKh(this.uYRSwDm)));
        this.aXYSYCVY = IGWlX.oZ7qYn(Boolean.FALSE);
        this.osx7Pl0E = bv3FS;
        this.dUI84 = bv3FS2;
        this.oZ7qYn = mY3jR;
        this.dhljW = new DrXCNOo9(bv3FS, executorOsx7Pl0E, executor);
        j10 = j10 == -1 ? FileDownloaderDefaultValues.FILE_DOWNLOAD_FOLDER_SIZE : j10;
        this.q1ORKN = j10;
        BcXKTU.eszJ2B0a("Recorder", "mRequiredFreeStorageBytes = " + xaz9o.LNd998w.eszJ2B0a(j10));
    }

    public static int baBvqf(uek85m.GU39Hcg gU39Hcg, int i10) {
        if (gU39Hcg != null) {
            int iAXYSYCVY = gU39Hcg.aXYSYCVY();
            if (iAXYSYCVY == 1) {
                return Build.VERSION.SDK_INT < 26 ? 0 : 2;
            }
            if (iAXYSYCVY == 2) {
                return 0;
            }
            if (iAXYSYCVY == 9) {
                return 1;
            }
        }
        return i10;
    }

    public static ScheduledFuture kOOHmYh(final Runnable runnable, final Executor executor, long j10, TimeUnit timeUnit) {
        return dqrdahh.MY3jR.zDWsfFRp().schedule(new Runnable() { // from class: dyzrs.PGzD6265
            @Override // java.lang.Runnable
            public final void run() {
                executor.execute(runnable);
            }
        }, j10, timeUnit);
    }

    public static void myMyVU(zp09c.HicDZW hicDZW) {
        if (hicDZW instanceof zp09c.ZKBAd) {
            ((zp09c.ZKBAd) hicDZW).oqgjooY();
        }
    }

    public static /* synthetic */ void oZ7qYn(zp09c.HicDZW hicDZW) {
        BcXKTU.eszJ2B0a("Recorder", "The source didn't become non-streaming before timeout. Waited 1000ms");
        if (pfa7axje.RFQ3AA8.aXYSYCVY(DeactivateEncoderSurfaceBeforeStopEncoderQuirk.class) != null) {
            myMyVU(hicDZW);
        }
    }

    public static /* synthetic */ void rjljd6i(AliKj1I aliKj1I, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR, Throwable th2) {
        if (aliKj1I.kOOHmYh == null) {
            if (th2 instanceof zp09c.N1vNRFSd) {
                aliKj1I.wZvYQ(N1vNRFSd.ERROR_ENCODER);
            } else {
                aliKj1I.wZvYQ(N1vNRFSd.ERROR_SOURCE);
            }
            aliKj1I.kOOHmYh = th2;
            aliKj1I.gbFHS2(true);
            mY3jR.eLbhX59K(null);
        }
    }

    public static /* synthetic */ Object uYRSwDm(AliKj1I aliKj1I, W7Cnq5 w7Cnq5, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        aliKj1I.gA0EO.aXYSYCVY(aliKj1I.new AAnYcst(mY3jR, w7Cnq5), aliKj1I.ivfTYNl);
        return "videoEncodingFuture";
    }

    public static /* synthetic */ Object yxejkub(final AliKj1I aliKj1I, W7Cnq5 w7Cnq5, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        aliKj1I.getClass();
        aliKj1I.new RFQ3AA8(new wodoxfe.MY3jR() { // from class: dyzrs.VI3TfJlk
            @Override // wodoxfe.MY3jR
            public final void accept(Object obj) {
                AliKj1I.rjljd6i(this.eszJ2B0a, mY3jR, (Throwable) obj);
            }
        });
        throw null;
    }

    public static RNKsLmd z3luKc(int i10, nuw20tz.AXWzg4r aXWzg4r, int i11) {
        return new Qq2TyU2J(i11, (androidx.camera.core.impl.UjGBKKw) aXWzg4r, i10, VaiTyLF.zDWsfFRp);
    }

    public void aNB31q(W7Cnq5 w7Cnq5, int i10, Throwable th2) throws Throwable {
        Throwable th3;
        synchronized (this.rjljd6i) {
            try {
                try {
                    boolean z10 = false;
                    switch (this.uYRSwDm) {
                        case CONFIGURING:
                        case IDLING:
                        case ERROR:
                            throw new AssertionError("In-progress recording error occurred while in unexpected state: " + this.uYRSwDm);
                        case RECORDING:
                        case PAUSED:
                            try {
                                oqgjooY(HicDZW.STOPPING);
                                z10 = true;
                                break;
                            } catch (Throwable th4) {
                                th3 = th4;
                                throw th3;
                            }
                        case PENDING_RECORDING:
                        case PENDING_PAUSED:
                        case STOPPING:
                        case RESETTING:
                        default:
                            if (z10) {
                                pXVfQS(w7Cnq5, -1L, i10, th2);
                                return;
                            }
                            return;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    th3 = th;
                    throw th3;
                }
            } catch (Throwable th6) {
                th = th6;
                th3 = th;
                throw th3;
            }
        }
    }

    @Override // dyzrs.B7egvu
    public Sk4GIh aXYSYCVY() {
        return this.jdF33N;
    }

    public void akPTh9t(Surface surface) {
        int iHashCode;
        if (this.eTQUrp == surface) {
            return;
        }
        this.eTQUrp = surface;
        synchronized (this.rjljd6i) {
            if (surface != null) {
                try {
                    iHashCode = surface.hashCode();
                } catch (Throwable th2) {
                    throw th2;
                }
            } else {
                iHashCode = 0;
            }
            htsFy(iHashCode);
        }
    }

    public final void bzHsCEa() {
        if (e13FQ6.contains(this.uYRSwDm)) {
            oqgjooY(this.yxejkub);
            return;
        }
        throw new AssertionError("Cannot restore non-pending state when in state " + this.uYRSwDm);
    }

    public boolean ceTXybVl() {
        return this.ceTXybVl == N1vNRFSd.ENABLED;
    }

    public void cn2fu(zp09c.XbU7b xbU7b, W7Cnq5 w7Cnq5) throws Throwable {
        if (this.c1pvtY == null) {
            throw new AssertionError("Video data comes before the track is added to MediaMuxer.");
        }
        long size = this.f4bPf + xbU7b.size();
        long j10 = this.rrOpSI;
        long nanos = 0;
        if (j10 != 0 && size > j10) {
            BcXKTU.eszJ2B0a("Recorder", String.format("Reach file size limit %d > %d", Long.valueOf(size), Long.valueOf(this.rrOpSI)));
            aNB31q(w7Cnq5, 2, null);
            return;
        }
        long jRCZ0V = xbU7b.rCZ0V();
        long j11 = this.ydGaB1bU;
        if (j11 == LongCompanionObject.MAX_VALUE) {
            this.ydGaB1bU = jRCZ0V;
            BcXKTU.eszJ2B0a("Recorder", String.format("First video time: %d (%s)", Long.valueOf(jRCZ0V), uek85m.LNd998w.osx7Pl0E(this.ydGaB1bU)));
        } else {
            TimeUnit timeUnit = TimeUnit.MICROSECONDS;
            nanos = timeUnit.toNanos(jRCZ0V - Math.min(j11, this.fIz14cTt));
            wodoxfe.HicDZW.zPJpxWz(this.sVizei != LongCompanionObject.MAX_VALUE, "There should be a previous data for adjusting the duration.");
            long nanos2 = timeUnit.toNanos(jRCZ0V - this.sVizei) + nanos;
            long j12 = this.hOK23P5;
            if (j12 != 0 && nanos2 > j12) {
                BcXKTU.eszJ2B0a("Recorder", String.format("Video data reaches duration limit %d > %d", Long.valueOf(nanos2), Long.valueOf(this.hOK23P5)));
                aNB31q(w7Cnq5, 9, null);
                return;
            }
        }
        try {
            this.wtGiK9b.writeSampleData(this.c1pvtY.intValue(), xbU7b.fxjjp3L(), xbU7b.oqgjooY());
            this.f4bPf = size;
            this.sgXstV = nanos;
            this.sVizei = jRCZ0V;
            gbFHS2(xbU7b.pXVfQS());
            if (size > this.cn2fu) {
                long jEszJ2B0a = ((uek85m.XbU7b) wodoxfe.HicDZW.dUI84(this.supclA)).eszJ2B0a();
                BcXKTU.eszJ2B0a("Recorder", "availableBytes = " + xaz9o.LNd998w.eszJ2B0a(jEszJ2B0a));
                long j13 = this.q1ORKN;
                if (jEszJ2B0a < j13) {
                    aNB31q(w7Cnq5, 3, new IOException(String.format("Insufficient storage space. The available storage (%d bytes) is below the required threshold of %d bytes.", Long.valueOf(jEszJ2B0a), Long.valueOf(this.q1ORKN))));
                } else {
                    this.cn2fu = jEszJ2B0a - j13;
                }
            }
        } catch (IllegalStateException e10) {
            aNB31q(w7Cnq5, ((uek85m.XbU7b) wodoxfe.HicDZW.dUI84(this.supclA)).eszJ2B0a() < this.q1ORKN ? 3 : 1, e10);
        }
    }

    public boolean d3penA() {
        return false;
    }

    @Override // dyzrs.B7egvu
    public Sk4GIh dUI84() {
        return this.aXYSYCVY;
    }

    public void dhljW(W7Cnq5 w7Cnq5) {
        if (this.wtGiK9b != null) {
            throw new AssertionError("Unable to set up media muxer when one already exists.");
        }
        if (ceTXybVl() && this.jNLC3lHE.isEmpty()) {
            throw new AssertionError("Audio is enabled but no audio sample is ready. Cannot start media muxer.");
        }
        zp09c.XbU7b xbU7b = this.bzHsCEa;
        if (xbU7b == null) {
            throw new AssertionError("Media muxer cannot be started without an encoded video frame.");
        }
        try {
            this.bzHsCEa = null;
            List listGA0EO = gA0EO(xbU7b.rCZ0V());
            long size = xbU7b.size();
            Iterator it2 = listGA0EO.iterator();
            while (it2.hasNext()) {
                size += ((zp09c.XbU7b) it2.next()).size();
            }
            long j10 = this.rrOpSI;
            if (j10 != 0 && size > j10) {
                BcXKTU.eszJ2B0a("Recorder", String.format("Initial data exceeds file size limit %d > %d", Long.valueOf(size), Long.valueOf(this.rrOpSI)));
                aNB31q(w7Cnq5, 2, null);
                xbU7b.close();
                return;
            }
            try {
                Lx1jI lx1jI = (Lx1jI) fk0tr(this.jdF33N);
                if (lx1jI.eLbhX59K() == -1) {
                    baBvqf(this.n84TFkA9, Lx1jI.ivfTYNl(rCZ0V.eLbhX59K()));
                } else {
                    Lx1jI.ivfTYNl(lx1jI.eLbhX59K());
                }
                new wodoxfe.MY3jR() { // from class: dyzrs.AXWzg4r
                    @Override // wodoxfe.MY3jR
                    public final void accept(Object obj) {
                        this.eszJ2B0a.d3penA = (Uri) obj;
                    }
                };
                throw null;
            } catch (IOException e10) {
                aNB31q(w7Cnq5, xaz9o.LNd998w.aXYSYCVY(e10) ? 3 : 5, e10);
                xbU7b.close();
            }
        } catch (Throwable th2) {
            if (xbU7b != null) {
                try {
                    xbU7b.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    @Override // dyzrs.B7egvu
    public Sk4GIh eLbhX59K() {
        return this.eszJ2B0a;
    }

    public final void eTQUrp() {
        while (!this.jNLC3lHE.isEmpty()) {
            this.jNLC3lHE.eszJ2B0a();
        }
    }

    public final AfGFIA.MY3jR egsKh(HicDZW hicDZW) {
        return (hicDZW == HicDZW.RECORDING || (hicDZW == HicDZW.STOPPING && ((DeactivateEncoderSurfaceBeforeStopEncoderQuirk) pfa7axje.RFQ3AA8.aXYSYCVY(DeactivateEncoderSurfaceBeforeStopEncoderQuirk.class)) == null)) ? AfGFIA.MY3jR.ACTIVE : AfGFIA.MY3jR.INACTIVE;
    }

    @Override // dyzrs.B7egvu
    public void eszJ2B0a(Wl27nX2 wl27nX2) {
        osx7Pl0E(wl27nX2, DfHk7.UPTIME, false);
    }

    public final W7Cnq5 f4bPf(HicDZW hicDZW) {
        if (hicDZW == HicDZW.PENDING_PAUSED || hicDZW == HicDZW.PENDING_RECORDING) {
            throw new AssertionError("Pending recording should exist when in a PENDING state.");
        }
        throw new AssertionError("makePendingRecordingActiveLocked() can only be called from a pending state.");
    }

    public final void fIz14cTt() {
        boolean z10;
        Wl27nX2 wl27nX2;
        synchronized (this.rjljd6i) {
            try {
                switch (this.uYRSwDm.ordinal()) {
                    case 1:
                    case 2:
                        supclA(HicDZW.CONFIGURING);
                        z10 = true;
                        break;
                    case 4:
                    case 5:
                    case 8:
                        if (d3penA()) {
                            z10 = false;
                            break;
                        }
                    case 3:
                    case 6:
                    case 7:
                        oqgjooY(HicDZW.CONFIGURING);
                        z10 = true;
                        break;
                    default:
                        z10 = true;
                        break;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.htsFy = false;
        if (!z10 || (wl27nX2 = this.eImdmIyv) == null || wl27nX2.bsO5Vo()) {
            return;
        }
        wtGiK9b(this.eImdmIyv, this.mK94T, false);
    }

    public Object fk0tr(LV4CzgpJ lV4CzgpJ) {
        try {
            return lV4CzgpJ.aXYSYCVY().get();
        } catch (InterruptedException | ExecutionException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public final List gA0EO(long j10) {
        ArrayList arrayList = new ArrayList();
        while (!this.jNLC3lHE.isEmpty()) {
            zp09c.XbU7b xbU7b = (zp09c.XbU7b) this.jNLC3lHE.eszJ2B0a();
            if (xbU7b.rCZ0V() >= j10) {
                arrayList.add(xbU7b);
            }
        }
        return arrayList;
    }

    public final void gOqrBax() {
        if (this.gA0EO != null) {
            BcXKTU.eszJ2B0a("Recorder", "Releasing video encoder.");
            zlPyDfl();
        }
        fIz14cTt();
    }

    public void hOK23P5(int i10, Throwable th2, boolean z10) {
        boolean z11;
        boolean z12;
        synchronized (this.rjljd6i) {
            try {
                z11 = true;
                z12 = false;
                switch (this.uYRSwDm) {
                    case CONFIGURING:
                    case IDLING:
                    case ERROR:
                        break;
                    case PENDING_RECORDING:
                    case PENDING_PAUSED:
                        supclA(HicDZW.RESETTING);
                        break;
                    case RECORDING:
                    case PAUSED:
                        wodoxfe.HicDZW.zPJpxWz(false, "In-progress recording shouldn't be null when in state " + this.uYRSwDm);
                        if (!d3penA()) {
                            oqgjooY(HicDZW.RESETTING);
                            z12 = true;
                            z11 = false;
                        }
                        break;
                    case STOPPING:
                        oqgjooY(HicDZW.RESETTING);
                        z11 = false;
                        break;
                    case RESETTING:
                    default:
                        z11 = false;
                        break;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (!z11) {
            if (z12) {
                pXVfQS(null, -1L, i10, th2);
            }
        } else if (z10) {
            gOqrBax();
        } else {
            yiLiUsMh();
        }
    }

    public final void htsFy(int i10) {
        if (this.mTWLV == i10) {
            return;
        }
        BcXKTU.eszJ2B0a("Recorder", "Transitioning streamId: " + this.mTWLV + " --> " + i10);
        this.mTWLV = i10;
        this.eszJ2B0a.dUI84(AfGFIA.ivfTYNl(i10, egsKh(this.uYRSwDm), this.rtsRj));
    }

    @Override // dyzrs.B7egvu
    public void ivfTYNl(final B7egvu.MY3jR mY3jR) {
        this.ivfTYNl.execute(new Runnable() { // from class: dyzrs.H8UuVVi
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.sVizei(mY3jR);
            }
        });
    }

    public final kh5243.N1vNRFSd jNLC3lHE() {
        BcXKTU.eszJ2B0a("Recorder", "Try to safely release video encoder: " + this.gA0EO);
        return this.dhljW.rJCQt16();
    }

    public void jdF33N(int i10, Throwable th2) {
        throw new AssertionError("Attempted to finalize in-progress recording, but no recording is in progress.");
    }

    public final void m7KrVcu(Wl27nX2 wl27nX2, DfHk7 dfHk7, boolean z10) {
        Wl27nX2 wl27nX3 = this.eImdmIyv;
        if (wl27nX3 != null && !wl27nX3.bsO5Vo()) {
            this.eImdmIyv.mK94T();
        }
        this.qCP0O = z10;
        this.eImdmIyv = wl27nX2;
        this.mK94T = dfHk7;
        wtGiK9b(wl27nX2, dfHk7, true);
    }

    public final Lx1jI nyeBEo(Lx1jI lx1jI) {
        Lx1jI.MY3jR mY3jRDUI84 = lx1jI.dUI84();
        if (lx1jI.zDWsfFRp().aXYSYCVY() == -1) {
            mY3jRDUI84.aXYSYCVY(new wodoxfe.MY3jR() { // from class: dyzrs.JmXmcSi
                @Override // wodoxfe.MY3jR
                public final void accept(Object obj) {
                    ((Db8eU7XV.MY3jR) obj).aXYSYCVY(AliKj1I.iQPti.aXYSYCVY());
                }
            });
        }
        return mY3jRDUI84.eszJ2B0a();
    }

    public final void oFBLnx7(final W7Cnq5 w7Cnq5, boolean z10) {
        if (!this.bsO5Vo.isEmpty()) {
            kh5243.N1vNRFSd n1vNRFSdQLLw0g = z4yzqcs.SFMiYa.qLLw0g(this.bsO5Vo);
            if (!n1vNRFSdQLLw0g.isDone()) {
                n1vNRFSdQLLw0g.cancel(true);
            }
            this.bsO5Vo.clear();
        }
        this.bsO5Vo.add(androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8(w7Cnq5) { // from class: dyzrs.NUIvmoc
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return AliKj1I.uYRSwDm(this.eszJ2B0a, null, mY3jR);
            }
        }));
        if (ceTXybVl() && !z10) {
            this.bsO5Vo.add(androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8(w7Cnq5) { // from class: dyzrs.O5Z56VT6
                @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
                public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                    return AliKj1I.yxejkub(this.eszJ2B0a, null, mY3jR);
                }
            }));
        }
        z4yzqcs.SFMiYa.zPJpxWz(z4yzqcs.SFMiYa.qLLw0g(this.bsO5Vo), new LNd998w(), dqrdahh.MY3jR.eszJ2B0a());
    }

    public void oqgjooY(HicDZW hicDZW) {
        if (this.uYRSwDm == hicDZW) {
            throw new AssertionError("Attempted to transition to state " + hicDZW + ", but Recorder is already in state " + hicDZW);
        }
        BcXKTU.eszJ2B0a("Recorder", "Transitioning Recorder internal state: " + this.uYRSwDm + " --> " + hicDZW);
        Set set = e13FQ6;
        AfGFIA.MY3jR mY3jREgsKh = null;
        if (set.contains(hicDZW)) {
            if (!set.contains(this.uYRSwDm)) {
                if (!ajI4U.contains(this.uYRSwDm)) {
                    throw new AssertionError("Invalid state transition. Should not be transitioning to a PENDING state from state " + this.uYRSwDm);
                }
                HicDZW hicDZW2 = this.uYRSwDm;
                this.yxejkub = hicDZW2;
                mY3jREgsKh = egsKh(hicDZW2);
            }
        } else if (this.yxejkub != null) {
            this.yxejkub = null;
        }
        this.uYRSwDm = hicDZW;
        if (mY3jREgsKh == null) {
            mY3jREgsKh = egsKh(hicDZW);
        }
        this.eszJ2B0a.dUI84(AfGFIA.ivfTYNl(this.mTWLV, mY3jREgsKh, this.rtsRj));
    }

    @Override // dyzrs.B7egvu
    public void osx7Pl0E(final Wl27nX2 wl27nX2, final DfHk7 dfHk7, final boolean z10) {
        synchronized (this.rjljd6i) {
            try {
                BcXKTU.eszJ2B0a("Recorder", "Surface is requested in state: " + this.uYRSwDm + ", Current surface: " + this.mTWLV);
                if (this.uYRSwDm == HicDZW.ERROR) {
                    oqgjooY(HicDZW.CONFIGURING);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.ivfTYNl.execute(new Runnable() { // from class: dyzrs.RkdvoZ
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.m7KrVcu(wl27nX2, dfHk7, z10);
            }
        });
    }

    public void pXVfQS(W7Cnq5 w7Cnq5, long j10, int i10, Throwable th2) {
        if (this.jAM6dcNA) {
            return;
        }
        this.jAM6dcNA = true;
        this.yiLiUsMh = i10;
        this.gOqrBax = th2;
        if (ceTXybVl()) {
            eTQUrp();
            this.z3luKc.eLbhX59K(j10);
        }
        zp09c.XbU7b xbU7b = this.bzHsCEa;
        if (xbU7b != null) {
            xbU7b.close();
            this.bzHsCEa = null;
        }
        if (this.akPTh9t != B7egvu.MY3jR.ACTIVE_NON_STREAMING) {
            final zp09c.HicDZW hicDZW = this.gA0EO;
            this.oqgjooY = kOOHmYh(new Runnable() { // from class: dyzrs.IMpOqqn
                @Override // java.lang.Runnable
                public final void run() {
                    AliKj1I.oZ7qYn(hicDZW);
                }
            }, this.ivfTYNl, 1000L, TimeUnit.MILLISECONDS);
        } else {
            myMyVU(this.gA0EO);
        }
        this.gA0EO.eLbhX59K(j10);
    }

    public void rrOpSI(DrXCNOo9 drXCNOo9) {
        zp09c.HicDZW hicDZW = (zp09c.HicDZW) wodoxfe.HicDZW.dUI84(drXCNOo9.uTIfLNK0());
        this.gA0EO = hicDZW;
        this.uTIfLNK0.dUI84(((FtRxP0tp) hicDZW.getEncoderInfo()).eLbhX59K());
        this.aNB31q = this.gA0EO.dUI84();
        Surface surfaceQLLw0g = drXCNOo9.qLLw0g();
        this.nyeBEo = surfaceQLLw0g;
        akPTh9t(surfaceQLLw0g);
        drXCNOo9.mTWLV(this.ivfTYNl, new zp09c.HicDZW.AAnYcst.MY3jR() { // from class: dyzrs.Gyx10a
            @Override // zp09c.HicDZW.AAnYcst.MY3jR
            public final void eszJ2B0a(Surface surface) {
                this.eszJ2B0a.akPTh9t(surface);
            }
        });
        z4yzqcs.SFMiYa.zPJpxWz(drXCNOo9.q1ORKN(), new MY3jR(drXCNOo9), this.ivfTYNl);
    }

    public void sVizei(B7egvu.MY3jR mY3jR) {
        ScheduledFuture scheduledFuture;
        zp09c.HicDZW hicDZW;
        B7egvu.MY3jR mY3jR2 = this.akPTh9t;
        this.akPTh9t = mY3jR;
        if (mY3jR2 == mY3jR) {
            BcXKTU.eszJ2B0a("Recorder", "Video source transitions to the same state: " + mY3jR);
            return;
        }
        BcXKTU.eszJ2B0a("Recorder", "Video source has transitioned to state: " + mY3jR);
        if (mY3jR != B7egvu.MY3jR.INACTIVE) {
            if (mY3jR != B7egvu.MY3jR.ACTIVE_NON_STREAMING || (scheduledFuture = this.oqgjooY) == null || !scheduledFuture.cancel(false) || (hicDZW = this.gA0EO) == null) {
                return;
            }
            myMyVU(hicDZW);
            return;
        }
        if (this.nyeBEo != null) {
            this.htsFy = true;
            return;
        }
        GU39Hcg gU39Hcg = this.gbFHS2;
        if (gU39Hcg != null) {
            gU39Hcg.zPJpxWz();
            this.gbFHS2 = null;
        }
        hOK23P5(4, null, false);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0056 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:4:0x0003, B:5:0x000b, B:27:0x0066, B:7:0x000f, B:10:0x001a, B:13:0x001f, B:14:0x0026, B:16:0x0028, B:17:0x0034, B:18:0x004c, B:21:0x0050, B:23:0x0056, B:24:0x005a, B:25:0x0060), top: B:38:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x005a A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:4:0x0003, B:5:0x000b, B:27:0x0066, B:7:0x000f, B:10:0x001a, B:13:0x001f, B:14:0x0026, B:16:0x0028, B:17:0x0034, B:18:0x004c, B:21:0x0050, B:23:0x0056, B:24:0x005a, B:25:0x0060), top: B:38:0x0003 }] */
    public void sgXstV() {
        boolean z10;
        boolean z11;
        synchronized (this.rjljd6i) {
            try {
                z10 = false;
                switch (this.uYRSwDm) {
                    case CONFIGURING:
                        oqgjooY(HicDZW.IDLING);
                        z11 = false;
                        break;
                    case PENDING_RECORDING:
                        z11 = false;
                        if (this.akPTh9t == B7egvu.MY3jR.INACTIVE) {
                            bzHsCEa();
                        } else {
                            f4bPf(this.uYRSwDm);
                        }
                        break;
                    case PENDING_PAUSED:
                        z11 = true;
                        if (this.akPTh9t == B7egvu.MY3jR.INACTIVE) {
                            bzHsCEa();
                        } else {
                            f4bPf(this.uYRSwDm);
                        }
                        break;
                    case IDLING:
                    case RESETTING:
                        throw new AssertionError("Incorrectly invoke onConfigured() in state " + this.uYRSwDm);
                    case PAUSED:
                        z10 = true;
                    case RECORDING:
                        wodoxfe.HicDZW.zPJpxWz(d3penA(), "Unexpectedly invoke onConfigured() when there's a non-persistent in-progress recording");
                        z11 = z10;
                        z10 = true;
                        break;
                    case STOPPING:
                        if (!this.zPJpxWz) {
                            throw new AssertionError("Unexpectedly invoke onConfigured() in a STOPPING state when it's not waiting for a new surface.");
                        }
                        z11 = false;
                        break;
                        break;
                    case ERROR:
                        BcXKTU.eLbhX59K("Recorder", "onConfigured() was invoked when the Recorder had encountered error");
                        z11 = false;
                        break;
                    default:
                        z11 = false;
                        break;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z10) {
            oFBLnx7(null, true);
            this.gA0EO.start();
            if (this.oFBLnx7) {
                throw null;
            }
            if (z11) {
                this.gA0EO.eszJ2B0a();
            }
        }
    }

    public final void supclA(HicDZW hicDZW) {
        if (!e13FQ6.contains(this.uYRSwDm)) {
            throw new AssertionError("Can only updated non-pending state from a pending state, but state is " + this.uYRSwDm);
        }
        if (!ajI4U.contains(hicDZW)) {
            throw new AssertionError("Invalid state transition. State is not a valid non-pending state while in a pending state: " + hicDZW);
        }
        if (this.yxejkub != hicDZW) {
            this.yxejkub = hicDZW;
            this.eszJ2B0a.dUI84(AfGFIA.ivfTYNl(this.mTWLV, egsKh(hicDZW), this.rtsRj));
        }
    }

    public void wZvYQ(N1vNRFSd n1vNRFSd) {
        BcXKTU.eszJ2B0a("Recorder", "Transitioning audio state: " + this.ceTXybVl + " --> " + n1vNRFSd);
        this.ceTXybVl = n1vNRFSd;
    }

    public final void wtGiK9b(Wl27nX2 wl27nX2, DfHk7 dfHk7, boolean z10) {
        if (wl27nX2.bsO5Vo()) {
            BcXKTU.q1ORKN("Recorder", "Ignore the SurfaceRequest since it is already served.");
            return;
        }
        wl27nX2.c1pvtY(this.ivfTYNl, new Wl27nX2.HicDZW() { // from class: dyzrs.LksRT6
            @Override // nuw20tz.Wl27nX2.HicDZW
            public final void eszJ2B0a(Wl27nX2.GU39Hcg gU39Hcg) {
                this.eszJ2B0a.oyaOvpOs = gU39Hcg;
            }
        });
        Size sizeRJCQt16 = wl27nX2.rJCQt16();
        nuw20tz.AfGFIA afGFIAYxejkub = wl27nX2.yxejkub();
        RNKsLmd rNKsLmdZDWsfFRp = zDWsfFRp(wl27nX2.uTIfLNK0().aXYSYCVY(), wl27nX2.jAM6dcNA());
        Bv3FS bv3FSELbhX59K = rNKsLmdZDWsfFRp.eLbhX59K(sizeRJCQt16, afGFIAYxejkub);
        BcXKTU.eszJ2B0a("Recorder", "Using supported quality of " + bv3FSELbhX59K + " for surface size " + sizeRJCQt16);
        if (bv3FSELbhX59K != Bv3FS.dUI84) {
            uek85m.GU39Hcg gU39HcgZDWsfFRp = rNKsLmdZDWsfFRp.zDWsfFRp(bv3FSELbhX59K, afGFIAYxejkub);
            this.n84TFkA9 = gU39HcgZDWsfFRp;
            if (gU39HcgZDWsfFRp == null) {
                throw new AssertionError("Camera advertised available quality but did not produce EncoderProfiles  for advertised quality.");
            }
        }
        BcXKTU.eszJ2B0a("Recorder", "mResolvedEncoderProfiles = " + this.n84TFkA9);
        GU39Hcg gU39Hcg = this.gbFHS2;
        if (gU39Hcg != null) {
            gU39Hcg.zPJpxWz();
        }
        GU39Hcg gU39Hcg2 = new GU39Hcg(wl27nX2, dfHk7, this.qCP0O, z10 ? k1RnCK1W : 0);
        this.gbFHS2 = gU39Hcg2;
        gU39Hcg2.q1ORKN();
    }

    public void ydGaB1bU(Throwable th2) {
        synchronized (this.rjljd6i) {
            try {
                switch (this.uYRSwDm) {
                    case CONFIGURING:
                    case PENDING_RECORDING:
                    case PENDING_PAUSED:
                        htsFy(-1);
                        oqgjooY(HicDZW.ERROR);
                        break;
                    case IDLING:
                    case RECORDING:
                    case PAUSED:
                    case STOPPING:
                    case RESETTING:
                        throw new AssertionError("Encountered encoder setup error while in unexpected state " + this.uYRSwDm + ": " + th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void yiLiUsMh() {
        if (this.z3luKc != null) {
            BcXKTU.eszJ2B0a("Recorder", "Releasing audio encoder.");
            this.z3luKc.release();
            this.z3luKc = null;
            this.egsKh = null;
        }
        wZvYQ(N1vNRFSd.INITIALIZING);
        gOqrBax();
    }

    @Override // dyzrs.B7egvu
    public RNKsLmd zDWsfFRp(nuw20tz.AXWzg4r aXWzg4r, int i10) {
        return z3luKc(i10 == 1 ? 2 : 1, aXWzg4r, this.qLLw0g);
    }

    public final void zlPyDfl() {
        DrXCNOo9 drXCNOo9 = this.baBvqf;
        if (drXCNOo9 == null) {
            jNLC3lHE();
            return;
        }
        wodoxfe.HicDZW.rjljd6i(drXCNOo9.uTIfLNK0() == this.gA0EO);
        BcXKTU.eszJ2B0a("Recorder", "Releasing video encoder: " + this.gA0EO);
        this.baBvqf.jAM6dcNA();
        this.baBvqf = null;
        this.gA0EO = null;
        this.fk0tr = null;
        akPTh9t(null);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class AAnYcst implements zp09c.JQAVH {
        public final /* synthetic */ androidx.concurrent.futures.RFQ3AA8.MY3jR aXYSYCVY;

        public AAnYcst(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR, W7Cnq5 w7Cnq5) {
            this.aXYSYCVY = mY3jR;
        }

        @Override // zp09c.JQAVH
        public void eszJ2B0a(TPlO3 tPlO3) {
            AliKj1I.this.fk0tr = tPlO3;
        }

        @Override // zp09c.JQAVH
        public void ivfTYNl() {
            this.aXYSYCVY.eLbhX59K(null);
        }

        @Override // zp09c.JQAVH
        public void osx7Pl0E(zp09c.XbU7b xbU7b) {
            boolean z10;
            AliKj1I aliKj1I = AliKj1I.this;
            if (aliKj1I.wtGiK9b != null) {
                try {
                    aliKj1I.cn2fu(xbU7b, null);
                    if (xbU7b != null) {
                        xbU7b.close();
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    if (xbU7b != null) {
                        try {
                            xbU7b.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
            if (aliKj1I.jAM6dcNA) {
                BcXKTU.eszJ2B0a("Recorder", "Drop video data since recording is stopping.");
                xbU7b.close();
                return;
            }
            zp09c.XbU7b xbU7b2 = aliKj1I.bzHsCEa;
            if (xbU7b2 != null) {
                xbU7b2.close();
                AliKj1I.this.bzHsCEa = null;
                z10 = true;
            } else {
                z10 = false;
            }
            if (!xbU7b.pXVfQS()) {
                if (z10) {
                    BcXKTU.eszJ2B0a("Recorder", "Dropped cached keyframe since we have new video data and have not yet received audio data.");
                }
                BcXKTU.eszJ2B0a("Recorder", "Dropped video data since muxer has not yet started and data is not a keyframe.");
                AliKj1I.this.gA0EO.osx7Pl0E();
                xbU7b.close();
                return;
            }
            AliKj1I aliKj1I2 = AliKj1I.this;
            aliKj1I2.bzHsCEa = xbU7b;
            if (!aliKj1I2.ceTXybVl() || !AliKj1I.this.jNLC3lHE.isEmpty()) {
                BcXKTU.eszJ2B0a("Recorder", "Received video keyframe. Starting muxer...");
                AliKj1I.this.dhljW(null);
            } else if (z10) {
                BcXKTU.eszJ2B0a("Recorder", "Replaced cached video keyframe with newer keyframe.");
            } else {
                BcXKTU.eszJ2B0a("Recorder", "Cached video keyframe while we wait for first audio sample before starting muxer.");
            }
        }

        @Override // zp09c.JQAVH
        public void zDWsfFRp(zp09c.N1vNRFSd n1vNRFSd) {
            this.aXYSYCVY.osx7Pl0E(n1vNRFSd);
        }

        @Override // zp09c.JQAVH
        public void eLbhX59K() {
        }
    }

    public void gbFHS2(boolean z10) {
    }
}
