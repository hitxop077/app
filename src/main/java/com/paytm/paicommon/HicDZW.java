package com.paytm.paicommon;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import p466p6.MethodQueueObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW {
    public static final AAnYcst bsO5Vo = new AAnYcst(null);
    public static String c1pvtY;
    public static String eImdmIyv;
    public static String mK94T;
    public static Context sMxPLer;
    public final p6.LNd998w.MY3jR aXYSYCVY;
    public boolean dUI84;
    public volatile boolean eLbhX59K;
    public final Context eszJ2B0a;
    public Boolean ivfTYNl;
    public volatile boolean jAM6dcNA;
    public LinkedBlockingQueue mTWLV;
    public final Object n84TFkA9;
    public String oZ7qYn;
    public boolean osx7Pl0E;
    public p375m6.MY3jR oyaOvpOs;
    public p496q6.LNd998w q1ORKN;
    public p496q6.AAnYcst qLLw0g;
    public MY3jR rJCQt16;
    public p313k6.W7Cnq5 rjljd6i;
    public Runnable rtsRj;
    public p496q6.N1vNRFSd uTIfLNK0;
    public Handler uYRSwDm;
    public Context yxejkub;
    public boolean zDWsfFRp;
    public p496q6.MY3jR zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $context;
            Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Context context, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$context = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$context, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                AAnYcst aAnYcst;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    AAnYcst aAnYcst2 = HicDZW.bsO5Vo;
                    com.paytm.paicommon.util.N1vNRFSd n1vNRFSd = com.paytm.paicommon.util.N1vNRFSd.eszJ2B0a;
                    Context context = this.$context;
                    this.L$0 = aAnYcst2;
                    this.label = 1;
                    Object objDUI84 = n1vNRFSd.dUI84(context, this);
                    if (objDUI84 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    aAnYcst = aAnYcst2;
                    obj = objDUI84;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aAnYcst = (AAnYcst) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                aAnYcst.d3penA((String) obj);
                HicDZW.bsO5Vo.rtsRj();
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final void bsO5Vo(HicDZW hicDZW, p6.LNd998w.MY3jR mY3jR, p496q6.RFQ3AA8 rfq3aa8) {
            HicDZW hicDZWOsx7Pl0E;
            synchronized (HicDZW.class) {
                try {
                    if (!hicDZW.osx7Pl0E && (hicDZWOsx7Pl0E = p282j6.Bv3FS.eszJ2B0a.osx7Pl0E(mY3jR)) != null && !hicDZWOsx7Pl0E.eLbhX59K) {
                        hicDZW.htsFy(hicDZW.sVizei(), mY3jR);
                    }
                    hicDZW.hOK23P5(rfq3aa8);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public static final void eTQUrp(HicDZW hicDZW, p6.LNd998w.MY3jR mY3jR, String str) {
            HicDZW hicDZWOsx7Pl0E;
            synchronized (HicDZW.class) {
                try {
                    if (!hicDZW.osx7Pl0E && (hicDZWOsx7Pl0E = p282j6.Bv3FS.eszJ2B0a.osx7Pl0E(mY3jR)) != null && !hicDZWOsx7Pl0E.eLbhX59K) {
                        hicDZW.htsFy(hicDZW.sVizei(), mY3jR);
                    }
                    hicDZW.oFBLnx7(str);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public static final void gA0EO(HicDZW hicDZW, p6.LNd998w.MY3jR mY3jR, int i10, String[] strArr, int[] iArr) {
            HicDZW hicDZWOsx7Pl0E;
            synchronized (HicDZW.class) {
                try {
                    if (!hicDZW.osx7Pl0E && (hicDZWOsx7Pl0E = p282j6.Bv3FS.eszJ2B0a.osx7Pl0E(mY3jR)) != null && !hicDZWOsx7Pl0E.eLbhX59K) {
                        hicDZW.htsFy(hicDZW.sVizei(), mY3jR);
                    }
                    hicDZW.qCP0O(i10, strArr, iArr);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public static final void q1ORKN(HicDZW hicDZW, p6.LNd998w.MY3jR mY3jR) {
            hicDZW.osx7Pl0E = true;
            synchronized (HicDZW.class) {
                try {
                    p282j6.Bv3FS bv3FS = p282j6.Bv3FS.eszJ2B0a;
                    HicDZW hicDZWOsx7Pl0E = bv3FS.osx7Pl0E(mY3jR);
                    if (hicDZWOsx7Pl0E != null) {
                        hicDZWOsx7Pl0E.sgXstV();
                    }
                    bv3FS.aXYSYCVY(mY3jR);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public static final void rJCQt16(HicDZW hicDZW, p6.LNd998w.MY3jR mY3jR) {
            HicDZW hicDZWOsx7Pl0E;
            synchronized (HicDZW.class) {
                try {
                    if (!hicDZW.osx7Pl0E && (hicDZWOsx7Pl0E = p282j6.Bv3FS.eszJ2B0a.osx7Pl0E(mY3jR)) != null && !hicDZWOsx7Pl0E.eLbhX59K) {
                        hicDZW.htsFy(hicDZW.sVizei(), mY3jR);
                    }
                    hicDZW.fIz14cTt();
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public static final void sVizei(HicDZW hicDZW, p6.LNd998w.MY3jR mY3jR, p466p6.RFQ3AA8 rfq3aa8, long j10) {
            HicDZW hicDZWOsx7Pl0E;
            synchronized (HicDZW.class) {
                try {
                    if (!hicDZW.osx7Pl0E && (hicDZWOsx7Pl0E = p282j6.Bv3FS.eszJ2B0a.osx7Pl0E(mY3jR)) != null && !hicDZWOsx7Pl0E.eLbhX59K) {
                        hicDZW.htsFy(hicDZW.sVizei(), mY3jR);
                    }
                    hicDZW.pv6OM(rfq3aa8, mY3jR);
                    System.currentTimeMillis();
                    p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR);
                    hicDZW.bzHsCEa();
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public static final void wtGiK9b(HicDZW hicDZW, p6.LNd998w.MY3jR mY3jR) {
            HicDZW hicDZWOsx7Pl0E;
            synchronized (HicDZW.class) {
                try {
                    if (!hicDZW.osx7Pl0E && (hicDZWOsx7Pl0E = p282j6.Bv3FS.eszJ2B0a.osx7Pl0E(mY3jR)) != null && !hicDZWOsx7Pl0E.eLbhX59K) {
                        hicDZW.htsFy(hicDZW.sVizei(), mY3jR);
                    }
                    hicDZW.supclA();
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public static final void yxejkub(HicDZW hicDZW, p6.LNd998w.MY3jR mY3jR) {
            hicDZW.myMyVU(mY3jR);
        }

        public static final void z3luKc(HicDZW hicDZW, p6.LNd998w.MY3jR mY3jR, p466p6.Lx1jI lx1jI) {
            HicDZW hicDZWOsx7Pl0E;
            synchronized (HicDZW.class) {
                try {
                    if (!hicDZW.osx7Pl0E && (hicDZWOsx7Pl0E = p282j6.Bv3FS.eszJ2B0a.osx7Pl0E(mY3jR)) != null && !hicDZWOsx7Pl0E.eLbhX59K) {
                        hicDZW.htsFy(hicDZW.sVizei(), mY3jR);
                    }
                    hicDZW.ajI4U(lx1jI);
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final void aNB31q(String str) {
            HicDZW.eImdmIyv = str;
        }

        public final void c1pvtY(Context context, String sdkVersion, boolean z10, p496q6.MY3jR mY3jR, p496q6.AAnYcst aAnYcst, p496q6.N1vNRFSd n1vNRFSd, boolean z11, p375m6.MY3jR locationProvider, p6.LNd998w.MY3jR sdkType, p496q6.LNd998w lNd998w) {
            Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
            Intrinsics.checkNotNullParameter(locationProvider, "locationProvider");
            Intrinsics.checkNotNullParameter(sdkType, "sdkType");
            ceTXybVl(context != null ? context.getApplicationContext() : null);
            System.currentTimeMillis();
            p282j6.Bv3FS bv3FS = p282j6.Bv3FS.eszJ2B0a;
            Intrinsics.checkNotNull(context);
            HicDZW hicDZWELbhX59K = bv3FS.eLbhX59K(context, sdkType);
            hicDZWELbhX59K.zgyCN88q(locationProvider);
            hicDZWELbhX59K.pGHyP(mY3jR);
            hicDZWELbhX59K.ax4dV(aAnYcst);
            hicDZWELbhX59K.cNOKsX(lNd998w);
            hicDZWELbhX59K.u4hrVG5i(n1vNRFSd);
            hicDZWELbhX59K.k1RnCK1W(z10);
            hicDZWELbhX59K.asrpyB(sdkVersion);
            if (z11) {
                uTIfLNK0(sdkType);
            }
            hicDZWELbhX59K.dhljW(context, sdkType);
            p466p6.LNd998w.eszJ2B0a.eLbhX59K(sdkType);
            System.currentTimeMillis();
        }

        public final void ceTXybVl(Context context) {
            HicDZW.sMxPLer = context;
        }

        public final void d3penA(String str) {
            HicDZW.mK94T = str;
        }

        public final HicDZW eImdmIyv(Context context, p6.LNd998w.MY3jR sdkType) {
            Intrinsics.checkNotNullParameter(sdkType, "sdkType");
            if (context == null) {
                return null;
            }
            HicDZW hicDZWELbhX59K = p282j6.Bv3FS.eszJ2B0a.eLbhX59K(context, sdkType);
            hicDZWELbhX59K.htsFy(context, sdkType);
            return hicDZWELbhX59K;
        }

        public final void egsKh(p466p6.AAnYcst appManagerData) {
            Intrinsics.checkNotNullParameter(appManagerData, "appManagerData");
            p466p6.LNd998w.eszJ2B0a.ivfTYNl(appManagerData);
        }

        public final void f4bPf(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            context.getClass();
            kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new MY3jR(context, null), 3, null);
        }

        public final void fIz14cTt(final p466p6.RFQ3AA8 config, final p6.LNd998w.MY3jR sdkType) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(sdkType, "sdkType");
            p282j6.Bv3FS bv3FS = p282j6.Bv3FS.eszJ2B0a;
            final HicDZW hicDZWOsx7Pl0E = bv3FS.osx7Pl0E(sdkType);
            if (hicDZWOsx7Pl0E == null) {
                return;
            }
            if (hicDZWOsx7Pl0E.jAM6dcNA) {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                JmXmcSi.eszJ2B0a.eszJ2B0a(new Runnable() { // from class: com.paytm.paicommon.Bv3FS
                    @Override // java.lang.Runnable
                    public final void run() {
                        HicDZW.AAnYcst.sVizei(hicDZWOsx7Pl0E, sdkType, config, jCurrentTimeMillis);
                    }
                });
                return;
            }
            LinkedBlockingQueue linkedBlockingQueue = hicDZWOsx7Pl0E.mTWLV;
            MethodQueueObject hicDZW = new MethodQueueObject(null, null, null, null, null, null, null, null, 255, null);
            hicDZW.q1ORKN(com.paytm.notification.models.MethodQueueObject.UPDATE_CONFIG);
            hicDZW.rjljd6i(config);
            bv3FS.zDWsfFRp(sdkType).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(sdkType) + ")(methodQueue) " + hicDZW.getMethodType() + " -  " + hicDZW.getConfig(), new Object[0]);
            linkedBlockingQueue.offer(hicDZW);
        }

        public final void fk0tr(final p466p6.Lx1jI signalEvent, final p6.LNd998w.MY3jR sdkType) {
            Intrinsics.checkNotNullParameter(signalEvent, "signalEvent");
            Intrinsics.checkNotNullParameter(sdkType, "sdkType");
            p282j6.Bv3FS bv3FS = p282j6.Bv3FS.eszJ2B0a;
            final HicDZW hicDZWOsx7Pl0E = bv3FS.osx7Pl0E(sdkType);
            if (hicDZWOsx7Pl0E == null) {
                return;
            }
            if (signalEvent.getPayload() instanceof Map) {
                Object objC1pvtY = signalEvent.getPayload();
                Intrinsics.checkNotNull(objC1pvtY, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                signalEvent.dhljW(MapsKt.toMap((Map) objC1pvtY));
            } else if (signalEvent.getPayload() instanceof List) {
                Object objC1pvtY2 = signalEvent.getPayload();
                Intrinsics.checkNotNull(objC1pvtY2, "null cannot be cast to non-null type kotlin.collections.List<*>");
                signalEvent.dhljW(CollectionsKt.toList((List) objC1pvtY2));
            }
            if (hicDZWOsx7Pl0E.jAM6dcNA) {
                Handler handlerAkPTh9t = hicDZWOsx7Pl0E.akPTh9t();
                if (handlerAkPTh9t != null) {
                    handlerAkPTh9t.post(new Runnable() { // from class: com.paytm.paicommon.SFMiYa
                        @Override // java.lang.Runnable
                        public final void run() {
                            HicDZW.AAnYcst.z3luKc(hicDZWOsx7Pl0E, sdkType, signalEvent);
                        }
                    });
                    return;
                }
                return;
            }
            LinkedBlockingQueue linkedBlockingQueue = hicDZWOsx7Pl0E.mTWLV;
            MethodQueueObject hicDZW = new MethodQueueObject(null, null, null, null, null, null, null, null, 255, null);
            hicDZW.q1ORKN("PUSH_EVENT");
            hicDZW.yxejkub(signalEvent);
            bv3FS.zDWsfFRp(sdkType).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(sdkType) + ")(methodQueue) " + hicDZW.getMethodType() + " -  " + signalEvent, new Object[0]);
            linkedBlockingQueue.offer(hicDZW);
        }

        public final Context jAM6dcNA() {
            return HicDZW.sMxPLer;
        }

        public final void jdF33N(final int i10, final String[] permissions, final int[] grantResults, final p6.LNd998w.MY3jR sdkType) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            Intrinsics.checkNotNullParameter(grantResults, "grantResults");
            Intrinsics.checkNotNullParameter(sdkType, "sdkType");
            p282j6.Bv3FS bv3FS = p282j6.Bv3FS.eszJ2B0a;
            final HicDZW hicDZWOsx7Pl0E = bv3FS.osx7Pl0E(sdkType);
            if (hicDZWOsx7Pl0E == null) {
                return;
            }
            if (hicDZWOsx7Pl0E.jAM6dcNA) {
                Handler handlerAkPTh9t = hicDZWOsx7Pl0E.akPTh9t();
                if (handlerAkPTh9t != null) {
                    handlerAkPTh9t.post(new Runnable() { // from class: com.paytm.paicommon.U080F
                        @Override // java.lang.Runnable
                        public final void run() {
                            HicDZW.AAnYcst.gA0EO(hicDZWOsx7Pl0E, sdkType, i10, permissions, grantResults);
                        }
                    });
                    return;
                }
                return;
            }
            LinkedBlockingQueue linkedBlockingQueue = hicDZWOsx7Pl0E.mTWLV;
            MethodQueueObject hicDZW = new MethodQueueObject(null, null, null, null, null, null, null, null, 255, null);
            hicDZW.q1ORKN("ON_REQUEST_PERMISSIONS_RESULT");
            hicDZW.uYRSwDm(Integer.valueOf(i10));
            hicDZW.uTIfLNK0(permissions);
            hicDZW.zPJpxWz(grantResults);
            bv3FS.zDWsfFRp(sdkType).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(sdkType) + ")(methodQueue) " + hicDZW.getMethodType() + " -  " + hicDZW.getRequestCode() + " " + hicDZW.getPermissions() + " " + hicDZW.getGrantResults(), new Object[0]);
            linkedBlockingQueue.offer(hicDZW);
        }

        public final void m7KrVcu(p6.LNd998w.MY3jR sdkType) {
            HicDZW hicDZWOsx7Pl0E;
            Intrinsics.checkNotNullParameter(sdkType, "sdkType");
            p282j6.Bv3FS bv3FS = p282j6.Bv3FS.eszJ2B0a;
            HicDZW hicDZWOsx7Pl0E2 = bv3FS.osx7Pl0E(sdkType);
            if (hicDZWOsx7Pl0E2 == null) {
                return;
            }
            if (hicDZWOsx7Pl0E2.jAM6dcNA) {
                synchronized (HicDZW.class) {
                    try {
                        if (!hicDZWOsx7Pl0E2.osx7Pl0E && (hicDZWOsx7Pl0E = bv3FS.osx7Pl0E(sdkType)) != null && !hicDZWOsx7Pl0E.eLbhX59K) {
                            hicDZWOsx7Pl0E2.htsFy(hicDZWOsx7Pl0E2.sVizei(), sdkType);
                        }
                        hicDZWOsx7Pl0E2.gGesuy64();
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            }
            LinkedBlockingQueue linkedBlockingQueue = hicDZWOsx7Pl0E2.mTWLV;
            MethodQueueObject hicDZW = new MethodQueueObject(null, null, null, null, null, null, null, null, 255, null);
            hicDZW.q1ORKN("UPLOAD_PRIORITY_EVENTS");
            bv3FS.zDWsfFRp(sdkType).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(sdkType) + ")(methodQueue) " + hicDZW.getMethodType() + " ", new Object[0]);
            linkedBlockingQueue.offer(hicDZW);
        }

        public final void mK94T(final String str, final p6.LNd998w.MY3jR sdkType) {
            Intrinsics.checkNotNullParameter(sdkType, "sdkType");
            p282j6.Bv3FS bv3FS = p282j6.Bv3FS.eszJ2B0a;
            final HicDZW hicDZWOsx7Pl0E = bv3FS.osx7Pl0E(sdkType);
            if (hicDZWOsx7Pl0E == null) {
                return;
            }
            if (hicDZWOsx7Pl0E.jAM6dcNA) {
                Handler handlerAkPTh9t = hicDZWOsx7Pl0E.akPTh9t();
                if (handlerAkPTh9t != null) {
                    handlerAkPTh9t.post(new Runnable() { // from class: com.paytm.paicommon.JQAVH
                        @Override // java.lang.Runnable
                        public final void run() {
                            HicDZW.AAnYcst.eTQUrp(hicDZWOsx7Pl0E, sdkType, str);
                        }
                    });
                    return;
                }
                return;
            }
            LinkedBlockingQueue linkedBlockingQueue = hicDZWOsx7Pl0E.mTWLV;
            MethodQueueObject hicDZW = new MethodQueueObject(null, null, null, null, null, null, null, null, 255, null);
            hicDZW.q1ORKN(p497q7.SFMiYa.LOGIN);
            hicDZW.mTWLV(str);
            bv3FS.zDWsfFRp(sdkType).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(sdkType) + ")(methodQueue) " + hicDZW.getMethodType() + " -  " + hicDZW.getUserId(), new Object[0]);
            linkedBlockingQueue.offer(hicDZW);
        }

        public final void mTWLV(final p6.LNd998w.MY3jR sdkType) {
            Handler handlerAkPTh9t;
            Intrinsics.checkNotNullParameter(sdkType, "sdkType");
            final HicDZW hicDZWOsx7Pl0E = p282j6.Bv3FS.eszJ2B0a.osx7Pl0E(sdkType);
            if (hicDZWOsx7Pl0E == null || (handlerAkPTh9t = hicDZWOsx7Pl0E.akPTh9t()) == null) {
                return;
            }
            handlerAkPTh9t.post(new Runnable() { // from class: com.paytm.paicommon.NUIvmoc
                @Override // java.lang.Runnable
                public final void run() {
                    HicDZW.AAnYcst.rJCQt16(hicDZWOsx7Pl0E, sdkType);
                }
            });
        }

        public final void myMyVU(String str) {
            if (str == null || str.length() == 0) {
                return;
            }
            sgXstV(str);
        }

        public final void n84TFkA9(final p496q6.RFQ3AA8 locationCallback, final p6.LNd998w.MY3jR sdkType) {
            Intrinsics.checkNotNullParameter(locationCallback, "locationCallback");
            Intrinsics.checkNotNullParameter(sdkType, "sdkType");
            p282j6.Bv3FS bv3FS = p282j6.Bv3FS.eszJ2B0a;
            final HicDZW hicDZWOsx7Pl0E = bv3FS.osx7Pl0E(sdkType);
            if (hicDZWOsx7Pl0E == null) {
                return;
            }
            if (hicDZWOsx7Pl0E.jAM6dcNA) {
                Handler handlerAkPTh9t = hicDZWOsx7Pl0E.akPTh9t();
                if (handlerAkPTh9t != null) {
                    handlerAkPTh9t.post(new Runnable() { // from class: com.paytm.paicommon.Gyx10a
                        @Override // java.lang.Runnable
                        public final void run() {
                            HicDZW.AAnYcst.bsO5Vo(hicDZWOsx7Pl0E, sdkType, locationCallback);
                        }
                    });
                    return;
                }
                return;
            }
            LinkedBlockingQueue linkedBlockingQueue = hicDZWOsx7Pl0E.mTWLV;
            MethodQueueObject hicDZW = new MethodQueueObject(null, null, null, null, null, null, null, null, 255, null);
            hicDZW.q1ORKN("GET_LAST_LOCATION");
            hicDZW.qLLw0g(locationCallback);
            bv3FS.zDWsfFRp(sdkType).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(sdkType) + ")(methodQueue) " + hicDZW.getMethodType() + " ", new Object[0]);
            linkedBlockingQueue.offer(hicDZW);
        }

        public final void nyeBEo(final p6.LNd998w.MY3jR sdkType) {
            Intrinsics.checkNotNullParameter(sdkType, "sdkType");
            p282j6.Bv3FS bv3FS = p282j6.Bv3FS.eszJ2B0a;
            final HicDZW hicDZWOsx7Pl0E = bv3FS.osx7Pl0E(sdkType);
            if (hicDZWOsx7Pl0E == null) {
                return;
            }
            if (hicDZWOsx7Pl0E.jAM6dcNA) {
                Handler handlerAkPTh9t = hicDZWOsx7Pl0E.akPTh9t();
                if (handlerAkPTh9t != null) {
                    handlerAkPTh9t.post(new Runnable() { // from class: com.paytm.paicommon.VI3TfJlk
                        @Override // java.lang.Runnable
                        public final void run() {
                            HicDZW.AAnYcst.wtGiK9b(hicDZWOsx7Pl0E, sdkType);
                        }
                    });
                    return;
                }
                return;
            }
            LinkedBlockingQueue linkedBlockingQueue = hicDZWOsx7Pl0E.mTWLV;
            MethodQueueObject hicDZW = new MethodQueueObject(null, null, null, null, null, null, null, null, 255, null);
            hicDZW.q1ORKN(com.paytm.notification.models.MethodQueueObject.LOGOUT);
            bv3FS.zDWsfFRp(sdkType).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(sdkType) + ")(methodQueue) " + hicDZW.getMethodType() + " ", new Object[0]);
            linkedBlockingQueue.offer(hicDZW);
        }

        public final String oyaOvpOs() {
            return HicDZW.c1pvtY;
        }

        public final void qLLw0g(final p6.LNd998w.MY3jR sdkType) {
            Handler handlerAkPTh9t;
            Intrinsics.checkNotNullParameter(sdkType, "sdkType");
            final HicDZW hicDZWOsx7Pl0E = p282j6.Bv3FS.eszJ2B0a.osx7Pl0E(sdkType);
            if (hicDZWOsx7Pl0E == null || (handlerAkPTh9t = hicDZWOsx7Pl0E.akPTh9t()) == null) {
                return;
            }
            handlerAkPTh9t.post(new Runnable() { // from class: com.paytm.paicommon.VVpVRy
                @Override // java.lang.Runnable
                public final void run() {
                    HicDZW.AAnYcst.q1ORKN(hicDZWOsx7Pl0E, sdkType);
                }
            });
        }

        public final String rtsRj() {
            return HicDZW.mK94T;
        }

        public final String sMxPLer() {
            return HicDZW.eImdmIyv;
        }

        public final void sgXstV(String str) {
            HicDZW.c1pvtY = str;
        }

        public final synchronized void uTIfLNK0(p6.LNd998w.MY3jR sdkType) {
            Intrinsics.checkNotNullParameter(sdkType, "sdkType");
            HicDZW hicDZWOsx7Pl0E = p282j6.Bv3FS.eszJ2B0a.osx7Pl0E(sdkType);
            if (hicDZWOsx7Pl0E == null) {
                return;
            }
            hicDZWOsx7Pl0E.jAM6dcNA = false;
            if (!hicDZWOsx7Pl0E.jNLC3lHE()) {
                hicDZWOsx7Pl0E.yRhi0ouT(sdkType);
            }
        }

        public final synchronized void uYRSwDm(final p6.LNd998w.MY3jR sdkType) {
            Intrinsics.checkNotNullParameter(sdkType, "sdkType");
            final HicDZW hicDZWOsx7Pl0E = p282j6.Bv3FS.eszJ2B0a.osx7Pl0E(sdkType);
            if (hicDZWOsx7Pl0E == null) {
                return;
            }
            if (!hicDZWOsx7Pl0E.jAM6dcNA) {
                hicDZWOsx7Pl0E.ceTXybVl();
                Handler handlerAkPTh9t = hicDZWOsx7Pl0E.akPTh9t();
                if (handlerAkPTh9t == null) {
                    hicDZWOsx7Pl0E.jAM6dcNA = true;
                    p496q6.MY3jR mY3jRM7KrVcu = hicDZWOsx7Pl0E.m7KrVcu();
                    if (mY3jRM7KrVcu != null) {
                        mY3jRM7KrVcu.onErrorLog("[Signal SDK] enableDiskAccess: workerHandler is null; queued ops retained.");
                    }
                    return;
                }
                handlerAkPTh9t.post(new Runnable() { // from class: com.paytm.paicommon.Lx1jI
                    @Override // java.lang.Runnable
                    public final void run() {
                        HicDZW.AAnYcst.yxejkub(hicDZWOsx7Pl0E, sdkType);
                    }
                });
            }
        }

        public final void ydGaB1bU(String str) {
            aNB31q(str);
        }

        public final void zPJpxWz(p466p6.Lx1jI signalEvent, p6.LNd998w.MY3jR sdkType) {
            HicDZW hicDZWOsx7Pl0E;
            Intrinsics.checkNotNullParameter(signalEvent, "signalEvent");
            Intrinsics.checkNotNullParameter(sdkType, "sdkType");
            p282j6.Bv3FS bv3FS = p282j6.Bv3FS.eszJ2B0a;
            HicDZW hicDZWOsx7Pl0E2 = bv3FS.osx7Pl0E(sdkType);
            if (hicDZWOsx7Pl0E2 == null) {
                return;
            }
            if (hicDZWOsx7Pl0E2.jAM6dcNA) {
                synchronized (HicDZW.class) {
                    try {
                        if (!hicDZWOsx7Pl0E2.osx7Pl0E && (hicDZWOsx7Pl0E = bv3FS.osx7Pl0E(sdkType)) != null && !hicDZWOsx7Pl0E.eLbhX59K) {
                            hicDZWOsx7Pl0E2.htsFy(hicDZWOsx7Pl0E2.sVizei(), sdkType);
                        }
                        hicDZWOsx7Pl0E2.egsKh(signalEvent);
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            }
            LinkedBlockingQueue linkedBlockingQueue = hicDZWOsx7Pl0E2.mTWLV;
            MethodQueueObject hicDZW = new MethodQueueObject(null, null, null, null, null, null, null, null, 255, null);
            hicDZW.q1ORKN("ADD_EVENT_WITHOUT_UPLOAD");
            hicDZW.yxejkub(signalEvent);
            bv3FS.zDWsfFRp(sdkType).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(sdkType) + ")(methodQueue) " + hicDZW.getMethodType() + " -  " + hicDZW.getSignalEvent(), new Object[0]);
            linkedBlockingQueue.offer(hicDZW);
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends com.paytm.paicommon.util.RFQ3AA8.C1187RFQ3AA8 {
        public final p6.LNd998w.MY3jR gmzPK;
        public final HicDZW njNibPNp;
        public final Context vo5p9AUA;
        public final Lazy xINpNt2d;
        public Long zYD7SXW6;

        /* JADX INFO: renamed from: com.paytm.paicommon.HicDZW$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1182MY3jR extends SuspendLambda implements Function2 {
            int label;

            public C1182MY3jR(Continuation<? super C1182MY3jR> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return MY3jR.this.new C1182MY3jR(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                p344l6.MY3jR mY3jR;
                C1182MY3jR c1182MY3jR;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                try {
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        try {
                            p282j6.Bv3FS bv3FS = p282j6.Bv3FS.eszJ2B0a;
                            bv3FS.zDWsfFRp(MY3jR.this.qLLw0g()).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(MY3jR.this.qLLw0g()) + ") onActivityPaused: send signal events", new Object[0]);
                            p466p6.RFQ3AA8 rfq3aa8AXYSYCVY = MY3jR.this.rjljd6i().kOOHmYh().eLbhX59K().aXYSYCVY();
                            if (rfq3aa8AXYSYCVY != null ? Intrinsics.areEqual(rfq3aa8AXYSYCVY.getUploadOnPause(), Boxing.boxBoolean(false)) : false) {
                                return Unit.INSTANCE;
                            }
                            p282j6.MY3jR mY3jRAXYSYCVY = MY3jR.this.rjljd6i().kOOHmYh().aXYSYCVY();
                            bv3FS.zDWsfFRp(MY3jR.this.qLLw0g()).eszJ2B0a("onActivityPausedImpl() called " + rfq3aa8AXYSYCVY + " and " + mY3jRAXYSYCVY, new Object[0]);
                            if (rfq3aa8AXYSYCVY != null && mY3jRAXYSYCVY != null) {
                                com.paytm.paicommon.schedulers.AAnYcst aAnYcst = com.paytm.paicommon.schedulers.AAnYcst.eszJ2B0a;
                                com.paytm.paicommon.schedulers.MY3jR mY3jREszJ2B0a = MY3jR.this.rjljd6i().kOOHmYh().eszJ2B0a();
                                p6.LNd998w.MY3jR mY3jRQLLw0g = MY3jR.this.qLLw0g();
                                this.label = 1;
                                c1182MY3jR = this;
                                try {
                                    if (aAnYcst.zDWsfFRp(rfq3aa8AXYSYCVY, mY3jRAXYSYCVY, mY3jREszJ2B0a, false, mY3jRQLLw0g, c1182MY3jR) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                } catch (p344l6.MY3jR e10) {
                                    e = e10;
                                    mY3jR = e;
                                    p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(MY3jR.this.qLLw0g()).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(MY3jR.this.qLLw0g()) + ") error occured while sending events on onActivityPaused " + mY3jR.getLocalizedMessage(), new Object[0]);
                                }
                            }
                            return Unit.INSTANCE;
                        } catch (p344l6.MY3jR e11) {
                            e = e11;
                            c1182MY3jR = this;
                        }
                        mY3jR = e;
                        p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(MY3jR.this.qLLw0g()).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(MY3jR.this.qLLw0g()) + ") error occured while sending events on onActivityPaused " + mY3jR.getLocalizedMessage(), new Object[0]);
                        return Unit.INSTANCE;
                    }
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } catch (p344l6.MY3jR e12) {
                    mY3jR = e12;
                    c1182MY3jR = this;
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1182MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public MY3jR(HicDZW instance, Context context, p6.LNd998w.MY3jR sdkType) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(sdkType, "sdkType");
            this.njNibPNp = instance;
            this.vo5p9AUA = context;
            this.gmzPK = sdkType;
            this.xINpNt2d = LazyKt.lazy(new Function0() { // from class: com.paytm.paicommon.XbU7b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Integer.valueOf(HicDZW.MY3jR.oZ7qYn());
                }
            });
        }

        public static final void mTWLV(MY3jR mY3jR) {
            mY3jR.rJCQt16();
        }

        public static final int oZ7qYn() {
            return 900000;
        }

        public static final void q1ORKN(MY3jR mY3jR) {
            mY3jR.uTIfLNK0();
        }

        public static final void uYRSwDm(MY3jR mY3jR) {
            mY3jR.yxejkub();
        }

        @Override // com.paytm.paicommon.util.RFQ3AA8.AAnYcst
        public void aXYSYCVY(long j10) {
            if (this.njNibPNp.jAM6dcNA) {
                Handler handlerAkPTh9t = this.njNibPNp.akPTh9t();
                if (handlerAkPTh9t != null) {
                    handlerAkPTh9t.post(new Runnable() { // from class: com.paytm.paicommon.GU39Hcg
                        @Override // java.lang.Runnable
                        public final void run() {
                            HicDZW.MY3jR.mTWLV(this.njNibPNp);
                        }
                    });
                    return;
                }
                return;
            }
            LinkedBlockingQueue linkedBlockingQueue = this.njNibPNp.mTWLV;
            MethodQueueObject hicDZW = new MethodQueueObject(null, null, null, null, null, null, null, null, 255, null);
            hicDZW.q1ORKN("ON_ACTIVITY_FOREGROUND");
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(this.gmzPK).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(this.gmzPK) + ")(methodQueue) " + hicDZW.getMethodType() + " ", new Object[0]);
            linkedBlockingQueue.offer(hicDZW);
        }

        @Override // com.paytm.paicommon.util.RFQ3AA8.AAnYcst
        public void eLbhX59K(long j10) {
            if (this.njNibPNp.jAM6dcNA) {
                this.zYD7SXW6 = Long.valueOf(System.currentTimeMillis());
                Handler handlerAkPTh9t = this.njNibPNp.akPTh9t();
                if (handlerAkPTh9t != null) {
                    handlerAkPTh9t.post(new Runnable() { // from class: com.paytm.paicommon.W7Cnq5
                        @Override // java.lang.Runnable
                        public final void run() {
                            HicDZW.MY3jR.uYRSwDm(this.njNibPNp);
                        }
                    });
                    return;
                }
                return;
            }
            LinkedBlockingQueue linkedBlockingQueue = this.njNibPNp.mTWLV;
            MethodQueueObject hicDZW = new MethodQueueObject(null, null, null, null, null, null, null, null, 255, null);
            hicDZW.q1ORKN("ON_ACTIVITY_BACKGROUND");
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(this.gmzPK).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(this.gmzPK) + ")(methodQueue) " + hicDZW.getMethodType() + " ", new Object[0]);
            linkedBlockingQueue.offer(hicDZW);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (this.njNibPNp.jAM6dcNA) {
                Handler handlerAkPTh9t = this.njNibPNp.akPTh9t();
                if (handlerAkPTh9t != null) {
                    handlerAkPTh9t.post(new Runnable() { // from class: com.paytm.paicommon.N1vNRFSd
                        @Override // java.lang.Runnable
                        public final void run() {
                            HicDZW.MY3jR.q1ORKN(this.njNibPNp);
                        }
                    });
                    return;
                }
                return;
            }
            LinkedBlockingQueue linkedBlockingQueue = this.njNibPNp.mTWLV;
            MethodQueueObject hicDZW = new MethodQueueObject(null, null, null, null, null, null, null, null, 255, null);
            hicDZW.q1ORKN("ON_ACTIVITY_PAUSED");
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(this.gmzPK).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(this.gmzPK) + ")(methodQueue) " + hicDZW.getMethodType() + " ", new Object[0]);
            linkedBlockingQueue.offer(hicDZW);
        }

        public final p6.LNd998w.MY3jR qLLw0g() {
            return this.gmzPK;
        }

        public final void rJCQt16() {
            p282j6.Bv3FS bv3FS = p282j6.Bv3FS.eszJ2B0a;
            bv3FS.zDWsfFRp(this.gmzPK).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(this.gmzPK) + ")(methodQueue) [run] onForegroundImpl ", new Object[0]);
            p466p6.RFQ3AA8 rfq3aa8AXYSYCVY = this.njNibPNp.kOOHmYh().eLbhX59K().aXYSYCVY();
            Boolean boolSVizei = rfq3aa8AXYSYCVY != null ? rfq3aa8AXYSYCVY.getIsLocationEnable() : null;
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(boolSVizei, bool)) {
                p466p6.RFQ3AA8 rfq3aa8AXYSYCVY2 = this.njNibPNp.kOOHmYh().eLbhX59K().aXYSYCVY();
                if (!Intrinsics.areEqual(rfq3aa8AXYSYCVY2 != null ? rfq3aa8AXYSYCVY2.getIsLocationOnForegroundOnly() : null, bool) || this.zYD7SXW6 == null) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long l10 = this.zYD7SXW6;
                Intrinsics.checkNotNull(l10);
                if (jCurrentTimeMillis - l10.longValue() >= zPJpxWz()) {
                    p375m6.MY3jR mY3jRYiLiUsMh = this.njNibPNp.yiLiUsMh();
                    HicDZW hicDZWOsx7Pl0E = bv3FS.osx7Pl0E(this.gmzPK);
                    Context context = hicDZWOsx7Pl0E != null ? hicDZWOsx7Pl0E.eszJ2B0a : null;
                    Intrinsics.checkNotNull(context);
                    mY3jRYiLiUsMh.osx7Pl0E(context);
                }
            }
        }

        public final HicDZW rjljd6i() {
            return this.njNibPNp;
        }

        public final void uTIfLNK0() {
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(this.gmzPK).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(this.gmzPK) + ")(methodQueue) [run] onActivityPausedImpl ", new Object[0]);
            kotlinx.coroutines.JQAVH.aXYSYCVY(null, new C1182MY3jR(null), 1, null);
        }

        public final void yxejkub() {
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(this.gmzPK).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(this.gmzPK) + ")(methodQueue) [run] onBackgroundImpl ", new Object[0]);
            p466p6.RFQ3AA8 rfq3aa8AXYSYCVY = this.njNibPNp.kOOHmYh().eLbhX59K().aXYSYCVY();
            if (Intrinsics.areEqual(rfq3aa8AXYSYCVY != null ? rfq3aa8AXYSYCVY.getIsLocationOnForegroundOnly() : null, Boolean.TRUE)) {
                this.njNibPNp.yiLiUsMh().oZ7qYn();
                this.njNibPNp.yiLiUsMh().eszJ2B0a();
            }
        }

        public final int zPJpxWz() {
            return ((Number) this.xINpNt2d.getValue()).intValue();
        }
    }

    public HicDZW(Context applicationContext, p6.LNd998w.MY3jR sdkType) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        this.eszJ2B0a = applicationContext;
        this.aXYSYCVY = sdkType;
        this.mTWLV = new LinkedBlockingQueue();
        this.jAM6dcNA = true;
        this.n84TFkA9 = new Object();
    }

    public static final void aB0u11(String str) {
        bsO5Vo.ydGaB1bU(str);
    }

    public static final void f4bPf(Context context, HicDZW hicDZW) {
        if (context != null) {
            try {
                hicDZW.yiLiUsMh().eszJ2B0a();
            } catch (Exception e10) {
                p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(hicDZW.aXYSYCVY).zDWsfFRp(e10, "(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(hicDZW.aXYSYCVY) + ")", new Object[0]);
            }
        }
    }

    public static final void iQPti(HicDZW hicDZW, p6.LNd998w.MY3jR mY3jR) {
        hicDZW.rtsRj = null;
        if (hicDZW.jAM6dcNA || hicDZW.osx7Pl0E) {
            return;
        }
        p496q6.MY3jR mY3jR2 = hicDZW.zPJpxWz;
        if (mY3jR2 != null) {
            mY3jR2.onErrorLog("[Signal SDK] Worker fallback: 10s passed. enableDiskAccess() is called.");
        }
        bsO5Vo.uYRSwDm(mY3jR);
    }

    public static final void rCZ0V(Context context) {
        bsO5Vo.f4bPf(context);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void aNB31q(MethodQueueObject hicDZW, p6.LNd998w.MY3jR mY3jR) {
        MY3jR mY3jR2;
        MY3jR mY3jR3;
        MY3jR mY3jR4;
        String strZDWsfFRp = hicDZW.getMethodType();
        if (strZDWsfFRp != null) {
            switch (strZDWsfFRp.hashCode()) {
                case -2043999862:
                    if (strZDWsfFRp.equals(com.paytm.notification.models.MethodQueueObject.LOGOUT)) {
                        supclA();
                        break;
                    }
                    break;
                case -1581744421:
                    if (strZDWsfFRp.equals("ADD_EVENT_WITHOUT_UPLOAD")) {
                        p466p6.Lx1jI lx1jIDUI84 = hicDZW.getSignalEvent();
                        Intrinsics.checkNotNull(lx1jIDUI84);
                        egsKh(lx1jIDUI84);
                        break;
                    }
                    break;
                case -964736747:
                    if (strZDWsfFRp.equals("PUSH_EVENT")) {
                        p466p6.Lx1jI lx1jIDUI85 = hicDZW.getSignalEvent();
                        Intrinsics.checkNotNull(lx1jIDUI85);
                        ajI4U(lx1jIDUI85);
                        break;
                    }
                    break;
                case -355335304:
                    if (strZDWsfFRp.equals(com.paytm.notification.models.MethodQueueObject.UPDATE_CONFIG)) {
                        p466p6.RFQ3AA8 rfq3aa8EszJ2B0a = hicDZW.getConfig();
                        Intrinsics.checkNotNull(rfq3aa8EszJ2B0a);
                        pv6OM(rfq3aa8EszJ2B0a, mY3jR);
                        break;
                    }
                    break;
                case -337429034:
                    if (strZDWsfFRp.equals("UPLOAD_PRIORITY_EVENTS")) {
                        gGesuy64();
                        break;
                    }
                    break;
                case -209606146:
                    if (strZDWsfFRp.equals("ON_ACTIVITY_PAUSED") && (mY3jR2 = this.rJCQt16) != null) {
                        mY3jR2.uTIfLNK0();
                    }
                    break;
                case 72611657:
                    if (strZDWsfFRp.equals(p497q7.SFMiYa.LOGIN)) {
                        String strOZ7qYn = hicDZW.getUserId();
                        Intrinsics.checkNotNull(strOZ7qYn);
                        oFBLnx7(strOZ7qYn);
                        break;
                    }
                    break;
                case 528058899:
                    if (strZDWsfFRp.equals("ON_ACTIVITY_FOREGROUND") && (mY3jR3 = this.rJCQt16) != null) {
                        mY3jR3.rJCQt16();
                    }
                    break;
                case 963817096:
                    if (strZDWsfFRp.equals("ON_REQUEST_PERMISSIONS_RESULT")) {
                        Integer numOsx7Pl0E = hicDZW.getRequestCode();
                        Intrinsics.checkNotNull(numOsx7Pl0E);
                        int iIntValue = numOsx7Pl0E.intValue();
                        String[] strArrIvfTYNl = hicDZW.getPermissions();
                        Intrinsics.checkNotNull(strArrIvfTYNl);
                        int[] iArrAXYSYCVY = hicDZW.getGrantResults();
                        Intrinsics.checkNotNull(iArrAXYSYCVY);
                        qCP0O(iIntValue, strArrIvfTYNl, iArrAXYSYCVY);
                        break;
                    }
                    break;
                case 1330957813:
                    if (strZDWsfFRp.equals("GET_LAST_LOCATION")) {
                        p496q6.RFQ3AA8 rfq3aa8ELbhX59K = hicDZW.getLocationCallback();
                        Intrinsics.checkNotNull(rfq3aa8ELbhX59K);
                        hOK23P5(rfq3aa8ELbhX59K);
                        break;
                    }
                    break;
                case 1506375166:
                    if (strZDWsfFRp.equals("ON_ACTIVITY_BACKGROUND") && (mY3jR4 = this.rJCQt16) != null) {
                        mY3jR4.yxejkub();
                    }
                    break;
                case 1604334656:
                    if (strZDWsfFRp.equals("UPDATE_NETWORK_FIELDS")) {
                        rE2D9ww(this.yxejkub);
                        break;
                    }
                    break;
            }
        }
    }

    public final void ajI4U(p466p6.Lx1jI lx1jI) {
        p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")(methodQueue) [run] pushEventImpl  " + lx1jI + " ", new Object[0]);
        e13FQ6(lx1jI);
    }

    public final Handler akPTh9t() {
        return this.uYRSwDm;
    }

    public final void asrpyB(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.oZ7qYn = str;
    }

    public final void ax4dV(p496q6.AAnYcst aAnYcst) {
        this.qLLw0g = aAnYcst;
    }

    public final Boolean baBvqf() {
        return this.ivfTYNl;
    }

    public final String bzHsCEa() {
        String str = this.oZ7qYn;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sdkVersion");
        return null;
    }

    public final void cNOKsX(p496q6.LNd998w lNd998w) {
        this.q1ORKN = lNd998w;
    }

    public final void ceTXybVl() {
        Handler handler;
        Runnable runnable = this.rtsRj;
        if (runnable != null && (handler = this.uYRSwDm) != null) {
            handler.removeCallbacks(runnable);
        }
        this.rtsRj = null;
    }

    public final void cn2fu(int i10, String[] strArr, int[] iArr) {
        yiLiUsMh().qLLw0g(this.eszJ2B0a, i10, strArr, iArr);
    }

    public final void d3penA(final Context context) {
        Handler handler = this.uYRSwDm;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.paytm.paicommon.LNd998w
                @Override // java.lang.Runnable
                public final void run() {
                    HicDZW.f4bPf(context, this);
                }
            });
        }
    }

    public final void dhljW(Context context, p6.LNd998w.MY3jR mY3jR) {
        synchronized (this.n84TFkA9) {
            if (context != null) {
                try {
                    this.yxejkub = context.getApplicationContext();
                    if (this.rjljd6i == null) {
                        pIeOLUO0(p313k6.N1vNRFSd.eszJ2B0a().eLbhX59K(new p313k6.RFQ3AA8(context)).aXYSYCVY(new p313k6.MY3jR(mY3jR)).zDWsfFRp(new p313k6.GU39Hcg(mY3jR)).eszJ2B0a());
                    }
                    this.rJCQt16 = new MY3jR(this, context, mY3jR);
                    com.paytm.paicommon.util.RFQ3AA8 rfq3aa8ELbhX59K = com.paytm.paicommon.util.RFQ3AA8.qLLw0g.eLbhX59K(context);
                    MY3jR mY3jR2 = this.rJCQt16;
                    Intrinsics.checkNotNull(mY3jR2);
                    rfq3aa8ELbhX59K.rJCQt16(mY3jR2);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (this.uYRSwDm == null) {
                HandlerThread handlerThread = new HandlerThread("SignalSDK");
                handlerThread.start();
                this.uYRSwDm = new Handler(handlerThread.getLooper());
                yRhi0ouT(mY3jR);
            }
            if (mY3jR == p6.LNd998w.MY3jR.SIGNAL) {
                if (this.dUI84) {
                    p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(mY3jR).yxejkub(new n6.AAnYcst.MY3jR(this.zPJpxWz));
                } else {
                    p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(mY3jR).yxejkub(new p405n6.MY3jR(this.zPJpxWz));
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void e13FQ6(p466p6.Lx1jI lx1jI) {
        try {
            kOOHmYh().ivfTYNl().qLLw0g(this.eszJ2B0a, lx1jI, yiLiUsMh().eLbhX59K(), this.aXYSYCVY, bzHsCEa());
        } catch (Exception e10) {
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).zDWsfFRp(e10, "(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")", new Object[0]);
        }
    }

    public final void egsKh(p466p6.Lx1jI lx1jI) {
        p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")(methodQueue) [run] addEventWithoutUploadImpl  " + lx1jI + " ", new Object[0]);
        z3luKc(lx1jI);
    }

    public final void fIz14cTt() {
        try {
            kOOHmYh().ivfTYNl().dUI84(this.yxejkub, this.aXYSYCVY);
        } catch (Exception e10) {
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).zDWsfFRp(e10, "(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")", new Object[0]);
        }
    }

    public final void gGesuy64() {
        p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")(methodQueue) [run] uploadPriorityEventsImpl  ", new Object[0]);
        oG3PNj();
    }

    public final p496q6.AAnYcst gOqrBax() {
        return this.qLLw0g;
    }

    public final void gbFHS2() {
        kOOHmYh().eLbhX59K().zDWsfFRp();
    }

    public final void hOK23P5(p496q6.RFQ3AA8 rfq3aa8) {
        p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")(methodQueue) [run] getLastKnownLocationImpl ", new Object[0]);
        rrOpSI(rfq3aa8);
    }

    public final void htsFy(Context context, p6.LNd998w.MY3jR mY3jR) {
        try {
            this.osx7Pl0E = false;
            if (context == null) {
                p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(mY3jR).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ") Context is null. PAI Signal init failed. ", new Object[0]);
                return;
            }
            p282j6.Bv3FS bv3FS = p282j6.Bv3FS.eszJ2B0a;
            HicDZW hicDZWOsx7Pl0E = bv3FS.osx7Pl0E(mY3jR);
            if (hicDZWOsx7Pl0E == null) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                hicDZWOsx7Pl0E = bv3FS.eLbhX59K(applicationContext, mY3jR);
            }
            if (hicDZWOsx7Pl0E.eLbhX59K) {
                return;
            }
            synchronized (HicDZW.class) {
                try {
                    if (!hicDZWOsx7Pl0E.eLbhX59K) {
                        hicDZWOsx7Pl0E.oqgjooY();
                        bv3FS.zDWsfFRp(mY3jR).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ") PAI Signal initialized...", new Object[0]);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Exception e10) {
            p282j6.Bv3FS bv3FS2 = p282j6.Bv3FS.eszJ2B0a;
            HicDZW hicDZWOsx7Pl0E2 = bv3FS2.osx7Pl0E(mY3jR);
            if (hicDZWOsx7Pl0E2 != null) {
                hicDZWOsx7Pl0E2.sgXstV();
            }
            bv3FS2.aXYSYCVY(mY3jR);
            bv3FS2.zDWsfFRp(mY3jR).zDWsfFRp(e10, "(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")", new Object[0]);
        }
    }

    public final boolean jNLC3lHE() {
        return this.dUI84;
    }

    public final void k1RnCK1W(boolean z10) {
        this.dUI84 = z10;
    }

    public final p313k6.W7Cnq5 kOOHmYh() {
        p313k6.W7Cnq5 w7Cnq5 = this.rjljd6i;
        if (w7Cnq5 != null) {
            return w7Cnq5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("signalComponent");
        return null;
    }

    public final p496q6.MY3jR m7KrVcu() {
        return this.zPJpxWz;
    }

    public final void myMyVU(p6.LNd998w.MY3jR mY3jR) {
        this.jAM6dcNA = true;
        ydGaB1bU(mY3jR);
    }

    public final void nZaGFW(Context context) {
        if (context != null) {
            kOOHmYh().eLbhX59K().zPJpxWz(context, this.aXYSYCVY);
        }
    }

    public final void oFBLnx7(String str) {
        p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")(methodQueue) [run] loginImpl  " + str, new Object[0]);
        zlPyDfl(str);
    }

    public final void oG3PNj() {
        try {
            kOOHmYh().ivfTYNl().mTWLV(this.aXYSYCVY);
        } catch (Exception e10) {
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).zDWsfFRp(e10, "(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")", new Object[0]);
        }
    }

    public final void oqgjooY() {
        this.eLbhX59K = true;
        this.zDWsfFRp = false;
        yiLiUsMh().dUI84(kOOHmYh().eLbhX59K(), kOOHmYh().eszJ2B0a(), kOOHmYh().ivfTYNl(), kOOHmYh().zDWsfFRp());
        kOOHmYh().eLbhX59K().dUI84(this.eszJ2B0a);
        kOOHmYh().eLbhX59K().oZ7qYn(this.eszJ2B0a);
    }

    public final void pGHyP(p496q6.MY3jR mY3jR) {
        this.zPJpxWz = mY3jR;
    }

    public final void pIeOLUO0(p313k6.W7Cnq5 w7Cnq5) {
        Intrinsics.checkNotNullParameter(w7Cnq5, "<set-?>");
        this.rjljd6i = w7Cnq5;
    }

    public final boolean pXVfQS() {
        boolean z10;
        synchronized (HicDZW.class) {
            z10 = (p282j6.Bv3FS.eszJ2B0a.osx7Pl0E(this.aXYSYCVY) == null || this.osx7Pl0E) ? false : true;
        }
        return z10;
    }

    public final void pv6OM(p466p6.RFQ3AA8 rfq3aa8, p6.LNd998w.MY3jR mY3jR) {
        p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(mY3jR).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")(methodQueue) [run] updateConfigImpl  " + rfq3aa8 + " ", new Object[0]);
        sgCXktTD(rfq3aa8);
    }

    public final void qCP0O(int i10, String[] strArr, int[] iArr) {
        p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")(methodQueue) [run] onRequestPermissionsResultImpl " + i10 + " " + strArr + " " + iArr + " ", new Object[0]);
        cn2fu(i10, strArr, iArr);
    }

    public final void rE2D9ww(Context context) {
        p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")(methodQueue) [run] updateNetworkFieldsImpl  ", new Object[0]);
        nZaGFW(context);
    }

    public final void rrOpSI(p496q6.RFQ3AA8 rfq3aa8) {
        p466p6.JQAVH jqavhELbhX59K;
        Float latitude;
        if (yiLiUsMh().eLbhX59K() == null || !((jqavhELbhX59K = yiLiUsMh().eLbhX59K()) == null || (latitude = jqavhELbhX59K.getLatitude()) == null || Float.compare(latitude.floatValue(), 0) != 0)) {
            yiLiUsMh().aXYSYCVY(rfq3aa8);
            return;
        }
        p466p6.JQAVH jqavhELbhX59K2 = yiLiUsMh().eLbhX59K();
        if (jqavhELbhX59K2 != null) {
            rfq3aa8.eszJ2B0a(jqavhELbhX59K2);
        }
    }

    public final Context sVizei() {
        return this.yxejkub;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0124  */
    public final void sgCXktTD(p466p6.RFQ3AA8 rfq3aa8) {
        boolean zBooleanValue;
        p282j6.Bv3FS bv3FS = p282j6.Bv3FS.eszJ2B0a;
        p405n6.AAnYcst.C1573AAnYcst c1573AAnYcstZDWsfFRp = bv3FS.zDWsfFRp(this.aXYSYCVY);
        p466p6.LNd998w lNd998w = p466p6.LNd998w.eszJ2B0a;
        c1573AAnYcstZDWsfFRp.eszJ2B0a("(" + lNd998w.eLbhX59K(this.aXYSYCVY) + ") Paytm analytics update config.... ", new Object[0]);
        if (this.rjljd6i == null) {
            bv3FS.zDWsfFRp(this.aXYSYCVY).eszJ2B0a("(" + lNd998w.eLbhX59K(this.aXYSYCVY) + ") signalComponent is not initialized", new Object[0]);
            Ac.HicDZW.eLbhX59K("signalComponent is not initialized");
            return;
        }
        bv3FS.zDWsfFRp(this.aXYSYCVY).eszJ2B0a("(" + lNd998w.eLbhX59K(this.aXYSYCVY) + ")(methodQueue) [run] updateConfig piacommon signal >>> ", new Object[0]);
        p466p6.RFQ3AA8 rfq3aa8AXYSYCVY = kOOHmYh().eLbhX59K().aXYSYCVY();
        if (rfq3aa8.getIsLocationEnable() != null && rfq3aa8AXYSYCVY != null && (!this.zDWsfFRp || rfq3aa8AXYSYCVY.getIsLocationEnable() == null || !Intrinsics.areEqual(rfq3aa8.getIsLocationEnable(), rfq3aa8AXYSYCVY.getIsLocationEnable()) || rfq3aa8AXYSYCVY.getIsLocationOnForegroundOnly() == null || !Intrinsics.areEqual(rfq3aa8.getIsLocationOnForegroundOnly(), rfq3aa8AXYSYCVY.getIsLocationOnForegroundOnly()) || rfq3aa8AXYSYCVY.getLocationSchedulingTime() == null || !Intrinsics.areEqual(rfq3aa8.getLocationSchedulingTime(), rfq3aa8AXYSYCVY.getLocationSchedulingTime()))) {
            Boolean boolSVizei = rfq3aa8.getIsLocationEnable() == null ? rfq3aa8AXYSYCVY.getIsLocationEnable() : rfq3aa8.getIsLocationEnable();
            bv3FS.zDWsfFRp(this.aXYSYCVY).eszJ2B0a("(" + lNd998w.eLbhX59K(this.aXYSYCVY) + ")(methodQueue) [run] updateConfig piacommon signal isLocationEnable >>> " + boolSVizei, new Object[0]);
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(boolSVizei, bool)) {
                if (rfq3aa8.getIsLocationOnForegroundOnly() == null) {
                    Boolean boolM7KrVcu = rfq3aa8AXYSYCVY.getIsLocationOnForegroundOnly();
                    if (boolM7KrVcu != null) {
                        zBooleanValue = boolM7KrVcu.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                } else {
                    Boolean boolM7KrVcu2 = rfq3aa8.getIsLocationOnForegroundOnly();
                    if (boolM7KrVcu2 != null) {
                        zBooleanValue = boolM7KrVcu2.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                }
                boolean zIvfTYNl = yiLiUsMh().ivfTYNl(this.eszJ2B0a);
                bv3FS.zDWsfFRp(this.aXYSYCVY).eszJ2B0a("(" + lNd998w.eLbhX59K(this.aXYSYCVY) + ")(methodQueue) [run] updateConfig piacommon signal isLocationOnForegroundOnly >>> " + zBooleanValue, new Object[0]);
                if (!zIvfTYNl) {
                    this.ivfTYNl = bool;
                } else if (zBooleanValue) {
                    bv3FS.zDWsfFRp(p6.LNd998w.MY3jR.SIGNAL).oZ7qYn("udpateConfig - config changed, isLocationOnForegroundOnly is false so not running any location job", new Object[0]);
                } else {
                    yiLiUsMh().rjljd6i();
                }
            } else {
                d3penA(this.eszJ2B0a);
            }
        }
        kOOHmYh().eLbhX59K().qLLw0g(rfq3aa8);
        rfq3aa8.nZaGFW(Boolean.valueOf(this.dUI84));
        kOOHmYh().eLbhX59K().ivfTYNl();
        if (!this.zDWsfFRp) {
            kOOHmYh().ivfTYNl().q1ORKN(rfq3aa8, yiLiUsMh().eLbhX59K(), kOOHmYh().zDWsfFRp(), this.aXYSYCVY, bzHsCEa());
        }
        this.zDWsfFRp = true;
    }

    public final void sgXstV() {
        try {
            p496q6.LNd998w lNd998w = this.q1ORKN;
            if (lNd998w != null) {
                lNd998w.eszJ2B0a(kOOHmYh().eszJ2B0a());
            }
            d3penA(this.eszJ2B0a);
        } catch (Exception e10) {
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).zDWsfFRp(e10, "(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")", new Object[0]);
        }
    }

    public final void supclA() {
        p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).eszJ2B0a("(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")(methodQueue) [run] logoutImpl ", new Object[0]);
        gbFHS2();
    }

    public final void u4hrVG5i(p496q6.N1vNRFSd n1vNRFSd) {
        this.uTIfLNK0 = n1vNRFSd;
    }

    public final p496q6.N1vNRFSd wZvYQ() {
        return this.uTIfLNK0;
    }

    public final void yRhi0ouT(final p6.LNd998w.MY3jR mY3jR) {
        Handler handler;
        if (this.dUI84 || this.jAM6dcNA || (handler = this.uYRSwDm) == null) {
            return;
        }
        ceTXybVl();
        Runnable runnable = new Runnable() { // from class: com.paytm.paicommon.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                HicDZW.iQPti(this.njNibPNp, mY3jR);
            }
        };
        this.rtsRj = runnable;
        handler.postDelayed(runnable, 10000L);
    }

    public final void ydGaB1bU(p6.LNd998w.MY3jR mY3jR) {
        HicDZW hicDZWOsx7Pl0E;
        synchronized (HicDZW.class) {
            try {
                if (!this.osx7Pl0E && (hicDZWOsx7Pl0E = p282j6.Bv3FS.eszJ2B0a.osx7Pl0E(mY3jR)) != null && !hicDZWOsx7Pl0E.eLbhX59K) {
                    htsFy(this.yxejkub, mY3jR);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        while (true) {
            MethodQueueObject hicDZW = (MethodQueueObject) this.mTWLV.poll();
            if (hicDZW == null) {
                return;
            }
            try {
                synchronized (HicDZW.class) {
                    try {
                        aNB31q(hicDZW, mY3jR);
                        Unit unit2 = Unit.INSTANCE;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            } catch (Exception e10) {
                p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(mY3jR).zDWsfFRp(e10, "(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(mY3jR) + ")", new Object[0]);
            }
        }
    }

    public final p375m6.MY3jR yiLiUsMh() {
        p375m6.MY3jR mY3jR = this.oyaOvpOs;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationProvider");
        return null;
    }

    public final void z3luKc(p466p6.Lx1jI lx1jI) {
        try {
            kOOHmYh().ivfTYNl().ivfTYNl(lx1jI, yiLiUsMh().eLbhX59K(), this.aXYSYCVY, bzHsCEa());
        } catch (Exception e10) {
            p282j6.Bv3FS.eszJ2B0a.zDWsfFRp(this.aXYSYCVY).zDWsfFRp(e10, "(" + p466p6.LNd998w.eszJ2B0a.eLbhX59K(this.aXYSYCVY) + ")", new Object[0]);
        }
    }

    public final void zgyCN88q(p375m6.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        this.oyaOvpOs = mY3jR;
    }

    public final void zlPyDfl(String str) {
        kOOHmYh().eLbhX59K().eLbhX59K(str);
    }
}
