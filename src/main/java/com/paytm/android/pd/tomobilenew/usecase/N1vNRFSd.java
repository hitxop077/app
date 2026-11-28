package com.paytm.android.pd.tomobilenew.usecase;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class N1vNRFSd implements LNd998w {
    public final H3.MY3jR aXYSYCVY;
    public final K3.MY3jR eLbhX59K;
    public final com.paytm.android.pd.common.repo.MY3jR eszJ2B0a;
    public final kotlinx.coroutines.UjGBKKw ivfTYNl;
    public final com.paytm.android.pd.common.manager.utility.MY3jR zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return N1vNRFSd.this.new AAnYcst(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0082, code lost:
        
            if (r1.osx7Pl0E(r12, r11) == r0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x00b0, code lost:
        
            if (r1.osx7Pl0E(r12, r11) == r0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x00b2, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r11.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L17:
                kotlin.ResultKt.throwOnFailure(r12)
                goto Lb3
            L1c:
                kotlin.ResultKt.throwOnFailure(r12)
                com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd r12 = com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd.this
                H3.MY3jR r12 = com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd.eLbhX59K(r12)
                I3.GU39Hcg r12 = r12.yxejkub()
                java.lang.Long r1 = r12.getUpdatedAt()
                if (r1 == 0) goto L34
                long r4 = r1.longValue()
                goto L36
            L34:
                r4 = 0
            L36:
                com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd r1 = com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd.this
                K3.MY3jR r1 = com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd.zDWsfFRp(r1)
                long r6 = r1.n84TFkA9()
                java.lang.Boolean r1 = r12.getIsEnable()
                java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r8)
                r8 = 0
                if (r1 == 0) goto L85
                int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r1 <= 0) goto L85
                com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd r1 = com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd.this
                java.lang.StringBuilder r9 = new java.lang.StringBuilder
                r9.<init>()
                java.lang.String r10 = "\n                Downloading pin sound audio file as \n                it is enabled and updated at "
                r9.append(r10)
                r9.append(r4)
                java.lang.String r4 = " is greater than last synced at "
                r9.append(r4)
                r9.append(r6)
                java.lang.String r4 = "\n            "
                r9.append(r4)
                java.lang.String r4 = r9.toString()
                java.lang.String r4 = kotlin.text.StringsKt.trimIndent(r4)
                com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd.oZ7qYn(r1, r4, r8, r2, r8)
                com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd r1 = com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd.this
                r11.label = r3
                java.lang.Object r12 = com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd.aXYSYCVY(r1, r12, r11)
                if (r12 != r0) goto Lb3
                goto Lb2
            L85:
                java.lang.Boolean r1 = r12.getIsEnable()
                java.lang.Boolean r3 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                if (r1 == 0) goto Lb3
                com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd r1 = com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd.this
                com.paytm.android.pd.common.manager.utility.MY3jR r1 = com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd.ivfTYNl(r1)
                java.lang.String r3 = "pinAudio"
                boolean r1 = r1.qLLw0g(r3)
                if (r1 != 0) goto Lb3
                com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd r1 = com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd.this
                java.lang.String r3 = "Pin sound audio file does not exist in cache, downloading it..."
                com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd.oZ7qYn(r1, r3, r8, r2, r8)
                com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd r1 = com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd.this
                r11.label = r2
                java.lang.Object r12 = com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd.aXYSYCVY(r1, r12, r11)
                if (r12 != r0) goto Lb3
            Lb2:
                return r0
            Lb3:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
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
            return N1vNRFSd.this.osx7Pl0E(null, this);
        }
    }

    public N1vNRFSd(com.paytm.android.pd.common.repo.MY3jR repo, H3.MY3jR configStore, K3.MY3jR prefs, com.paytm.android.pd.common.manager.utility.MY3jR utility, kotlinx.coroutines.UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        Intrinsics.checkNotNullParameter(utility, "utility");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.eszJ2B0a = repo;
        this.aXYSYCVY = configStore;
        this.eLbhX59K = prefs;
        this.zDWsfFRp = utility;
        this.ivfTYNl = ioDispatcher;
    }

    public static /* synthetic */ void oZ7qYn(N1vNRFSd n1vNRFSd, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "DownloadPinAudioUseCaseImpl";
        }
        n1vNRFSd.dUI84(str, str2);
    }

    @Override // com.paytm.android.pd.tomobilenew.usecase.LNd998w
    public Object eszJ2B0a(Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(this.ivfTYNl, new AAnYcst(null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0077, code lost:
    
        if (r2.bsO5Vo("pinAudio", (byte[]) r7, r0) == r1) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v8, types: [com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object osx7Pl0E(I3.GU39Hcg r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd.MY3jR
            if (r0 == 0) goto L13
            r0 = r7
            com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd$MY3jR r0 = (com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd.MY3jR) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd$MY3jR r0 = new com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd$MY3jR
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L47
            if (r2 == r3) goto L3f
            if (r2 != r4) goto L37
            java.lang.Object r6 = r0.L$0
            com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd r6 = (com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd) r6
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L35
            kotlin.Result r7 = (kotlin.Result) r7     // Catch: java.lang.Exception -> L35
            r7.getValue()     // Catch: java.lang.Exception -> L35
            goto L7a
        L35:
            r7 = move-exception
            goto L86
        L37:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3f:
            java.lang.Object r6 = r0.L$0
            com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd r6 = (com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd) r6
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L35
            goto L69
        L47:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.String r7 = r6.getAudioURL()
            if (r7 == 0) goto L9b
            int r7 = r7.length()
            if (r7 != 0) goto L57
            goto L9b
        L57:
            com.paytm.android.pd.common.repo.MY3jR r7 = r5.eszJ2B0a     // Catch: java.lang.Exception -> L84
            java.lang.String r6 = r6.getAudioURL()     // Catch: java.lang.Exception -> L84
            r0.L$0 = r5     // Catch: java.lang.Exception -> L84
            r0.label = r3     // Catch: java.lang.Exception -> L84
            java.lang.Object r7 = r7.dUI84(r6, r0)     // Catch: java.lang.Exception -> L84
            if (r7 != r1) goto L68
            goto L79
        L68:
            r6 = r5
        L69:
            byte[] r7 = (byte[]) r7     // Catch: java.lang.Exception -> L35
            com.paytm.android.pd.common.repo.MY3jR r2 = r6.eszJ2B0a     // Catch: java.lang.Exception -> L35
            java.lang.String r3 = "pinAudio"
            r0.L$0 = r6     // Catch: java.lang.Exception -> L35
            r0.label = r4     // Catch: java.lang.Exception -> L35
            java.lang.Object r7 = r2.bsO5Vo(r3, r7, r0)     // Catch: java.lang.Exception -> L35
            if (r7 != r1) goto L7a
        L79:
            return r1
        L7a:
            K3.MY3jR r7 = r6.eLbhX59K     // Catch: java.lang.Exception -> L35
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L35
            r7.rtsRj(r0)     // Catch: java.lang.Exception -> L35
            goto L9b
        L84:
            r7 = move-exception
            r6 = r5
        L86:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Audio download failed "
            r0.append(r1)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            r0 = 0
            oZ7qYn(r6, r7, r0, r4, r0)
        L9b:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.tomobilenew.usecase.N1vNRFSd.osx7Pl0E(I3.GU39Hcg, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void dUI84(String str, String str2) {
    }
}
