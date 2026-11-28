package com.paytm.android.chat.managers.channel;

import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HUx1xD;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.JQAVH;
import kotlinx.coroutines.flow.RNKsLmd;
import p672w2.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements N1vNRFSd {
    public final S2.MY3jR aXYSYCVY;
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR dUI84;
    public final com.paytm.android.chat.managers.connectivity.LNd998w eLbhX59K;
    public final com.paytm.android.chat.data.repository.RFQ3AA8 eszJ2B0a;
    public final UjGBKKw ivfTYNl;
    public final AliKj1I oZ7qYn;
    public final com.paytm.android.chat.AAnYcst osx7Pl0E;
    public final QLaNltKD rjljd6i;
    public final UjGBKKw zDWsfFRp;
    public IDClkQ0 zPJpxWz;
    public static final MY3jR qLLw0g = new MY3jR(null);
    public static final int q1ORKN = 8;

    /* JADX INFO: renamed from: com.paytm.android.chat.managers.channel.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C0965AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ p217h2.MY3jR $launchParams;
        final /* synthetic */ String $source;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ AAnYcst this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0965AAnYcst(p217h2.MY3jR mY3jR, AAnYcst aAnYcst, String str, Continuation<? super C0965AAnYcst> continuation) {
            super(2, continuation);
            this.$launchParams = mY3jR;
            this.this$0 = aAnYcst;
            this.$source = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0965AAnYcst c0965AAnYcst = new C0965AAnYcst(this.$launchParams, this.this$0, this.$source, continuation);
            c0965AAnYcst.L$0 = obj;
            return c0965AAnYcst;
        }

        /* JADX WARN: Code duplicated, block: B:102:0x028a  */
        /* JADX WARN: Code duplicated, block: B:104:0x028e  */
        /* JADX WARN: Code duplicated, block: B:109:0x02b6  */
        /* JADX WARN: Code duplicated, block: B:91:0x0256 A[PHI: r2 r8 r9
  0x0256: PHI (r2v53 com.paytm.android.chat.managers.channel.MY3jR$XbU7b) = 
  (r2v50 com.paytm.android.chat.managers.channel.MY3jR$XbU7b)
  (r2v50 com.paytm.android.chat.managers.channel.MY3jR$XbU7b)
  (r2v55 com.paytm.android.chat.managers.channel.MY3jR$XbU7b)
 binds: [B:83:0x0204, B:85:0x020f, B:90:0x0255] A[DONT_GENERATE, DONT_INLINE]
  0x0256: PHI (r8v2 kotlinx.coroutines.flow.JQAVH) = (r8v1 kotlinx.coroutines.flow.JQAVH), (r8v1 kotlinx.coroutines.flow.JQAVH), (r8v3 kotlinx.coroutines.flow.JQAVH) binds: [B:83:0x0204, B:85:0x020f, B:90:0x0255] A[DONT_GENERATE, DONT_INLINE]
  0x0256: PHI (r9v1 com.paytm.android.chat.managers.channel.MY3jR) = 
  (r9v0 com.paytm.android.chat.managers.channel.MY3jR)
  (r9v0 com.paytm.android.chat.managers.channel.MY3jR)
  (r9v2 com.paytm.android.chat.managers.channel.MY3jR)
 binds: [B:83:0x0204, B:85:0x020f, B:90:0x0255] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:94:0x0265 A[PHI: r2 r8
  0x0265: PHI (r2v56 java.lang.Object) = (r2v54 java.lang.Object), (r2v73 java.lang.Object) binds: [B:92:0x0262, B:12:0x0025] A[DONT_GENERATE, DONT_INLINE]
  0x0265: PHI (r8v4 kotlinx.coroutines.flow.JQAVH) = (r8v2 kotlinx.coroutines.flow.JQAVH), (r8v7 kotlinx.coroutines.flow.JQAVH) binds: [B:92:0x0262, B:12:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:96:0x026b  */
        /* JADX WARN: Code duplicated, block: B:98:0x0275  */
        /* JADX WARN: Code restructure failed: missing block: B:100:0x0287, code lost:
        
            if (r8.emit(r3, r27) == r1) goto L106;
         */
        /* JADX WARN: Code restructure failed: missing block: B:105:0x02b0, code lost:
        
            if (r8.emit(r3, r27) == r1) goto L106;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r28) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 708
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.managers.channel.AAnYcst.C0965AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((C0965AAnYcst) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends AbstractCoroutineContextElement implements QChIE25g {
        public LNd998w(QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            th2.getMessage();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $channelUrl;
        final /* synthetic */ p217h2.MY3jR $launchParams;
        final /* synthetic */ String $source;
        int label;
        final /* synthetic */ AAnYcst this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements JQAVH {
            public final /* synthetic */ AAnYcst njNibPNp;

            public MY3jR(AAnYcst aAnYcst) {
                this.njNibPNp = aAnYcst;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(com.paytm.android.chat.managers.channel.RFQ3AA8 rfq3aa8, Continuation continuation) {
                Object objEmit = this.njNibPNp.oZ7qYn.emit(rfq3aa8, continuation);
                return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str, AAnYcst aAnYcst, p217h2.MY3jR mY3jR, String str2, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$channelUrl = str;
            this.this$0 = aAnYcst;
            this.$launchParams = mY3jR;
            this.$source = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$channelUrl, this.this$0, this.$launchParams, this.$source, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0046, code lost:
        
            if (r2.emit(r3, r6) == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0067, code lost:
        
            if (((kotlinx.coroutines.flow.HicDZW) r7).collect(r1, r6) == r0) goto L25;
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
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L22
                if (r1 == r4) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                goto L1e
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L58
            L1e:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L6a
            L22:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.String r7 = r6.$channelUrl
                r1 = 0
                if (r7 == 0) goto L31
                com.paytm.android.chat.managers.channel.AAnYcst r5 = r6.this$0
                w2.U080F r7 = r5.oZ7qYn(r7)
                goto L32
            L31:
                r7 = r1
            L32:
                if (r7 == 0) goto L49
                com.paytm.android.chat.managers.channel.AAnYcst r2 = r6.this$0
                kotlinx.coroutines.flow.AliKj1I r2 = com.paytm.android.chat.managers.channel.AAnYcst.aXYSYCVY(r2)
                com.paytm.android.chat.managers.channel.RFQ3AA8$MY3jR r3 = new com.paytm.android.chat.managers.channel.RFQ3AA8$MY3jR
                r5 = 0
                r3.<init>(r7, r5, r1)
                r6.label = r4
                java.lang.Object r7 = r2.emit(r3, r6)
                if (r7 != r0) goto L6a
                goto L69
            L49:
                com.paytm.android.chat.managers.channel.AAnYcst r7 = r6.this$0
                h2.MY3jR r1 = r6.$launchParams
                java.lang.String r4 = r6.$source
                r6.label = r3
                java.lang.Object r7 = r7.rjljd6i(r1, r4, r6)
                if (r7 != r0) goto L58
                goto L69
            L58:
                kotlinx.coroutines.flow.HicDZW r7 = (kotlinx.coroutines.flow.HicDZW) r7
                com.paytm.android.chat.managers.channel.AAnYcst$RFQ3AA8$MY3jR r1 = new com.paytm.android.chat.managers.channel.AAnYcst$RFQ3AA8$MY3jR
                com.paytm.android.chat.managers.channel.AAnYcst r3 = r6.this$0
                r1.<init>(r3)
                r6.label = r2
                java.lang.Object r7 = r7.collect(r1, r6)
                if (r7 != r0) goto L6a
            L69:
                return r0
            L6a:
                T2.MY3jR r7 = T2.MY3jR.eszJ2B0a
                r7.fIz14cTt()
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.managers.channel.AAnYcst.RFQ3AA8.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AAnYcst(com.paytm.android.chat.data.repository.RFQ3AA8 repository, S2.MY3jR sessionManager, com.paytm.android.chat.managers.connectivity.LNd998w nexusManager, UjGBKKw defaultDispatcher, UjGBKKw ioDispatcher, com.paytm.android.chat.AAnYcst chatCommunicator, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefs) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(nexusManager, "nexusManager");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(chatCommunicator, "chatCommunicator");
        Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
        this.eszJ2B0a = repository;
        this.aXYSYCVY = sessionManager;
        this.eLbhX59K = nexusManager;
        this.zDWsfFRp = defaultDispatcher;
        this.ivfTYNl = ioDispatcher;
        this.osx7Pl0E = chatCommunicator;
        this.dUI84 = sharedPrefs;
        this.oZ7qYn = RNKsLmd.aXYSYCVY(2, 0, null, 6, null);
        this.rjljd6i = YcaGN.eszJ2B0a(defaultDispatcher.plus(new LNd998w(QChIE25g.mK94T)).plus(S104V.aXYSYCVY(null, 1, null)));
    }

    @Override // com.paytm.android.chat.managers.channel.N1vNRFSd
    public HicDZW eszJ2B0a(String str, p217h2.MY3jR launchParams, String source) {
        Intrinsics.checkNotNullParameter(launchParams, "launchParams");
        Intrinsics.checkNotNullParameter(source, "source");
        IDClkQ0 iDClkQ0 = this.zPJpxWz;
        if (iDClkQ0 != null) {
            HUx1xD.osx7Pl0E(iDClkQ0, "Prefetch Channel is called again", null, 2, null);
        }
        this.oZ7qYn.aXYSYCVY();
        T2.MY3jR.eszJ2B0a.qLLw0g();
        this.zPJpxWz = Lx1jI.zDWsfFRp(this.rjljd6i, null, null, new RFQ3AA8(str, this, launchParams, source, null), 3, null);
        return kotlinx.coroutines.flow.Lx1jI.eszJ2B0a(this.oZ7qYn);
    }

    public U080F oZ7qYn(String channelUrl) {
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        try {
            U080F u080f = (U080F) this.aXYSYCVY.eszJ2B0a().get(channelUrl);
            if (u080f == null) {
                throw new Exception("No Cache");
            }
            u080f.myMyVU();
            this.aXYSYCVY.eszJ2B0a().remove(u080f.myMyVU());
            return u080f;
        } catch (Exception unused) {
            return null;
        }
    }

    public Object rjljd6i(p217h2.MY3jR mY3jR, String str, Continuation continuation) {
        return kotlinx.coroutines.flow.Lx1jI.egsKh(new C0965AAnYcst(mY3jR, this, str, null));
    }
}
