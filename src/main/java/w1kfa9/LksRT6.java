package w1kfa9;

import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.util.ArrayMap;
import android.util.Rational;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LksRT6 implements androidx.camera.core.impl.AfGFIA {
    public final AAnYcst aXYSYCVY;
    public volatile int bsO5Vo;
    public boolean c1pvtY;
    public final androidx.camera.core.impl.EzDLb.AAnYcst dUI84;
    public final AtomicLong eImdmIyv;
    public final Executor eLbhX59K;
    public int eTQUrp;
    public final androidx.camera.camera2.internal.compat.GMtmhHQ ivfTYNl;
    public nuw20tz.B7egvu.JQAVH jAM6dcNA;
    public volatile kh5243.N1vNRFSd mK94T;
    public final Ln4GY mTWLV;
    public volatile boolean n84TFkA9;
    public long nyeBEo;
    public final EmRtIy oZ7qYn;
    public final androidx.camera.core.impl.AfGFIA.LNd998w osx7Pl0E;
    public volatile int oyaOvpOs;
    public final TEyEX q1ORKN;
    public final C0PPI qLLw0g;
    public int rJCQt16;
    public final TL9Sj rjljd6i;
    public volatile int rtsRj;
    public final pahtxf.MY3jR sMxPLer;
    public C5n1dZn uTIfLNK0;
    public final oyh4h.W7Cnq5 uYRSwDm;
    public final MY3jR wtGiK9b;
    public final CuakH3s9 yxejkub;
    public final Object zDWsfFRp = new Object();
    public final JWMyM zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends CameraCaptureSession.CaptureCallback {
        public final Executor aXYSYCVY;
        public final Set eszJ2B0a = new HashSet();

        public AAnYcst(Executor executor) {
            this.aXYSYCVY = executor;
        }

        public static /* synthetic */ void eszJ2B0a(AAnYcst aAnYcst, TotalCaptureResult totalCaptureResult) {
            aAnYcst.getClass();
            HashSet hashSet = new HashSet();
            for (RFQ3AA8 rfq3aa8 : aAnYcst.eszJ2B0a) {
                if (rfq3aa8.eszJ2B0a(totalCaptureResult)) {
                    hashSet.add(rfq3aa8);
                }
            }
            if (hashSet.isEmpty()) {
                return;
            }
            aAnYcst.eszJ2B0a.removeAll(hashSet);
        }

        public void aXYSYCVY(RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a.add(rfq3aa8);
        }

        public void eLbhX59K(RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a.remove(rfq3aa8);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, final TotalCaptureResult totalCaptureResult) {
            this.aXYSYCVY.execute(new Runnable() { // from class: w1kfa9.RkdvoZ
                @Override // java.lang.Runnable
                public final void run() {
                    LksRT6.AAnYcst.eszJ2B0a(this.njNibPNp, totalCaptureResult);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends androidx.camera.core.impl.NUIvmoc {
        public Set eszJ2B0a = new HashSet();
        public Map aXYSYCVY = new ArrayMap();

        @Override // androidx.camera.core.impl.NUIvmoc
        public void aXYSYCVY(final int i10, final androidx.camera.core.impl.PGzD6265 pGzD6265) {
            for (final androidx.camera.core.impl.NUIvmoc nUIvmoc : this.eszJ2B0a) {
                try {
                    ((Executor) this.aXYSYCVY.get(nUIvmoc)).execute(new Runnable() { // from class: w1kfa9.XR9Xco
                        @Override // java.lang.Runnable
                        public final void run() {
                            nUIvmoc.aXYSYCVY(i10, pGzD6265);
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    nuw20tz.BcXKTU.zDWsfFRp("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCompleted.", e10);
                }
            }
        }

        @Override // androidx.camera.core.impl.NUIvmoc
        public void eLbhX59K(final int i10, final androidx.camera.core.impl.AXWzg4r aXWzg4r) {
            for (final androidx.camera.core.impl.NUIvmoc nUIvmoc : this.eszJ2B0a) {
                try {
                    ((Executor) this.aXYSYCVY.get(nUIvmoc)).execute(new Runnable() { // from class: w1kfa9.Jg4Z0Io9
                        @Override // java.lang.Runnable
                        public final void run() {
                            nUIvmoc.eLbhX59K(i10, aXWzg4r);
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    nuw20tz.BcXKTU.zDWsfFRp("Camera2CameraControlImp", "Executor rejected to invoke onCaptureFailed.", e10);
                }
            }
        }

        @Override // androidx.camera.core.impl.NUIvmoc
        public void eszJ2B0a(final int i10) {
            for (final androidx.camera.core.impl.NUIvmoc nUIvmoc : this.eszJ2B0a) {
                try {
                    ((Executor) this.aXYSYCVY.get(nUIvmoc)).execute(new Runnable() { // from class: w1kfa9.H8UuVVi
                        @Override // java.lang.Runnable
                        public final void run() {
                            nUIvmoc.eszJ2B0a(i10);
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    nuw20tz.BcXKTU.zDWsfFRp("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCancelled.", e10);
                }
            }
        }

        public void oZ7qYn(Executor executor, androidx.camera.core.impl.NUIvmoc nUIvmoc) {
            this.eszJ2B0a.add(nUIvmoc);
            this.aXYSYCVY.put(nUIvmoc, executor);
        }

        public void rjljd6i(androidx.camera.core.impl.NUIvmoc nUIvmoc) {
            this.eszJ2B0a.remove(nUIvmoc);
            this.aXYSYCVY.remove(nUIvmoc);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface RFQ3AA8 {
        boolean eszJ2B0a(TotalCaptureResult totalCaptureResult);
    }

    public LksRT6(androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQ, ScheduledExecutorService scheduledExecutorService, Executor executor, androidx.camera.core.impl.AfGFIA.LNd998w lNd998w, androidx.camera.core.impl.DuA2vx duA2vx) {
        androidx.camera.core.impl.EzDLb.AAnYcst aAnYcst = new androidx.camera.core.impl.EzDLb.AAnYcst();
        this.dUI84 = aAnYcst;
        this.rJCQt16 = 0;
        this.rtsRj = 0;
        this.n84TFkA9 = false;
        this.bsO5Vo = 2;
        this.c1pvtY = true;
        this.eImdmIyv = new AtomicLong(0L);
        this.mK94T = z4yzqcs.SFMiYa.mTWLV(null);
        this.eTQUrp = 1;
        this.nyeBEo = 0L;
        MY3jR mY3jR = new MY3jR();
        this.wtGiK9b = mY3jR;
        this.ivfTYNl = gMtmhHQ;
        this.osx7Pl0E = lNd998w;
        this.eLbhX59K = executor;
        this.mTWLV = new Ln4GY(executor);
        AAnYcst aAnYcst2 = new AAnYcst(executor);
        this.aXYSYCVY = aAnYcst2;
        aAnYcst.nyeBEo(this.eTQUrp);
        aAnYcst.zPJpxWz(MHwrO.ivfTYNl(aAnYcst2));
        aAnYcst.zPJpxWz(mY3jR);
        this.q1ORKN = new TEyEX(this, gMtmhHQ, executor);
        this.oZ7qYn = new EmRtIy(this, scheduledExecutorService, executor, duA2vx);
        this.rjljd6i = new TL9Sj(this, gMtmhHQ, executor);
        this.zPJpxWz = new JWMyM(this, gMtmhHQ, executor);
        this.oyaOvpOs = gMtmhHQ.eLbhX59K();
        this.qLLw0g = new C0PPI(this, gMtmhHQ, executor);
        this.uTIfLNK0 = new J91M57db(gMtmhHQ, executor);
        this.sMxPLer = new pahtxf.MY3jR(duA2vx);
        this.uYRSwDm = new oyh4h.W7Cnq5(this, executor);
        this.yxejkub = new CuakH3s9(this, gMtmhHQ, duA2vx, executor, scheduledExecutorService);
    }

    public static /* synthetic */ Object eImdmIyv(final LksRT6 lksRT6, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        lksRT6.eLbhX59K.execute(new Runnable() { // from class: w1kfa9.VVpVRy
            @Override // java.lang.Runnable
            public final void run() {
                LksRT6 lksRT7 = this.njNibPNp;
                z4yzqcs.SFMiYa.oyaOvpOs(lksRT7.k1RnCK1W(lksRT7.asrpyB()), mY3jR);
            }
        });
        return "updateSessionConfigAsync";
    }

    public static int hOK23P5(androidx.camera.camera2.internal.compat.GMtmhHQ gMtmhHQ, int i10) {
        int[] iArr = (int[]) gMtmhHQ.eszJ2B0a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (pXVfQS(i10, iArr)) {
            return i10;
        }
        return pXVfQS(1, iArr) ? 1 : 0;
    }

    public static /* synthetic */ Object mTWLV(final LksRT6 lksRT6, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        lksRT6.getClass();
        try {
            lksRT6.eLbhX59K.execute(new Runnable() { // from class: w1kfa9.SFMiYa
                @Override // java.lang.Runnable
                public final void run() {
                    mY3jR.eLbhX59K(Boolean.valueOf(this.njNibPNp.c1pvtY));
                }
            });
            return "isRepeatingRequestAvailable";
        } catch (RejectedExecutionException unused) {
            mY3jR.osx7Pl0E(new RuntimeException("Unable to check if repeating request is available. Camera executor shut down."));
            return "isRepeatingRequestAvailable";
        }
    }

    public static /* synthetic */ boolean nyeBEo(long j10, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR, TotalCaptureResult totalCaptureResult) {
        if (!zlPyDfl(totalCaptureResult, j10)) {
            return false;
        }
        mY3jR.eLbhX59K(null);
        return true;
    }

    public static boolean pXVfQS(int i10, int[] iArr) {
        for (int i11 : iArr) {
            if (i10 == i11) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ Object sMxPLer(LksRT6 lksRT6, final long j10, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        lksRT6.getClass();
        lksRT6.wtGiK9b(new RFQ3AA8() { // from class: w1kfa9.VI3TfJlk
            @Override // w1kfa9.LksRT6.RFQ3AA8
            public final boolean eszJ2B0a(TotalCaptureResult totalCaptureResult) {
                return LksRT6.nyeBEo(j10, mY3jR, totalCaptureResult);
            }
        });
        return "waitForSessionUpdateId:" + j10;
    }

    public static boolean zlPyDfl(TotalCaptureResult totalCaptureResult, long j10) {
        Long l10;
        if (totalCaptureResult.getRequest() == null) {
            return false;
        }
        Object tag = totalCaptureResult.getRequest().getTag();
        return (tag instanceof androidx.camera.core.impl.JnxaAci) && (l10 = (Long) ((androidx.camera.core.impl.JnxaAci) tag).zDWsfFRp("CameraControlSessionUpdateId")) != null && l10.longValue() >= j10;
    }

    public int aNB31q() {
        Integer num = (Integer) this.ivfTYNl.eszJ2B0a(CameraCharacteristics.CONTROL_MAX_REGIONS_AWB);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // androidx.camera.core.impl.AfGFIA
    public void aXYSYCVY(androidx.camera.core.impl.EzDLb.AAnYcst aAnYcst) {
        this.uTIfLNK0.aXYSYCVY(aAnYcst);
    }

    public void ajI4U(boolean z10) {
        this.c1pvtY = z10;
    }

    public void akPTh9t() {
        synchronized (this.zDWsfFRp) {
            this.rJCQt16++;
        }
    }

    public long asrpyB() {
        this.nyeBEo = this.eImdmIyv.getAndIncrement();
        this.osx7Pl0E.aXYSYCVY();
        return this.nyeBEo;
    }

    public kh5243.N1vNRFSd ax4dV() {
        return z4yzqcs.SFMiYa.rtsRj(androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: w1kfa9.Lx1jI
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return LksRT6.eImdmIyv(this.eszJ2B0a, mY3jR);
            }
        }));
    }

    public final boolean baBvqf() {
        try {
            return ((Boolean) androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: w1kfa9.O5Z56VT6
                @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
                public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                    return LksRT6.mTWLV(this.eszJ2B0a, mY3jR);
                }
            }).get()).booleanValue();
        } catch (InterruptedException | ExecutionException e10) {
            throw new RuntimeException("Unable to check if repeating request is available.", e10);
        }
    }

    @Override // nuw20tz.VVpVRy
    public kh5243.N1vNRFSd bsO5Vo(boolean z10) {
        return !oqgjooY() ? z4yzqcs.SFMiYa.uYRSwDm(new nuw20tz.VVpVRy.MY3jR("Camera is not active.")) : z4yzqcs.SFMiYa.rtsRj(this.zPJpxWz.zDWsfFRp(z10));
    }

    public JWMyM bzHsCEa() {
        return this.zPJpxWz;
    }

    public TEyEX ceTXybVl() {
        return this.q1ORKN;
    }

    public final void cn2fu() {
        androidx.camera.core.impl.CuakH3s9.MY3jR mY3jR = new androidx.camera.core.impl.CuakH3s9.MY3jR();
        mY3jR.bsO5Vo(this.eTQUrp);
        mY3jR.sMxPLer(true);
        n0wir8t.MY3jR.C1570MY3jR c1570MY3jR = new n0wir8t.MY3jR.C1570MY3jR();
        c1570MY3jR.osx7Pl0E(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(rrOpSI(1)));
        c1570MY3jR.osx7Pl0E(CaptureRequest.FLASH_MODE, 0);
        mY3jR.ivfTYNl(c1570MY3jR.eszJ2B0a());
        zgyCN88q(Collections.singletonList(mY3jR.oZ7qYn()));
    }

    public int d3penA() {
        return this.bsO5Vo;
    }

    @Override // androidx.camera.core.impl.AfGFIA
    public void dUI84() {
        this.mTWLV.osx7Pl0E();
    }

    public boolean dhljW() {
        return this.n84TFkA9;
    }

    public void e13FQ6(boolean z10) {
        nuw20tz.BcXKTU.eszJ2B0a("Camera2CameraControlImp", "setActive: isActive = " + z10);
        this.oZ7qYn.d3penA(z10);
        this.rjljd6i.q1ORKN(z10);
        this.qLLw0g.zDWsfFRp(z10);
        this.zPJpxWz.rjljd6i(z10);
        this.q1ORKN.dUI84(z10);
        this.uYRSwDm.yxejkub(z10);
        if (z10) {
            return;
        }
        this.jAM6dcNA = null;
        this.mTWLV.oZ7qYn();
    }

    @Override // androidx.camera.core.impl.AfGFIA
    public void eLbhX59K() {
        this.mTWLV.eLbhX59K();
    }

    public Rect egsKh() {
        return this.rjljd6i.dUI84();
    }

    @Override // androidx.camera.core.impl.AfGFIA
    public void eszJ2B0a() {
        this.uTIfLNK0.eszJ2B0a();
    }

    public EmRtIy f4bPf() {
        return this.oZ7qYn;
    }

    public nuw20tz.B7egvu.JQAVH fIz14cTt() {
        return this.jAM6dcNA;
    }

    public void fk0tr(boolean z10) {
        if (this.n84TFkA9 == z10) {
            return;
        }
        if (z10 && oFBLnx7()) {
            cn2fu();
            this.rtsRj = 0;
            this.zPJpxWz.osx7Pl0E();
        }
        this.n84TFkA9 = z10;
        asrpyB();
    }

    public void gA0EO() {
        synchronized (this.zDWsfFRp) {
            try {
                int i10 = this.rJCQt16;
                if (i10 == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                this.rJCQt16 = i10 - 1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final int gOqrBax(int i10) {
        int[] iArr = (int[]) this.ivfTYNl.eszJ2B0a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (pXVfQS(i10, iArr)) {
            return i10;
        }
        return pXVfQS(1, iArr) ? 1 : 0;
    }

    public void gbFHS2(RFQ3AA8 rfq3aa8) {
        this.aXYSYCVY.eLbhX59K(rfq3aa8);
    }

    public boolean htsFy() {
        int iIvfTYNl = this.mTWLV.ivfTYNl();
        nuw20tz.BcXKTU.eszJ2B0a("Camera2CameraControlImp", "isInVideoUsage: mVideoUsageControl value = " + iIvfTYNl);
        return iIvfTYNl > 0;
    }

    public void iQPti(Rational rational) {
        this.oZ7qYn.f4bPf(rational);
    }

    @Override // androidx.camera.core.impl.AfGFIA
    public kh5243.N1vNRFSd ivfTYNl(final List list, final int i10, final int i11) {
        if (oqgjooY()) {
            final int iD3penA = d3penA();
            return z4yzqcs.LNd998w.aXYSYCVY(z4yzqcs.SFMiYa.rtsRj(this.mK94T)).mTWLV(new z4yzqcs.MY3jR() { // from class: w1kfa9.Gyx10a
                @Override // z4yzqcs.MY3jR
                public final kh5243.N1vNRFSd apply(Object obj) {
                    return this.eszJ2B0a.yxejkub.oZ7qYn(list, i10, iD3penA, i11);
                }
            }, this.eLbhX59K);
        }
        nuw20tz.BcXKTU.q1ORKN("Camera2CameraControlImp", "Camera is not active.");
        return z4yzqcs.SFMiYa.uYRSwDm(new nuw20tz.VVpVRy.MY3jR("Camera is not active."));
    }

    public int jNLC3lHE() {
        int i10;
        synchronized (this.zDWsfFRp) {
            i10 = this.rJCQt16;
        }
        return i10;
    }

    public void jdF33N(final Executor executor, final androidx.camera.core.impl.NUIvmoc nUIvmoc) {
        this.eLbhX59K.execute(new Runnable() { // from class: w1kfa9.AXWzg4r
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.wtGiK9b.oZ7qYn(executor, nUIvmoc);
            }
        });
    }

    public final kh5243.N1vNRFSd k1RnCK1W(final long j10) {
        return androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: w1kfa9.U080F
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return LksRT6.sMxPLer(this.eszJ2B0a, j10, mY3jR);
            }
        });
    }

    public TL9Sj kOOHmYh() {
        return this.rjljd6i;
    }

    public androidx.camera.core.impl.D4KLUvX m7KrVcu() {
        n0wir8t.MY3jR.C1570MY3jR c1570MY3jR = new n0wir8t.MY3jR.C1570MY3jR();
        CaptureRequest.Key key = CaptureRequest.CONTROL_MODE;
        androidx.camera.core.impl.D4KLUvX.RFQ3AA8 rfq3aa8 = androidx.camera.core.impl.D4KLUvX.RFQ3AA8.REQUIRED;
        c1570MY3jR.dUI84(key, 1, rfq3aa8);
        this.oZ7qYn.uYRSwDm(c1570MY3jR);
        this.rjljd6i.ivfTYNl(c1570MY3jR);
        int iEszJ2B0a = this.oZ7qYn.z3luKc() ? 5 : 1;
        if (this.n84TFkA9) {
            iEszJ2B0a = 6;
        } else if (oFBLnx7()) {
            c1570MY3jR.dUI84(CaptureRequest.FLASH_MODE, 2, rfq3aa8);
            if (Build.VERSION.SDK_INT >= 35) {
                if (this.rtsRj == 1) {
                    c1570MY3jR.dUI84(CaptureRequest.FLASH_STRENGTH_LEVEL, Integer.valueOf(this.oyaOvpOs), rfq3aa8);
                } else if (this.rtsRj == 2) {
                    c1570MY3jR.dUI84(CaptureRequest.FLASH_STRENGTH_LEVEL, Integer.valueOf(this.ivfTYNl.eLbhX59K()), rfq3aa8);
                }
            }
        } else {
            int i10 = this.bsO5Vo;
            if (i10 == 0) {
                iEszJ2B0a = this.sMxPLer.eszJ2B0a(2);
            } else if (i10 == 1) {
                iEszJ2B0a = 3;
            } else if (i10 == 2) {
                iEszJ2B0a = 1;
            }
        }
        c1570MY3jR.dUI84(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(rrOpSI(iEszJ2B0a)), rfq3aa8);
        c1570MY3jR.dUI84(CaptureRequest.CONTROL_AWB_MODE, Integer.valueOf(gOqrBax(1)), rfq3aa8);
        this.q1ORKN.oZ7qYn(c1570MY3jR);
        this.uYRSwDm.rjljd6i(c1570MY3jR);
        return c1570MY3jR.eszJ2B0a();
    }

    public C0PPI myMyVU() {
        return this.qLLw0g;
    }

    public boolean oFBLnx7() {
        return this.rtsRj != 0;
    }

    @Override // androidx.camera.core.impl.AfGFIA
    public void oZ7qYn(androidx.camera.core.impl.D4KLUvX d4KLUvX) {
        this.uYRSwDm.dUI84(oyh4h.Bv3FS.MY3jR.zDWsfFRp(d4KLUvX).eLbhX59K()).yxejkub(new Runnable() { // from class: w1kfa9.JmXmcSi
            @Override // java.lang.Runnable
            public final void run() {
                LksRT6.rJCQt16();
            }
        }, dqrdahh.MY3jR.eszJ2B0a());
    }

    public final boolean oqgjooY() {
        return jNLC3lHE() > 0;
    }

    @Override // nuw20tz.VVpVRy
    public kh5243.N1vNRFSd osx7Pl0E(float f10) {
        return !oqgjooY() ? z4yzqcs.SFMiYa.uYRSwDm(new nuw20tz.VVpVRy.MY3jR("Camera is not active.")) : z4yzqcs.SFMiYa.rtsRj(this.rjljd6i.uYRSwDm(f10));
    }

    public void pGHyP(boolean z10) {
        this.uTIfLNK0.ivfTYNl(z10);
    }

    @Override // androidx.camera.core.impl.AfGFIA
    public void q1ORKN(nuw20tz.B7egvu.JQAVH jqavh) {
        this.jAM6dcNA = jqavh;
    }

    public void qCP0O() {
        rCZ0V(1);
    }

    @Override // androidx.camera.core.impl.AfGFIA
    public androidx.camera.core.impl.D4KLUvX qLLw0g() {
        return this.uYRSwDm.uYRSwDm();
    }

    public void rCZ0V(int i10) {
        this.eTQUrp = i10;
        this.oZ7qYn.myMyVU(i10);
        this.yxejkub.dUI84(this.eTQUrp);
    }

    @Override // nuw20tz.VVpVRy
    public kh5243.N1vNRFSd rjljd6i(int i10) {
        return !oqgjooY() ? z4yzqcs.SFMiYa.uYRSwDm(new nuw20tz.VVpVRy.MY3jR("Camera is not active.")) : this.q1ORKN.rjljd6i(i10);
    }

    public int rrOpSI(int i10) {
        return hOK23P5(this.ivfTYNl, i10);
    }

    public androidx.camera.core.impl.EzDLb sVizei() {
        this.dUI84.nyeBEo(this.eTQUrp);
        this.dUI84.sMxPLer(m7KrVcu());
        this.dUI84.yxejkub("CameraControlSessionUpdateId", Long.valueOf(this.nyeBEo));
        return this.dUI84.mTWLV();
    }

    public int sgXstV() {
        Integer num = (Integer) this.ivfTYNl.eszJ2B0a(CameraCharacteristics.CONTROL_MAX_REGIONS_AE);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public void supclA(final androidx.camera.core.impl.NUIvmoc nUIvmoc) {
        this.eLbhX59K.execute(new Runnable() { // from class: w1kfa9.JQAVH
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.wtGiK9b.rjljd6i(nUIvmoc);
            }
        });
    }

    @Override // androidx.camera.core.impl.AfGFIA
    public kh5243.N1vNRFSd uTIfLNK0(final int i10, final int i11) {
        if (oqgjooY()) {
            final int iD3penA = d3penA();
            return z4yzqcs.LNd998w.aXYSYCVY(z4yzqcs.SFMiYa.rtsRj(this.mK94T)).mTWLV(new z4yzqcs.MY3jR() { // from class: w1kfa9.NUIvmoc
                @Override // z4yzqcs.MY3jR
                public final kh5243.N1vNRFSd apply(Object obj) {
                    return z4yzqcs.SFMiYa.mTWLV(this.eszJ2B0a.yxejkub.eLbhX59K(i10, iD3penA, i11));
                }
            }, this.eLbhX59K);
        }
        nuw20tz.BcXKTU.q1ORKN("Camera2CameraControlImp", "Camera is not active.");
        return z4yzqcs.SFMiYa.uYRSwDm(new nuw20tz.VVpVRy.MY3jR("Camera is not active."));
    }

    @Override // nuw20tz.VVpVRy
    public kh5243.N1vNRFSd uYRSwDm(nuw20tz.UjGBKKw ujGBKKw) {
        if (oqgjooY()) {
            return !baBvqf() ? z4yzqcs.SFMiYa.uYRSwDm(new nuw20tz.VVpVRy.MY3jR("Repeating request is not available possibly because it's disable for the ImageCapture.")) : z4yzqcs.SFMiYa.rtsRj(this.oZ7qYn.ydGaB1bU(ujGBKKw));
        }
        return z4yzqcs.SFMiYa.uYRSwDm(new nuw20tz.VVpVRy.MY3jR("Camera is not active."));
    }

    public C5n1dZn wZvYQ() {
        return this.uTIfLNK0;
    }

    public void wtGiK9b(RFQ3AA8 rfq3aa8) {
        this.aXYSYCVY.aXYSYCVY(rfq3aa8);
    }

    public void yRhi0ouT(boolean z10) {
        this.qLLw0g.osx7Pl0E(z10);
    }

    public int ydGaB1bU() {
        Integer num = (Integer) this.ivfTYNl.eszJ2B0a(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public int yiLiUsMh(int i10) {
        int[] iArr = (int[]) this.ivfTYNl.eszJ2B0a(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (pXVfQS(i10, iArr)) {
            return i10;
        }
        if (pXVfQS(4, iArr)) {
            return 4;
        }
        return pXVfQS(1, iArr) ? 1 : 0;
    }

    @Override // androidx.camera.core.impl.AfGFIA
    public void yxejkub() {
        this.uYRSwDm.zPJpxWz().yxejkub(new Runnable() { // from class: w1kfa9.Bv3FS
            @Override // java.lang.Runnable
            public final void run() {
                LksRT6.jAM6dcNA();
            }
        }, dqrdahh.MY3jR.eszJ2B0a());
    }

    public void z3luKc(int i10) {
        if (this.n84TFkA9) {
            return;
        }
        this.rtsRj = i10;
        if (i10 == 0) {
            cn2fu();
        }
        asrpyB();
    }

    @Override // nuw20tz.VVpVRy
    public kh5243.N1vNRFSd zDWsfFRp(float f10) {
        return !oqgjooY() ? z4yzqcs.SFMiYa.uYRSwDm(new nuw20tz.VVpVRy.MY3jR("Camera is not active.")) : z4yzqcs.SFMiYa.rtsRj(this.rjljd6i.uTIfLNK0(f10));
    }

    @Override // androidx.camera.core.impl.AfGFIA
    public void zPJpxWz(int i10) {
        if (!oqgjooY()) {
            nuw20tz.BcXKTU.q1ORKN("Camera2CameraControlImp", "Camera is not active.");
            return;
        }
        this.bsO5Vo = i10;
        nuw20tz.BcXKTU.eszJ2B0a("Camera2CameraControlImp", "setFlashMode: mFlashMode = " + this.bsO5Vo);
        C5n1dZn c5n1dZn = this.uTIfLNK0;
        boolean z10 = true;
        if (this.bsO5Vo != 1 && this.bsO5Vo != 0) {
            z10 = false;
        }
        c5n1dZn.zDWsfFRp(z10);
        this.mK94T = ax4dV();
    }

    public void zgyCN88q(List list) {
        this.osx7Pl0E.eszJ2B0a(list);
    }

    public static /* synthetic */ void jAM6dcNA() {
    }

    public static /* synthetic */ void rJCQt16() {
    }
}
