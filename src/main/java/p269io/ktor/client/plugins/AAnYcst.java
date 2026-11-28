package p269io.ktor.client.plugins;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import p269io.ktor.util.pipeline.HicDZW;
import p269io.ktor.util.pipeline.N1vNRFSd;
import p317ka.LNd998w;
import p317ka.W7Cnq5;
import p469pa.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst implements p269io.ktor.client.plugins.api.MY3jR {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function3 {
        final /* synthetic */ Function3<LNd998w, RFQ3AA8, Continuation<? super RFQ3AA8>, Object> $handler;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Function3<? super LNd998w, ? super RFQ3AA8, ? super Continuation<? super RFQ3AA8>, ? extends Object> function3, Continuation<? super MY3jR> continuation) {
            super(3, continuation);
            this.$handler = function3;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(N1vNRFSd n1vNRFSd, Object obj, Continuation<? super Unit> continuation) {
            MY3jR mY3jR = new MY3jR(this.$handler, continuation);
            mY3jR.L$0 = n1vNRFSd;
            mY3jR.L$1 = obj;
            return mY3jR.invokeSuspend(Unit.INSTANCE);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to io.ktor.client.plugins.AAnYcst$MY3jR for r6v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L57
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                java.lang.Object r1 = r6.L$0
                io.ktor.util.pipeline.N1vNRFSd r1 = (p269io.ktor.util.pipeline.N1vNRFSd) r1
                kotlin.ResultKt.throwOnFailure(r7)
                goto L44
            L22:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.L$0
                r1 = r7
                io.ktor.util.pipeline.N1vNRFSd r1 = (p269io.ktor.util.pipeline.N1vNRFSd) r1
                java.lang.Object r7 = r6.L$1
                boolean r4 = r7 instanceof p469pa.RFQ3AA8
                if (r4 != 0) goto L33
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L33:
                kotlin.jvm.functions.Function3<ka.LNd998w, pa.RFQ3AA8, kotlin.coroutines.Continuation<? super pa.RFQ3AA8>, java.lang.Object> r4 = r6.$handler
                java.lang.Object r5 = r1.aXYSYCVY()
                r6.L$0 = r1
                r6.label = r3
                java.lang.Object r7 = r4.invoke(r5, r7, r6)
                if (r7 != r0) goto L44
                goto L56
            L44:
                pa.RFQ3AA8 r7 = (p469pa.RFQ3AA8) r7
                if (r7 != 0) goto L4b
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            L4b:
                r3 = 0
                r6.L$0 = r3
                r6.label = r2
                java.lang.Object r7 = r1.ivfTYNl(r7, r6)
                if (r7 != r0) goto L57
            L56:
                return r0
            L57:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.AAnYcst.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // p269io.ktor.client.plugins.api.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public void eszJ2B0a(p269io.ktor.client.RFQ3AA8 client, Function3 handler) throws p269io.ktor.util.pipeline.AAnYcst {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(handler, "handler");
        HicDZW hicDZW = new HicDZW("ObservableContent");
        client.qLLw0g().zPJpxWz(W7Cnq5.dUI84.aXYSYCVY(), hicDZW);
        client.qLLw0g().q1ORKN(hicDZW, new MY3jR(handler, null));
    }
}
