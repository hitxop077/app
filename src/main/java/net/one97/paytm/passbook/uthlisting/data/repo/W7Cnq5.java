package net.one97.paytm.passbook.uthlisting.data.repo;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CWlPQz9u;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.ZTkvew3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class W7Cnq5 {
    public static ZTkvew3 zDWsfFRp;
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();
    public static final Object aXYSYCVY = new Object();
    public static final QLaNltKD eLbhX59K = YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null));
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<Continuation<? super Lx1jI>, Object> $poll;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Function1<? super Continuation<? super Lx1jI>, ? extends Object> function1, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$poll = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$poll, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Function1<Continuation<? super Lx1jI>, Object> function1 = this.$poll;
            this.label = 1;
            Object objInvoke = function1.invoke(this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Lx1jI> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit ivfTYNl(ZTkvew3 zTkvew3, Throwable th2) {
        eszJ2B0a.eLbhX59K(zTkvew3);
        return Unit.INSTANCE;
    }

    public final Object aXYSYCVY(UjGBKKw ujGBKKw, Function1 function1, Continuation continuation) {
        ZTkvew3 zTkvew3ZDWsfFRp;
        synchronized (aXYSYCVY) {
            zTkvew3ZDWsfFRp = zDWsfFRp;
            if (zTkvew3ZDWsfFRp == null) {
                zTkvew3ZDWsfFRp = eszJ2B0a.zDWsfFRp(ujGBKKw, function1);
            }
        }
        return zTkvew3ZDWsfFRp.rjljd6i(continuation);
    }

    public final void eLbhX59K(ZTkvew3 zTkvew3) {
        synchronized (aXYSYCVY) {
            try {
                if (zDWsfFRp == zTkvew3) {
                    zDWsfFRp = null;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final ZTkvew3 zDWsfFRp(UjGBKKw ujGBKKw, Function1 function1) {
        final ZTkvew3 zTkvew3EszJ2B0a = kotlinx.coroutines.HicDZW.eszJ2B0a(eLbhX59K, ujGBKKw, CWlPQz9u.LAZY, new MY3jR(function1, null));
        zDWsfFRp = zTkvew3EszJ2B0a;
        zTkvew3EszJ2B0a.q1ORKN(new Function1() { // from class: net.one97.paytm.passbook.uthlisting.data.repo.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W7Cnq5.ivfTYNl(zTkvew3EszJ2B0a, (Throwable) obj);
            }
        });
        zTkvew3EszJ2B0a.start();
        return zTkvew3EszJ2B0a;
    }
}
