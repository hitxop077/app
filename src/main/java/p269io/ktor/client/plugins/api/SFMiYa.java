package p269io.ktor.client.plugins.api;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import p269io.ktor.client.statement.RFQ3AA8;
import p269io.ktor.client.statement.XbU7b;
import p269io.ktor.util.pipeline.N1vNRFSd;
import p269io.ktor.utils.io.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class SFMiYa implements p269io.ktor.client.plugins.api.MY3jR {
    public static final SFMiYa eszJ2B0a = new SFMiYa();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function3 {
        final /* synthetic */ Function5<VVpVRy, RFQ3AA8, LNd998w, p651va.MY3jR, Continuation<Object>, Object> $handler;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Function5<? super VVpVRy, ? super RFQ3AA8, ? super LNd998w, ? super p651va.MY3jR, ? super Continuation<Object>, ? extends Object> function5, Continuation<? super MY3jR> continuation) {
            super(3, continuation);
            this.$handler = function5;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(N1vNRFSd n1vNRFSd, p269io.ktor.client.statement.LNd998w lNd998w, Continuation<? super Unit> continuation) {
            MY3jR mY3jR = new MY3jR(this.$handler, continuation);
            mY3jR.L$0 = n1vNRFSd;
            return mY3jR.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x00aa, code lost:
        
            if (r3.ivfTYNl(r4, r10) == r0) goto L30;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L29
                if (r1 == r3) goto L1c
                if (r1 != r2) goto L14
                kotlin.ResultKt.throwOnFailure(r11)
                r9 = r10
                goto Lad
            L14:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L1c:
                java.lang.Object r1 = r10.L$1
                va.MY3jR r1 = (p651va.MY3jR) r1
                java.lang.Object r3 = r10.L$0
                io.ktor.util.pipeline.N1vNRFSd r3 = (p269io.ktor.util.pipeline.N1vNRFSd) r3
                kotlin.ResultKt.throwOnFailure(r11)
                r9 = r10
                goto L67
            L29:
                kotlin.ResultKt.throwOnFailure(r11)
                java.lang.Object r11 = r10.L$0
                io.ktor.util.pipeline.N1vNRFSd r11 = (p269io.ktor.util.pipeline.N1vNRFSd) r11
                java.lang.Object r1 = r11.eLbhX59K()
                io.ktor.client.statement.LNd998w r1 = (p269io.ktor.client.statement.LNd998w) r1
                va.MY3jR r8 = r1.eszJ2B0a()
                java.lang.Object r7 = r1.aXYSYCVY()
                boolean r1 = r7 instanceof p269io.ktor.utils.io.LNd998w
                if (r1 != 0) goto L45
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            L45:
                kotlin.jvm.functions.Function5<io.ktor.client.plugins.api.VVpVRy, io.ktor.client.statement.RFQ3AA8, io.ktor.utils.io.LNd998w, va.MY3jR, kotlin.coroutines.Continuation<java.lang.Object>, java.lang.Object> r4 = r10.$handler
                io.ktor.client.plugins.api.VVpVRy r5 = new io.ktor.client.plugins.api.VVpVRy
                r5.<init>()
                java.lang.Object r1 = r11.aXYSYCVY()
                io.ktor.client.call.AAnYcst r1 = (p269io.ktor.client.call.AAnYcst) r1
                io.ktor.client.statement.RFQ3AA8 r6 = r1.ivfTYNl()
                r10.L$0 = r11
                r10.L$1 = r8
                r10.label = r3
                r9 = r10
                java.lang.Object r1 = r4.invoke(r5, r6, r7, r8, r9)
                if (r1 != r0) goto L64
                goto Lac
            L64:
                r3 = r11
                r11 = r1
                r1 = r8
            L67:
                if (r11 != 0) goto L6c
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            L6c:
                boolean r4 = r11 instanceof p469pa.AAnYcst
                if (r4 != 0) goto L9a
                kotlin.reflect.KClass r4 = r1.eszJ2B0a()
                boolean r4 = r4.isInstance(r11)
                if (r4 == 0) goto L7b
                goto L9a
            L7b:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r3 = "transformResponseBody returned "
                r2.append(r3)
                r2.append(r11)
                java.lang.String r11 = " but expected value of type "
                r2.append(r11)
                r2.append(r1)
                java.lang.String r11 = r2.toString()
                r0.<init>(r11)
                throw r0
            L9a:
                io.ktor.client.statement.LNd998w r4 = new io.ktor.client.statement.LNd998w
                r4.<init>(r1, r11)
                r11 = 0
                r9.L$0 = r11
                r9.L$1 = r11
                r9.label = r2
                java.lang.Object r11 = r3.ivfTYNl(r4, r10)
                if (r11 != r0) goto Lad
            Lac:
                return r0
            Lad:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.api.SFMiYa.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // p269io.ktor.client.plugins.api.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public void eszJ2B0a(p269io.ktor.client.RFQ3AA8 client, Function5 handler) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(handler, "handler");
        client.q1ORKN().q1ORKN(XbU7b.dUI84.eLbhX59K(), new MY3jR(handler, null));
    }
}
