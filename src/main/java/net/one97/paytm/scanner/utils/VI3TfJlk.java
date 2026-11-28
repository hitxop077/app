package net.one97.paytm.scanner.utils;

import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiFunction;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AjKBk;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.OhhnIqrf;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.ZTkvew3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class VI3TfJlk {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.scanner.utils.VVpVRy
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return VI3TfJlk.zDWsfFRp();
        }
    });
    public final QLaNltKD eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ CoroutineRunnable<Object> $action;
        int label;
        final /* synthetic */ VI3TfJlk this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(CoroutineRunnable<Object> coroutineRunnable, VI3TfJlk vI3TfJlk, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$action = coroutineRunnable;
            this.this$0 = vI3TfJlk;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$action, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return this.$action.run(this.this$0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<Object> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final VI3TfJlk aXYSYCVY() {
            return eszJ2B0a();
        }

        public final VI3TfJlk eszJ2B0a() {
            return (VI3TfJlk) VI3TfJlk.eLbhX59K.getValue();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function2 {
        public final /* synthetic */ IDClkQ0 njNibPNp;

        public RFQ3AA8(IDClkQ0 iDClkQ0) {
            this.njNibPNp = iDClkQ0;
        }

        public final void eszJ2B0a(Object obj, Throwable th2) {
            IDClkQ0 iDClkQ0 = this.njNibPNp;
            CancellationException cancellationExceptionEszJ2B0a = null;
            if (th2 != null) {
                cancellationExceptionEszJ2B0a = th2 instanceof CancellationException ? (CancellationException) th2 : null;
                if (cancellationExceptionEszJ2B0a == null) {
                    cancellationExceptionEszJ2B0a = AjKBk.eszJ2B0a("CompletableFuture was completed exceptionally", th2);
                }
            }
            iDClkQ0.dUI84(cancellationExceptionEszJ2B0a);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a(obj, (Throwable) obj2);
            return Unit.INSTANCE;
        }
    }

    public VI3TfJlk(QLaNltKD qLaNltKD) {
        this.eszJ2B0a = qLaNltKD;
    }

    public static final Unit dUI84(CompletableFuture completableFuture, ZTkvew3 zTkvew3, Throwable th2) {
        try {
            completableFuture.complete(zTkvew3.oZ7qYn());
        } catch (Throwable th3) {
            completableFuture.completeExceptionally(th3);
        }
        return Unit.INSTANCE;
    }

    public static final Unit q1ORKN(Function2 function2, Object obj, Throwable th2) {
        return (Unit) function2.invoke(obj, th2);
    }

    public static final VI3TfJlk zDWsfFRp() {
        return new VI3TfJlk(OhhnIqrf.njNibPNp);
    }

    public static final VI3TfJlk zPJpxWz() {
        return aXYSYCVY.aXYSYCVY();
    }

    public final CompletableFuture oZ7qYn(CoroutineRunnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return rjljd6i(Q5YIo.aXYSYCVY(), action);
    }

    public final CompletableFuture osx7Pl0E(final ZTkvew3 zTkvew3) {
        final CompletableFuture completableFuture = new CompletableFuture();
        qLLw0g(zTkvew3, completableFuture);
        zTkvew3.q1ORKN(new Function1() { // from class: net.one97.paytm.scanner.utils.SFMiYa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VI3TfJlk.dUI84(completableFuture, zTkvew3, (Throwable) obj);
            }
        });
        return completableFuture;
    }

    public final void qLLw0g(IDClkQ0 iDClkQ0, CompletableFuture completableFuture) {
        final RFQ3AA8 rfq3aa8 = new RFQ3AA8(iDClkQ0);
        completableFuture.handle(new BiFunction() { // from class: net.one97.paytm.scanner.utils.U080F
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return VI3TfJlk.q1ORKN(rfq3aa8, obj, (Throwable) obj2);
            }
        });
    }

    public final CompletableFuture rjljd6i(UjGBKKw ujGBKKw, CoroutineRunnable coroutineRunnable) {
        return osx7Pl0E(kotlinx.coroutines.Lx1jI.aXYSYCVY(this.eszJ2B0a, ujGBKKw, null, new AAnYcst(coroutineRunnable, this, null), 2, null));
    }
}
