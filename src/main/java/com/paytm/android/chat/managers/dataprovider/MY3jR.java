package com.paytm.android.chat.managers.dataprovider;

import androidx.lifecycle.AfGFIA;
import com.paytm.android.chat.data.models.messages.MPCMessagePreview;
import com.paytm.android.chat.managers.connectivity.SFMiYa;
import com.paytm.android.chat.usecase.AXWzg4r;
import com.paytm.android.chat.usecase.channel.QChIE25g;
import com.paytm.android.chat.usecase.channel.UvR31Td;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import n6gcj6.sMYe.vCeOCsg;
import p217h2.ChannelsMaxRefresh;
import p248i2.EventFluxFilterItem;
import p672w2.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public final com.paytm.android.chat.managers.connectivity.HicDZW aXYSYCVY;
    public final ChannelsMaxRefresh bsO5Vo;
    public final p126e3.LNd998w dUI84;
    public final UvR31Td eLbhX59K;
    public final com.paytm.android.chat.data.repository.RFQ3AA8 eszJ2B0a;
    public final com.paytm.android.chat.data.MY3jR ivfTYNl;
    public final QLaNltKD jAM6dcNA;
    public boolean mTWLV;
    public IDClkQ0 n84TFkA9;
    public final S2.MY3jR oZ7qYn;
    public final com.paytm.android.chat.usecase.eventflux.LNd998w osx7Pl0E;
    public IDClkQ0 oyaOvpOs;
    public final com.paytm.android.chat.usecase.channel.XbU7b q1ORKN;
    public final p097d3.MY3jR qLLw0g;
    public IDClkQ0 rJCQt16;
    public final com.paytm.android.chat.managers.syncing.MY3jR rjljd6i;
    public final Map rtsRj;
    public final AXWzg4r uTIfLNK0;
    public final UjGBKKw uYRSwDm;
    public final AfGFIA yxejkub;
    public final com.paytm.android.chat.utils.notification.N1vNRFSd zDWsfFRp;
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR zPJpxWz;
    public static final C0980MY3jR sMxPLer = new C0980MY3jR(null);
    public static final int c1pvtY = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ List<U080F> $filteredChannelsForFlux;
        final /* synthetic */ long $lastRefreshChannelTime;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MY3jR this$0;

        /* JADX INFO: renamed from: com.paytm.android.chat.managers.dataprovider.MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0977MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ U080F $channel;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ MY3jR this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0977MY3jR(MY3jR mY3jR, U080F u080f, Continuation<? super C0977MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = mY3jR;
                this.$channel = u080f;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0977MY3jR c0977MY3jR = new C0977MY3jR(this.this$0, this.$channel, continuation);
                c0977MY3jR.L$0 = obj;
                return c0977MY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM429constructorimpl;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                try {
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        MY3jR mY3jR = this.this$0;
                        U080F u080f = this.$channel;
                        Result.Companion companion = Result.INSTANCE;
                        com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = mY3jR.eszJ2B0a;
                        this.label = 1;
                        obj = rfq3aa8.zgyCN88q(u080f, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    objM429constructorimpl = Result.m429constructorimpl((com.paytm.android.chat.connectivity.RFQ3AA8) obj);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
                U080F u080f2 = this.$channel;
                MY3jR mY3jR2 = this.this$0;
                Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
                if (thM432exceptionOrNullimpl != null) {
                    mY3jR2.qLLw0g.eszJ2B0a(null, null, "changelog", "6", "error: Failed to fetch messages for channel:" + u080f2.myMyVU() + ", msg: " + thM432exceptionOrNullimpl.getMessage());
                }
                return Result.m435isFailureimpl(objM429constructorimpl) ? new com.paytm.android.chat.connectivity.RFQ3AA8.MY3jR(null, 1, null) : objM429constructorimpl;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super com.paytm.android.chat.connectivity.RFQ3AA8> continuation) {
                return ((C0977MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(List<U080F> list, MY3jR mY3jR, long j10, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$filteredChannelsForFlux = list;
            this.this$0 = mY3jR;
            this.$lastRefreshChannelTime = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$filteredChannelsForFlux, this.this$0, this.$lastRefreshChannelTime, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0090, code lost:
        
            if (r1.eszJ2B0a(r13, r3, "changelog", r12) == r0) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r12.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L26
                if (r1 == r4) goto L22
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                kotlin.ResultKt.throwOnFailure(r13)
                goto L93
            L16:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L1e:
                kotlin.ResultKt.throwOnFailure(r13)
                goto L77
            L22:
                kotlin.ResultKt.throwOnFailure(r13)
                goto L66
            L26:
                kotlin.ResultKt.throwOnFailure(r13)
                java.lang.Object r13 = r12.L$0
                r5 = r13
                kotlinx.coroutines.QLaNltKD r5 = (kotlinx.coroutines.QLaNltKD) r5
                java.util.ArrayList r13 = new java.util.ArrayList
                r13.<init>()
                java.util.List<w2.U080F> r1 = r12.$filteredChannelsForFlux
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                com.paytm.android.chat.managers.dataprovider.MY3jR r11 = r12.this$0
                java.util.Iterator r1 = r1.iterator()
            L3d:
                boolean r6 = r1.hasNext()
                if (r6 == 0) goto L5a
                java.lang.Object r6 = r1.next()
                w2.U080F r6 = (p672w2.U080F) r6
                com.paytm.android.chat.managers.dataprovider.MY3jR$AAnYcst$MY3jR r8 = new com.paytm.android.chat.managers.dataprovider.MY3jR$AAnYcst$MY3jR
                r7 = 0
                r8.<init>(r11, r6, r7)
                r9 = 3
                r10 = 0
                r6 = 0
                kotlinx.coroutines.ZTkvew3 r6 = kotlinx.coroutines.HicDZW.aXYSYCVY(r5, r6, r7, r8, r9, r10)
                r13.add(r6)
                goto L3d
            L5a:
                r13.size()
                r12.label = r4
                java.lang.Object r13 = kotlinx.coroutines.XbU7b.eszJ2B0a(r13, r12)
                if (r13 != r0) goto L66
                goto L92
            L66:
                com.paytm.android.chat.managers.dataprovider.MY3jR r13 = r12.this$0
                com.paytm.android.chat.data.repository.RFQ3AA8 r13 = com.paytm.android.chat.managers.dataprovider.MY3jR.rjljd6i(r13)
                long r4 = r12.$lastRefreshChannelTime
                r12.label = r3
                java.lang.Object r13 = r13.m7KrVcu(r4, r12)
                if (r13 != r0) goto L77
                goto L92
            L77:
                java.util.List r13 = (java.util.List) r13
                r13.size()
                com.paytm.android.chat.managers.dataprovider.MY3jR r1 = r12.this$0
                com.paytm.android.chat.usecase.eventflux.LNd998w r1 = com.paytm.android.chat.managers.dataprovider.MY3jR.dUI84(r1)
                com.paytm.android.chat.managers.dataprovider.MY3jR r3 = r12.this$0
                java.util.Map r3 = com.paytm.android.chat.managers.dataprovider.MY3jR.eszJ2B0a(r3)
                r12.label = r2
                java.lang.String r2 = "changelog"
                java.lang.Object r13 = r1.eszJ2B0a(r13, r3, r2, r12)
                if (r13 != r0) goto L93
            L92:
                return r0
            L93:
                kotlin.Unit r13 = kotlin.Unit.INSTANCE
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.managers.dataprovider.MY3jR.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ MY3jR njNibPNp;

            public AAnYcst(MY3jR mY3jR) {
                this.njNibPNp = mY3jR;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return eszJ2B0a(((Number) obj).intValue(), continuation);
            }

            public final Object eszJ2B0a(int i10, Continuation continuation) {
                this.njNibPNp.yxejkub.postValue(Boxing.boxInt(i10));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.paytm.android.chat.managers.dataprovider.MY3jR$Bv3FS$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes2.dex */
        public static final class C0978MY3jR extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            int label;

            public C0978MY3jR(Continuation<? super C0978MY3jR> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
                C0978MY3jR c0978MY3jR = new C0978MY3jR(continuation);
                c0978MY3jR.L$0 = th2;
                return c0978MY3jR.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    ((Throwable) this.L$0).getMessage();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException(vCeOCsg.mvuu);
            }
        }

        public Bv3FS(Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new Bv3FS(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.HicDZW hicDZWDUI84 = kotlinx.coroutines.flow.Lx1jI.dUI84(MY3jR.this.uTIfLNK0.eszJ2B0a(), new C0978MY3jR(null));
                    AAnYcst aAnYcst = new AAnYcst(MY3jR.this);
                    this.label = 1;
                    if (hicDZWDUI84.collect(aAnYcst, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception unused) {
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class GU39Hcg implements Comparator {
        public final /* synthetic */ EventFluxFilterItem njNibPNp;

        public GU39Hcg(EventFluxFilterItem eventFluxFilterItem) {
            this.njNibPNp = eventFluxFilterItem;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compare(U080F u080f, U080F u080f2) {
            Integer num = this.njNibPNp.getPriority().get(u080f != null ? u080f.fIz14cTt() : null);
            if (num == null) {
                return 1;
            }
            int iIntValue = num.intValue();
            Integer num2 = this.njNibPNp.getPriority().get(u080f2 != null ? u080f2.fIz14cTt() : null);
            if (num2 != null) {
                return iIntValue - num2.intValue();
            }
            return -1;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class HicDZW extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.sMxPLer(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ List<U080F> $channels;
        final /* synthetic */ long $lastRefreshChannelTime;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(List<U080F> list, long j10, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$channels = list;
            this.$lastRefreshChannelTime = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new JQAVH(this.$channels, this.$lastRefreshChannelTime, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MY3jR mY3jR = MY3jR.this;
                List<U080F> list = this.$channels;
                long j10 = this.$lastRefreshChannelTime;
                this.label = 1;
                if (mY3jR.bsO5Vo(list, j10, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.paytm.android.chat.managers.dataprovider.MY3jR$LNd998w$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0979MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ MY3jR njNibPNp;

            public C0979MY3jR(MY3jR mY3jR) {
                this.njNibPNp = mY3jR;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(SFMiYa sFMiYa, Continuation continuation) {
                if (sFMiYa instanceof SFMiYa.AAnYcst) {
                    if (this.njNibPNp.oZ7qYn.eLbhX59K() < this.njNibPNp.bsO5Vo.getMaxRefreshCount()) {
                        Object objEszJ2B0a = this.njNibPNp.eLbhX59K.eszJ2B0a(continuation);
                        return objEszJ2B0a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEszJ2B0a : Unit.INSTANCE;
                    }
                    this.njNibPNp.oZ7qYn.yxejkub(true);
                }
                return Unit.INSTANCE;
            }
        }

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWIvfTYNl = MY3jR.this.aXYSYCVY.ivfTYNl();
                C0979MY3jR c0979MY3jR = new C0979MY3jR(MY3jR.this);
                this.label = 1;
                if (hicDZWIvfTYNl.collect(c0979MY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        int label;

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new Lx1jI(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    com.paytm.android.chat.managers.connectivity.HicDZW hicDZW = MY3jR.this.aXYSYCVY;
                    this.label = 1;
                    obj = hicDZW.eLbhX59K("Chat Data Provider", this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                com.paytm.android.chat.managers.connectivity.W7Cnq5 w7Cnq5 = (com.paytm.android.chat.managers.connectivity.W7Cnq5) obj;
                if (w7Cnq5 instanceof com.paytm.android.chat.managers.connectivity.W7Cnq5.AAnYcst) {
                    throw new Exception("Chat is not online state: " + w7Cnq5);
                }
            } catch (Throwable th2) {
                th2.getMessage();
                MY3jR.this.mTWLV = false;
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.managers.dataprovider.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0980MY3jR {
        public /* synthetic */ C0980MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0980MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements kotlinx.coroutines.flow.HicDZW {
            public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

            /* JADX INFO: renamed from: com.paytm.android.chat.managers.dataprovider.MY3jR$N1vNRFSd$AAnYcst$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0981MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

                /* JADX INFO: renamed from: com.paytm.android.chat.managers.dataprovider.MY3jR$N1vNRFSd$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
                public static final class C0982MY3jR extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public C0982MY3jR(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C0981MY3jR.this.emit(null, this);
                    }
                }

                public C0981MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                    this.njNibPNp = jqavh;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                public final Object emit(Object obj, Continuation continuation) {
                    C0982MY3jR c0982MY3jR;
                    if (continuation instanceof C0982MY3jR) {
                        c0982MY3jR = (C0982MY3jR) continuation;
                        int i10 = c0982MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c0982MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c0982MY3jR = new C0982MY3jR(continuation);
                        }
                    } else {
                        c0982MY3jR = new C0982MY3jR(continuation);
                    }
                    Object obj2 = c0982MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c0982MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                        QChIE25g qChIE25g = (QChIE25g) obj;
                        if (!qChIE25g.rjljd6i() && qChIE25g.zDWsfFRp()) {
                            c0982MY3jR.label = 1;
                            if (jqavh.emit(obj, c0982MY3jR) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            public AAnYcst(kotlinx.coroutines.flow.HicDZW hicDZW) {
                this.njNibPNp = hicDZW;
            }

            @Override // kotlinx.coroutines.flow.HicDZW
            public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
                Object objCollect = this.njNibPNp.collect(new C0981MY3jR(jqavh), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.paytm.android.chat.managers.dataprovider.MY3jR$N1vNRFSd$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0983MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ MY3jR njNibPNp;

            /* JADX INFO: renamed from: com.paytm.android.chat.managers.dataprovider.MY3jR$N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            /* JADX INFO: loaded from: classes9.dex */
            public static final class C0984MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C0984MY3jR(Continuation<? super C0984MY3jR> continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C0983MY3jR.this.emit(null, this);
                }
            }

            public C0983MY3jR(MY3jR mY3jR) {
                this.njNibPNp = mY3jR;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:26:0x0083, code lost:
            
                if (r6.eLbhX59K(r0) == r1) goto L27;
             */
            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(com.paytm.android.chat.usecase.channel.QChIE25g r6, kotlin.coroutines.Continuation r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof com.paytm.android.chat.managers.dataprovider.MY3jR.N1vNRFSd.C0983MY3jR.C0984MY3jR
                    if (r0 == 0) goto L13
                    r0 = r7
                    com.paytm.android.chat.managers.dataprovider.MY3jR$N1vNRFSd$MY3jR$MY3jR r0 = (com.paytm.android.chat.managers.dataprovider.MY3jR.N1vNRFSd.C0983MY3jR.C0984MY3jR) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    com.paytm.android.chat.managers.dataprovider.MY3jR$N1vNRFSd$MY3jR$MY3jR r0 = new com.paytm.android.chat.managers.dataprovider.MY3jR$N1vNRFSd$MY3jR$MY3jR
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3c
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L86
                L2c:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L34:
                    java.lang.Object r6 = r0.L$0
                    com.paytm.android.chat.usecase.channel.QChIE25g r6 = (com.paytm.android.chat.usecase.channel.QChIE25g) r6
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L5f
                L3c:
                    kotlin.ResultKt.throwOnFailure(r7)
                    java.util.Objects.toString(r6)
                    java.lang.Long r7 = r6.ivfTYNl()
                    if (r7 == 0) goto L5f
                    int r7 = r6.osx7Pl0E()
                    if (r7 < r4) goto L5f
                    com.paytm.android.chat.managers.dataprovider.MY3jR r7 = r5.njNibPNp
                    java.lang.Long r2 = r6.ivfTYNl()
                    r0.L$0 = r6
                    r0.label = r4
                    java.lang.Object r7 = com.paytm.android.chat.managers.dataprovider.MY3jR.uYRSwDm(r7, r2, r0)
                    if (r7 != r1) goto L5f
                    goto L85
                L5f:
                    boolean r6 = r6.eLbhX59K()
                    if (r6 == 0) goto L89
                    com.paytm.android.chat.managers.dataprovider.MY3jR r6 = r5.njNibPNp
                    r7 = 0
                    com.paytm.android.chat.managers.dataprovider.MY3jR.yxejkub(r6, r7)
                    com.paytm.android.chat.managers.dataprovider.MY3jR r6 = r5.njNibPNp
                    com.paytm.android.chat.managers.syncing.MY3jR r6 = com.paytm.android.chat.managers.dataprovider.MY3jR.qLLw0g(r6)
                    r6.n84TFkA9()
                    com.paytm.android.chat.managers.dataprovider.MY3jR r6 = r5.njNibPNp
                    com.paytm.android.chat.usecase.channel.XbU7b r6 = com.paytm.android.chat.managers.dataprovider.MY3jR.ivfTYNl(r6)
                    r7 = 0
                    r0.L$0 = r7
                    r0.label = r3
                    java.lang.Object r6 = r6.eLbhX59K(r0)
                    if (r6 != r1) goto L86
                L85:
                    return r1
                L86:
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
                L89:
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.managers.dataprovider.MY3jR.N1vNRFSd.C0983MY3jR.emit(com.paytm.android.chat.usecase.channel.QChIE25g, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new N1vNRFSd(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AAnYcst aAnYcst = new AAnYcst(MY3jR.this.eLbhX59K.aXYSYCVY());
                C0983MY3jR c0983MY3jR = new C0983MY3jR(MY3jR.this);
                this.label = 1;
                if (aAnYcst.collect(c0983MY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return MY3jR.this.ivfTYNl.asrpyB();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super EventFluxFilterItem> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class W7Cnq5 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.bsO5Vo(null, 0L, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class XbU7b implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            U080F u080f = (U080F) obj2;
            MPCMessagePreview mPCMessagePreviewYiLiUsMh = u080f.yiLiUsMh();
            Long lValueOf = mPCMessagePreviewYiLiUsMh != null ? Long.valueOf(mPCMessagePreviewYiLiUsMh.getMsgPreviewTimeStamp()) : null;
            MPCMessagePreview mPCMessagePreviewYiLiUsMh2 = u080f.yiLiUsMh();
            Long updatedAt = mPCMessagePreviewYiLiUsMh2 != null ? mPCMessagePreviewYiLiUsMh2.getUpdatedAt() : null;
            if (updatedAt != null && updatedAt.longValue() > 0) {
                lValueOf = updatedAt;
            }
            U080F u080f2 = (U080F) obj;
            MPCMessagePreview mPCMessagePreviewYiLiUsMh3 = u080f2.yiLiUsMh();
            Long lValueOf2 = mPCMessagePreviewYiLiUsMh3 != null ? Long.valueOf(mPCMessagePreviewYiLiUsMh3.getMsgPreviewTimeStamp()) : null;
            MPCMessagePreview mPCMessagePreviewYiLiUsMh4 = u080f2.yiLiUsMh();
            Long updatedAt2 = mPCMessagePreviewYiLiUsMh4 != null ? mPCMessagePreviewYiLiUsMh4.getUpdatedAt() : null;
            if (updatedAt2 != null && updatedAt2.longValue() > 0) {
                lValueOf2 = updatedAt2;
            }
            return ComparisonsKt.compareValues(lValueOf, lValueOf2);
        }
    }

    public MY3jR(com.paytm.android.chat.data.repository.RFQ3AA8 repository, com.paytm.android.chat.managers.connectivity.HicDZW nexusManager, UvR31Td refreshChannel, com.paytm.android.chat.utils.notification.N1vNRFSd notificationManager, com.paytm.android.chat.data.MY3jR configStore, com.paytm.android.chat.usecase.eventflux.LNd998w publishEventUseCase, p126e3.LNd998w utility, S2.MY3jR sessionManager, com.paytm.android.chat.managers.syncing.MY3jR syncManager, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefs, p097d3.MY3jR eventFluxLogger, com.paytm.android.chat.usecase.channel.XbU7b fishnetChannelUseCase, AXWzg4r unreadCountUseCase, UjGBKKw coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(nexusManager, "nexusManager");
        Intrinsics.checkNotNullParameter(refreshChannel, "refreshChannel");
        Intrinsics.checkNotNullParameter(notificationManager, "notificationManager");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(publishEventUseCase, "publishEventUseCase");
        Intrinsics.checkNotNullParameter(utility, "utility");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(syncManager, "syncManager");
        Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
        Intrinsics.checkNotNullParameter(eventFluxLogger, "eventFluxLogger");
        Intrinsics.checkNotNullParameter(fishnetChannelUseCase, "fishnetChannelUseCase");
        Intrinsics.checkNotNullParameter(unreadCountUseCase, "unreadCountUseCase");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "coroutineDispatcher");
        this.eszJ2B0a = repository;
        this.aXYSYCVY = nexusManager;
        this.eLbhX59K = refreshChannel;
        this.zDWsfFRp = notificationManager;
        this.ivfTYNl = configStore;
        this.osx7Pl0E = publishEventUseCase;
        this.dUI84 = utility;
        this.oZ7qYn = sessionManager;
        this.rjljd6i = syncManager;
        this.zPJpxWz = sharedPrefs;
        this.qLLw0g = eventFluxLogger;
        this.q1ORKN = fishnetChannelUseCase;
        this.uTIfLNK0 = unreadCountUseCase;
        this.uYRSwDm = coroutineDispatcher;
        this.yxejkub = new AfGFIA();
        this.jAM6dcNA = YcaGN.eszJ2B0a(coroutineDispatcher.plus(S104V.aXYSYCVY(null, 1, null)));
        this.rtsRj = new LinkedHashMap();
        this.bsO5Vo = configStore.myMyVU();
        oyaOvpOs();
        n84TFkA9();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0105, code lost:
    
        if (rJCQt16(r15, r13, r0) == r1) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object bsO5Vo(java.util.List r12, long r13, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instruction units count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.managers.dataprovider.MY3jR.bsO5Vo(java.util.List, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void c1pvtY() {
        if (this.mTWLV) {
            return;
        }
        this.mTWLV = true;
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.jAM6dcNA, null, null, new Lx1jI(null), 3, null);
    }

    public final void eImdmIyv() {
        mK94T();
        c1pvtY();
    }

    public final Object jAM6dcNA(Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.uYRSwDm, new RFQ3AA8(null), continuation);
    }

    public final void mK94T() {
        IDClkQ0 iDClkQ0 = this.rJCQt16;
        if (iDClkQ0 == null) {
            if (iDClkQ0 == null || !iDClkQ0.isActive()) {
                this.rJCQt16 = kotlinx.coroutines.Lx1jI.zDWsfFRp(this.jAM6dcNA, null, null, new Bv3FS(null), 3, null);
            }
        }
    }

    public final boolean mTWLV(U080F u080f, long j10, EventFluxFilterItem eventFluxFilterItem) {
        MPCMessagePreview mPCMessagePreviewYiLiUsMh = u080f.yiLiUsMh();
        boolean z10 = false;
        if (mPCMessagePreviewYiLiUsMh == null) {
            return false;
        }
        long msgPreviewTimeStamp = mPCMessagePreviewYiLiUsMh.getMsgPreviewTimeStamp();
        Long updatedAt = mPCMessagePreviewYiLiUsMh.getUpdatedAt();
        long jLongValue = updatedAt != null ? updatedAt.longValue() : 0L;
        if (CollectionsKt.contains(eventFluxFilterItem.getChannelTypes(), u080f.fIz14cTt()) && (msgPreviewTimeStamp > j10 || jLongValue > j10)) {
            z10 = true;
        }
        if (z10) {
            return z10;
        }
        this.qLLw0g.eszJ2B0a(null, null, "changelog", (msgPreviewTimeStamp > j10 || jLongValue > j10) ? "3" : "2", "error: Can't post event for channel: " + u080f.myMyVU() + ", customType: " + u080f.fIz14cTt() + ", lastMessageCreatedAt: " + msgPreviewTimeStamp + ",lastMessageUpdatedAt: " + jLongValue + ", lastRefreshChannelTime: " + j10);
        return z10;
    }

    public final void n84TFkA9() {
        IDClkQ0 iDClkQ0 = this.oyaOvpOs;
        if (iDClkQ0 == null) {
            if (iDClkQ0 == null || !iDClkQ0.isActive()) {
                this.oyaOvpOs = kotlinx.coroutines.Lx1jI.zDWsfFRp(this.jAM6dcNA, null, null, new N1vNRFSd(null), 3, null);
            }
        }
    }

    public final void oyaOvpOs() {
        IDClkQ0 iDClkQ0 = this.n84TFkA9;
        if (iDClkQ0 == null) {
            if (iDClkQ0 == null || !iDClkQ0.isActive()) {
                this.n84TFkA9 = kotlinx.coroutines.Lx1jI.zDWsfFRp(this.jAM6dcNA, null, null, new LNd998w(null), 3, null);
            }
        }
    }

    public final Object rJCQt16(List list, long j10, Continuation continuation) {
        if (list.isEmpty()) {
            this.qLLw0g.eszJ2B0a(null, null, "changelog", "6", "error: No Channels found after filtering");
            return Unit.INSTANCE;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.jAM6dcNA, null, null, new AAnYcst(list, this, j10, null), 3, null);
        return Unit.INSTANCE;
    }

    public final AfGFIA rtsRj() {
        eImdmIyv();
        return this.yxejkub;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object sMxPLer(Long l10, Continuation continuation) {
        HicDZW hicDZW;
        MY3jR mY3jR;
        long j10;
        if (continuation instanceof HicDZW) {
            hicDZW = (HicDZW) continuation;
            int i10 = hicDZW.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hicDZW.label = i10 - Integer.MIN_VALUE;
            } else {
                hicDZW = new HicDZW(continuation);
            }
        } else {
            hicDZW = new HicDZW(continuation);
        }
        Object obj = hicDZW.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = hicDZW.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                Result.Companion companion = Result.INSTANCE;
                if (l10 != null) {
                    long jLongValue = l10.longValue();
                    com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
                    hicDZW.L$0 = this;
                    hicDZW.J$0 = jLongValue;
                    hicDZW.label = 1;
                    Object objOyaOvpOs = rfq3aa8.oyaOvpOs(jLongValue, hicDZW);
                    if (objOyaOvpOs == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mY3jR = this;
                    j10 = jLongValue;
                    obj = objOyaOvpOs;
                }
                Result.m429constructorimpl(Unit.INSTANCE);
                return Unit.INSTANCE;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j11 = hicDZW.J$0;
            MY3jR mY3jR2 = (MY3jR) hicDZW.L$0;
            ResultKt.throwOnFailure(obj);
            mY3jR = mY3jR2;
            j10 = j11;
            List list = (List) obj;
            list.size();
            kotlinx.coroutines.Lx1jI.zDWsfFRp(mY3jR.jAM6dcNA, null, null, mY3jR.new JQAVH(list, j10, null), 3, null);
            Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        return Unit.INSTANCE;
    }
}
