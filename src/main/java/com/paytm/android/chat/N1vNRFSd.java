package com.paytm.android.chat;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd {
    public final com.paytm.android.chat.managers.syncing.MY3jR aXYSYCVY;
    public final com.paytm.android.chat.utils.notification.N1vNRFSd dUI84;
    public final com.paytm.android.chat.managers.connectivity.HicDZW eLbhX59K;
    public final com.paytm.android.chat.data.repository.RFQ3AA8 eszJ2B0a;
    public final com.paytm.android.chat.contact.GU39Hcg ivfTYNl;
    public final LNd998w oZ7qYn;
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR osx7Pl0E;
    public final QLaNltKD q1ORKN;
    public final UjGBKKw qLLw0g;
    public final com.paytm.android.chat.managers.file.MY3jR rjljd6i;
    public final S2.MY3jR zDWsfFRp;
    public final com.paytm.android.chat.AAnYcst zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isForceLogout;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(boolean z10, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$isForceLogout = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return N1vNRFSd.this.new AAnYcst(this.$isForceLogout, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8Osx7Pl0E = N1vNRFSd.this.osx7Pl0E();
                    boolean z10 = this.$isForceLogout;
                    this.label = 1;
                    if (rfq3aa8Osx7Pl0E.iQPti(z10, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Throwable unused) {
                N1vNRFSd.this.oZ7qYn(true);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return N1vNRFSd.this.new MY3jR(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
        
            if (r5.yxejkub(r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L23
                if (r1 == r3) goto L1f
                if (r1 != r2) goto L17
                kotlin.ResultKt.throwOnFailure(r5)
                kotlin.Result r5 = (kotlin.Result) r5
                r5.getValue()
                goto L44
            L17:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1f:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L35
            L23:
                kotlin.ResultKt.throwOnFailure(r5)
                com.paytm.android.chat.N1vNRFSd r5 = com.paytm.android.chat.N1vNRFSd.this
                com.paytm.android.chat.data.repository.RFQ3AA8 r5 = r5.osx7Pl0E()
                r4.label = r3
                java.lang.Object r5 = r5.jAM6dcNA(r4)
                if (r5 != r0) goto L35
                goto L43
            L35:
                com.paytm.android.chat.N1vNRFSd r5 = com.paytm.android.chat.N1vNRFSd.this
                com.paytm.android.chat.managers.file.MY3jR r5 = r5.ivfTYNl()
                r4.label = r2
                java.lang.Object r5 = r5.yxejkub(r4)
                if (r5 != r0) goto L44
            L43:
                return r0
            L44:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.N1vNRFSd.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public N1vNRFSd(com.paytm.android.chat.data.repository.RFQ3AA8 repository, com.paytm.android.chat.managers.syncing.MY3jR syncManager, com.paytm.android.chat.managers.connectivity.HicDZW nexusManager, S2.MY3jR sessionManager, com.paytm.android.chat.contact.GU39Hcg contactsManager, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPref, com.paytm.android.chat.utils.notification.N1vNRFSd notificationManager, LNd998w chatContentRemover, com.paytm.android.chat.managers.file.MY3jR fileCacheManager, com.paytm.android.chat.AAnYcst chatCommunicator, UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(syncManager, "syncManager");
        Intrinsics.checkNotNullParameter(nexusManager, "nexusManager");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(contactsManager, "contactsManager");
        Intrinsics.checkNotNullParameter(sharedPref, "sharedPref");
        Intrinsics.checkNotNullParameter(notificationManager, "notificationManager");
        Intrinsics.checkNotNullParameter(chatContentRemover, "chatContentRemover");
        Intrinsics.checkNotNullParameter(fileCacheManager, "fileCacheManager");
        Intrinsics.checkNotNullParameter(chatCommunicator, "chatCommunicator");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.eszJ2B0a = repository;
        this.aXYSYCVY = syncManager;
        this.eLbhX59K = nexusManager;
        this.zDWsfFRp = sessionManager;
        this.ivfTYNl = contactsManager;
        this.osx7Pl0E = sharedPref;
        this.dUI84 = notificationManager;
        this.oZ7qYn = chatContentRemover;
        this.rjljd6i = fileCacheManager;
        this.zPJpxWz = chatCommunicator;
        this.qLLw0g = ioDispatcher;
        this.q1ORKN = YcaGN.eszJ2B0a(ioDispatcher);
    }

    public final void aXYSYCVY() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.q1ORKN, null, null, new MY3jR(null), 3, null);
        this.osx7Pl0E.jAM6dcNA(false);
    }

    public final void dUI84() {
        oZ7qYn(false);
    }

    public final void eLbhX59K() {
        try {
            Result.Companion companion = Result.INSTANCE;
            p644v3.MY3jR.zPJpxWz.eszJ2B0a().zPJpxWz();
            Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final com.paytm.android.chat.managers.file.MY3jR ivfTYNl() {
        return this.rjljd6i;
    }

    public final void oZ7qYn(boolean z10) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.q1ORKN, null, null, new AAnYcst(z10, null), 3, null);
        this.osx7Pl0E.jAM6dcNA(false);
        this.eLbhX59K.aXYSYCVY();
        this.aXYSYCVY.rtsRj();
        this.zDWsfFRp.rjljd6i();
        this.ivfTYNl.onLogout();
        this.dUI84.eszJ2B0a();
        this.oZ7qYn.clear();
        eLbhX59K();
    }

    public final com.paytm.android.chat.data.repository.RFQ3AA8 osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public final void zDWsfFRp() {
        this.osx7Pl0E.clear();
    }
}
