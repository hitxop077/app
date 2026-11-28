package cfd8oos;

import android.content.Context;
import androidx.camera.core.impl.EY5bX;
import androidx.camera.core.impl.MCUSO;
import androidx.camera.core.impl.QChIE25g;
import androidx.camera.core.impl.UjGBKKw;
import androidx.lifecycle.RkdvoZ;
import irvr1b.LksRT6;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import nuw20tz.AXWzg4r;
import nuw20tz.Bv3FS;
import nuw20tz.CPitRVD;
import nuw20tz.GMtmhHQ;
import nuw20tz.IGmZk;
import nuw20tz.JmXmcSi;
import nuw20tz.NUIvmoc;
import nuw20tz.O5Z56VT6;
import nuw20tz.Qq2TyU2J;
import nuw20tz.Sk4GIh;
import nuw20tz.UhFXwfhx;
import nuw20tz.ZKBAd;
import z4yzqcs.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 {
    public ZKBAd.AAnYcst aXYSYCVY;
    public Context dUI84;
    public kh5243.N1vNRFSd eLbhX59K;
    public final Object eszJ2B0a = new Object();
    public final GU39Hcg ivfTYNl;
    public final Map oZ7qYn;
    public GMtmhHQ osx7Pl0E;
    public final HashSet rjljd6i;
    public kh5243.N1vNRFSd zDWsfFRp;
    public int zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements z4yzqcs.RFQ3AA8 {
        public final /* synthetic */ GMtmhHQ aXYSYCVY;
        public final /* synthetic */ Context eLbhX59K;

        public AAnYcst(GMtmhHQ gMtmhHQ, Context context) {
            this.aXYSYCVY = gMtmhHQ;
            this.eLbhX59K = context;
        }

        @Override // z4yzqcs.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            W7Cnq5.this.osx7Pl0E = this.aXYSYCVY;
            W7Cnq5.this.eTQUrp(irvr1b.N1vNRFSd.eszJ2B0a(this.eLbhX59K));
        }

        @Override // z4yzqcs.RFQ3AA8
        public void onFailure(Throwable t10) {
            Intrinsics.checkNotNullParameter(t10, "t");
            W7Cnq5.this.nyeBEo(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class MY3jR implements ZKBAd.AAnYcst {
        public final /* synthetic */ ZKBAd eszJ2B0a;

        public MY3jR(ZKBAd zKBAd) {
            this.eszJ2B0a = zKBAd;
        }

        @Override // nuw20tz.ZKBAd.AAnYcst
        public final ZKBAd getCameraXConfig() {
            return this.eszJ2B0a;
        }
    }

    public W7Cnq5() {
        kh5243.N1vNRFSd n1vNRFSdMTWLV = SFMiYa.mTWLV(null);
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdMTWLV, "immediateFuture(...)");
        this.zDWsfFRp = n1vNRFSdMTWLV;
        GU39Hcg gU39HcgELbhX59K = GU39Hcg.eLbhX59K();
        Intrinsics.checkNotNullExpressionValue(gU39HcgELbhX59K, "getInstance(...)");
        this.ivfTYNl = gU39HcgELbhX59K;
        this.oZ7qYn = new HashMap();
        this.rjljd6i = new HashSet();
        this.zPJpxWz = -1;
    }

    public static final kh5243.N1vNRFSd bsO5Vo(GMtmhHQ gMtmhHQ, Void r10) {
        return gMtmhHQ.q1ORKN();
    }

    public static final kh5243.N1vNRFSd sMxPLer(Function1 function1, Object obj) {
        return (kh5243.N1vNRFSd) function1.invoke(obj);
    }

    public static final void wtGiK9b(W7Cnq5 w7Cnq5) {
        w7Cnq5.gA0EO();
        w7Cnq5.ivfTYNl.rjljd6i(w7Cnq5.rjljd6i);
    }

    public static /* synthetic */ Bv3FS yxejkub(W7Cnq5 w7Cnq5, RkdvoZ rkdvoZ, JmXmcSi jmXmcSi, JmXmcSi jmXmcSi2, Qq2TyU2J qq2TyU2J, Qq2TyU2J qq2TyU2J2, IGmZk iGmZk, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            jmXmcSi2 = null;
        }
        JmXmcSi jmXmcSi3 = jmXmcSi2;
        if ((i10 & 8) != 0) {
            qq2TyU2J = Qq2TyU2J.zDWsfFRp;
        }
        Qq2TyU2J qq2TyU2J3 = qq2TyU2J;
        if ((i10 & 16) != 0) {
            qq2TyU2J2 = Qq2TyU2J.zDWsfFRp;
        }
        return w7Cnq5.uYRSwDm(rkdvoZ, jmXmcSi, jmXmcSi3, qq2TyU2J3, qq2TyU2J2, iGmZk);
    }

    public final void c1pvtY(int i10) {
        GMtmhHQ gMtmhHQ = this.osx7Pl0E;
        if (gMtmhHQ == null) {
            return;
        }
        Intrinsics.checkNotNull(gMtmhHQ);
        gMtmhHQ.dUI84().ivfTYNl().oZ7qYn(i10);
    }

    public final void eImdmIyv(ZKBAd.AAnYcst aAnYcst) {
        this.aXYSYCVY = aAnYcst;
    }

    public final void eTQUrp(Context context) {
        this.dUI84 = context;
    }

    public void gA0EO() {
        zsspz4.MY3jR.eLbhX59K("CX:unbindAll");
        try {
            LksRT6.aXYSYCVY();
            c1pvtY(0);
            this.ivfTYNl.uYRSwDm(this.rjljd6i);
            Unit unit = Unit.INSTANCE;
        } finally {
            zsspz4.MY3jR.osx7Pl0E();
        }
    }

    public AXWzg4r jAM6dcNA(JmXmcSi cameraSelector) {
        Object lNd998w;
        Intrinsics.checkNotNullParameter(cameraSelector, "cameraSelector");
        zsspz4.MY3jR.eLbhX59K("CX:getCameraInfo");
        try {
            GMtmhHQ gMtmhHQ = this.osx7Pl0E;
            Intrinsics.checkNotNull(gMtmhHQ);
            UjGBKKw ujGBKKwOsx7Pl0E = cameraSelector.dUI84(gMtmhHQ.oZ7qYn().uTIfLNK0()).osx7Pl0E();
            Intrinsics.checkNotNullExpressionValue(ujGBKKwOsx7Pl0E, "getCameraInfoInternal(...)");
            androidx.camera.core.impl.GMtmhHQ gMtmhHQRJCQt16 = rJCQt16(cameraSelector, ujGBKKwOsx7Pl0E);
            O5Z56VT6.MY3jR mY3jR = O5Z56VT6.eLbhX59K;
            String strIvfTYNl = ujGBKKwOsx7Pl0E.ivfTYNl();
            Intrinsics.checkNotNullExpressionValue(strIvfTYNl, "getCameraId(...)");
            O5Z56VT6 o5z56vt6AXYSYCVY = mY3jR.aXYSYCVY(strIvfTYNl, null, gMtmhHQRJCQt16.gA0EO());
            synchronized (this.eszJ2B0a) {
                try {
                    lNd998w = this.oZ7qYn.get(o5z56vt6AXYSYCVY);
                    if (lNd998w == null) {
                        lNd998w = new androidx.camera.core.impl.LNd998w(ujGBKKwOsx7Pl0E, gMtmhHQRJCQt16);
                        this.oZ7qYn.put(o5z56vt6AXYSYCVY, lNd998w);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            androidx.camera.core.impl.LNd998w lNd998w2 = (androidx.camera.core.impl.LNd998w) lNd998w;
            zsspz4.MY3jR.osx7Pl0E();
            return lNd998w2;
        } catch (Throwable th3) {
            zsspz4.MY3jR.osx7Pl0E();
            throw th3;
        }
    }

    public void jdF33N(Sk4GIh... useCases) {
        Intrinsics.checkNotNullParameter(useCases, "useCases");
        zsspz4.MY3jR.eLbhX59K("CX:unbind");
        try {
            LksRT6.aXYSYCVY();
            if (rtsRj() == 2) {
                throw new UnsupportedOperationException("Unbind UseCase is not supported in concurrent camera mode, call unbindAll() first.");
            }
            this.ivfTYNl.uTIfLNK0(new CPitRVD(ArraysKt.filterNotNull(useCases), null, null, 6, null), this.rjljd6i);
            Unit unit = Unit.INSTANCE;
            zsspz4.MY3jR.osx7Pl0E();
        } catch (Throwable th2) {
            zsspz4.MY3jR.osx7Pl0E();
            throw th2;
        }
    }

    public void mK94T(int i10) {
        this.zPJpxWz = i10;
    }

    public final void mTWLV(ZKBAd cameraXConfig) {
        Intrinsics.checkNotNullParameter(cameraXConfig, "cameraXConfig");
        zsspz4.MY3jR.eLbhX59K("CX:configureInstanceInternal");
        try {
            synchronized (this.eszJ2B0a) {
                wodoxfe.HicDZW.dUI84(cameraXConfig);
                wodoxfe.HicDZW.zPJpxWz(oyaOvpOs() == null, "CameraX has already been configured. To use a different configuration, shutdown() must be called.");
                eImdmIyv(new MY3jR(cameraXConfig));
                Unit unit = Unit.INSTANCE;
            }
            zsspz4.MY3jR.osx7Pl0E();
        } catch (Throwable th2) {
            zsspz4.MY3jR.osx7Pl0E();
            throw th2;
        }
    }

    public final kh5243.N1vNRFSd n84TFkA9(Context context, ZKBAd zKBAd) {
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (this.eszJ2B0a) {
            kh5243.N1vNRFSd n1vNRFSd = this.eLbhX59K;
            if (n1vNRFSd != null) {
                Intrinsics.checkNotNull(n1vNRFSd, "null cannot be cast to non-null type com.google.common.util.concurrent.ListenableFuture<java.lang.Void>");
                return n1vNRFSd;
            }
            if (zKBAd != null) {
                mTWLV(zKBAd);
            }
            final GMtmhHQ gMtmhHQ = new GMtmhHQ(context, this.aXYSYCVY);
            mK94T(gMtmhHQ.zPJpxWz());
            z4yzqcs.LNd998w lNd998wAXYSYCVY = z4yzqcs.LNd998w.aXYSYCVY(this.zDWsfFRp);
            final Function1 function1 = new Function1() { // from class: cfd8oos.LNd998w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return W7Cnq5.bsO5Vo(gMtmhHQ, (Void) obj);
                }
            };
            z4yzqcs.LNd998w lNd998wMTWLV = lNd998wAXYSYCVY.mTWLV(new z4yzqcs.MY3jR() { // from class: cfd8oos.N1vNRFSd
                @Override // z4yzqcs.MY3jR
                public final kh5243.N1vNRFSd apply(Object obj) {
                    return W7Cnq5.sMxPLer(function1, obj);
                }
            }, dqrdahh.MY3jR.eszJ2B0a());
            Intrinsics.checkNotNullExpressionValue(lNd998wMTWLV, "transformAsync(...)");
            this.eLbhX59K = lNd998wMTWLV;
            SFMiYa.zPJpxWz(lNd998wMTWLV, new AAnYcst(gMtmhHQ, context), dqrdahh.MY3jR.eszJ2B0a());
            kh5243.N1vNRFSd n1vNRFSdRtsRj = SFMiYa.rtsRj(lNd998wMTWLV);
            Intrinsics.checkNotNullExpressionValue(n1vNRFSdRtsRj, "nonCancellationPropagating(...)");
            return n1vNRFSdRtsRj;
        }
    }

    public final kh5243.N1vNRFSd nyeBEo(boolean z10) {
        kh5243.N1vNRFSd n1vNRFSdMTWLV;
        LksRT6.osx7Pl0E(new Runnable() { // from class: cfd8oos.XbU7b
            @Override // java.lang.Runnable
            public final void run() {
                W7Cnq5.wtGiK9b(this.njNibPNp);
            }
        });
        GMtmhHQ gMtmhHQ = this.osx7Pl0E;
        if (gMtmhHQ != null) {
            Intrinsics.checkNotNull(gMtmhHQ);
            n1vNRFSdMTWLV = gMtmhHQ.rJCQt16();
        } else {
            n1vNRFSdMTWLV = SFMiYa.mTWLV(null);
        }
        Intrinsics.checkNotNull(n1vNRFSdMTWLV);
        synchronized (this.eszJ2B0a) {
            if (z10) {
                try {
                    this.aXYSYCVY = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.eLbhX59K = null;
            this.zDWsfFRp = n1vNRFSdMTWLV;
            this.oZ7qYn.clear();
            this.rjljd6i.clear();
            Unit unit = Unit.INSTANCE;
        }
        this.osx7Pl0E = null;
        this.dUI84 = null;
        return n1vNRFSdMTWLV;
    }

    public final ZKBAd.AAnYcst oyaOvpOs() {
        return this.aXYSYCVY;
    }

    public final androidx.camera.core.impl.GMtmhHQ rJCQt16(JmXmcSi jmXmcSi, AXWzg4r aXWzg4r) {
        Iterator it2 = jmXmcSi.eLbhX59K().iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        androidx.camera.core.impl.GMtmhHQ gMtmhHQ = null;
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            NUIvmoc nUIvmoc = (NUIvmoc) next;
            if (!Intrinsics.areEqual(nUIvmoc.eszJ2B0a(), NUIvmoc.eszJ2B0a)) {
                EY5bX eY5bXEszJ2B0a = MCUSO.eszJ2B0a(nUIvmoc.eszJ2B0a());
                Context context = this.dUI84;
                Intrinsics.checkNotNull(context);
                androidx.camera.core.impl.GMtmhHQ gMtmhHQEszJ2B0a = eY5bXEszJ2B0a.eszJ2B0a(aXWzg4r, context);
                if (gMtmhHQEszJ2B0a == null) {
                    continue;
                } else {
                    if (gMtmhHQ != null) {
                        throw new IllegalArgumentException("Cannot apply multiple extended camera configs at the same time.");
                    }
                    gMtmhHQ = gMtmhHQEszJ2B0a;
                }
            }
        }
        return gMtmhHQ == null ? androidx.camera.core.impl.Qq2TyU2J.eszJ2B0a() : gMtmhHQ;
    }

    public final int rtsRj() {
        GMtmhHQ gMtmhHQ = this.osx7Pl0E;
        if (gMtmhHQ == null) {
            return 0;
        }
        Intrinsics.checkNotNull(gMtmhHQ);
        return gMtmhHQ.dUI84().ivfTYNl().dUI84();
    }

    public Bv3FS uTIfLNK0(RkdvoZ lifecycleOwner, JmXmcSi cameraSelector, UhFXwfhx useCaseGroup) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(cameraSelector, "cameraSelector");
        Intrinsics.checkNotNullParameter(useCaseGroup, "useCaseGroup");
        zsspz4.MY3jR.eLbhX59K("CX:bindToLifecycle-UseCaseGroup");
        try {
            if (rtsRj() == 2) {
                throw new UnsupportedOperationException("bindToLifecycle for single camera is not supported in concurrent camera mode, call unbindAll() first.");
            }
            c1pvtY(1);
            Bv3FS bv3FSYxejkub = yxejkub(this, lifecycleOwner, cameraSelector, null, null, null, new CPitRVD(useCaseGroup), 28, null);
            zsspz4.MY3jR.osx7Pl0E();
            return bv3FSYxejkub;
        } catch (Throwable th2) {
            zsspz4.MY3jR.osx7Pl0E();
            throw th2;
        }
    }

    public final Bv3FS uYRSwDm(RkdvoZ rkdvoZ, JmXmcSi jmXmcSi, JmXmcSi jmXmcSi2, Qq2TyU2J qq2TyU2J, Qq2TyU2J qq2TyU2J2, IGmZk iGmZk) {
        QChIE25g qChIE25g;
        androidx.camera.core.impl.LNd998w lNd998w;
        zsspz4.MY3jR.eLbhX59K("CX:bindToLifecycle-internal");
        try {
            LksRT6.aXYSYCVY();
            GMtmhHQ gMtmhHQ = this.osx7Pl0E;
            Intrinsics.checkNotNull(gMtmhHQ);
            QChIE25g qChIE25gDUI84 = jmXmcSi.dUI84(gMtmhHQ.oZ7qYn().uTIfLNK0());
            Intrinsics.checkNotNullExpressionValue(qChIE25gDUI84, "select(...)");
            qChIE25gDUI84.zPJpxWz(true);
            AXWzg4r aXWzg4rJAM6dcNA = jAM6dcNA(jmXmcSi);
            Intrinsics.checkNotNull(aXWzg4rJAM6dcNA, "null cannot be cast to non-null type androidx.camera.core.impl.AdapterCameraInfo");
            androidx.camera.core.impl.LNd998w lNd998w2 = (androidx.camera.core.impl.LNd998w) aXWzg4rJAM6dcNA;
            if (jmXmcSi2 != null) {
                GMtmhHQ gMtmhHQ2 = this.osx7Pl0E;
                Intrinsics.checkNotNull(gMtmhHQ2);
                QChIE25g qChIE25gDUI85 = jmXmcSi2.dUI84(gMtmhHQ2.oZ7qYn().uTIfLNK0());
                qChIE25gDUI85.zPJpxWz(false);
                AXWzg4r aXWzg4rJAM6dcNA2 = jAM6dcNA(jmXmcSi2);
                Intrinsics.checkNotNull(aXWzg4rJAM6dcNA2, "null cannot be cast to non-null type androidx.camera.core.impl.AdapterCameraInfo");
                qChIE25g = qChIE25gDUI85;
                lNd998w = (androidx.camera.core.impl.LNd998w) aXWzg4rJAM6dcNA2;
            } else {
                qChIE25g = null;
                lNd998w = null;
            }
            O5Z56VT6 o5z56vt6IvfTYNl = O5Z56VT6.eLbhX59K.ivfTYNl(lNd998w2, lNd998w);
            RFQ3AA8 rfq3aa8ZDWsfFRp = this.ivfTYNl.zDWsfFRp(rkdvoZ, o5z56vt6IvfTYNl);
            Collection collectionOsx7Pl0E = this.ivfTYNl.osx7Pl0E();
            for (Sk4GIh sk4GIh : iGmZk.qLLw0g()) {
                for (Object obj : collectionOsx7Pl0E) {
                    Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                    RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
                    if (rfq3aa8.n84TFkA9(sk4GIh) && !Intrinsics.areEqual(rfq3aa8.rtsRj(), rkdvoZ)) {
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        String str = String.format("Use case %s already bound to a different lifecycle.", Arrays.copyOf(new Object[]{sk4GIh}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        throw new IllegalStateException(str);
                    }
                }
            }
            if (rfq3aa8ZDWsfFRp == null) {
                GU39Hcg gU39Hcg = this.ivfTYNl;
                GMtmhHQ gMtmhHQ3 = this.osx7Pl0E;
                Intrinsics.checkNotNull(gMtmhHQ3);
                rfq3aa8ZDWsfFRp = gU39Hcg.aXYSYCVY(rkdvoZ, gMtmhHQ3.rjljd6i().eszJ2B0a(qChIE25gDUI84, qChIE25g, lNd998w2, lNd998w, qq2TyU2J, qq2TyU2J2));
            }
            if (iGmZk.qLLw0g().isEmpty()) {
                Intrinsics.checkNotNull(rfq3aa8ZDWsfFRp);
            } else {
                GU39Hcg gU39Hcg2 = this.ivfTYNl;
                Intrinsics.checkNotNull(rfq3aa8ZDWsfFRp);
                GMtmhHQ gMtmhHQ4 = this.osx7Pl0E;
                Intrinsics.checkNotNull(gMtmhHQ4);
                gU39Hcg2.eszJ2B0a(rfq3aa8ZDWsfFRp, iGmZk, gMtmhHQ4.dUI84().ivfTYNl());
                this.rjljd6i.add(GU39Hcg.MY3jR.eszJ2B0a(rkdvoZ, o5z56vt6IvfTYNl));
            }
            zsspz4.MY3jR.osx7Pl0E();
            return rfq3aa8ZDWsfFRp;
        } catch (Throwable th2) {
            zsspz4.MY3jR.osx7Pl0E();
            throw th2;
        }
    }
}
