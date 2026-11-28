package androidx.compose.animation.core;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZQB7k {
    public final AtomicReference eszJ2B0a = new AtomicReference(null);
    public final p349lb.MY3jR aXYSYCVY = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<Continuation<Object>, Object> $block;
        final /* synthetic */ ECK8f $priority;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ ZQB7k this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(ECK8f eCK8f, ZQB7k zQB7k, Function1<? super Continuation<Object>, ? extends Object> function1, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$priority = eCK8f;
            this.this$0 = zQB7k;
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$priority, this.this$0, this.$block, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, lb.MY3jR] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            p349lb.MY3jR mY3jR;
            MY3jR mY3jR2;
            ZQB7k zQB7k;
            Function1<Continuation<Object>, Object> function1;
            Throwable th2;
            ZQB7k zQB7k2;
            MY3jR mY3jR3;
            p349lb.MY3jR mY3jR4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r10 = this.label;
            try {
                try {
                    if (r10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                        ECK8f eCK8f = this.$priority;
                        CoroutineContext.Element element = qLaNltKD.getCoroutineContext().get(kotlinx.coroutines.IDClkQ0.eTQUrp);
                        Intrinsics.checkNotNull(element);
                        MY3jR mY3jR5 = new MY3jR(eCK8f, (kotlinx.coroutines.IDClkQ0) element);
                        this.this$0.osx7Pl0E(mY3jR5);
                        mY3jR = this.this$0.aXYSYCVY;
                        Function1<Continuation<Object>, Object> function2 = this.$block;
                        ZQB7k zQB7k3 = this.this$0;
                        this.L$0 = mY3jR5;
                        this.L$1 = mY3jR;
                        this.L$2 = function2;
                        this.L$3 = zQB7k3;
                        this.label = 1;
                        if (mY3jR.osx7Pl0E(null, this) != coroutine_suspended) {
                            mY3jR2 = mY3jR5;
                            zQB7k = zQB7k3;
                            function1 = function2;
                        }
                        return coroutine_suspended;
                    }
                    if (r10 != 1) {
                        if (r10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        zQB7k2 = (ZQB7k) this.L$2;
                        mY3jR4 = (p349lb.MY3jR) this.L$1;
                        mY3jR3 = (MY3jR) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            androidx.camera.view.H8UuVVi.eszJ2B0a(zQB7k2.eszJ2B0a, mY3jR3, null);
                            mY3jR4.dUI84(null);
                            return obj;
                        } catch (Throwable th3) {
                            th2 = th3;
                            androidx.camera.view.H8UuVVi.eszJ2B0a(zQB7k2.eszJ2B0a, mY3jR3, null);
                            throw th2;
                        }
                    }
                    zQB7k = (ZQB7k) this.L$3;
                    function1 = (Function1) this.L$2;
                    p349lb.MY3jR mY3jR6 = (p349lb.MY3jR) this.L$1;
                    mY3jR2 = (MY3jR) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    mY3jR = mY3jR6;
                    this.L$0 = mY3jR2;
                    this.L$1 = mY3jR;
                    this.L$2 = zQB7k;
                    this.L$3 = null;
                    this.label = 2;
                    Object objInvoke = function1.invoke(this);
                    if (objInvoke != coroutine_suspended) {
                        zQB7k2 = zQB7k;
                        mY3jR4 = mY3jR;
                        obj = objInvoke;
                        mY3jR3 = mY3jR2;
                        androidx.camera.view.H8UuVVi.eszJ2B0a(zQB7k2.eszJ2B0a, mY3jR3, null);
                        mY3jR4.dUI84(null);
                        return obj;
                    }
                    return coroutine_suspended;
                } catch (Throwable th4) {
                    th2 = th4;
                    zQB7k2 = zQB7k;
                    mY3jR3 = mY3jR2;
                    androidx.camera.view.H8UuVVi.eszJ2B0a(zQB7k2.eszJ2B0a, mY3jR3, null);
                    throw th2;
                }
            } catch (Throwable th5) {
                r10.dUI84(null);
                throw th5;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<Object> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final kotlinx.coroutines.IDClkQ0 aXYSYCVY;
        public final ECK8f eszJ2B0a;

        public MY3jR(ECK8f eCK8f, kotlinx.coroutines.IDClkQ0 iDClkQ0) {
            this.eszJ2B0a = eCK8f;
            this.aXYSYCVY = iDClkQ0;
        }

        public final void aXYSYCVY() {
            this.aXYSYCVY.dUI84(new ZTkvew3());
        }

        public final boolean eszJ2B0a(MY3jR mY3jR) {
            return this.eszJ2B0a.compareTo(mY3jR.eszJ2B0a) >= 0;
        }
    }

    public static /* synthetic */ Object ivfTYNl(ZQB7k zQB7k, ECK8f eCK8f, Function1 function1, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eCK8f = ECK8f.Default;
        }
        return zQB7k.zDWsfFRp(eCK8f, function1, continuation);
    }

    public final void osx7Pl0E(MY3jR mY3jR) {
        MY3jR mY3jR2;
        do {
            mY3jR2 = (MY3jR) this.eszJ2B0a.get();
            if (mY3jR2 != null && !mY3jR.eszJ2B0a(mY3jR2)) {
                throw new CancellationException("Current mutation had a higher priority");
            }
        } while (!androidx.camera.view.H8UuVVi.eszJ2B0a(this.eszJ2B0a, mY3jR2, mY3jR));
        if (mY3jR2 != null) {
            mY3jR2.aXYSYCVY();
        }
    }

    public final Object zDWsfFRp(ECK8f eCK8f, Function1 function1, Continuation continuation) {
        return kotlinx.coroutines.YcaGN.dUI84(new AAnYcst(eCK8f, this, function1, null), continuation);
    }
}
