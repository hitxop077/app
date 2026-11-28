package net.one97.paytm.app.init;

import android.app.Application;
import app.rive.runtime.kotlin.core.RendererType;
import app.rive.runtime.kotlin.core.Rive;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.utils.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XbU7b {
    public static volatile boolean aXYSYCVY;
    public static final XbU7b eszJ2B0a = new XbU7b();
    public static final p349lb.MY3jR eLbhX59K = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
    public static final int zDWsfFRp = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Application $app;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Application application, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$app = application;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$app, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                XbU7b xbU7b = XbU7b.eszJ2B0a;
                Application application = this.$app;
                this.label = 1;
                if (xbU7b.eszJ2B0a(application, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return XbU7b.this.eszJ2B0a(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Application $app;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Application application, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$app = application;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$app, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                XbU7b xbU7b = XbU7b.eszJ2B0a;
                Application application = this.$app;
                this.label = 1;
                if (xbU7b.eszJ2B0a(application, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final String aXYSYCVY(Application app2, boolean z10, QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(app2, "app");
        Intrinsics.checkNotNullParameter(scope, "scope");
        String str = z10 ? "skipped_bg" : "io_thread";
        if (Intrinsics.areEqual(str, "io_thread")) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(scope, net.one97.paytm.utils.LNd998w.eszJ2B0a.eszJ2B0a(), null, new AAnYcst(app2, null), 2, null);
        }
        UvR31Td.oyaOvpOs("riveInitMode", str);
        return str;
    }

    public final void eLbhX59K(Application app2, QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(app2, "app");
        Intrinsics.checkNotNullParameter(scope, "scope");
        if (aXYSYCVY) {
            return;
        }
        UvR31Td.oyaOvpOs("riveInitMode", "io_thread");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(scope, net.one97.paytm.utils.LNd998w.eszJ2B0a.eszJ2B0a(), null, new RFQ3AA8(app2, null), 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eszJ2B0a(Application application, Continuation continuation) {
        MY3jR mY3jR;
        p349lb.MY3jR mY3jR2;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object obj = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (aXYSYCVY) {
                return Unit.INSTANCE;
            }
            mY3jR2 = eLbhX59K;
            mY3jR.L$0 = application;
            mY3jR.L$1 = mY3jR2;
            mY3jR.label = 1;
            if (mY3jR2.osx7Pl0E(null, mY3jR) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p349lb.MY3jR mY3jR3 = (p349lb.MY3jR) mY3jR.L$1;
            Application application2 = (Application) mY3jR.L$0;
            ResultKt.throwOnFailure(obj);
            mY3jR2 = mY3jR3;
            application = application2;
        }
        try {
            if (!aXYSYCVY) {
                try {
                    Rive.INSTANCE.init(application, RendererType.Rive);
                    aXYSYCVY = true;
                } catch (Throwable th2) {
                    Ac.HicDZW.zDWsfFRp(th2);
                }
            }
            Unit unit = Unit.INSTANCE;
            mY3jR2.dUI84(null);
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            mY3jR2.dUI84(null);
            throw th3;
        }
    }
}
