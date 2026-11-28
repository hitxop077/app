package net.one97.paytm.scanner.utils;

import android.content.Context;
import java.lang.ref.SoftReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.scanner.fastscan.view.ScanViewDelegate;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class O5Z56VT6 {
    public static SoftReference aXYSYCVY;
    public static SoftReference eLbhX59K;
    public static final O5Z56VT6 eszJ2B0a = new O5Z56VT6();
    public static G6.XR9Xco ivfTYNl;
    public static X6.Jg4Z0Io9 osx7Pl0E;
    public static SoftReference zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Context context, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Fm.AAnYcst.eszJ2B0a.eLbhX59K();
            Context context = this.$context;
            if (H8UuVVi.aXYSYCVY()) {
                O5Z56VT6.eszJ2B0a.rtsRj(context);
            } else {
                O5Z56VT6.eszJ2B0a.sMxPLer(context);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Pm.MY3jR mY3jR = Pm.MY3jR.eszJ2B0a;
            mY3jR.aXYSYCVY();
            mY3jR.eszJ2B0a();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (Sm.W7Cnq5.qLLw0g()) {
                O5Z56VT6.eszJ2B0a.oyaOvpOs();
            } else {
                O5Z56VT6.eszJ2B0a.n84TFkA9();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Context context, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Context context = this.$context;
            if (!Sm.W7Cnq5.qLLw0g()) {
                O5Z56VT6.eszJ2B0a.bsO5Vo(context);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void bsO5Vo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SoftReference softReference = aXYSYCVY;
        if ((softReference != null ? (ScanViewDelegate) softReference.get() : null) != null) {
            return;
        }
        jAM6dcNA(new ScanViewDelegate(context));
        Fm.AAnYcst.eszJ2B0a.eLbhX59K();
    }

    public final void dUI84(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SoftReference softReference = aXYSYCVY;
        if (softReference != null) {
            softReference.clear();
        }
        aXYSYCVY = null;
        ivfTYNl(context);
    }

    public final void eLbhX59K() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new MY3jR(null), 2, null);
    }

    public final void ivfTYNl(Context context) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.eLbhX59K(), null, new RFQ3AA8(context, null), 2, null);
    }

    public final void jAM6dcNA(ScanViewDelegate view) {
        Intrinsics.checkNotNullParameter(view, "view");
        SoftReference softReference = aXYSYCVY;
        if ((softReference != null ? (ScanViewDelegate) softReference.get() : null) != null) {
            return;
        }
        aXYSYCVY = new SoftReference(view);
    }

    public final void mTWLV(net.one97.paytm.scannerV2.fastscan.LNd998w fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (Sm.W7Cnq5.rjljd6i()) {
            SoftReference softReference = zDWsfFRp;
            if ((softReference != null ? (net.one97.paytm.scannerV2.fastscan.LNd998w) softReference.get() : null) != null) {
                return;
            }
            zDWsfFRp = new SoftReference(fragment);
        }
    }

    public final void n84TFkA9() {
        SoftReference softReference = eLbhX59K;
        if ((softReference != null ? (net.one97.paytm.scanner.fastscan.AXWzg4r) softReference.get() : null) != null) {
            return;
        }
        net.one97.paytm.scanner.fastscan.AXWzg4r w7Cnq5 = H8UuVVi.aXYSYCVY() ? new net.one97.paytm.scanner.fastscan.scannerx.W7Cnq5() : new net.one97.paytm.scanner.fastscan.scanosaur.LNd998w();
        rJCQt16(w7Cnq5);
        w7Cnq5.hashCode();
    }

    public final void oZ7qYn() {
        if (Sm.W7Cnq5.qLLw0g()) {
            eszJ2B0a.yxejkub();
        }
    }

    public final void osx7Pl0E() {
        SoftReference softReference = aXYSYCVY;
        if (softReference != null) {
            softReference.clear();
        }
        SoftReference softReference2 = eLbhX59K;
        if (softReference2 != null) {
            softReference2.clear();
        }
        SoftReference softReference3 = zDWsfFRp;
        if (softReference3 != null) {
            softReference3.clear();
        }
    }

    public final void oyaOvpOs() {
        if (Sm.W7Cnq5.rjljd6i()) {
            SoftReference softReference = zDWsfFRp;
            if ((softReference != null ? (net.one97.paytm.scannerV2.fastscan.LNd998w) softReference.get() : null) != null) {
                return;
            }
            net.one97.paytm.scannerV2.fastscan.LNd998w gU39Hcg = H8UuVVi.aXYSYCVY() ? new net.one97.paytm.scannerV2.fastscan.scannerx.GU39Hcg() : new net.one97.paytm.scannerV2.fastscan.scanosaur.N1vNRFSd();
            mTWLV(gU39Hcg);
            gU39Hcg.hashCode();
        }
    }

    public final G6.XR9Xco q1ORKN(Context context) {
        G6.XR9Xco xR9XcoEszJ2B0a;
        Intrinsics.checkNotNullParameter(context, "context");
        G6.XR9Xco xR9Xco = ivfTYNl;
        if (xR9Xco != null) {
            xR9Xco.hashCode();
            return xR9Xco;
        }
        synchronized (this) {
            try {
                xR9XcoEszJ2B0a = ivfTYNl;
                if (xR9XcoEszJ2B0a == null) {
                    xR9XcoEszJ2B0a = G6.XR9Xco.MY3jR.eszJ2B0a.eszJ2B0a(context, Im.RFQ3AA8.eszJ2B0a, Im.MY3jR.eszJ2B0a);
                    if (Sm.W7Cnq5.rjljd6i()) {
                        xR9XcoEszJ2B0a.hashCode();
                        ivfTYNl = xR9XcoEszJ2B0a;
                    } else {
                        xR9XcoEszJ2B0a.hashCode();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return xR9XcoEszJ2B0a;
    }

    public final ScanViewDelegate qLLw0g() {
        SoftReference softReference = aXYSYCVY;
        if (softReference != null) {
            return (ScanViewDelegate) softReference.get();
        }
        return null;
    }

    public final void rJCQt16(net.one97.paytm.scanner.fastscan.AXWzg4r fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        SoftReference softReference = eLbhX59K;
        if ((softReference != null ? (net.one97.paytm.scanner.fastscan.AXWzg4r) softReference.get() : null) != null) {
            return;
        }
        eLbhX59K = new SoftReference(fragment);
    }

    public final net.one97.paytm.scannerV2.fastscan.LNd998w rjljd6i() {
        SoftReference softReference = zDWsfFRp;
        net.one97.paytm.scannerV2.fastscan.LNd998w lNd998w = softReference != null ? (net.one97.paytm.scannerV2.fastscan.LNd998w) softReference.get() : null;
        if (lNd998w == null || (!lNd998w.isAdded() && lNd998w.getActivity() == null)) {
            SoftReference softReference2 = zDWsfFRp;
            if (softReference2 != null) {
                return (net.one97.paytm.scannerV2.fastscan.LNd998w) softReference2.get();
            }
            return null;
        }
        SoftReference softReference3 = zDWsfFRp;
        if (softReference3 != null) {
            softReference3.clear();
        }
        Ac.HicDZW.zDWsfFRp(new IllegalStateException("[PreInflateHelper] Core Revamp Fragment was requested to be used but already attached to the previous instance of Activity"));
        return null;
    }

    public final void rtsRj(Context context) {
        D6.MY3jR.C0028MY3jR c0028MY3jR = D6.MY3jR.eszJ2B0a;
        c0028MY3jR.aXYSYCVY(q1ORKN(context));
        c0028MY3jR.eszJ2B0a().hashCode();
    }

    public final void sMxPLer(Context context) {
        R6.AAnYcst.MY3jR mY3jR = R6.AAnYcst.eszJ2B0a;
        if (mY3jR.eLbhX59K()) {
            return;
        }
        mY3jR.aXYSYCVY(uTIfLNK0(context));
        mY3jR.eszJ2B0a().hashCode();
    }

    public final X6.Jg4Z0Io9 uTIfLNK0(Context context) {
        X6.Jg4Z0Io9 jg4Z0Io9EszJ2B0a;
        Intrinsics.checkNotNullParameter(context, "context");
        X6.Jg4Z0Io9 jg4Z0Io9 = osx7Pl0E;
        if (jg4Z0Io9 != null) {
            jg4Z0Io9.hashCode();
            return jg4Z0Io9;
        }
        synchronized (this) {
            try {
                jg4Z0Io9EszJ2B0a = osx7Pl0E;
                if (jg4Z0Io9EszJ2B0a == null) {
                    jg4Z0Io9EszJ2B0a = X6.Jg4Z0Io9.eszJ2B0a.eszJ2B0a(context, Im.RFQ3AA8.eszJ2B0a, Im.MY3jR.eszJ2B0a);
                    if (Sm.W7Cnq5.rjljd6i()) {
                        jg4Z0Io9EszJ2B0a.hashCode();
                        osx7Pl0E = jg4Z0Io9EszJ2B0a;
                    } else {
                        jg4Z0Io9EszJ2B0a.hashCode();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return jg4Z0Io9EszJ2B0a;
    }

    public final void uYRSwDm(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        eLbhX59K();
        ivfTYNl(context);
        zDWsfFRp(context);
        p454op.AAnYcst.zDWsfFRp().prefetchKeysForEASJourney();
        oZ7qYn();
    }

    public final void yxejkub() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new LNd998w(null), 2, null);
    }

    public final void zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Sm.W7Cnq5.rjljd6i()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(OhhnIqrf.njNibPNp, Q5YIo.aXYSYCVY(), null, new AAnYcst(context, null), 2, null);
        }
    }

    public final net.one97.paytm.scanner.fastscan.AXWzg4r zPJpxWz() {
        SoftReference softReference = eLbhX59K;
        net.one97.paytm.scanner.fastscan.AXWzg4r aXWzg4r = softReference != null ? (net.one97.paytm.scanner.fastscan.AXWzg4r) softReference.get() : null;
        if (aXWzg4r == null || (!aXWzg4r.isAdded() && aXWzg4r.getActivity() == null)) {
            SoftReference softReference2 = eLbhX59K;
            if (softReference2 != null) {
                return (net.one97.paytm.scanner.fastscan.AXWzg4r) softReference2.get();
            }
            return null;
        }
        SoftReference softReference3 = eLbhX59K;
        if (softReference3 != null) {
            softReference3.clear();
        }
        SoftReference softReference4 = aXYSYCVY;
        if (softReference4 != null) {
            softReference4.clear();
        }
        Ac.HicDZW.zDWsfFRp(new IllegalStateException("[PreInflateHelper] Fragment was requested to be used but already attached to the previous instance of Activity"));
        return null;
    }
}
