package p269io.ktor.client.plugins;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import p269io.ktor.client.RFQ3AA8;
import p269io.ktor.util.pipeline.N1vNRFSd;
import p317ka.LNd998w;
import p317ka.W7Cnq5;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class FsJiNjAN implements p269io.ktor.client.plugins.api.MY3jR {
    public static final FsJiNjAN eszJ2B0a = new FsJiNjAN();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function3 {
        final /* synthetic */ Function3<LNd998w, Function1<? super Continuation<? super Unit>, ? extends Object>, Continuation<? super Unit>, Object> $handler;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: io.ktor.client.plugins.FsJiNjAN$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C1419MY3jR extends AdaptedFunctionReference implements Function1, SuspendFunction {
            public C1419MY3jR(Object obj) {
                super(1, obj, N1vNRFSd.class, SFMiYa.PUSH_GOLD_PROCEED, "proceed(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 8);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Unit> continuation) {
                return MY3jR.invokeSuspend$proceed((N1vNRFSd) this.receiver, continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Function3<? super LNd998w, ? super Function1<? super Continuation<? super Unit>, ? extends Object>, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super MY3jR> continuation) {
            super(3, continuation);
            this.$handler = function3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ Object invokeSuspend$proceed(N1vNRFSd n1vNRFSd, Continuation continuation) {
            Object objZDWsfFRp = n1vNRFSd.zDWsfFRp(continuation);
            return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(N1vNRFSd n1vNRFSd, Object obj, Continuation<? super Unit> continuation) {
            MY3jR mY3jR = new MY3jR(this.$handler, continuation);
            mY3jR.L$0 = n1vNRFSd;
            return mY3jR.invokeSuspend(Unit.INSTANCE);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to io.ktor.client.plugins.FsJiNjAN$MY3jR for r5v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.ResultKt.throwOnFailure(r6)
                goto L32
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L17:
                kotlin.ResultKt.throwOnFailure(r6)
                java.lang.Object r6 = r5.L$0
                io.ktor.util.pipeline.N1vNRFSd r6 = (p269io.ktor.util.pipeline.N1vNRFSd) r6
                kotlin.jvm.functions.Function3<ka.LNd998w, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r5.$handler
                java.lang.Object r3 = r6.aXYSYCVY()
                io.ktor.client.plugins.FsJiNjAN$MY3jR$MY3jR r4 = new io.ktor.client.plugins.FsJiNjAN$MY3jR$MY3jR
                r4.<init>(r6)
                r5.label = r2
                java.lang.Object r6 = r1.invoke(r3, r4, r5)
                if (r6 != r0) goto L32
                return r0
            L32:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.FsJiNjAN.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // p269io.ktor.client.plugins.api.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public void eszJ2B0a(RFQ3AA8 client, Function3 handler) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(handler, "handler");
        client.qLLw0g().q1ORKN(W7Cnq5.dUI84.eszJ2B0a(), new MY3jR(handler, null));
    }
}
