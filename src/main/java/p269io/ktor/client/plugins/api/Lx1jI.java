package p269io.ktor.client.plugins.api;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import p269io.ktor.client.RFQ3AA8;
import p269io.ktor.client.plugins.CWlPQz9u;
import p269io.ktor.client.plugins.GMtmhHQ;
import p269io.ktor.client.plugins.O5Z56VT6;
import p317ka.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Lx1jI implements p269io.ktor.client.plugins.api.MY3jR {
    public static final Lx1jI eszJ2B0a = new Lx1jI();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function3 {
        final /* synthetic */ RFQ3AA8 $client;
        final /* synthetic */ Function3<MY3jR, LNd998w, Continuation<? super p269io.ktor.client.call.AAnYcst>, Object> $handler;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function3<? super MY3jR, ? super LNd998w, ? super Continuation<? super p269io.ktor.client.call.AAnYcst>, ? extends Object> function3, RFQ3AA8 rfq3aa8, Continuation<? super AAnYcst> continuation) {
            super(3, continuation);
            this.$handler = function3;
            this.$client = rfq3aa8;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(CWlPQz9u cWlPQz9u, LNd998w lNd998w, Continuation<? super p269io.ktor.client.call.AAnYcst> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$handler, this.$client, continuation);
            aAnYcst.L$0 = cWlPQz9u;
            aAnYcst.L$1 = lNd998w;
            return aAnYcst.invokeSuspend(Unit.INSTANCE);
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
            CWlPQz9u cWlPQz9u = (CWlPQz9u) this.L$0;
            LNd998w lNd998w = (LNd998w) this.L$1;
            Function3<MY3jR, LNd998w, Continuation<? super p269io.ktor.client.call.AAnYcst>, Object> function3 = this.$handler;
            MY3jR mY3jR = new MY3jR(cWlPQz9u, this.$client.getCoroutineContext());
            this.L$0 = null;
            this.label = 1;
            Object objInvoke = function3.invoke(mY3jR, lNd998w, this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements QLaNltKD {
        public final CWlPQz9u njNibPNp;
        public final CoroutineContext vo5p9AUA;

        public MY3jR(CWlPQz9u httpSendSender, CoroutineContext coroutineContext) {
            Intrinsics.checkNotNullParameter(httpSendSender, "httpSendSender");
            Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
            this.njNibPNp = httpSendSender;
            this.vo5p9AUA = coroutineContext;
        }

        public final Object eszJ2B0a(LNd998w lNd998w, Continuation continuation) {
            return this.njNibPNp.eszJ2B0a(lNd998w, continuation);
        }

        @Override // kotlinx.coroutines.QLaNltKD
        public CoroutineContext getCoroutineContext() {
            return this.vo5p9AUA;
        }
    }

    @Override // p269io.ktor.client.plugins.api.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public void eszJ2B0a(RFQ3AA8 client, Function3 handler) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(handler, "handler");
        ((GMtmhHQ) O5Z56VT6.aXYSYCVY(client, GMtmhHQ.eLbhX59K)).zDWsfFRp(new AAnYcst(handler, client, null));
    }
}
