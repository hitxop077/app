package w1kfa9;

import android.graphics.PointF;
import android.graphics.Rect;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.os.Build;
import android.util.Rational;
import com.paytm.sprint.sdk.SprintConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class EmRtIy {
    public static final MeteringRectangle[] c1pvtY = new MeteringRectangle[0];
    public final Executor aXYSYCVY;
    public boolean bsO5Vo;
    public final ScheduledExecutorService eLbhX59K;
    public final LksRT6 eszJ2B0a;
    public MeteringRectangle[] jAM6dcNA;
    public androidx.concurrent.futures.RFQ3AA8.MY3jR n84TFkA9;
    public final pahtxf.VVpVRy osx7Pl0E;
    public androidx.concurrent.futures.RFQ3AA8.MY3jR oyaOvpOs;
    public MeteringRectangle[] rJCQt16;
    public ScheduledFuture rjljd6i;
    public MeteringRectangle[] rtsRj;
    public LksRT6.RFQ3AA8 sMxPLer;
    public ScheduledFuture zPJpxWz;
    public volatile boolean zDWsfFRp = false;
    public volatile Rational ivfTYNl = null;
    public boolean dUI84 = false;
    public Integer oZ7qYn = 0;
    public long qLLw0g = 0;
    public boolean q1ORKN = false;
    public boolean uTIfLNK0 = false;
    public int uYRSwDm = 1;
    public LksRT6.RFQ3AA8 yxejkub = null;
    public LksRT6.RFQ3AA8 mTWLV = null;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class AAnYcst extends androidx.camera.core.impl.NUIvmoc {
        public final /* synthetic */ androidx.concurrent.futures.RFQ3AA8.MY3jR eszJ2B0a;

        public AAnYcst(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // androidx.camera.core.impl.NUIvmoc
        public void aXYSYCVY(int i10, androidx.camera.core.impl.PGzD6265 pGzD6265) {
            if (this.eszJ2B0a != null) {
                nuw20tz.BcXKTU.eszJ2B0a("FocusMeteringControl", "triggerAePrecapture: triggering capture request completed");
                this.eszJ2B0a.eLbhX59K(null);
            }
        }

        @Override // androidx.camera.core.impl.NUIvmoc
        public void eLbhX59K(int i10, androidx.camera.core.impl.AXWzg4r aXWzg4r) {
            androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR = this.eszJ2B0a;
            if (mY3jR != null) {
                mY3jR.osx7Pl0E(new androidx.camera.core.impl.AfGFIA.RFQ3AA8(aXWzg4r));
            }
        }

        @Override // androidx.camera.core.impl.NUIvmoc
        public void eszJ2B0a(int i10) {
            androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR = this.eszJ2B0a;
            if (mY3jR != null) {
                mY3jR.osx7Pl0E(new nuw20tz.VVpVRy.MY3jR("Camera is closed"));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class MY3jR extends androidx.camera.core.impl.NUIvmoc {
        public final /* synthetic */ androidx.concurrent.futures.RFQ3AA8.MY3jR eszJ2B0a;

        public MY3jR(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // androidx.camera.core.impl.NUIvmoc
        public void aXYSYCVY(int i10, androidx.camera.core.impl.PGzD6265 pGzD6265) {
            androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR = this.eszJ2B0a;
            if (mY3jR != null) {
                mY3jR.eLbhX59K(pGzD6265);
            }
        }

        @Override // androidx.camera.core.impl.NUIvmoc
        public void eLbhX59K(int i10, androidx.camera.core.impl.AXWzg4r aXWzg4r) {
            androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR = this.eszJ2B0a;
            if (mY3jR != null) {
                mY3jR.osx7Pl0E(new androidx.camera.core.impl.AfGFIA.RFQ3AA8(aXWzg4r));
            }
        }

        @Override // androidx.camera.core.impl.NUIvmoc
        public void eszJ2B0a(int i10) {
            androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR = this.eszJ2B0a;
            if (mY3jR != null) {
                mY3jR.osx7Pl0E(new nuw20tz.VVpVRy.MY3jR("Camera is closed"));
            }
        }
    }

    public EmRtIy(LksRT6 lksRT6, ScheduledExecutorService scheduledExecutorService, Executor executor, androidx.camera.core.impl.DuA2vx duA2vx) {
        MeteringRectangle[] meteringRectangleArr = c1pvtY;
        this.rJCQt16 = meteringRectangleArr;
        this.jAM6dcNA = meteringRectangleArr;
        this.rtsRj = meteringRectangleArr;
        this.oyaOvpOs = null;
        this.n84TFkA9 = null;
        this.bsO5Vo = false;
        this.sMxPLer = null;
        this.eszJ2B0a = lksRT6;
        this.aXYSYCVY = executor;
        this.eLbhX59K = scheduledExecutorService;
        this.osx7Pl0E = new pahtxf.VVpVRy(duA2vx);
    }

    public static /* synthetic */ void aXYSYCVY(EmRtIy emRtIy, boolean z10, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        emRtIy.eszJ2B0a.gbFHS2(emRtIy.sMxPLer);
        emRtIy.bsO5Vo = z10;
        emRtIy.sMxPLer(mY3jR);
    }

    public static int ceTXybVl(int i10, int i11, int i12) {
        return Math.min(Math.max(i10, i12), i11);
    }

    public static /* synthetic */ Object eLbhX59K(final EmRtIy emRtIy, final nuw20tz.UjGBKKw ujGBKKw, final long j10, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        emRtIy.aXYSYCVY.execute(new Runnable() { // from class: w1kfa9.Ncz6mJ
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.fIz14cTt(mY3jR, ujGBKKw, j10);
            }
        });
        return "startFocusAndMetering";
    }

    public static boolean egsKh(nuw20tz.ZIAa4n zIAa4n) {
        return zIAa4n.eLbhX59K() >= 0.0f && zIAa4n.eLbhX59K() <= 1.0f && zIAa4n.zDWsfFRp() >= 0.0f && zIAa4n.zDWsfFRp() <= 1.0f;
    }

    public static /* synthetic */ boolean eszJ2B0a(EmRtIy emRtIy, int i10, long j10, TotalCaptureResult totalCaptureResult) {
        emRtIy.getClass();
        if (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)).intValue() != i10 || !LksRT6.zlPyDfl(totalCaptureResult, j10)) {
            return false;
        }
        emRtIy.oyaOvpOs();
        return true;
    }

    public static MeteringRectangle jdF33N(nuw20tz.ZIAa4n zIAa4n, PointF pointF, Rect rect) {
        int iWidth = (int) (rect.left + (pointF.x * rect.width()));
        int iHeight = (int) (rect.top + (pointF.y * rect.height()));
        int iEszJ2B0a = ((int) (zIAa4n.eszJ2B0a() * rect.width())) / 2;
        int iEszJ2B0a2 = ((int) (zIAa4n.eszJ2B0a() * rect.height())) / 2;
        Rect rect2 = new Rect(iWidth - iEszJ2B0a, iHeight - iEszJ2B0a2, iWidth + iEszJ2B0a, iHeight + iEszJ2B0a2);
        rect2.left = ceTXybVl(rect2.left, rect.right, rect.left);
        rect2.right = ceTXybVl(rect2.right, rect.right, rect.left);
        rect2.top = ceTXybVl(rect2.top, rect.bottom, rect.top);
        rect2.bottom = ceTXybVl(rect2.bottom, rect.bottom, rect.top);
        return new MeteringRectangle(rect2, 1000);
    }

    public static /* synthetic */ boolean oZ7qYn(EmRtIy emRtIy, long j10, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR, TotalCaptureResult totalCaptureResult) {
        emRtIy.getClass();
        boolean z10 = ((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_MODE)).intValue() == 5;
        nuw20tz.BcXKTU.eszJ2B0a("FocusMeteringControl", "enableExternalFlashAeMode: isAeModeExternalFlash = " + z10);
        if (z10 != emRtIy.bsO5Vo || !LksRT6.zlPyDfl(totalCaptureResult, j10)) {
            return false;
        }
        nuw20tz.BcXKTU.eszJ2B0a("FocusMeteringControl", "enableExternalFlashAeMode: session updated with isAeModeExternalFlash = " + z10);
        if (mY3jR != null) {
            mY3jR.eLbhX59K(null);
        }
        return true;
    }

    public static /* synthetic */ Object osx7Pl0E(final EmRtIy emRtIy, final boolean z10, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        emRtIy.aXYSYCVY.execute(new Runnable() { // from class: w1kfa9.TYys0Y
            @Override // java.lang.Runnable
            public final void run() {
                EmRtIy.aXYSYCVY(this.njNibPNp, z10, mY3jR);
            }
        });
        return "enableExternalFlashAeMode";
    }

    public static /* synthetic */ void q1ORKN(EmRtIy emRtIy, long j10) {
        if (j10 == emRtIy.qLLw0g) {
            emRtIy.rJCQt16();
        }
    }

    public static /* synthetic */ boolean qLLw0g(EmRtIy emRtIy, boolean z10, long j10, TotalCaptureResult totalCaptureResult) {
        emRtIy.getClass();
        Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
        if (emRtIy.sgXstV()) {
            if (!z10 || num == null) {
                emRtIy.uTIfLNK0 = true;
                emRtIy.q1ORKN = true;
            } else if (emRtIy.oZ7qYn.intValue() == 3) {
                if (num.intValue() == 4) {
                    emRtIy.uTIfLNK0 = true;
                    emRtIy.q1ORKN = true;
                } else if (num.intValue() == 5) {
                    emRtIy.uTIfLNK0 = false;
                    emRtIy.q1ORKN = true;
                }
            }
        }
        if (emRtIy.q1ORKN && LksRT6.zlPyDfl(totalCaptureResult, j10)) {
            emRtIy.rtsRj(emRtIy.uTIfLNK0);
            return true;
        }
        if (!emRtIy.oZ7qYn.equals(num) && num != null) {
            emRtIy.oZ7qYn = num;
        }
        return false;
    }

    public static /* synthetic */ Object rjljd6i(final EmRtIy emRtIy, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        emRtIy.aXYSYCVY.execute(new Runnable() { // from class: w1kfa9.CkUmZ9
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.m7KrVcu(mY3jR);
            }
        });
        return "triggerAePrecapture";
    }

    public static PointF wtGiK9b(nuw20tz.ZIAa4n zIAa4n, Rational rational, Rational rational2, int i10, pahtxf.VVpVRy vVpVRy) {
        if (zIAa4n.aXYSYCVY() != null) {
            rational2 = zIAa4n.aXYSYCVY();
        }
        PointF pointFEszJ2B0a = vVpVRy.eszJ2B0a(zIAa4n, i10);
        if (!rational2.equals(rational)) {
            if (rational2.compareTo(rational) > 0) {
                float fDoubleValue = (float) (rational2.doubleValue() / rational.doubleValue());
                pointFEszJ2B0a.y = (((float) ((((double) fDoubleValue) - 1.0d) / 2.0d)) + pointFEszJ2B0a.y) * (1.0f / fDoubleValue);
                return pointFEszJ2B0a;
            }
            float fDoubleValue2 = (float) (rational.doubleValue() / rational2.doubleValue());
            pointFEszJ2B0a.x = (((float) ((((double) fDoubleValue2) - 1.0d) / 2.0d)) + pointFEszJ2B0a.x) * (1.0f / fDoubleValue2);
        }
        return pointFEszJ2B0a;
    }

    public static /* synthetic */ void zPJpxWz(EmRtIy emRtIy, long j10) {
        if (j10 == emRtIy.qLLw0g) {
            emRtIy.uTIfLNK0 = false;
            emRtIy.rtsRj(false);
        }
    }

    public kh5243.N1vNRFSd aNB31q(final nuw20tz.UjGBKKw ujGBKKw, final long j10) {
        return androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: w1kfa9.QwG7ExJ
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return EmRtIy.eLbhX59K(this.eszJ2B0a, ujGBKKw, j10, mY3jR);
            }
        });
    }

    public kh5243.N1vNRFSd bsO5Vo(final boolean z10) {
        if (Build.VERSION.SDK_INT < 28) {
            return z4yzqcs.SFMiYa.mTWLV(null);
        }
        return this.eszJ2B0a.rrOpSI(5) != 5 ? z4yzqcs.SFMiYa.mTWLV(null) : androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: w1kfa9.XHtY1tQ
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return EmRtIy.osx7Pl0E(this.eszJ2B0a, z10, mY3jR);
            }
        });
    }

    public final void c1pvtY(MeteringRectangle[] meteringRectangleArr, MeteringRectangle[] meteringRectangleArr2, MeteringRectangle[] meteringRectangleArr3, nuw20tz.UjGBKKw ujGBKKw, long j10) {
        final long jAsrpyB;
        this.eszJ2B0a.gbFHS2(this.yxejkub);
        n84TFkA9();
        jAM6dcNA();
        this.rJCQt16 = meteringRectangleArr;
        this.jAM6dcNA = meteringRectangleArr2;
        this.rtsRj = meteringRectangleArr3;
        if (sgXstV()) {
            this.dUI84 = true;
            this.q1ORKN = false;
            this.uTIfLNK0 = false;
            jAsrpyB = this.eszJ2B0a.asrpyB();
            rrOpSI(null, true);
        } else {
            this.dUI84 = false;
            this.q1ORKN = true;
            this.uTIfLNK0 = false;
            jAsrpyB = this.eszJ2B0a.asrpyB();
        }
        this.oZ7qYn = 0;
        final boolean zFk0tr = fk0tr();
        LksRT6.RFQ3AA8 rfq3aa8 = new LksRT6.RFQ3AA8() { // from class: w1kfa9.Pjwub
            @Override // w1kfa9.LksRT6.RFQ3AA8
            public final boolean eszJ2B0a(TotalCaptureResult totalCaptureResult) {
                return EmRtIy.qLLw0g(this.eszJ2B0a, zFk0tr, jAsrpyB, totalCaptureResult);
            }
        };
        this.yxejkub = rfq3aa8;
        this.eszJ2B0a.wtGiK9b(rfq3aa8);
        final long j11 = this.qLLw0g + 1;
        this.qLLw0g = j11;
        Runnable runnable = new Runnable() { // from class: w1kfa9.PUGL0nwi
            @Override // java.lang.Runnable
            public final void run() {
                EmRtIy emRtIy = this.njNibPNp;
                emRtIy.aXYSYCVY.execute(new Runnable() { // from class: w1kfa9.JmDWKvbs
                    @Override // java.lang.Runnable
                    public final void run() {
                        EmRtIy.zPJpxWz(this.njNibPNp, j);
                    }
                });
            }
        };
        ScheduledExecutorService scheduledExecutorService = this.eLbhX59K;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.zPJpxWz = scheduledExecutorService.schedule(runnable, j10, timeUnit);
        if (ujGBKKw.ivfTYNl()) {
            this.rjljd6i = this.eLbhX59K.schedule(new Runnable() { // from class: w1kfa9.Uax1Qkb
                @Override // java.lang.Runnable
                public final void run() {
                    EmRtIy emRtIy = this.njNibPNp;
                    emRtIy.aXYSYCVY.execute(new Runnable() { // from class: w1kfa9.WEiZIW
                        @Override // java.lang.Runnable
                        public final void run() {
                            EmRtIy.q1ORKN(emRtIy, j);
                        }
                    });
                }
            }, ujGBKKw.eszJ2B0a(), timeUnit);
        }
    }

    public void d3penA(boolean z10) {
        if (z10 == this.zDWsfFRp) {
            return;
        }
        this.zDWsfFRp = z10;
        if (this.zDWsfFRp) {
            return;
        }
        rJCQt16();
    }

    public final void eImdmIyv(String str) {
        this.eszJ2B0a.gbFHS2(this.yxejkub);
        androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR = this.oyaOvpOs;
        if (mY3jR != null) {
            mY3jR.osx7Pl0E(new nuw20tz.VVpVRy.MY3jR(str));
            this.oyaOvpOs = null;
        }
    }

    public int eTQUrp() {
        return this.uYRSwDm != 3 ? 4 : 3;
    }

    public void f4bPf(Rational rational) {
        this.ivfTYNl = rational;
    }

    public void fIz14cTt(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR, nuw20tz.UjGBKKw ujGBKKw, long j10) {
        if (!this.zDWsfFRp) {
            mY3jR.osx7Pl0E(new nuw20tz.VVpVRy.MY3jR("Camera is not active."));
            return;
        }
        Rect rectEgsKh = this.eszJ2B0a.egsKh();
        Rational rationalNyeBEo = nyeBEo();
        List listGA0EO = gA0EO(ujGBKKw.eLbhX59K(), this.eszJ2B0a.ydGaB1bU(), rationalNyeBEo, rectEgsKh, 1);
        List listGA0EO2 = gA0EO(ujGBKKw.aXYSYCVY(), this.eszJ2B0a.sgXstV(), rationalNyeBEo, rectEgsKh, 2);
        List listGA0EO3 = gA0EO(ujGBKKw.zDWsfFRp(), this.eszJ2B0a.aNB31q(), rationalNyeBEo, rectEgsKh, 4);
        if (listGA0EO.isEmpty() && listGA0EO2.isEmpty() && listGA0EO3.isEmpty()) {
            mY3jR.osx7Pl0E(new IllegalArgumentException("None of the specified AF/AE/AWB MeteringPoints is supported on this camera."));
            return;
        }
        eImdmIyv("Cancelled by another startFocusAndMetering()");
        mK94T("Cancelled by another startFocusAndMetering()");
        n84TFkA9();
        this.oyaOvpOs = mY3jR;
        MeteringRectangle[] meteringRectangleArr = c1pvtY;
        c1pvtY((MeteringRectangle[]) listGA0EO.toArray(meteringRectangleArr), (MeteringRectangle[]) listGA0EO2.toArray(meteringRectangleArr), (MeteringRectangle[]) listGA0EO3.toArray(meteringRectangleArr), ujGBKKw, j10);
    }

    public final boolean fk0tr() {
        return this.eszJ2B0a.yiLiUsMh(1) == 1;
    }

    public final List gA0EO(List list, int i10, Rational rational, Rect rect, int i11) {
        if (list.isEmpty() || i10 == 0) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        Rational rational2 = new Rational(rect.width(), rect.height());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            nuw20tz.ZIAa4n zIAa4n = (nuw20tz.ZIAa4n) it2.next();
            if (arrayList.size() == i10) {
                break;
            }
            if (egsKh(zIAa4n)) {
                MeteringRectangle meteringRectangleJdF33N = jdF33N(zIAa4n, wtGiK9b(zIAa4n, rational2, rational, i11, this.osx7Pl0E), rect);
                if (meteringRectangleJdF33N.getWidth() != 0 && meteringRectangleJdF33N.getHeight() != 0) {
                    arrayList.add(meteringRectangleJdF33N);
                }
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final void jAM6dcNA() {
        ScheduledFuture scheduledFuture = this.zPJpxWz;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.zPJpxWz = null;
        }
    }

    public final void mK94T(String str) {
        this.eszJ2B0a.gbFHS2(this.mTWLV);
        androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR = this.n84TFkA9;
        if (mY3jR != null) {
            mY3jR.osx7Pl0E(new nuw20tz.VVpVRy.MY3jR(str));
            this.n84TFkA9 = null;
        }
    }

    public void mTWLV(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        mK94T("Cancelled by another cancelFocusAndMetering()");
        eImdmIyv("Cancelled by cancelFocusAndMetering()");
        this.n84TFkA9 = mY3jR;
        n84TFkA9();
        jAM6dcNA();
        if (sgXstV()) {
            yxejkub(true, false);
        }
        MeteringRectangle[] meteringRectangleArr = c1pvtY;
        this.rJCQt16 = meteringRectangleArr;
        this.jAM6dcNA = meteringRectangleArr;
        this.rtsRj = meteringRectangleArr;
        this.dUI84 = false;
        final long jAsrpyB = this.eszJ2B0a.asrpyB();
        if (this.n84TFkA9 != null) {
            final int iYiLiUsMh = this.eszJ2B0a.yiLiUsMh(eTQUrp());
            LksRT6.RFQ3AA8 rfq3aa8 = new LksRT6.RFQ3AA8() { // from class: w1kfa9.JyjRhy
                @Override // w1kfa9.LksRT6.RFQ3AA8
                public final boolean eszJ2B0a(TotalCaptureResult totalCaptureResult) {
                    return EmRtIy.eszJ2B0a(this.eszJ2B0a, iYiLiUsMh, jAsrpyB, totalCaptureResult);
                }
            };
            this.mTWLV = rfq3aa8;
            this.eszJ2B0a.wtGiK9b(rfq3aa8);
        }
    }

    public void myMyVU(int i10) {
        this.uYRSwDm = i10;
    }

    public final void n84TFkA9() {
        ScheduledFuture scheduledFuture = this.rjljd6i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.rjljd6i = null;
        }
    }

    public final Rational nyeBEo() {
        if (this.ivfTYNl != null) {
            return this.ivfTYNl;
        }
        Rect rectEgsKh = this.eszJ2B0a.egsKh();
        return new Rational(rectEgsKh.width(), rectEgsKh.height());
    }

    public final void oyaOvpOs() {
        androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR = this.n84TFkA9;
        if (mY3jR != null) {
            mY3jR.eLbhX59K(null);
            this.n84TFkA9 = null;
        }
    }

    public void rJCQt16() {
        mTWLV(null);
    }

    public void rrOpSI(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR, boolean z10) {
        if (!this.zDWsfFRp) {
            if (mY3jR != null) {
                mY3jR.osx7Pl0E(new nuw20tz.VVpVRy.MY3jR("Camera is not active."));
                return;
            }
            return;
        }
        androidx.camera.core.impl.CuakH3s9.MY3jR mY3jR2 = new androidx.camera.core.impl.CuakH3s9.MY3jR();
        mY3jR2.bsO5Vo(this.uYRSwDm);
        mY3jR2.sMxPLer(true);
        n0wir8t.MY3jR.C1570MY3jR c1570MY3jR = new n0wir8t.MY3jR.C1570MY3jR();
        c1570MY3jR.osx7Pl0E(CaptureRequest.CONTROL_AF_TRIGGER, 1);
        if (z10) {
            c1570MY3jR.dUI84(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(this.eszJ2B0a.rrOpSI(1)), androidx.camera.core.impl.D4KLUvX.RFQ3AA8.HIGH_PRIORITY_REQUIRED);
        }
        mY3jR2.ivfTYNl(c1570MY3jR.eszJ2B0a());
        mY3jR2.eLbhX59K(new MY3jR(mY3jR));
        this.eszJ2B0a.zgyCN88q(Collections.singletonList(mY3jR2.oZ7qYn()));
    }

    public void rtsRj(boolean z10) {
        jAM6dcNA();
        androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR = this.oyaOvpOs;
        if (mY3jR != null) {
            mY3jR.eLbhX59K(nuw20tz.QChIE25g.eszJ2B0a(z10));
            this.oyaOvpOs = null;
        }
    }

    public final void sMxPLer(final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        if (!this.zDWsfFRp) {
            if (mY3jR != null) {
                mY3jR.osx7Pl0E(new nuw20tz.VVpVRy.MY3jR("Camera is not active."));
            }
        } else {
            final long jAsrpyB = this.eszJ2B0a.asrpyB();
            LksRT6.RFQ3AA8 rfq3aa8 = new LksRT6.RFQ3AA8() { // from class: w1kfa9.Kb9URZ
                @Override // w1kfa9.LksRT6.RFQ3AA8
                public final boolean eszJ2B0a(TotalCaptureResult totalCaptureResult) {
                    return EmRtIy.oZ7qYn(this.eszJ2B0a, jAsrpyB, mY3jR, totalCaptureResult);
                }
            };
            this.sMxPLer = rfq3aa8;
            this.eszJ2B0a.wtGiK9b(rfq3aa8);
        }
    }

    public kh5243.N1vNRFSd sVizei() {
        return androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: w1kfa9.ZwLPSrZ
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return EmRtIy.rjljd6i(this.eszJ2B0a, mY3jR);
            }
        });
    }

    public final boolean sgXstV() {
        return this.rJCQt16.length > 0;
    }

    public void uYRSwDm(n0wir8t.MY3jR.C1570MY3jR c1570MY3jR) {
        int iETQUrp = this.dUI84 ? 1 : eTQUrp();
        CaptureRequest.Key key = CaptureRequest.CONTROL_AF_MODE;
        Object objValueOf = Integer.valueOf(this.eszJ2B0a.yiLiUsMh(iETQUrp));
        androidx.camera.core.impl.D4KLUvX.RFQ3AA8 rfq3aa8 = androidx.camera.core.impl.D4KLUvX.RFQ3AA8.REQUIRED;
        c1570MY3jR.dUI84(key, objValueOf, rfq3aa8);
        MeteringRectangle[] meteringRectangleArr = this.rJCQt16;
        if (meteringRectangleArr.length != 0) {
            c1570MY3jR.dUI84(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr, rfq3aa8);
        }
        MeteringRectangle[] meteringRectangleArr2 = this.jAM6dcNA;
        if (meteringRectangleArr2.length != 0) {
            c1570MY3jR.dUI84(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr2, rfq3aa8);
        }
        MeteringRectangle[] meteringRectangleArr3 = this.rtsRj;
        if (meteringRectangleArr3.length != 0) {
            c1570MY3jR.dUI84(CaptureRequest.CONTROL_AWB_REGIONS, meteringRectangleArr3, rfq3aa8);
        }
    }

    public kh5243.N1vNRFSd ydGaB1bU(nuw20tz.UjGBKKw ujGBKKw) {
        return aNB31q(ujGBKKw, SprintConfig.DEFAULT_CACHE_TIMEOUT);
    }

    public void yxejkub(boolean z10, boolean z11) {
        if (this.zDWsfFRp) {
            androidx.camera.core.impl.CuakH3s9.MY3jR mY3jR = new androidx.camera.core.impl.CuakH3s9.MY3jR();
            mY3jR.sMxPLer(true);
            mY3jR.bsO5Vo(this.uYRSwDm);
            n0wir8t.MY3jR.C1570MY3jR c1570MY3jR = new n0wir8t.MY3jR.C1570MY3jR();
            if (z10) {
                c1570MY3jR.osx7Pl0E(CaptureRequest.CONTROL_AF_TRIGGER, 2);
            }
            if (z11) {
                c1570MY3jR.osx7Pl0E(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 2);
            }
            mY3jR.ivfTYNl(c1570MY3jR.eszJ2B0a());
            this.eszJ2B0a.zgyCN88q(Collections.singletonList(mY3jR.oZ7qYn()));
        }
    }

    public boolean z3luKc() {
        return this.bsO5Vo;
    }

    public void m7KrVcu(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        nuw20tz.BcXKTU.eszJ2B0a("FocusMeteringControl", unxpZGuGQEiNMG.PNgrGJY);
        if (!this.zDWsfFRp) {
            if (mY3jR != null) {
                mY3jR.osx7Pl0E(new nuw20tz.VVpVRy.MY3jR("Camera is not active."));
                return;
            }
            return;
        }
        androidx.camera.core.impl.CuakH3s9.MY3jR mY3jR2 = new androidx.camera.core.impl.CuakH3s9.MY3jR();
        mY3jR2.bsO5Vo(this.uYRSwDm);
        mY3jR2.sMxPLer(true);
        n0wir8t.MY3jR.C1570MY3jR c1570MY3jR = new n0wir8t.MY3jR.C1570MY3jR();
        c1570MY3jR.osx7Pl0E(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
        mY3jR2.ivfTYNl(c1570MY3jR.eszJ2B0a());
        mY3jR2.eLbhX59K(new AAnYcst(mY3jR));
        this.eszJ2B0a.zgyCN88q(Collections.singletonList(mY3jR2.oZ7qYn()));
    }
}
