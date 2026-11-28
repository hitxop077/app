package com.paytm.android.chat.usecase.prefetch;

import Ac.HicDZW;
import com.paytm.android.chat.managers.channel.N1vNRFSd;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.JQAVH;
import kotlinx.coroutines.flow.Lx1jI;
import kotlinx.coroutines.flow.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements com.paytm.android.chat.usecase.prefetch.MY3jR {
    public final com.paytm.android.chat.managers.messaging.RFQ3AA8 aXYSYCVY;
    public final AliKj1I dUI84;
    public final com.paytm.android.chat.usecase.messaging.MY3jR eLbhX59K;
    public final N1vNRFSd eszJ2B0a;
    public final QChIE25g ivfTYNl;
    public IDClkQ0 oZ7qYn;
    public final QLaNltKD osx7Pl0E;
    public final UjGBKKw zDWsfFRp;

    /* JADX INFO: renamed from: com.paytm.android.chat.usecase.prefetch.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C1029AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ p217h2.MY3jR $launchParams;
        final /* synthetic */ String $source;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.paytm.android.chat.usecase.prefetch.AAnYcst$AAnYcst$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements JQAVH {
            public final /* synthetic */ AAnYcst njNibPNp;
            public final /* synthetic */ QLaNltKD vo5p9AUA;

            /* JADX INFO: renamed from: com.paytm.android.chat.usecase.prefetch.AAnYcst$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1030MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C1030MY3jR(Continuation<? super C1030MY3jR> continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(AAnYcst aAnYcst, QLaNltKD qLaNltKD) {
                this.njNibPNp = aAnYcst;
                this.vo5p9AUA = qLaNltKD;
            }

            /* JADX WARN: Code duplicated, block: B:33:0x0094  */
            /* JADX WARN: Code duplicated, block: B:38:0x00ae  */
            /* JADX WARN: Code duplicated, block: B:41:0x00c7  */
            /* JADX WARN: Code duplicated, block: B:42:0x00c8 A[Catch: all -> 0x004d, PHI: r10 r11
  0x00c8: PHI (r10v15 com.paytm.android.chat.managers.channel.RFQ3AA8) = (r10v10 com.paytm.android.chat.managers.channel.RFQ3AA8), (r10v20 com.paytm.android.chat.managers.channel.RFQ3AA8) binds: [B:40:0x00c5, B:20:0x0048] A[DONT_GENERATE, DONT_INLINE]
  0x00c8: PHI (r11v25 java.lang.Object) = (r11v23 java.lang.Object), (r11v1 java.lang.Object) binds: [B:40:0x00c5, B:20:0x0048] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x004d, blocks: (B:20:0x0048, B:42:0x00c8, B:39:0x00b0), top: B:62:0x0026 }] */
            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:34:0x00a7, code lost:
            
                if (r10.emit(r11, r0) == r1) goto L57;
             */
            /* JADX WARN: Code restructure failed: missing block: B:49:0x0115, code lost:
            
                if (r4.emit(r6, r0) == r1) goto L57;
             */
            /* JADX WARN: Code restructure failed: missing block: B:56:0x0136, code lost:
            
                if (r11.emit(r2, r0) == r1) goto L57;
             */
            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(com.paytm.android.chat.managers.channel.RFQ3AA8 r10, kotlin.coroutines.Continuation r11) {
                /*
                    Method dump skipped, instruction units count: 322
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.usecase.prefetch.AAnYcst.C1029AAnYcst.MY3jR.emit(com.paytm.android.chat.managers.channel.RFQ3AA8, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1029AAnYcst(p217h2.MY3jR mY3jR, String str, Continuation<? super C1029AAnYcst> continuation) {
            super(2, continuation);
            this.$launchParams = mY3jR;
            this.$source = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C1029AAnYcst c1029AAnYcst = AAnYcst.this.new C1029AAnYcst(this.$launchParams, this.$source, continuation);
            c1029AAnYcst.L$0 = obj;
            return c1029AAnYcst;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
        
            if (r1.collect(r4, r7) == r0) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0060, code lost:
        
            if (r1.emit(r3, r7) == r0) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0062, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r8)
                goto L63
            L12:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1a:
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L1e
                goto L63
            L1e:
                r8 = move-exception
                goto L4b
            L20:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.L$0
                kotlinx.coroutines.QLaNltKD r8 = (kotlinx.coroutines.QLaNltKD) r8
                com.paytm.android.chat.usecase.prefetch.AAnYcst r1 = com.paytm.android.chat.usecase.prefetch.AAnYcst.this     // Catch: java.lang.Exception -> L1e
                com.paytm.android.chat.managers.channel.N1vNRFSd r1 = com.paytm.android.chat.usecase.prefetch.AAnYcst.zDWsfFRp(r1)     // Catch: java.lang.Exception -> L1e
                h2.MY3jR r4 = r7.$launchParams     // Catch: java.lang.Exception -> L1e
                java.lang.String r4 = r4.getChannelUrl()     // Catch: java.lang.Exception -> L1e
                h2.MY3jR r5 = r7.$launchParams     // Catch: java.lang.Exception -> L1e
                java.lang.String r6 = r7.$source     // Catch: java.lang.Exception -> L1e
                kotlinx.coroutines.flow.HicDZW r1 = r1.eszJ2B0a(r4, r5, r6)     // Catch: java.lang.Exception -> L1e
                com.paytm.android.chat.usecase.prefetch.AAnYcst$AAnYcst$MY3jR r4 = new com.paytm.android.chat.usecase.prefetch.AAnYcst$AAnYcst$MY3jR     // Catch: java.lang.Exception -> L1e
                com.paytm.android.chat.usecase.prefetch.AAnYcst r5 = com.paytm.android.chat.usecase.prefetch.AAnYcst.this     // Catch: java.lang.Exception -> L1e
                r4.<init>(r5, r8)     // Catch: java.lang.Exception -> L1e
                r7.label = r3     // Catch: java.lang.Exception -> L1e
                java.lang.Object r8 = r1.collect(r4, r7)     // Catch: java.lang.Exception -> L1e
                if (r8 != r0) goto L63
                goto L62
            L4b:
                boolean r1 = r8 instanceof java.util.concurrent.CancellationException
                if (r1 != 0) goto L63
                com.paytm.android.chat.usecase.prefetch.AAnYcst r1 = com.paytm.android.chat.usecase.prefetch.AAnYcst.this
                kotlinx.coroutines.flow.AliKj1I r1 = com.paytm.android.chat.usecase.prefetch.AAnYcst.eLbhX59K(r1)
                com.paytm.android.chat.usecase.prefetch.AAnYcst$MY3jR$MY3jR r3 = new com.paytm.android.chat.usecase.prefetch.AAnYcst$MY3jR$MY3jR
                r3.<init>(r8)
                r7.label = r2
                java.lang.Object r8 = r1.emit(r3, r7)
                if (r8 != r0) goto L63
            L62:
                return r0
            L63:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.usecase.prefetch.AAnYcst.C1029AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1029AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static abstract class MY3jR {

        /* JADX INFO: renamed from: com.paytm.android.chat.usecase.prefetch.AAnYcst$MY3jR$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1031AAnYcst extends MY3jR {
            public final com.paytm.android.chat.managers.channel.RFQ3AA8.MY3jR eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1031AAnYcst(com.paytm.android.chat.managers.channel.RFQ3AA8.MY3jR channelResult) {
                super(null);
                Intrinsics.checkNotNullParameter(channelResult, "channelResult");
                this.eszJ2B0a = channelResult;
            }

            public final com.paytm.android.chat.managers.channel.RFQ3AA8.MY3jR eszJ2B0a() {
                return this.eszJ2B0a;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends MY3jR {
            public final com.paytm.android.chat.managers.channel.RFQ3AA8.MY3jR eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LNd998w(com.paytm.android.chat.managers.channel.RFQ3AA8.MY3jR channelResult) {
                super(null);
                Intrinsics.checkNotNullParameter(channelResult, "channelResult");
                this.eszJ2B0a = channelResult;
            }

            public final com.paytm.android.chat.managers.channel.RFQ3AA8.MY3jR eszJ2B0a() {
                return this.eszJ2B0a;
            }
        }

        /* JADX INFO: renamed from: com.paytm.android.chat.usecase.prefetch.AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1032MY3jR extends MY3jR {
            public final Throwable eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1032MY3jR(Throwable exception) {
                super(null);
                Intrinsics.checkNotNullParameter(exception, "exception");
                this.eszJ2B0a = exception;
            }

            public final Throwable eszJ2B0a() {
                return this.eszJ2B0a;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends MY3jR {
            public final List aXYSYCVY;
            public final boolean eLbhX59K;
            public final com.paytm.android.chat.managers.channel.RFQ3AA8.MY3jR eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(com.paytm.android.chat.managers.channel.RFQ3AA8.MY3jR channelResult, List messageList, boolean z10) {
                super(null);
                Intrinsics.checkNotNullParameter(channelResult, "channelResult");
                Intrinsics.checkNotNullParameter(messageList, "messageList");
                this.eszJ2B0a = channelResult;
                this.aXYSYCVY = messageList;
                this.eLbhX59K = z10;
            }

            public final boolean aXYSYCVY() {
                return this.eLbhX59K;
            }

            public final List eLbhX59K() {
                return this.aXYSYCVY;
            }

            public final com.paytm.android.chat.managers.channel.RFQ3AA8.MY3jR eszJ2B0a() {
                return this.eszJ2B0a;
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AbstractCoroutineContextElement implements QChIE25g {
        public RFQ3AA8(QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            HicDZW.zDWsfFRp(new RuntimeException("Failed in PrefetchChannelManager due to " + th2.getMessage(), th2));
        }
    }

    public AAnYcst(N1vNRFSd channelService, com.paytm.android.chat.managers.messaging.RFQ3AA8 messageService, com.paytm.android.chat.usecase.messaging.MY3jR daakRolloutUseCase, UjGBKKw defaultDispatcher) {
        Intrinsics.checkNotNullParameter(channelService, "channelService");
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(daakRolloutUseCase, "daakRolloutUseCase");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        this.eszJ2B0a = channelService;
        this.aXYSYCVY = messageService;
        this.eLbhX59K = daakRolloutUseCase;
        this.zDWsfFRp = defaultDispatcher;
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(QChIE25g.mK94T);
        this.ivfTYNl = rfq3aa8;
        this.osx7Pl0E = YcaGN.eszJ2B0a(defaultDispatcher.plus(rfq3aa8).plus(S104V.aXYSYCVY(null, 1, null)));
        this.dUI84 = RNKsLmd.aXYSYCVY(1, 0, kotlinx.coroutines.channels.MY3jR.DROP_OLDEST, 2, null);
    }

    @Override // com.paytm.android.chat.usecase.prefetch.MY3jR
    public kotlinx.coroutines.flow.HicDZW aXYSYCVY() {
        return Lx1jI.eszJ2B0a(this.dUI84);
    }

    @Override // com.paytm.android.chat.usecase.prefetch.MY3jR
    public void eszJ2B0a(p217h2.MY3jR launchParams, String source) {
        Intrinsics.checkNotNullParameter(launchParams, "launchParams");
        Intrinsics.checkNotNullParameter(source, "source");
        IDClkQ0 iDClkQ0 = this.oZ7qYn;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.dUI84.aXYSYCVY();
        this.oZ7qYn = kotlinx.coroutines.Lx1jI.zDWsfFRp(this.osx7Pl0E, null, null, new C1029AAnYcst(launchParams, source, null), 3, null);
    }
}
