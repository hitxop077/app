package p269io.ktor.client.plugins;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import p269io.ktor.client.statement.AAnYcst;
import p269io.ktor.client.statement.RFQ3AA8;
import p269io.ktor.util.pipeline.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR implements p269io.ktor.client.plugins.api.MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: renamed from: io.ktor.client.plugins.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1421MY3jR extends SuspendLambda implements Function3 {
        final /* synthetic */ Function2<RFQ3AA8, Continuation<? super RFQ3AA8>, Object> $handler;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C1421MY3jR(Function2<? super RFQ3AA8, ? super Continuation<? super RFQ3AA8>, ? extends Object> function2, Continuation<? super C1421MY3jR> continuation) {
            super(3, continuation);
            this.$handler = function2;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(N1vNRFSd n1vNRFSd, RFQ3AA8 rfq3aa8, Continuation<? super Unit> continuation) {
            C1421MY3jR c1421MY3jR = new C1421MY3jR(this.$handler, continuation);
            c1421MY3jR.L$0 = n1vNRFSd;
            c1421MY3jR.L$1 = rfq3aa8;
            return c1421MY3jR.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
        
            if (r1.ivfTYNl(r6, r5) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L4b
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                java.lang.Object r1 = r5.L$0
                io.ktor.util.pipeline.N1vNRFSd r1 = (p269io.ktor.util.pipeline.N1vNRFSd) r1
                kotlin.ResultKt.throwOnFailure(r6)
                goto L3b
            L22:
                kotlin.ResultKt.throwOnFailure(r6)
                java.lang.Object r6 = r5.L$0
                r1 = r6
                io.ktor.util.pipeline.N1vNRFSd r1 = (p269io.ktor.util.pipeline.N1vNRFSd) r1
                java.lang.Object r6 = r5.L$1
                io.ktor.client.statement.RFQ3AA8 r6 = (p269io.ktor.client.statement.RFQ3AA8) r6
                kotlin.jvm.functions.Function2<io.ktor.client.statement.RFQ3AA8, kotlin.coroutines.Continuation<? super io.ktor.client.statement.RFQ3AA8>, java.lang.Object> r4 = r5.$handler
                r5.L$0 = r1
                r5.label = r3
                java.lang.Object r6 = r4.invoke(r6, r5)
                if (r6 != r0) goto L3b
                goto L4a
            L3b:
                io.ktor.client.statement.RFQ3AA8 r6 = (p269io.ktor.client.statement.RFQ3AA8) r6
                if (r6 == 0) goto L4b
                r3 = 0
                r5.L$0 = r3
                r5.label = r2
                java.lang.Object r6 = r1.ivfTYNl(r6, r5)
                if (r6 != r0) goto L4b
            L4a:
                return r0
            L4b:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: p269io.ktor.client.plugins.MY3jR.C1421MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // p269io.ktor.client.plugins.api.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public void eszJ2B0a(p269io.ktor.client.RFQ3AA8 client, Function2 handler) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(handler, "handler");
        client.zPJpxWz().q1ORKN(AAnYcst.dUI84.eszJ2B0a(), new C1421MY3jR(handler, null));
    }
}
