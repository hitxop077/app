package androidx.camera.view;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.os.Handler;
import android.os.Looper;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.impl.GAJbYy;
import androidx.camera.core.impl.PI2oT3rO;
import com.paytm.sprint.sdk.SprintConfig;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import nuw20tz.B7egvu;
import nuw20tz.BcXKTU;
import nuw20tz.FjjWA4N;
import nuw20tz.HUwff;
import nuw20tz.OTtpwH;
import nuw20tz.QeEV5ji;
import nuw20tz.UhFXwfhx;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Lx1jI {
    public static final B7egvu.JQAVH sVizei = new MY3jR();
    public final Map aNB31q;
    public int aXYSYCVY;
    public ItX6BnZf bsO5Vo;
    public HUwff.RFQ3AA8 c1pvtY;
    public final VI3TfJlk ceTXybVl;
    public final VI3TfJlk d3penA;
    public v2muo1.RFQ3AA8 dUI84;
    public final EY5bX eImdmIyv;
    public RFQ3AA8 eLbhX59K;
    public int eTQUrp;
    public final androidx.lifecycle.ZKBAd egsKh;
    public nuw20tz.JmXmcSi eszJ2B0a;
    public final VI3TfJlk f4bPf;
    public long fIz14cTt;
    public final VVpVRy fk0tr;
    public final VVpVRy gA0EO;
    public B7egvu ivfTYNl;
    public nuw20tz.AfGFIA jAM6dcNA;
    public AAnYcst jdF33N;
    nuw20tz.CWlPQz9u mImageAnalysis;
    public final EY5bX.AAnYcst mK94T;
    HUwff mPreview;
    public dyzrs.U080F mTWLV;
    public final Set myMyVU;
    public nuw20tz.Bv3FS n84TFkA9;
    public boolean nyeBEo;
    public Executor oZ7qYn;
    public RFQ3AA8 osx7Pl0E;
    public Range oyaOvpOs;
    public RFQ3AA8 q1ORKN;
    public nuw20tz.CWlPQz9u.MY3jR qLLw0g;
    public int rJCQt16;
    public Executor rjljd6i;
    public nuw20tz.AfGFIA rtsRj;
    public OTtpwH sMxPLer;
    public final Context sgXstV;
    public v2muo1.RFQ3AA8 uTIfLNK0;
    public dyzrs.CWlPQz9u uYRSwDm;
    public boolean wtGiK9b;
    public final kh5243.N1vNRFSd ydGaB1bU;
    public Map yxejkub;
    public final androidx.lifecycle.AfGFIA z3luKc;
    public v2muo1.RFQ3AA8 zDWsfFRp;
    public Executor zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class AAnYcst implements z4yzqcs.RFQ3AA8 {
        public final PointF aXYSYCVY;
        public final androidx.lifecycle.AfGFIA eLbhX59K;
        public boolean eszJ2B0a = false;
        public final Object zDWsfFRp = new Object();

        public AAnYcst(PointF pointF, androidx.lifecycle.AfGFIA afGFIA) {
            this.aXYSYCVY = pointF;
            this.eLbhX59K = afGFIA;
        }

        @Override // z4yzqcs.RFQ3AA8
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void onSuccess(nuw20tz.QChIE25g qChIE25g) {
            synchronized (this.zDWsfFRp) {
                try {
                    if (this.eszJ2B0a) {
                        return;
                    }
                    if (qChIE25g == null) {
                        return;
                    }
                    BcXKTU.eszJ2B0a("CameraController", "Tap-to-focus onSuccess: " + qChIE25g.eLbhX59K());
                    this.eLbhX59K.postValue(new QLaNltKD(qChIE25g.eLbhX59K() ? 2 : 3, this.aXYSYCVY));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void eLbhX59K() {
            synchronized (this.zDWsfFRp) {
                try {
                    if (this.eszJ2B0a) {
                        return;
                    }
                    BcXKTU.eszJ2B0a("CameraController", "Tap-to-focus reset.");
                    this.eLbhX59K.postValue(new QLaNltKD(0, null));
                    this.eszJ2B0a = true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void eszJ2B0a() {
            synchronized (this.zDWsfFRp) {
                this.eszJ2B0a = true;
            }
        }

        @Override // z4yzqcs.RFQ3AA8
        public void onFailure(Throwable th2) {
            synchronized (this.zDWsfFRp) {
                try {
                    if (this.eszJ2B0a) {
                        return;
                    }
                    if (!(th2 instanceof nuw20tz.VVpVRy.MY3jR)) {
                        BcXKTU.aXYSYCVY("CameraController", "Tap-to-focus failed.", th2);
                        this.eLbhX59K.postValue(new QLaNltKD(4, this.aXYSYCVY));
                    } else {
                        BcXKTU.aXYSYCVY("CameraController", "Tap-to-focus canceled", th2);
                        this.eLbhX59K.postValue(new QLaNltKD(0, null));
                        eszJ2B0a();
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class RFQ3AA8 {
        public final Size aXYSYCVY;
        public final int eszJ2B0a;

        public RFQ3AA8(Size size) {
            wodoxfe.HicDZW.dUI84(size);
            this.eszJ2B0a = -1;
            this.aXYSYCVY = size;
        }

        public Size aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public int eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public String toString() {
            return "aspect ratio: " + this.eszJ2B0a + " resolution: " + this.aXYSYCVY;
        }
    }

    public Lx1jI(Context context) {
        this(context, z4yzqcs.SFMiYa.c1pvtY(cfd8oos.Lx1jI.ivfTYNl(context), new cep38wc.MY3jR() { // from class: androidx.camera.view.N1vNRFSd
            @Override // cep38wc.MY3jR
            public final Object apply(Object obj) {
                return new GMtmhHQ((cfd8oos.Lx1jI) obj);
            }
        }, dqrdahh.MY3jR.eszJ2B0a()));
    }

    public static /* synthetic */ void aXYSYCVY(Lx1jI lx1jI, int i10) {
        lx1jI.eTQUrp = i10;
        lx1jI.mImageAnalysis.asrpyB(i10);
        lx1jI.ivfTYNl.xAepMXB(i10);
        lx1jI.uYRSwDm.wzitIAJ8(i10);
    }

    public static /* synthetic */ void eLbhX59K(Lx1jI lx1jI, int i10, int i11) {
        lx1jI.aXYSYCVY = i10;
        BcXKTU.q1ORKN("CameraController", "setEnabledUseCases: failed to enable use cases properly for enabledUseCases = " + Integer.toBinaryString(i11) + ", restoring back previous values " + Integer.toBinaryString(i10));
    }

    public static /* synthetic */ Void eszJ2B0a(Lx1jI lx1jI, ItX6BnZf itX6BnZf) {
        lx1jI.bsO5Vo = itX6BnZf;
        lx1jI.gbFHS2();
        lx1jI.oqgjooY();
        return null;
    }

    public void aNB31q(Executor executor, nuw20tz.CWlPQz9u.MY3jR mY3jR) {
        irvr1b.LksRT6.aXYSYCVY();
        nuw20tz.CWlPQz9u.MY3jR mY3jR2 = this.qLLw0g;
        if (mY3jR2 == mY3jR && this.rjljd6i == executor) {
            return;
        }
        this.rjljd6i = executor;
        this.qLLw0g = mY3jR;
        this.mImageAnalysis.ax4dV(executor, mY3jR);
        myMyVU(mY3jR2, mY3jR);
    }

    public final void ajI4U() {
        if (nyeBEo()) {
            this.bsO5Vo.eszJ2B0a(this.uYRSwDm);
        }
        this.uYRSwDm = uTIfLNK0();
    }

    public abstract nuw20tz.Bv3FS akPTh9t();

    public final void baBvqf() {
        irvr1b.LksRT6.aXYSYCVY();
    }

    public ntxkiwl.MY3jR bsO5Vo() {
        Map map = this.aNB31q;
        ntxkiwl.MY3jR.EnumC2137MY3jR enumC2137MY3jR = ntxkiwl.MY3jR.EnumC2137MY3jR.SCREEN_FLASH_VIEW;
        if (map.get(enumC2137MY3jR) != null) {
            return (ntxkiwl.MY3jR) this.aNB31q.get(enumC2137MY3jR);
        }
        Map map2 = this.aNB31q;
        ntxkiwl.MY3jR.EnumC2137MY3jR enumC2137MY3jR2 = ntxkiwl.MY3jR.EnumC2137MY3jR.PREVIEW_VIEW;
        if (map2.get(enumC2137MY3jR2) != null) {
            return (ntxkiwl.MY3jR) this.aNB31q.get(enumC2137MY3jR2);
        }
        return null;
    }

    public void bzHsCEa(ntxkiwl.MY3jR mY3jR) {
        ntxkiwl.MY3jR mY3jRBsO5Vo = bsO5Vo();
        this.aNB31q.put(mY3jR.eszJ2B0a(), mY3jR);
        ntxkiwl.MY3jR mY3jRBsO5Vo2 = bsO5Vo();
        if (mY3jRBsO5Vo2 == null || mY3jRBsO5Vo2.equals(mY3jRBsO5Vo)) {
            return;
        }
        rCZ0V();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    /* JADX WARN: Code duplicated, block: B:28:0x006f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0070  */
    /* JADX WARN: Code duplicated, block: B:31:0x0078 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0079 A[RETURN] */
    public final int c1pvtY(OTtpwH oTtpwH) {
        int iYxejkub;
        boolean z10;
        int iEszJ2B0a;
        Rational rationalEszJ2B0a;
        int iAXYSYCVY = oTtpwH == null ? 0 : irvr1b.RFQ3AA8.aXYSYCVY(oTtpwH.eLbhX59K());
        try {
            ItX6BnZf itX6BnZf = this.bsO5Vo;
            if (itX6BnZf != null) {
                nuw20tz.AXWzg4r aXWzg4rELbhX59K = itX6BnZf.eLbhX59K(this.eszJ2B0a);
                iYxejkub = aXWzg4rELbhX59K.yxejkub();
                try {
                    if (aXWzg4rELbhX59K.eszJ2B0a() != 1) {
                        z10 = false;
                    }
                } catch (IllegalArgumentException e10) {
                    e = e10;
                    BcXKTU.uTIfLNK0("CameraController", "Failed to retrieve CameraInfo for selector: " + n84TFkA9(this.eszJ2B0a), e);
                }
                iEszJ2B0a = irvr1b.RFQ3AA8.eszJ2B0a(iAXYSYCVY, iYxejkub, z10);
                rationalEszJ2B0a = oTtpwH.eszJ2B0a();
                if (iEszJ2B0a != 90 || iEszJ2B0a == 270) {
                    rationalEszJ2B0a = new Rational(rationalEszJ2B0a.getDenominator(), rationalEszJ2B0a.getNumerator());
                }
                if (rationalEszJ2B0a.equals(irvr1b.MY3jR.eszJ2B0a)) {
                    return 0;
                }
                if (rationalEszJ2B0a.equals(irvr1b.MY3jR.eLbhX59K)) {
                    return 1;
                }
                return -1;
            }
            iYxejkub = 0;
        } catch (IllegalArgumentException e11) {
            e = e11;
            iYxejkub = 0;
        }
        z10 = true;
        iEszJ2B0a = irvr1b.RFQ3AA8.eszJ2B0a(iAXYSYCVY, iYxejkub, z10);
        rationalEszJ2B0a = oTtpwH.eszJ2B0a();
        if (iEszJ2B0a != 90) {
            rationalEszJ2B0a = new Rational(rationalEszJ2B0a.getDenominator(), rationalEszJ2B0a.getNumerator());
        } else {
            rationalEszJ2B0a = new Rational(rationalEszJ2B0a.getDenominator(), rationalEszJ2B0a.getNumerator());
        }
        if (rationalEszJ2B0a.equals(irvr1b.MY3jR.eszJ2B0a)) {
            return 0;
        }
        if (rationalEszJ2B0a.equals(irvr1b.MY3jR.eLbhX59K)) {
            return 1;
        }
        return -1;
    }

    public boolean ceTXybVl() {
        irvr1b.LksRT6.aXYSYCVY();
        return egsKh(4);
    }

    public final void cn2fu(Integer num, Integer num2, Integer num3) {
        nuw20tz.CWlPQz9u.MY3jR mY3jR;
        irvr1b.LksRT6.aXYSYCVY();
        if (nyeBEo()) {
            this.bsO5Vo.eszJ2B0a(this.mImageAnalysis);
        }
        nuw20tz.CWlPQz9u cWlPQz9uRjljd6i = rjljd6i(num, num2, num3);
        this.mImageAnalysis = cWlPQz9uRjljd6i;
        Executor executor = this.rjljd6i;
        if (executor == null || (mY3jR = this.qLLw0g) == null) {
            return;
        }
        cWlPQz9uRjljd6i.ax4dV(executor, mY3jR);
    }

    public void d3penA(float f10) {
        if (!eTQUrp()) {
            BcXKTU.q1ORKN("CameraController", "Use cases not attached to camera.");
            return;
        }
        if (!this.nyeBEo) {
            BcXKTU.eszJ2B0a("CameraController", "Pinch to zoom disabled.");
            return;
        }
        BcXKTU.eszJ2B0a("CameraController", "Pinch to zoom with scale: " + f10);
        QeEV5ji qeEV5ji = (QeEV5ji) mK94T().getValue();
        if (qeEV5ji == null) {
            return;
        }
        kOOHmYh(Math.min(Math.max(qeEV5ji.zDWsfFRp() * wZvYQ(f10), qeEV5ji.eLbhX59K()), qeEV5ji.eszJ2B0a()));
    }

    public final void dUI84(PI2oT3rO.MY3jR mY3jR, v2muo1.RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9) {
        v2muo1.MY3jR mY3jREImdmIyv;
        if (rfq3aa8 != null) {
            mY3jR.osx7Pl0E(rfq3aa8);
            return;
        }
        if (rfq3aa9 != null) {
            jNLC3lHE(mY3jR, rfq3aa9);
            return;
        }
        OTtpwH oTtpwH = this.sMxPLer;
        if (oTtpwH == null || (mY3jREImdmIyv = eImdmIyv(oTtpwH)) == null) {
            return;
        }
        mY3jR.osx7Pl0E(new v2muo1.RFQ3AA8.MY3jR().zDWsfFRp(mY3jREImdmIyv).eszJ2B0a());
    }

    public final void dhljW() {
        if (this.eImdmIyv.eszJ2B0a(dqrdahh.MY3jR.zDWsfFRp(), this.mK94T)) {
            return;
        }
        BcXKTU.q1ORKN("CameraController", "The device cannot detect rotation changes.");
    }

    public final void e13FQ6() {
        if (nyeBEo()) {
            this.bsO5Vo.eszJ2B0a(this.mPreview);
        }
        HUwff hUwffQLLw0g = qLLw0g();
        this.mPreview = hUwffQLLw0g;
        HUwff.RFQ3AA8 rfq3aa8 = this.c1pvtY;
        if (rfq3aa8 != null) {
            hUwffQLLw0g.iQPti(rfq3aa8);
        }
    }

    public final v2muo1.MY3jR eImdmIyv(OTtpwH oTtpwH) {
        int iC1pvtY = c1pvtY(oTtpwH);
        if (iC1pvtY != -1) {
            return new v2muo1.MY3jR(iC1pvtY, 1);
        }
        return null;
    }

    public final boolean eTQUrp() {
        return this.n84TFkA9 != null;
    }

    public final boolean egsKh(int i10) {
        return (i10 & this.aXYSYCVY) != 0;
    }

    public void f4bPf(FjjWA4N fjjWA4N, float f10, float f11) {
        if (!eTQUrp()) {
            BcXKTU.q1ORKN("CameraController", "Use cases not attached to camera.");
            return;
        }
        if (!this.wtGiK9b) {
            BcXKTU.eszJ2B0a("CameraController", "Tap to focus disabled. ");
            return;
        }
        PointF pointF = new PointF(f10, f11);
        nuw20tz.UjGBKKw ujGBKKwOZ7qYn = oZ7qYn(fjjWA4N, pointF);
        BcXKTU.eszJ2B0a("CameraController", "Tap to focus started: " + f10 + ", " + f11);
        AAnYcst aAnYcst = this.jdF33N;
        if (aAnYcst != null) {
            aAnYcst.eszJ2B0a();
        }
        this.z3luKc.postValue(new QLaNltKD(1, pointF));
        final AAnYcst aAnYcst2 = new AAnYcst(pointF, this.z3luKc);
        this.jdF33N = aAnYcst2;
        z4yzqcs.SFMiYa.zPJpxWz(this.n84TFkA9.eszJ2B0a().uYRSwDm(ujGBKKwOZ7qYn), aAnYcst2, dqrdahh.MY3jR.eszJ2B0a());
        long millis = TimeUnit.NANOSECONDS.toMillis(this.fIz14cTt);
        BcXKTU.eszJ2B0a("CameraController", "Tap to focus auto cancel duration: " + millis + " ms");
        if (millis > 0) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: androidx.camera.view.LNd998w
                @Override // java.lang.Runnable
                public final void run() {
                    aAnYcst2.eLbhX59K();
                }
            }, millis);
        }
    }

    public void fIz14cTt(RFQ3AA8 rfq3aa8) {
        irvr1b.LksRT6.aXYSYCVY();
        if (gA0EO(this.q1ORKN, rfq3aa8)) {
            return;
        }
        this.q1ORKN = rfq3aa8;
        cn2fu(Integer.valueOf(this.mImageAnalysis.e13FQ6()), Integer.valueOf(this.mImageAnalysis.ajI4U()), Integer.valueOf(this.mImageAnalysis.iQPti()));
        oqgjooY();
    }

    public final boolean fk0tr() {
        return (this.c1pvtY == null || this.sMxPLer == null) ? false : true;
    }

    public final boolean gA0EO(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9) {
        if (rfq3aa8 == rfq3aa9) {
            return true;
        }
        return rfq3aa8 != null && rfq3aa8.equals(rfq3aa9);
    }

    public void gOqrBax(RFQ3AA8 rfq3aa8) {
        irvr1b.LksRT6.aXYSYCVY();
        if (gA0EO(this.eLbhX59K, rfq3aa8)) {
            return;
        }
        this.eLbhX59K = rfq3aa8;
        e13FQ6();
        oqgjooY();
    }

    public final void gbFHS2() {
        e13FQ6();
        qCP0O(Integer.valueOf(rtsRj()));
        cn2fu(Integer.valueOf(this.mImageAnalysis.e13FQ6()), Integer.valueOf(this.mImageAnalysis.ajI4U()), Integer.valueOf(this.mImageAnalysis.iQPti()));
        ajI4U();
    }

    public kh5243.N1vNRFSd hOK23P5(float f10) {
        irvr1b.LksRT6.aXYSYCVY();
        return !eTQUrp() ? this.d3penA.eLbhX59K(Float.valueOf(f10)) : this.n84TFkA9.eszJ2B0a().zDWsfFRp(f10);
    }

    public void htsFy(Runnable runnable) {
        try {
            this.n84TFkA9 = akPTh9t();
            if (!eTQUrp()) {
                BcXKTU.eszJ2B0a("CameraController", "Use cases not attached to camera.");
                return;
            }
            this.gA0EO.eLbhX59K(this.n84TFkA9.aXYSYCVY().uYRSwDm());
            this.fk0tr.eLbhX59K(this.n84TFkA9.aXYSYCVY().sMxPLer());
            this.ceTXybVl.aXYSYCVY(new cep38wc.MY3jR() { // from class: androidx.camera.view.MY3jR
                @Override // cep38wc.MY3jR
                public final Object apply(Object obj) {
                    return this.eszJ2B0a.uYRSwDm(((Boolean) obj).booleanValue());
                }
            });
            this.d3penA.aXYSYCVY(new cep38wc.MY3jR() { // from class: androidx.camera.view.AAnYcst
                @Override // cep38wc.MY3jR
                public final Object apply(Object obj) {
                    return this.eszJ2B0a.hOK23P5(((Float) obj).floatValue());
                }
            });
            this.f4bPf.aXYSYCVY(new cep38wc.MY3jR() { // from class: androidx.camera.view.RFQ3AA8
                @Override // cep38wc.MY3jR
                public final Object apply(Object obj) {
                    return this.eszJ2B0a.kOOHmYh(((Float) obj).floatValue());
                }
            });
        } catch (RuntimeException e10) {
            if (runnable != null) {
                runnable.run();
            }
            throw e10;
        }
    }

    public void iQPti(Matrix matrix) {
        irvr1b.LksRT6.aXYSYCVY();
        nuw20tz.CWlPQz9u.MY3jR mY3jR = this.qLLw0g;
        if (mY3jR != null && mY3jR.eLbhX59K() == 1) {
            this.qLLw0g.eszJ2B0a(matrix);
        }
    }

    public void ivfTYNl(HUwff.RFQ3AA8 rfq3aa8, OTtpwH oTtpwH) {
        irvr1b.LksRT6.aXYSYCVY();
        if (this.c1pvtY != rfq3aa8) {
            this.c1pvtY = rfq3aa8;
            this.mPreview.iQPti(rfq3aa8);
        }
        boolean z10 = this.sMxPLer == null || eImdmIyv(oTtpwH) != eImdmIyv(this.sMxPLer);
        this.sMxPLer = oTtpwH;
        dhljW();
        if (z10) {
            gbFHS2();
        }
        oqgjooY();
    }

    public int jAM6dcNA() {
        irvr1b.LksRT6.aXYSYCVY();
        return this.ivfTYNl.pIeOLUO0();
    }

    public final void jNLC3lHE(PI2oT3rO.MY3jR mY3jR, RFQ3AA8 rfq3aa8) {
        if (rfq3aa8 == null) {
            return;
        }
        if (rfq3aa8.aXYSYCVY() != null) {
            mY3jR.eLbhX59K(rfq3aa8.aXYSYCVY());
            return;
        }
        if (rfq3aa8.eszJ2B0a() != -1) {
            mY3jR.zDWsfFRp(rfq3aa8.eszJ2B0a());
            return;
        }
        BcXKTU.eLbhX59K("CameraController", "Invalid target surface size. " + rfq3aa8);
    }

    public boolean jdF33N() {
        irvr1b.LksRT6.aXYSYCVY();
        return egsKh(1);
    }

    public kh5243.N1vNRFSd kOOHmYh(float f10) {
        irvr1b.LksRT6.aXYSYCVY();
        return !eTQUrp() ? this.f4bPf.eLbhX59K(Float.valueOf(f10)) : this.n84TFkA9.eszJ2B0a().osx7Pl0E(f10);
    }

    public void m7KrVcu(int i10) {
        irvr1b.LksRT6.aXYSYCVY();
        if (this.ivfTYNl.k1RnCK1W() == i10) {
            return;
        }
        qCP0O(Integer.valueOf(i10));
        oqgjooY();
    }

    public androidx.lifecycle.ZKBAd mK94T() {
        irvr1b.LksRT6.aXYSYCVY();
        return this.gA0EO;
    }

    public nuw20tz.AXWzg4r mTWLV() {
        irvr1b.LksRT6.aXYSYCVY();
        nuw20tz.Bv3FS bv3FS = this.n84TFkA9;
        if (bv3FS == null) {
            return null;
        }
        return bv3FS.aXYSYCVY();
    }

    public final void myMyVU(nuw20tz.CWlPQz9u.MY3jR mY3jR, nuw20tz.CWlPQz9u.MY3jR mY3jR2) {
        if (Objects.equals(mY3jR == null ? null : mY3jR.aXYSYCVY(), mY3jR2 != null ? mY3jR2.aXYSYCVY() : null)) {
            return;
        }
        cn2fu(Integer.valueOf(this.mImageAnalysis.e13FQ6()), Integer.valueOf(this.mImageAnalysis.ajI4U()), Integer.valueOf(this.mImageAnalysis.iQPti()));
        oqgjooY();
    }

    public final String n84TFkA9(nuw20tz.JmXmcSi jmXmcSi) {
        if (jmXmcSi == null) {
            return p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        }
        StringBuilder sb2 = new StringBuilder("CameraSelector{");
        Integer numZDWsfFRp = jmXmcSi.zDWsfFRp();
        if (numZDWsfFRp != null) {
            int iIntValue = numZDWsfFRp.intValue();
            if (iIntValue == 0) {
                sb2.append("lensFacing=FRONT");
            } else if (iIntValue == 1) {
                sb2.append("lensFacing=BACK");
            } else if (iIntValue != 2) {
                sb2.append("lensFacing=UNKNOWN(");
                sb2.append(numZDWsfFRp);
                sb2.append(")");
            } else {
                sb2.append("lensFacing=EXTERNAL");
            }
        } else {
            sb2.append("lensFacing=NOT_SPECIFIED");
        }
        sb2.append("}");
        return sb2.toString();
    }

    public final boolean nyeBEo() {
        return this.bsO5Vo != null;
    }

    public final void oFBLnx7() {
        if (jAM6dcNA() == 3) {
            if (bsO5Vo() == null || bsO5Vo().aXYSYCVY() == null) {
                throw new IllegalStateException("No window set in PreviewView despite setting FLASH_MODE_SCREEN");
            }
        }
    }

    public final nuw20tz.UjGBKKw oZ7qYn(FjjWA4N fjjWA4N, PointF pointF) {
        nuw20tz.UjGBKKw.MY3jR mY3jREszJ2B0a = new nuw20tz.UjGBKKw.MY3jR(fjjWA4N.aXYSYCVY(pointF.x, pointF.y, 0.16666667f), 1).eszJ2B0a(fjjWA4N.aXYSYCVY(pointF.x, pointF.y, 0.25f), 2);
        long j10 = this.fIz14cTt;
        return (j10 > 0 ? mY3jREszJ2B0a.ivfTYNl(j10, TimeUnit.NANOSECONDS) : mY3jREszJ2B0a.eLbhX59K()).aXYSYCVY();
    }

    public void oqgjooY() {
        htsFy(null);
    }

    public void osx7Pl0E() {
        irvr1b.LksRT6.aXYSYCVY();
        ItX6BnZf itX6BnZf = this.bsO5Vo;
        if (itX6BnZf != null) {
            itX6BnZf.eszJ2B0a(this.mPreview, this.ivfTYNl, this.mImageAnalysis, this.uYRSwDm);
        }
        this.mPreview.iQPti(null);
        this.n84TFkA9 = null;
        this.c1pvtY = null;
        this.sMxPLer = null;
        pXVfQS();
    }

    public kh5243.N1vNRFSd oyaOvpOs() {
        return this.ydGaB1bU;
    }

    public final void pXVfQS() {
        this.eImdmIyv.eLbhX59K(this.mK94T);
    }

    public UhFXwfhx q1ORKN() {
        if (!nyeBEo()) {
            BcXKTU.eszJ2B0a("CameraController", "Camera not initialized.");
            return null;
        }
        if (!fk0tr()) {
            BcXKTU.eszJ2B0a("CameraController", "PreviewView not attached to CameraController.");
            return null;
        }
        supclA();
        UhFXwfhx.MY3jR mY3jRAXYSYCVY = new UhFXwfhx.MY3jR().aXYSYCVY(this.mPreview);
        if (jdF33N()) {
            mY3jRAXYSYCVY.aXYSYCVY(this.ivfTYNl);
        }
        if (wtGiK9b()) {
            mY3jRAXYSYCVY.aXYSYCVY(this.mImageAnalysis);
        }
        if (ceTXybVl()) {
            mY3jRAXYSYCVY.aXYSYCVY(this.uYRSwDm);
        }
        mY3jRAXYSYCVY.ivfTYNl(this.sMxPLer);
        Iterator it2 = this.myMyVU.iterator();
        while (it2.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            mY3jRAXYSYCVY.eszJ2B0a(null);
        }
        return mY3jRAXYSYCVY.eLbhX59K();
    }

    public final void qCP0O(Integer num) {
        if (nyeBEo()) {
            this.bsO5Vo.eszJ2B0a(this.ivfTYNl);
        }
        int iPIeOLUO0 = this.ivfTYNl.pIeOLUO0();
        this.ivfTYNl = zPJpxWz(num);
        sVizei(iPIeOLUO0);
    }

    public final HUwff qLLw0g() {
        HUwff.MY3jR mY3jR = new HUwff.MY3jR();
        dUI84(mY3jR, this.zDWsfFRp, this.eLbhX59K);
        mY3jR.qLLw0g(this.rtsRj);
        return mY3jR.dUI84();
    }

    public void rCZ0V() {
        ntxkiwl.MY3jR mY3jRBsO5Vo = bsO5Vo();
        if (mY3jRBsO5Vo == null) {
            BcXKTU.eszJ2B0a("CameraController", "No ScreenFlash instance set yet, need to wait for controller to be set to either ScreenFlashView or PreviewView");
            this.ivfTYNl.rD35B(sVizei);
            return;
        }
        this.ivfTYNl.rD35B(mY3jRBsO5Vo.aXYSYCVY());
        BcXKTU.eszJ2B0a("CameraController", "Set ScreenFlash instance to ImageCapture, provided by " + mY3jRBsO5Vo.eszJ2B0a().name());
    }

    public nuw20tz.JmXmcSi rJCQt16() {
        irvr1b.LksRT6.aXYSYCVY();
        return this.eszJ2B0a;
    }

    public final nuw20tz.CWlPQz9u rjljd6i(Integer num, Integer num2, Integer num3) {
        nuw20tz.CWlPQz9u.RFQ3AA8 rfq3aa8 = new nuw20tz.CWlPQz9u.RFQ3AA8();
        if (num != null) {
            rfq3aa8.qLLw0g(num.intValue());
        }
        if (num2 != null) {
            rfq3aa8.yxejkub(num2.intValue());
        }
        if (num3 != null) {
            rfq3aa8.mTWLV(num3.intValue());
        }
        dUI84(rfq3aa8, this.uTIfLNK0, this.q1ORKN);
        Executor executor = this.zPJpxWz;
        if (executor != null) {
            rfq3aa8.zPJpxWz(executor);
        }
        int i10 = this.eTQUrp;
        if (i10 != -1) {
            rfq3aa8.eszJ2B0a(i10);
        }
        return rfq3aa8.dUI84();
    }

    public void rrOpSI(RFQ3AA8 rfq3aa8) {
        irvr1b.LksRT6.aXYSYCVY();
        if (gA0EO(this.osx7Pl0E, rfq3aa8)) {
            return;
        }
        this.osx7Pl0E = rfq3aa8;
        qCP0O(Integer.valueOf(rtsRj()));
        oqgjooY();
    }

    public int rtsRj() {
        irvr1b.LksRT6.aXYSYCVY();
        return this.ivfTYNl.k1RnCK1W();
    }

    public androidx.lifecycle.ZKBAd sMxPLer() {
        irvr1b.LksRT6.aXYSYCVY();
        return this.fk0tr;
    }

    public void sVizei(int i10) {
        irvr1b.LksRT6.aXYSYCVY();
        if (i10 == 3) {
            Integer numZDWsfFRp = this.eszJ2B0a.zDWsfFRp();
            if (numZDWsfFRp != null && numZDWsfFRp.intValue() != 0) {
                throw new IllegalArgumentException("Not a front camera despite setting FLASH_MODE_SCREEN");
            }
            rCZ0V();
        }
        this.ivfTYNl.oZuW0(i10);
    }

    public void sgXstV(nuw20tz.JmXmcSi jmXmcSi) {
        irvr1b.LksRT6.aXYSYCVY();
        if (this.eszJ2B0a == jmXmcSi) {
            return;
        }
        Integer numZDWsfFRp = jmXmcSi.zDWsfFRp();
        if (this.ivfTYNl.pIeOLUO0() == 3 && numZDWsfFRp != null && numZDWsfFRp.intValue() != 0) {
            throw new IllegalStateException("Not a front camera despite setting FLASH_MODE_SCREEN");
        }
        final nuw20tz.JmXmcSi jmXmcSi2 = this.eszJ2B0a;
        this.eszJ2B0a = jmXmcSi;
        ItX6BnZf itX6BnZf = this.bsO5Vo;
        if (itX6BnZf == null) {
            return;
        }
        itX6BnZf.eszJ2B0a(this.mPreview, this.ivfTYNl, this.mImageAnalysis, this.uYRSwDm);
        htsFy(new Runnable() { // from class: androidx.camera.view.W7Cnq5
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.eszJ2B0a = jmXmcSi2;
            }
        });
    }

    public final void supclA() {
        if (nyeBEo()) {
            this.bsO5Vo.eszJ2B0a(this.mPreview, this.ivfTYNl, this.mImageAnalysis, this.uYRSwDm);
        }
    }

    public final dyzrs.CWlPQz9u uTIfLNK0() {
        int iC1pvtY;
        dyzrs.AliKj1I.XbU7b xbU7bIvfTYNl = new dyzrs.AliKj1I.XbU7b().ivfTYNl(this.mTWLV);
        OTtpwH oTtpwH = this.sMxPLer;
        if (oTtpwH != null && this.mTWLV == dyzrs.AliKj1I.yRhi0ouT && (iC1pvtY = c1pvtY(oTtpwH)) != -1) {
            xbU7bIvfTYNl.zDWsfFRp(iC1pvtY);
        }
        dyzrs.CWlPQz9u.LNd998w lNd998wQ1ORKN = new dyzrs.CWlPQz9u.LNd998w(xbU7bIvfTYNl.eLbhX59K()).rtsRj(this.oyaOvpOs).uTIfLNK0(this.rJCQt16).q1ORKN(this.jAM6dcNA);
        int i10 = this.eTQUrp;
        if (i10 != -1) {
            lNd998wQ1ORKN.eszJ2B0a(i10);
        }
        return lNd998wQ1ORKN.dUI84();
    }

    public kh5243.N1vNRFSd uYRSwDm(boolean z10) {
        irvr1b.LksRT6.aXYSYCVY();
        return !eTQUrp() ? this.ceTXybVl.eLbhX59K(Boolean.valueOf(z10)) : this.n84TFkA9.eszJ2B0a().bsO5Vo(z10);
    }

    public final float wZvYQ(float f10) {
        return f10 > 1.0f ? ((f10 - 1.0f) * 2.0f) + 1.0f : 1.0f - ((1.0f - f10) * 2.0f);
    }

    public boolean wtGiK9b() {
        irvr1b.LksRT6.aXYSYCVY();
        return egsKh(2);
    }

    public void yRhi0ouT(B7egvu.GU39Hcg gU39Hcg) {
        if (this.eszJ2B0a.zDWsfFRp() == null || gU39Hcg.zDWsfFRp().eLbhX59K()) {
            return;
        }
        gU39Hcg.zDWsfFRp().ivfTYNl(this.eszJ2B0a.zDWsfFRp().intValue() == 0);
    }

    public void ydGaB1bU(final int i10) {
        irvr1b.LksRT6.aXYSYCVY();
        final int i11 = this.aXYSYCVY;
        if (i10 == i11) {
            return;
        }
        this.aXYSYCVY = i10;
        if (!ceTXybVl() && z3luKc()) {
            baBvqf();
        }
        htsFy(new Runnable() { // from class: androidx.camera.view.XbU7b
            @Override // java.lang.Runnable
            public final void run() {
                Lx1jI.eLbhX59K(this.njNibPNp, i11, i10);
            }
        });
    }

    public void yiLiUsMh(boolean z10) {
        irvr1b.LksRT6.aXYSYCVY();
        this.nyeBEo = z10;
    }

    public nuw20tz.VVpVRy yxejkub() {
        irvr1b.LksRT6.aXYSYCVY();
        nuw20tz.Bv3FS bv3FS = this.n84TFkA9;
        if (bv3FS == null) {
            return null;
        }
        return bv3FS.eszJ2B0a();
    }

    public boolean z3luKc() {
        irvr1b.LksRT6.aXYSYCVY();
        return false;
    }

    public final B7egvu zPJpxWz(Integer num) {
        B7egvu.AAnYcst aAnYcst = new B7egvu.AAnYcst();
        if (num != null) {
            aAnYcst.zPJpxWz(num.intValue());
        }
        dUI84(aAnYcst, this.dUI84, this.osx7Pl0E);
        Executor executor = this.oZ7qYn;
        if (executor != null) {
            aAnYcst.uTIfLNK0(executor);
        }
        int i10 = this.eTQUrp;
        if (i10 != -1) {
            aAnYcst.eszJ2B0a(i10);
        }
        return aAnYcst.dUI84();
    }

    public void zlPyDfl(B7egvu.GU39Hcg gU39Hcg, Executor executor, B7egvu.W7Cnq5 w7Cnq5) {
        irvr1b.LksRT6.aXYSYCVY();
        wodoxfe.HicDZW.zPJpxWz(nyeBEo(), "Camera not initialized.");
        wodoxfe.HicDZW.zPJpxWz(jdF33N(), "ImageCapture disabled.");
        oFBLnx7();
        yRhi0ouT(gU39Hcg);
        this.ivfTYNl.sxIF4R1(gU39Hcg, executor, w7Cnq5);
    }

    public Lx1jI(Context context, kh5243.N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = nuw20tz.JmXmcSi.zDWsfFRp;
        this.aXYSYCVY = 3;
        this.yxejkub = new HashMap();
        this.mTWLV = dyzrs.AliKj1I.yRhi0ouT;
        this.rJCQt16 = 0;
        nuw20tz.AfGFIA afGFIA = nuw20tz.AfGFIA.eLbhX59K;
        this.jAM6dcNA = afGFIA;
        this.rtsRj = afGFIA;
        this.oyaOvpOs = GAJbYy.eszJ2B0a;
        this.eTQUrp = -1;
        this.nyeBEo = true;
        this.wtGiK9b = true;
        this.gA0EO = new VVpVRy();
        this.fk0tr = new VVpVRy();
        androidx.lifecycle.AfGFIA afGFIA2 = new androidx.lifecycle.AfGFIA(new QLaNltKD(0, null));
        this.z3luKc = afGFIA2;
        this.egsKh = irvr1b.Bv3FS.eszJ2B0a(afGFIA2, new cep38wc.MY3jR() { // from class: androidx.camera.view.GU39Hcg
            @Override // cep38wc.MY3jR
            public final Object apply(Object obj) {
                return Integer.valueOf(((QLaNltKD) obj).eszJ2B0a());
            }
        });
        this.ceTXybVl = new VI3TfJlk();
        this.d3penA = new VI3TfJlk();
        this.f4bPf = new VI3TfJlk();
        this.myMyVU = new HashSet();
        this.aNB31q = new HashMap();
        this.fIz14cTt = TimeUnit.MILLISECONDS.toNanos(SprintConfig.DEFAULT_CACHE_TIMEOUT);
        Context contextEszJ2B0a = irvr1b.N1vNRFSd.eszJ2B0a(context);
        this.sgXstV = contextEszJ2B0a;
        this.mPreview = qLLw0g();
        this.ivfTYNl = zPJpxWz(null);
        this.mImageAnalysis = rjljd6i(null, null, null);
        this.uYRSwDm = uTIfLNK0();
        this.ydGaB1bU = z4yzqcs.SFMiYa.c1pvtY(n1vNRFSd, new cep38wc.MY3jR() { // from class: androidx.camera.view.HicDZW
            @Override // cep38wc.MY3jR
            public final Object apply(Object obj) {
                return Lx1jI.eszJ2B0a(this.eszJ2B0a, (ItX6BnZf) obj);
            }
        }, dqrdahh.MY3jR.zDWsfFRp());
        this.eImdmIyv = new EY5bX(contextEszJ2B0a);
        this.mK94T = new EY5bX.AAnYcst() { // from class: androidx.camera.view.JQAVH
            @Override // androidx.camera.view.EY5bX.AAnYcst
            public final void eszJ2B0a(int i10) {
                Lx1jI.aXYSYCVY(this.eszJ2B0a, i10);
            }
        };
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements B7egvu.JQAVH {
        @Override // nuw20tz.B7egvu.JQAVH
        public void eszJ2B0a(long j10, B7egvu.Lx1jI lx1jI) {
            lx1jI.onCompleted();
        }

        @Override // nuw20tz.B7egvu.JQAVH
        public void clear() {
        }
    }
}
