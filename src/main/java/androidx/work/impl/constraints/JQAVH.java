package androidx.work.impl.constraints;

import android.content.Context;
import android.net.ConnectivityManager;
import androidx.work.H8UuVVi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import weea2.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class JQAVH {
    public static final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ XbU7b $listener;
        final /* synthetic */ JmXmcSi $spec;
        final /* synthetic */ HicDZW $this_listen;
        int label;

        /* JADX INFO: renamed from: androidx.work.impl.constraints.JQAVH$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0735MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ XbU7b njNibPNp;
            public final /* synthetic */ JmXmcSi vo5p9AUA;

            public C0735MY3jR(XbU7b xbU7b, JmXmcSi jmXmcSi) {
                this.njNibPNp = xbU7b;
                this.vo5p9AUA = jmXmcSi;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AAnYcst aAnYcst, Continuation continuation) {
                this.njNibPNp.eLbhX59K(this.vo5p9AUA, aAnYcst);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(HicDZW hicDZW, JmXmcSi jmXmcSi, XbU7b xbU7b, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$this_listen = hicDZW;
            this.$spec = jmXmcSi;
            this.$listener = xbU7b;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$this_listen, this.$spec, this.$listener, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWAXYSYCVY = this.$this_listen.aXYSYCVY(this.$spec);
                C0735MY3jR c0735MY3jR = new C0735MY3jR(this.$listener, this.$spec);
                this.label = 1;
                if (hicDZWAXYSYCVY.collect(c0735MY3jR, this) == coroutine_suspended) {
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
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        String strRjljd6i = H8UuVVi.rjljd6i("WorkConstraintsTracker");
        Intrinsics.checkNotNullExpressionValue(strRjljd6i, "tagWithPrefix(\"WorkConstraintsTracker\")");
        eszJ2B0a = strRjljd6i;
    }

    public static final IDClkQ0 eLbhX59K(HicDZW hicDZW, JmXmcSi spec, UjGBKKw dispatcher, XbU7b listener) {
        Intrinsics.checkNotNullParameter(hicDZW, "<this>");
        Intrinsics.checkNotNullParameter(spec, "spec");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(dispatcher), null, null, new MY3jR(hicDZW, spec, listener, null), 3, null);
    }

    public static final LNd998w eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        return new LNd998w((ConnectivityManager) systemService, 0L, 2, null);
    }
}
