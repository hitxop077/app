package androidx.work;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Jg4Z0Io9 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<kotlinx.coroutines.QLaNltKD, Continuation<Object>, Object> $block;
        final /* synthetic */ androidx.concurrent.futures.RFQ3AA8.MY3jR $completer;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Function2<? super kotlinx.coroutines.QLaNltKD, ? super Continuation<Object>, ? extends Object> function2, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$block = function2;
            this.$completer = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$block, this.$completer, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                    Function2<kotlinx.coroutines.QLaNltKD, Continuation<Object>, Object> function2 = this.$block;
                    this.label = 1;
                    obj = function2.invoke(qLaNltKD, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.$completer.eLbhX59K(obj);
            } catch (CancellationException unused) {
                this.$completer.zDWsfFRp();
            } catch (Throwable th2) {
                this.$completer.osx7Pl0E(th2);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Object dUI84(Executor executor, String str, final Function0 function0, final androidx.concurrent.futures.RFQ3AA8.MY3jR completer) {
        Intrinsics.checkNotNullParameter(completer, "completer");
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        completer.eszJ2B0a(new Runnable() { // from class: androidx.work.AXWzg4r
            @Override // java.lang.Runnable
            public final void run() {
                Jg4Z0Io9.oZ7qYn(atomicBoolean);
            }
        }, HicDZW.INSTANCE);
        executor.execute(new Runnable() { // from class: androidx.work.JmXmcSi
            @Override // java.lang.Runnable
            public final void run() {
                Jg4Z0Io9.rjljd6i(atomicBoolean, completer, function0);
            }
        });
        return str;
    }

    public static final void oZ7qYn(AtomicBoolean atomicBoolean) {
        atomicBoolean.set(true);
    }

    public static final kh5243.N1vNRFSd osx7Pl0E(final Executor executor, final String debugTag, final Function0 block) {
        Intrinsics.checkNotNullParameter(executor, "<this>");
        Intrinsics.checkNotNullParameter(debugTag, "debugTag");
        Intrinsics.checkNotNullParameter(block, "block");
        kh5243.N1vNRFSd n1vNRFSdEszJ2B0a = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: androidx.work.NUIvmoc
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return Jg4Z0Io9.dUI84(executor, debugTag, block, mY3jR);
            }
        });
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdEszJ2B0a, "getFuture { completer ->… }\n        debugTag\n    }");
        return n1vNRFSdEszJ2B0a;
    }

    public static final Object q1ORKN(CoroutineContext coroutineContext, kotlinx.coroutines.CWlPQz9u cWlPQz9u, Function2 function2, androidx.concurrent.futures.RFQ3AA8.MY3jR completer) {
        Intrinsics.checkNotNullParameter(completer, "completer");
        final IDClkQ0 iDClkQ0 = (IDClkQ0) coroutineContext.get(IDClkQ0.eTQUrp);
        completer.eszJ2B0a(new Runnable() { // from class: androidx.work.O5Z56VT6
            @Override // java.lang.Runnable
            public final void run() {
                Jg4Z0Io9.uTIfLNK0(iDClkQ0);
            }
        }, HicDZW.INSTANCE);
        return kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(coroutineContext), null, cWlPQz9u, new MY3jR(function2, completer, null), 1, null);
    }

    public static /* synthetic */ kh5243.N1vNRFSd qLLw0g(CoroutineContext coroutineContext, kotlinx.coroutines.CWlPQz9u cWlPQz9u, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i10 & 2) != 0) {
            cWlPQz9u = kotlinx.coroutines.CWlPQz9u.DEFAULT;
        }
        return zPJpxWz(coroutineContext, cWlPQz9u, function2);
    }

    public static final void rjljd6i(AtomicBoolean atomicBoolean, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR, Function0 function0) {
        if (atomicBoolean.get()) {
            return;
        }
        try {
            mY3jR.eLbhX59K(function0.invoke());
        } catch (Throwable th2) {
            mY3jR.osx7Pl0E(th2);
        }
    }

    public static final void uTIfLNK0(IDClkQ0 iDClkQ0) {
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
    }

    public static final kh5243.N1vNRFSd zPJpxWz(final CoroutineContext context, final kotlinx.coroutines.CWlPQz9u start, final Function2 block) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(block, "block");
        kh5243.N1vNRFSd n1vNRFSdEszJ2B0a = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: androidx.work.Gyx10a
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return Jg4Z0Io9.q1ORKN(context, start, block, mY3jR);
            }
        });
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdEszJ2B0a, "getFuture { completer ->…owable)\n        }\n    }\n}");
        return n1vNRFSdEszJ2B0a;
    }
}
