package com.paytm.android.chat.usecase.channel;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class U080F implements VVpVRy {
    public final Qq2TyU2J aXYSYCVY;
    public final com.paytm.android.chat.usecase.messaging.MY3jR eLbhX59K;
    public final com.paytm.android.chat.data.repository.RFQ3AA8 eszJ2B0a;
    public final Lazy ivfTYNl;
    public final kotlinx.coroutines.QLaNltKD zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ V2.VVpVRy.AAnYcst $it;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(V2.VVpVRy.AAnYcst aAnYcst, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$it = aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return U080F.this.new AAnYcst(this.$it, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0062  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006e, code lost:
        
            if (r1.pIeOLUO0(r7, r6) == r0) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                java.lang.String r2 = "getChannelUrl(...)"
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L27
                if (r1 == r5) goto L23
                if (r1 == r4) goto L1f
                if (r1 != r3) goto L17
                kotlin.ResultKt.throwOnFailure(r7)
                goto L71
            L17:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1f:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L5e
            L23:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L42
            L27:
                kotlin.ResultKt.throwOnFailure(r7)
                com.paytm.android.chat.usecase.channel.U080F r7 = com.paytm.android.chat.usecase.channel.U080F.this
                com.paytm.android.chat.data.repository.RFQ3AA8 r7 = com.paytm.android.chat.usecase.channel.U080F.zDWsfFRp(r7)
                V2.VVpVRy$AAnYcst r1 = r6.$it
                java.lang.String r1 = r1.getChannelUrl()
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
                r6.label = r5
                java.lang.Object r7 = r7.r5PETn(r1, r6)
                if (r7 != r0) goto L42
                goto L70
            L42:
                w2.U080F r7 = (p672w2.U080F) r7
                if (r7 != 0) goto L71
                com.paytm.android.chat.usecase.channel.U080F r7 = com.paytm.android.chat.usecase.channel.U080F.this
                com.paytm.android.chat.usecase.channel.Qq2TyU2J r7 = com.paytm.android.chat.usecase.channel.U080F.eLbhX59K(r7)
                V2.VVpVRy$AAnYcst r1 = r6.$it
                java.lang.String r1 = r1.getChannelUrl()
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
                r6.label = r4
                java.lang.Object r7 = r7.dUI84(r1, r6)
                if (r7 != r0) goto L5e
                goto L70
            L5e:
                w2.U080F r7 = (p672w2.U080F) r7
                if (r7 == 0) goto L71
                com.paytm.android.chat.usecase.channel.U080F r1 = com.paytm.android.chat.usecase.channel.U080F.this
                com.paytm.android.chat.data.repository.RFQ3AA8 r1 = com.paytm.android.chat.usecase.channel.U080F.zDWsfFRp(r1)
                r6.label = r3
                java.lang.Object r7 = r1.pIeOLUO0(r7, r6)
                if (r7 != r0) goto L71
            L70:
                return r0
            L71:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.usecase.channel.U080F.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return U080F.this.eszJ2B0a(null, this);
        }
    }

    public U080F(com.paytm.android.chat.data.repository.RFQ3AA8 repo, Qq2TyU2J refreshChannelDataService, com.paytm.android.chat.usecase.messaging.MY3jR daakRolloutUseCase) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(refreshChannelDataService, "refreshChannelDataService");
        Intrinsics.checkNotNullParameter(daakRolloutUseCase, "daakRolloutUseCase");
        this.eszJ2B0a = repo;
        this.aXYSYCVY = refreshChannelDataService;
        this.eLbhX59K = daakRolloutUseCase;
        this.zDWsfFRp = kotlinx.coroutines.YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY());
        this.ivfTYNl = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.usecase.channel.SFMiYa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(U080F.ivfTYNl(this.njNibPNp));
            }
        });
    }

    public static final boolean ivfTYNl(U080F u080f) {
        return u080f.eLbhX59K.eLbhX59K() && u080f.eLbhX59K.aXYSYCVY();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c3, code lost:
    
        if (r2.mK94T(r5, r3) == r4) goto L29;
     */
    @Override // com.paytm.android.chat.usecase.channel.VVpVRy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object eszJ2B0a(java.util.List r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.usecase.channel.U080F.eszJ2B0a(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
