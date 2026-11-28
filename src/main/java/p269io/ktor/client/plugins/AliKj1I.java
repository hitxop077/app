package p269io.ktor.client.plugins;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.FtzTzIH2;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.IJQvNt;
import kotlinx.coroutines.IMpOqqn;
import kotlinx.coroutines.S104V;
import ku.RFQ3AA8;
import p269io.ktor.client.plugins.api.AAnYcst;
import p269io.ktor.client.plugins.api.HicDZW;
import p269io.ktor.client.plugins.api.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AliKj1I {
    public static final RFQ3AA8 eszJ2B0a = p621ua.MY3jR.eszJ2B0a("io.ktor.client.plugins.HttpRequestLifecycle");
    public static final AAnYcst aXYSYCVY = HicDZW.eLbhX59K("RequestLifecycle", new Function1() { // from class: io.ktor.client.plugins.RkdvoZ
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return AliKj1I.zDWsfFRp((LNd998w) obj);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function3 {
        final /* synthetic */ LNd998w $this_createClientPlugin;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(LNd998w lNd998w, Continuation<? super MY3jR> continuation) {
            super(3, continuation);
            this.$this_createClientPlugin = lNd998w;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IMpOqqn iMpOqqn;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                iMpOqqn = (IMpOqqn) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    iMpOqqn.ivfTYNl();
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        iMpOqqn.eszJ2B0a(th);
                        throw th;
                    } catch (Throwable th3) {
                        iMpOqqn.ivfTYNl();
                        throw th3;
                    }
                }
            }
            ResultKt.throwOnFailure(obj);
            p317ka.LNd998w lNd998w = (p317ka.LNd998w) this.L$0;
            Function1 function1 = (Function1) this.L$1;
            IMpOqqn iMpOqqnEszJ2B0a = S104V.eszJ2B0a(lNd998w.oZ7qYn());
            CoroutineContext.Element element = this.$this_createClientPlugin.aXYSYCVY().getCoroutineContext().get(IDClkQ0.eTQUrp);
            Intrinsics.checkNotNull(element);
            AliKj1I.osx7Pl0E(iMpOqqnEszJ2B0a, (IDClkQ0) element);
            try {
                lNd998w.yxejkub(iMpOqqnEszJ2B0a);
                this.L$0 = iMpOqqnEszJ2B0a;
                this.label = 1;
                if (function1.invoke(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                iMpOqqn = iMpOqqnEszJ2B0a;
                iMpOqqn.ivfTYNl();
                return Unit.INSTANCE;
            } catch (Throwable th4) {
                th = th4;
                iMpOqqn = iMpOqqnEszJ2B0a;
                iMpOqqn.eszJ2B0a(th);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(p317ka.LNd998w lNd998w, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super Unit> continuation) {
            MY3jR mY3jR = new MY3jR(this.$this_createClientPlugin, continuation);
            mY3jR.L$0 = lNd998w;
            mY3jR.L$1 = function1;
            return mY3jR.invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit dUI84(IMpOqqn iMpOqqn, Throwable th2) {
        if (th2 != null) {
            eszJ2B0a.trace("Cancelling request because engine Job failed with error: " + th2);
            FtzTzIH2.zDWsfFRp(iMpOqqn, "Engine failed", th2);
        } else {
            eszJ2B0a.trace("Cancelling request because engine Job completed");
            iMpOqqn.ivfTYNl();
        }
        return Unit.INSTANCE;
    }

    public static final Unit oZ7qYn(IJQvNt iJQvNt, Throwable th2) {
        iJQvNt.dispose();
        return Unit.INSTANCE;
    }

    public static final void osx7Pl0E(final IMpOqqn iMpOqqn, IDClkQ0 iDClkQ0) {
        final IJQvNt iJQvNtQ1ORKN = iDClkQ0.q1ORKN(new Function1() { // from class: io.ktor.client.plugins.IMpOqqn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AliKj1I.dUI84(iMpOqqn, (Throwable) obj);
            }
        });
        iMpOqqn.q1ORKN(new Function1() { // from class: io.ktor.client.plugins.PGzD6265
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AliKj1I.oZ7qYn(iJQvNtQ1ORKN, (Throwable) obj);
            }
        });
    }

    public static final AAnYcst rjljd6i() {
        return aXYSYCVY;
    }

    public static final Unit zDWsfFRp(LNd998w createClientPlugin) {
        Intrinsics.checkNotNullParameter(createClientPlugin, "$this$createClientPlugin");
        createClientPlugin.osx7Pl0E(FsJiNjAN.eszJ2B0a, new MY3jR(createClientPlugin, null));
        return Unit.INSTANCE;
    }
}
