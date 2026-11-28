package net.one97.paytm.app.init;

import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.R;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.homepage.helper.LksRT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LNd998w {
    public final QLaNltKD aXYSYCVY;
    public boolean dUI84;
    public final String eLbhX59K;
    public final CJRJarvisApplication eszJ2B0a;
    public View ivfTYNl;
    public boolean oZ7qYn;
    public View osx7Pl0E;
    public final Object rjljd6i;
    public View zDWsfFRp;
    public final Object zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LNd998w lNd998w = LNd998w.this;
            lNd998w.zDWsfFRp = lNd998w.dUI84();
            LNd998w lNd998w2 = LNd998w.this;
            lNd998w2.ivfTYNl = lNd998w2.zDWsfFRp;
            LNd998w lNd998w3 = LNd998w.this;
            lNd998w3.osx7Pl0E = lNd998w3.rjljd6i();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public LNd998w(CJRJarvisApplication app2, QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(app2, "app");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.eszJ2B0a = app2;
        this.aXYSYCVY = scope;
        this.eLbhX59K = "CJRJarvisApplication";
        this.rjljd6i = new Object();
        this.zPJpxWz = new Object();
    }

    public final View dUI84() {
        synchronized (this.rjljd6i) {
            try {
                if (!this.dUI84) {
                    this.dUI84 = true;
                    Unit unit = Unit.INSTANCE;
                    View viewInflate = LayoutInflater.from(CJRJarvisApplication.INSTANCE.aXYSYCVY()).inflate(R.layout.action_bar_layout_home, (ViewGroup) null);
                    synchronized (this.rjljd6i) {
                        this.ivfTYNl = viewInflate;
                        this.zDWsfFRp = viewInflate;
                        Object obj = this.rjljd6i;
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Object");
                        obj.notify();
                    }
                    return viewInflate;
                }
                if (!Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
                    return null;
                }
                while (true) {
                    View view = this.zDWsfFRp;
                    if (view != null) {
                        return view;
                    }
                    try {
                        Object obj2 = this.rjljd6i;
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type java.lang.Object");
                        obj2.wait();
                    } catch (InterruptedException e10) {
                        e10.getMessage();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final View ivfTYNl() {
        return dUI84();
    }

    public final View oZ7qYn() {
        return rjljd6i();
    }

    public final View osx7Pl0E() {
        return this.ivfTYNl;
    }

    public final void q1ORKN() {
        this.ivfTYNl = null;
    }

    public final void qLLw0g() {
        this.zDWsfFRp = null;
        this.dUI84 = false;
    }

    public final View rjljd6i() {
        synchronized (this.zPJpxWz) {
            if (!this.oZ7qYn) {
                this.oZ7qYn = true;
                Unit unit = Unit.INSTANCE;
                CJRJarvisApplication cJRJarvisApplicationAXYSYCVY = CJRJarvisApplication.INSTANCE.aXYSYCVY();
                View viewInflate = LayoutInflater.from(cJRJarvisApplicationAXYSYCVY).inflate(R.layout.home_activity_main, (ViewGroup) null);
                LksRT6.eszJ2B0a.aXYSYCVY(cJRJarvisApplicationAXYSYCVY);
                synchronized (this.zPJpxWz) {
                    this.osx7Pl0E = viewInflate;
                    Object obj = this.zPJpxWz;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Object");
                    obj.notify();
                }
                return viewInflate;
            }
            if (!Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
                return null;
            }
            while (true) {
                View view = this.osx7Pl0E;
                if (view != null) {
                    return view;
                }
                try {
                    Object obj2 = this.zPJpxWz;
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type java.lang.Object");
                    obj2.wait();
                } catch (InterruptedException e10) {
                    e10.getMessage();
                }
            }
        }
    }

    public final void uTIfLNK0() {
        this.osx7Pl0E = null;
        this.oZ7qYn = false;
    }

    public final void zPJpxWz() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.aXYSYCVY, Q5YIo.aXYSYCVY(), null, new MY3jR(null), 2, null);
    }
}
