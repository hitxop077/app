package p269io.ktor.client.plugins;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import p269io.ktor.client.RFQ3AA8;
import p269io.ktor.client.statement.LNd998w;
import p269io.ktor.client.statement.XbU7b;
import p269io.ktor.util.pipeline.HicDZW;
import p269io.ktor.util.pipeline.N1vNRFSd;
import p317ka.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class I1KGSb0S implements p269io.ktor.client.plugins.api.MY3jR {
    public static final I1KGSb0S eszJ2B0a = new I1KGSb0S();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function3 {
        final /* synthetic */ Function3<AAnYcst, Throwable, Continuation<? super Throwable>, Object> $handler;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Function3<? super AAnYcst, ? super Throwable, ? super Continuation<? super Throwable>, ? extends Object> function3, Continuation<? super MY3jR> continuation) {
            super(3, continuation);
            this.$handler = function3;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(N1vNRFSd n1vNRFSd, LNd998w lNd998w, Continuation<? super Unit> continuation) {
            MY3jR mY3jR = new MY3jR(this.$handler, continuation);
            mY3jR.L$0 = n1vNRFSd;
            return mY3jR.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
        
            if (r6 == r0) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
        
            if (r6 == r0) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
        
            return r0;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [io.ktor.util.pipeline.N1vNRFSd] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v7 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.lang.Throwable {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L24
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L4f
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                java.lang.Object r1 = r5.L$0
                io.ktor.util.pipeline.N1vNRFSd r1 = (p269io.ktor.util.pipeline.N1vNRFSd) r1
                kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L22
                goto L53
            L22:
                r6 = move-exception
                goto L37
            L24:
                kotlin.ResultKt.throwOnFailure(r6)
                java.lang.Object r6 = r5.L$0
                r1 = r6
                io.ktor.util.pipeline.N1vNRFSd r1 = (p269io.ktor.util.pipeline.N1vNRFSd) r1
                r5.L$0 = r1     // Catch: java.lang.Throwable -> L22
                r5.label = r3     // Catch: java.lang.Throwable -> L22
                java.lang.Object r6 = r1.zDWsfFRp(r5)     // Catch: java.lang.Throwable -> L22
                if (r6 != r0) goto L53
                goto L4e
            L37:
                kotlin.jvm.functions.Function3<ka.AAnYcst, java.lang.Throwable, kotlin.coroutines.Continuation<? super java.lang.Throwable>, java.lang.Object> r3 = r5.$handler
                java.lang.Object r1 = r1.aXYSYCVY()
                io.ktor.client.call.AAnYcst r1 = (p269io.ktor.client.call.AAnYcst) r1
                ka.AAnYcst r1 = r1.zDWsfFRp()
                r4 = 0
                r5.L$0 = r4
                r5.label = r2
                java.lang.Object r6 = r3.invoke(r1, r6, r5)
                if (r6 != r0) goto L4f
            L4e:
                return r0
            L4f:
                java.lang.Throwable r6 = (java.lang.Throwable) r6
                if (r6 != 0) goto L56
            L53:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            L56:
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.I1KGSb0S.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // p269io.ktor.client.plugins.api.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public void eszJ2B0a(RFQ3AA8 client, Function3 handler) throws p269io.ktor.util.pipeline.AAnYcst {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(handler, "handler");
        HicDZW hicDZW = new HicDZW("BeforeReceive");
        client.q1ORKN().qLLw0g(XbU7b.dUI84.aXYSYCVY(), hicDZW);
        client.q1ORKN().q1ORKN(hicDZW, new MY3jR(handler, null));
    }
}
