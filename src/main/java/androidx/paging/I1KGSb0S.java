package androidx.paging;

import com.paytm.android.pd.common.activities.Gje.fhlIYZ;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Function;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.HUx1xD;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.client.internal.SFContainerImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class I1KGSb0S {
    public final Object aXYSYCVY;
    public final YcaGN eLbhX59K;
    public final Function1 eszJ2B0a;
    public final Lx1jI ivfTYNl;
    public final kotlinx.coroutines.flow.HicDZW osx7Pl0E;
    public final Lx1jI zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst implements JmXmcSi {
        public final /* synthetic */ I1KGSb0S aXYSYCVY;
        public final UjGBKKw eszJ2B0a;

        public AAnYcst(I1KGSb0S i1KGSb0S, UjGBKKw pageFetcherSnapshot) {
            Intrinsics.checkNotNullParameter(pageFetcherSnapshot, "pageFetcherSnapshot");
            this.aXYSYCVY = i1KGSb0S;
            this.eszJ2B0a = pageFetcherSnapshot;
        }

        @Override // androidx.paging.JmXmcSi
        public void eszJ2B0a(ROakya viewportHint) {
            Intrinsics.checkNotNullParameter(viewportHint, "viewportHint");
            this.eszJ2B0a.yxejkub(viewportHint);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ VX4rr $accessor;
        final /* synthetic */ GMtmhHQ $sourceStates;
        final /* synthetic */ UjGBKKw $this_injectRemoteEvents;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ kotlinx.coroutines.flow.HicDZW $otherFlow;
            final /* synthetic */ GMtmhHQ $sourceStates$inlined;
            final /* synthetic */ kotlinx.coroutines.flow.HicDZW $this_combineWithoutBatching;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: androidx.paging.I1KGSb0S$GU39Hcg$AAnYcst$AAnYcst, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0646AAnYcst extends SuspendLambda implements Function2 {
                final /* synthetic */ Q5YIo $$this$simpleChannelFlow;
                final /* synthetic */ kotlinx.coroutines.flow.HicDZW $flow;
                final /* synthetic */ AtomicInteger $incompleteFlows;
                final /* synthetic */ int $index;
                final /* synthetic */ VaiTyLF $unbatchedFlowCombiner;
                int label;

                /* JADX INFO: renamed from: androidx.paging.I1KGSb0S$GU39Hcg$AAnYcst$AAnYcst$MY3jR */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
                    public final /* synthetic */ VaiTyLF njNibPNp;
                    public final /* synthetic */ int vo5p9AUA;

                    /* JADX INFO: renamed from: androidx.paging.I1KGSb0S$GU39Hcg$AAnYcst$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: Obfuscated */
                    public static final class C0647MY3jR extends ContinuationImpl {
                        int label;
                        /* synthetic */ Object result;

                        public C0647MY3jR(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return MY3jR.this.emit(null, this);
                        }
                    }

                    public MY3jR(VaiTyLF vaiTyLF, int i10) {
                        this.njNibPNp = vaiTyLF;
                        this.vo5p9AUA = i10;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
                    
                        if (kotlinx.coroutines.DfHk7.eszJ2B0a(r0) == r1) goto L21;
                     */
                    @Override // kotlinx.coroutines.flow.JQAVH
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                        /*
                            r5 = this;
                            boolean r0 = r7 instanceof androidx.paging.I1KGSb0S.GU39Hcg.AAnYcst.C0646AAnYcst.MY3jR.C0647MY3jR
                            if (r0 == 0) goto L13
                            r0 = r7
                            androidx.paging.I1KGSb0S$GU39Hcg$AAnYcst$AAnYcst$MY3jR$MY3jR r0 = (androidx.paging.I1KGSb0S.GU39Hcg.AAnYcst.C0646AAnYcst.MY3jR.C0647MY3jR) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            androidx.paging.I1KGSb0S$GU39Hcg$AAnYcst$AAnYcst$MY3jR$MY3jR r0 = new androidx.paging.I1KGSb0S$GU39Hcg$AAnYcst$AAnYcst$MY3jR$MY3jR
                            r0.<init>(r7)
                        L18:
                            java.lang.Object r7 = r0.result
                            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                            int r2 = r0.label
                            r3 = 2
                            r4 = 1
                            if (r2 == 0) goto L38
                            if (r2 == r4) goto L34
                            if (r2 != r3) goto L2c
                            kotlin.ResultKt.throwOnFailure(r7)
                            goto L51
                        L2c:
                            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                            r6.<init>(r7)
                            throw r6
                        L34:
                            kotlin.ResultKt.throwOnFailure(r7)
                            goto L48
                        L38:
                            kotlin.ResultKt.throwOnFailure(r7)
                            androidx.paging.VaiTyLF r7 = r5.njNibPNp
                            int r2 = r5.vo5p9AUA
                            r0.label = r4
                            java.lang.Object r6 = r7.eszJ2B0a(r2, r6, r0)
                            if (r6 != r1) goto L48
                            goto L50
                        L48:
                            r0.label = r3
                            java.lang.Object r6 = kotlinx.coroutines.DfHk7.eszJ2B0a(r0)
                            if (r6 != r1) goto L51
                        L50:
                            return r1
                        L51:
                            kotlin.Unit r6 = kotlin.Unit.INSTANCE
                            return r6
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.I1KGSb0S.GU39Hcg.AAnYcst.C0646AAnYcst.MY3jR.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0646AAnYcst(kotlinx.coroutines.flow.HicDZW hicDZW, AtomicInteger atomicInteger, Q5YIo q5YIo, VaiTyLF vaiTyLF, int i10, Continuation continuation) {
                    super(2, continuation);
                    this.$flow = hicDZW;
                    this.$incompleteFlows = atomicInteger;
                    this.$unbatchedFlowCombiner = vaiTyLF;
                    this.$index = i10;
                    this.$$this$simpleChannelFlow = q5YIo;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0646AAnYcst(this.$flow, this.$incompleteFlows, this.$$this$simpleChannelFlow, this.$unbatchedFlowCombiner, this.$index, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    try {
                        if (i10 == 0) {
                            ResultKt.throwOnFailure(obj);
                            kotlinx.coroutines.flow.HicDZW hicDZW = this.$flow;
                            MY3jR mY3jR = new MY3jR(this.$unbatchedFlowCombiner, this.$index);
                            this.label = 1;
                            if (hicDZW.collect(mY3jR, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        if (this.$incompleteFlows.decrementAndGet() == 0) {
                            kotlinx.coroutines.channels.H8UuVVi.MY3jR.eszJ2B0a(this.$$this$simpleChannelFlow, null, 1, null);
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        if (this.$incompleteFlows.decrementAndGet() == 0) {
                            kotlinx.coroutines.channels.H8UuVVi.MY3jR.eszJ2B0a(this.$$this$simpleChannelFlow, null, 1, null);
                        }
                        throw th2;
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C0646AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR extends SuspendLambda implements Function4 {
                final /* synthetic */ Q5YIo $$this$simpleChannelFlow;
                final /* synthetic */ GMtmhHQ $sourceStates$inlined;
                /* synthetic */ Object L$0;
                /* synthetic */ Object L$1;
                /* synthetic */ Object L$2;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MY3jR(Q5YIo q5YIo, Continuation continuation, GMtmhHQ gMtmhHQ) {
                    super(4, continuation);
                    this.$sourceStates$inlined = gMtmhHQ;
                    this.$$this$simpleChannelFlow = q5YIo;
                }

                public final Object invoke(LksRT6 lksRT6, RNKsLmd rNKsLmd, HicDZW hicDZW, Continuation<? super Unit> continuation) {
                    MY3jR mY3jR = new MY3jR(this.$$this$simpleChannelFlow, continuation, this.$sourceStates$inlined);
                    mY3jR.L$0 = lksRT6;
                    mY3jR.L$1 = rNKsLmd;
                    mY3jR.L$2 = hicDZW;
                    return mY3jR.invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Object obj2 = this.L$0;
                        Object obj3 = this.L$1;
                        HicDZW hicDZW = (HicDZW) this.L$2;
                        Q5YIo q5YIo = this.$$this$simpleChannelFlow;
                        Object rfq3aa8 = (RNKsLmd) obj3;
                        LksRT6 lksRT6 = (LksRT6) obj2;
                        if (hicDZW == HicDZW.RECEIVER) {
                            rfq3aa8 = new RNKsLmd.RFQ3AA8(this.$sourceStates$inlined.zDWsfFRp(), lksRT6);
                        } else if (rfq3aa8 instanceof RNKsLmd.AAnYcst) {
                            RNKsLmd.AAnYcst aAnYcst = (RNKsLmd.AAnYcst) rfq3aa8;
                            this.$sourceStates$inlined.aXYSYCVY(aAnYcst.uTIfLNK0());
                            rfq3aa8 = RNKsLmd.AAnYcst.dUI84(aAnYcst, null, null, 0, 0, aAnYcst.uTIfLNK0(), lksRT6, 15, null);
                        } else if (rfq3aa8 instanceof RNKsLmd.MY3jR) {
                            this.$sourceStates$inlined.eLbhX59K(((RNKsLmd.MY3jR) rfq3aa8).ivfTYNl(), H8UuVVi.RFQ3AA8.aXYSYCVY.aXYSYCVY());
                        } else {
                            if (!(rfq3aa8 instanceof RNKsLmd.RFQ3AA8)) {
                                if (rfq3aa8 instanceof RNKsLmd.LNd998w) {
                                    throw new IllegalStateException("Paging generated an event to display a static list that\n originated from a paginated source. If you see this\n exception, it is most likely a bug in the library.\n Please file a bug so we can fix it at:\n https://issuetracker.google.com/issues/new?component=413106");
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                            RNKsLmd.RFQ3AA8 rfq3aa9 = (RNKsLmd.RFQ3AA8) rfq3aa8;
                            this.$sourceStates$inlined.aXYSYCVY(rfq3aa9.osx7Pl0E());
                            rfq3aa8 = new RNKsLmd.RFQ3AA8(rfq3aa9.osx7Pl0E(), lksRT6);
                        }
                        this.label = 1;
                        if (q5YIo.nyeBEo(rfq3aa8, this) == coroutine_suspended) {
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

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return invoke((LksRT6) obj, (RNKsLmd) obj2, (HicDZW) obj3, (Continuation<? super Unit>) obj4);
                }
            }

            /* JADX INFO: compiled from: Obfuscated */
            public static final class RFQ3AA8 extends Lambda implements Function0 {
                final /* synthetic */ kotlinx.coroutines.IMpOqqn $parentJob;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public RFQ3AA8(kotlinx.coroutines.IMpOqqn iMpOqqn) {
                    super(0);
                    this.$parentJob = iMpOqqn;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m298invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m298invoke() {
                    IDClkQ0.MY3jR.eszJ2B0a(this.$parentJob, null, 1, null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(kotlinx.coroutines.flow.HicDZW hicDZW, kotlinx.coroutines.flow.HicDZW hicDZW2, Continuation continuation, GMtmhHQ gMtmhHQ) {
                super(2, continuation);
                this.$this_combineWithoutBatching = hicDZW;
                this.$otherFlow = hicDZW2;
                this.$sourceStates$inlined = gMtmhHQ;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AAnYcst aAnYcst = new AAnYcst(this.$this_combineWithoutBatching, this.$otherFlow, continuation, this.$sourceStates$inlined);
                aAnYcst.L$0 = obj;
                return aAnYcst;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Q5YIo q5YIo, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(q5YIo, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i10 = 0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = this.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Q5YIo q5YIo = (Q5YIo) this.L$0;
                    AtomicInteger atomicInteger = new AtomicInteger(2);
                    VaiTyLF vaiTyLF = new VaiTyLF(new MY3jR(q5YIo, null, this.$sourceStates$inlined));
                    kotlinx.coroutines.IMpOqqn iMpOqqnAXYSYCVY = HUx1xD.aXYSYCVY(null, 1, null);
                    kotlinx.coroutines.flow.HicDZW[] hicDZWArr = {this.$this_combineWithoutBatching, this.$otherFlow};
                    int i12 = 0;
                    while (i10 < 2) {
                        Q5YIo q5YIo2 = q5YIo;
                        q5YIo = q5YIo2;
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(q5YIo, iMpOqqnAXYSYCVY, null, new C0646AAnYcst(hicDZWArr[i10], atomicInteger, q5YIo2, vaiTyLF, i12, null), 2, null);
                        i10++;
                        atomicInteger = atomicInteger;
                        i12++;
                        vaiTyLF = vaiTyLF;
                    }
                    RFQ3AA8 rfq3aa8 = new RFQ3AA8(iMpOqqnAXYSYCVY);
                    this.label = 1;
                    if (q5YIo.qLTwSRg(rfq3aa8, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ Q5YIo njNibPNp;

            public MY3jR(Q5YIo q5YIo) {
                this.njNibPNp = q5YIo;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(RNKsLmd rNKsLmd, Continuation continuation) {
                Object objNyeBEo = this.njNibPNp.nyeBEo(rNKsLmd, continuation);
                return objNyeBEo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objNyeBEo : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(VX4rr vX4rr, UjGBKKw ujGBKKw, GMtmhHQ gMtmhHQ, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$accessor = vX4rr;
            this.$this_injectRemoteEvents = ujGBKKw;
            this.$sourceStates = gMtmhHQ;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            GU39Hcg gU39Hcg = new GU39Hcg(this.$accessor, this.$this_injectRemoteEvents, this.$sourceStates, continuation);
            gU39Hcg.L$0 = obj;
            return gU39Hcg;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Q5YIo q5YIo, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(q5YIo, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Q5YIo q5YIo = (Q5YIo) this.L$0;
                kotlinx.coroutines.flow.HicDZW hicDZWEszJ2B0a = TPlO3.eszJ2B0a(new AAnYcst(this.$accessor.getState(), this.$this_injectRemoteEvents.n84TFkA9(), null, this.$sourceStates));
                MY3jR mY3jR = new MY3jR(q5YIo);
                this.label = 1;
                if (hicDZWEszJ2B0a.collect(mY3jR, this) == coroutine_suspended) {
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
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ ZQB7k $remoteMediator;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ I1KGSb0S this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function3 {
            final /* synthetic */ VX4rr $remoteMediatorAccessor;
            /* synthetic */ Object L$0;
            Object L$1;
            /* synthetic */ boolean Z$0;
            int label;
            final /* synthetic */ I1KGSb0S this$0;

            /* JADX INFO: compiled from: Obfuscated */
            public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function0 {
                public MY3jR(Object obj) {
                    super(0, obj, I1KGSb0S.class, SFContainerImpl.REFRESH_TAG, "refresh()V", 0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m299invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m299invoke() {
                    ((I1KGSb0S) this.receiver).q1ORKN();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(VX4rr vX4rr, I1KGSb0S i1KGSb0S, Continuation<? super AAnYcst> continuation) {
                super(3, continuation);
                this.$remoteMediatorAccessor = vX4rr;
                this.this$0 = i1KGSb0S;
            }

            public final Object invoke(MY3jR mY3jR, boolean z10, Continuation<? super MY3jR> continuation) {
                AAnYcst aAnYcst = new AAnYcst(this.$remoteMediatorAccessor, this.this$0, continuation);
                aAnYcst.L$0 = mY3jR;
                aAnYcst.Z$0 = z10;
                return aAnYcst.invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:36:0x007c  */
            /* JADX WARN: Code duplicated, block: B:37:0x0081  */
            /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
            /* JADX WARN: Code duplicated, block: B:52:0x00ae  */
            /* JADX WARN: Code duplicated, block: B:54:0x00b1  */
            /* JADX WARN: Code duplicated, block: B:58:0x00be  */
            /* JADX WARN: Code duplicated, block: B:60:0x00c1  */
            /* JADX WARN: Code duplicated, block: B:63:0x00c8  */
            /* JADX WARN: Code duplicated, block: B:65:0x00d0  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                MY3jR mY3jR;
                UjGBKKw ujGBKKwAXYSYCVY;
                VX4rr vX4rr;
                ECK8f eCK8f;
                ZTkvew3 zTkvew3ELbhX59K;
                UjGBKKw ujGBKKwAXYSYCVY2;
                ECK8f eCK8f2;
                List listELbhX59K;
                List list;
                ZTkvew3 zTkvew3ELbhX59K2;
                List listELbhX59K2;
                Integer numEszJ2B0a;
                ZTkvew3 zTkvew3;
                Object objZDWsfFRp;
                IMpOqqn iMpOqqnEszJ2B0a;
                IDClkQ0 iDClkQ0EszJ2B0a;
                UjGBKKw ujGBKKwAXYSYCVY3;
                Integer numEszJ2B0a2;
                ZTkvew3 zTkvew3ELbhX59K3;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    MY3jR mY3jR2 = (MY3jR) this.L$0;
                    if (this.Z$0 && (vX4rr = this.$remoteMediatorAccessor) != null) {
                        vX4rr.aXYSYCVY();
                    }
                    I1KGSb0S i1KGSb0S = this.this$0;
                    ECK8f eCK8fBsO5Vo = (mY3jR2 == null || (ujGBKKwAXYSYCVY = mY3jR2.aXYSYCVY()) == null) ? null : ujGBKKwAXYSYCVY.bsO5Vo();
                    this.L$0 = mY3jR2;
                    this.label = 1;
                    Object objOZ7qYn = i1KGSb0S.oZ7qYn(eCK8fBsO5Vo, this);
                    if (objOZ7qYn != coroutine_suspended) {
                        mY3jR = mY3jR2;
                        obj = objOZ7qYn;
                    }
                    return coroutine_suspended;
                }
                if (i10 == 1) {
                    mY3jR = (MY3jR) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    eCK8f2 = (ECK8f) this.L$1;
                    mY3jR = (MY3jR) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                zTkvew3ELbhX59K = (ZTkvew3) obj;
                eCK8f = eCK8f2;
                if (zTkvew3ELbhX59K != null) {
                    listELbhX59K = zTkvew3ELbhX59K.eLbhX59K();
                } else {
                    listELbhX59K = null;
                }
                list = listELbhX59K;
                if ((list != null || list.isEmpty()) && mY3jR != null && (zTkvew3ELbhX59K2 = mY3jR.eLbhX59K()) != null && (listELbhX59K2 = zTkvew3ELbhX59K2.eLbhX59K()) != null && (!listELbhX59K2.isEmpty())) {
                }
                if (zTkvew3ELbhX59K != null) {
                    numEszJ2B0a = zTkvew3ELbhX59K.eszJ2B0a();
                } else {
                    numEszJ2B0a = null;
                }
                if (numEszJ2B0a == null) {
                    if (mY3jR != null || (zTkvew3ELbhX59K3 = mY3jR.eLbhX59K()) == null) {
                        numEszJ2B0a2 = null;
                    } else {
                        numEszJ2B0a2 = zTkvew3ELbhX59K3.eszJ2B0a();
                    }
                    if (numEszJ2B0a2 != null) {
                        zTkvew3ELbhX59K = mY3jR.eLbhX59K();
                    }
                }
                zTkvew3 = zTkvew3ELbhX59K;
                if (zTkvew3 == null) {
                    objZDWsfFRp = this.this$0.aXYSYCVY;
                } else {
                    objZDWsfFRp = eCK8f.zDWsfFRp(zTkvew3);
                    iMpOqqnEszJ2B0a = PGzD6265.eszJ2B0a();
                    if (iMpOqqnEszJ2B0a != null && iMpOqqnEszJ2B0a.isLoggable(3)) {
                        iMpOqqnEszJ2B0a.eszJ2B0a(3, "Refresh key " + objZDWsfFRp + " returned from PagingSource " + eCK8f, null);
                    }
                }
                Object obj2 = objZDWsfFRp;
                if (mY3jR != null && (ujGBKKwAXYSYCVY3 = mY3jR.aXYSYCVY()) != null) {
                    ujGBKKwAXYSYCVY3.mTWLV();
                }
                if (mY3jR != null && (iDClkQ0EszJ2B0a = mY3jR.eszJ2B0a()) != null) {
                    IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0EszJ2B0a, null, 1, null);
                }
                return new MY3jR(new UjGBKKw(obj2, eCK8f, this.this$0.eLbhX59K, this.this$0.ivfTYNl.eszJ2B0a(), this.$remoteMediatorAccessor, zTkvew3, new MY3jR(this.this$0)), zTkvew3, HUx1xD.aXYSYCVY(null, 1, null));
                ECK8f eCK8f3 = (ECK8f) obj;
                if (mY3jR != null && (ujGBKKwAXYSYCVY2 = mY3jR.aXYSYCVY()) != null) {
                    this.L$0 = mY3jR;
                    this.L$1 = eCK8f3;
                    this.label = 2;
                    Object objJAM6dcNA = ujGBKKwAXYSYCVY2.jAM6dcNA(this);
                    if (objJAM6dcNA != coroutine_suspended) {
                        eCK8f2 = eCK8f3;
                        obj = objJAM6dcNA;
                        zTkvew3ELbhX59K = (ZTkvew3) obj;
                        eCK8f = eCK8f2;
                    }
                    return coroutine_suspended;
                }
                eCK8f = eCK8f3;
                zTkvew3ELbhX59K = null;
                if (zTkvew3ELbhX59K != null) {
                    listELbhX59K = zTkvew3ELbhX59K.eLbhX59K();
                } else {
                    listELbhX59K = null;
                }
                list = listELbhX59K;
                zTkvew3ELbhX59K = list != null ? mY3jR.eLbhX59K() : mY3jR.eLbhX59K();
                if (zTkvew3ELbhX59K != null) {
                    numEszJ2B0a = zTkvew3ELbhX59K.eszJ2B0a();
                } else {
                    numEszJ2B0a = null;
                }
                if (numEszJ2B0a == null) {
                    if (mY3jR != null) {
                        numEszJ2B0a2 = null;
                    } else {
                        numEszJ2B0a2 = null;
                    }
                    if (numEszJ2B0a2 != null) {
                        zTkvew3ELbhX59K = mY3jR.eLbhX59K();
                    }
                }
                zTkvew3 = zTkvew3ELbhX59K;
                if (zTkvew3 == null) {
                    objZDWsfFRp = this.this$0.aXYSYCVY;
                } else {
                    objZDWsfFRp = eCK8f.zDWsfFRp(zTkvew3);
                    iMpOqqnEszJ2B0a = PGzD6265.eszJ2B0a();
                    if (iMpOqqnEszJ2B0a != null) {
                        iMpOqqnEszJ2B0a.eszJ2B0a(3, "Refresh key " + objZDWsfFRp + " returned from PagingSource " + eCK8f, null);
                    }
                }
                Object obj3 = objZDWsfFRp;
                if (mY3jR != null) {
                    ujGBKKwAXYSYCVY3.mTWLV();
                }
                if (mY3jR != null) {
                    IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0EszJ2B0a, null, 1, null);
                }
                return new MY3jR(new UjGBKKw(obj3, eCK8f, this.this$0.eLbhX59K, this.this$0.ivfTYNl.eszJ2B0a(), this.$remoteMediatorAccessor, zTkvew3, new MY3jR(this.this$0)), zTkvew3, HUx1xD.aXYSYCVY(null, 1, null));
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((MY3jR) obj, ((Boolean) obj2).booleanValue(), (Continuation<? super MY3jR>) obj3);
            }
        }

        /* JADX INFO: renamed from: androidx.paging.I1KGSb0S$LNd998w$LNd998w, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C0648LNd998w implements kotlinx.coroutines.flow.JQAVH, FunctionAdapter {
            public final /* synthetic */ Q5YIo njNibPNp;

            public C0648LNd998w(Q5YIo q5YIo) {
                this.njNibPNp = q5YIo;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof kotlinx.coroutines.flow.JQAVH) && (obj instanceof FunctionAdapter)) {
                    return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                }
                return false;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(CWlPQz9u cWlPQz9u, Continuation continuation) {
                Object objNyeBEo = this.njNibPNp.nyeBEo(cWlPQz9u, continuation);
                return objNyeBEo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objNyeBEo : Unit.INSTANCE;
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function getFunctionDelegate() {
                return new FunctionReferenceImpl(2, this.njNibPNp, Q5YIo.class, ScanNPayPaymentsConstants.PAYMENT_TYPE_SEND, "send(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ VX4rr $remoteMediatorAccessor;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(VX4rr vX4rr, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$remoteMediatorAccessor = vX4rr;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.$remoteMediatorAccessor, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            /* JADX WARN: Code duplicated, block: B:20:0x0043  */
            /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
            
                if (r7 == r0) goto L23;
             */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
            
                if (r1.emit(r7, r6) == r0) goto L23;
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
                    r2 = 0
                    r3 = 2
                    r4 = 1
                    if (r1 == 0) goto L23
                    if (r1 == r4) goto L1b
                    if (r1 != r3) goto L13
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L53
                L13:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r0)
                    throw r7
                L1b:
                    java.lang.Object r1 = r6.L$0
                    kotlinx.coroutines.flow.JQAVH r1 = (kotlinx.coroutines.flow.JQAVH) r1
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L3a
                L23:
                    kotlin.ResultKt.throwOnFailure(r7)
                    java.lang.Object r7 = r6.L$0
                    r1 = r7
                    kotlinx.coroutines.flow.JQAVH r1 = (kotlinx.coroutines.flow.JQAVH) r1
                    androidx.paging.VX4rr r7 = r6.$remoteMediatorAccessor
                    if (r7 == 0) goto L3d
                    r6.L$0 = r1
                    r6.label = r4
                    java.lang.Object r7 = r7.eszJ2B0a(r6)
                    if (r7 != r0) goto L3a
                    goto L52
                L3a:
                    androidx.paging.ZQB7k$MY3jR r7 = (androidx.paging.ZQB7k.MY3jR) r7
                    goto L3e
                L3d:
                    r7 = r2
                L3e:
                    androidx.paging.ZQB7k$MY3jR r5 = androidx.paging.ZQB7k.MY3jR.LAUNCH_INITIAL_REFRESH
                    if (r7 != r5) goto L43
                    goto L44
                L43:
                    r4 = 0
                L44:
                    java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
                    r6.L$0 = r2
                    r6.label = r3
                    java.lang.Object r7 = r1.emit(r7, r6)
                    if (r7 != r0) goto L53
                L52:
                    return r0
                L53:
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.paging.I1KGSb0S.LNd998w.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd extends SuspendLambda implements Function3 {
            final /* synthetic */ VX4rr $remoteMediatorAccessor$inlined;
            private /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;
            final /* synthetic */ I1KGSb0S this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public N1vNRFSd(Continuation continuation, I1KGSb0S i1KGSb0S, VX4rr vX4rr) {
                super(3, continuation);
                this.this$0 = i1KGSb0S;
                this.$remoteMediatorAccessor$inlined = vX4rr;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((kotlinx.coroutines.flow.JQAVH) obj, (MY3jR) obj2, (Continuation<? super Unit>) obj3);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.JQAVH jqavh = (kotlinx.coroutines.flow.JQAVH) this.L$0;
                    MY3jR mY3jR = (MY3jR) this.L$1;
                    kotlinx.coroutines.flow.HicDZW hicDZWRrOpSI = kotlinx.coroutines.flow.Lx1jI.rrOpSI(this.this$0.zPJpxWz(mY3jR.aXYSYCVY(), mY3jR.eszJ2B0a(), this.$remoteMediatorAccessor$inlined), new RFQ3AA8(null));
                    I1KGSb0S i1KGSb0S = this.this$0;
                    CWlPQz9u cWlPQz9u = new CWlPQz9u(hicDZWRrOpSI, new RFQ3AA8(i1KGSb0S, i1KGSb0S.ivfTYNl), new AAnYcst(this.this$0, mY3jR.aXYSYCVY()), null, 8, null);
                    this.label = 1;
                    if (jqavh.emit(cWlPQz9u, this) == coroutine_suspended) {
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

            public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, MY3jR mY3jR, Continuation<? super Unit> continuation) {
                N1vNRFSd n1vNRFSd = new N1vNRFSd(continuation, this.this$0, this.$remoteMediatorAccessor$inlined);
                n1vNRFSd.L$0 = jqavh;
                n1vNRFSd.L$1 = mY3jR;
                return n1vNRFSd.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;

            public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(continuation);
                rfq3aa8.L$0 = obj;
                return rfq3aa8;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(RNKsLmd rNKsLmd, Continuation<? super Unit> continuation) {
                return ((RFQ3AA8) create(rNKsLmd, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                RNKsLmd rNKsLmd = (RNKsLmd) this.L$0;
                IMpOqqn iMpOqqnEszJ2B0a = PGzD6265.eszJ2B0a();
                if (iMpOqqnEszJ2B0a != null && iMpOqqnEszJ2B0a.isLoggable(2)) {
                    iMpOqqnEszJ2B0a.eszJ2B0a(2, "Sent " + rNKsLmd, null);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(ZQB7k zQB7k, I1KGSb0S i1KGSb0S, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$remoteMediator = zQB7k;
            this.this$0 = i1KGSb0S;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            LNd998w lNd998w = new LNd998w(this.$remoteMediator, this.this$0, continuation);
            lNd998w.L$0 = obj;
            return lNd998w;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Q5YIo q5YIo, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(q5YIo, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Q5YIo q5YIo = (Q5YIo) this.L$0;
                ZQB7k zQB7k = this.$remoteMediator;
                VX4rr vX4rrEszJ2B0a = zQB7k != null ? ZnYtB8l.eszJ2B0a(q5YIo, zQB7k) : null;
                kotlinx.coroutines.flow.HicDZW hicDZWZDWsfFRp = Gyx10a.zDWsfFRp(kotlinx.coroutines.flow.Lx1jI.eImdmIyv(Gyx10a.eLbhX59K(kotlinx.coroutines.flow.Lx1jI.hOK23P5(this.this$0.zDWsfFRp.eszJ2B0a(), new MY3jR(vX4rrEszJ2B0a, null)), null, new AAnYcst(vX4rrEszJ2B0a, this.this$0, null))), new N1vNRFSd(null, this.this$0, vX4rrEszJ2B0a));
                C0648LNd998w c0648LNd998w = new C0648LNd998w(q5YIo);
                this.label = 1;
                if (hicDZWZDWsfFRp.collect(c0648LNd998w, this) == coroutine_suspended) {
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
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final ZTkvew3 aXYSYCVY;
        public final IDClkQ0 eLbhX59K;
        public final UjGBKKw eszJ2B0a;

        public MY3jR(UjGBKKw snapshot, ZTkvew3 zTkvew3, IDClkQ0 job) {
            Intrinsics.checkNotNullParameter(snapshot, "snapshot");
            Intrinsics.checkNotNullParameter(job, "job");
            this.eszJ2B0a = snapshot;
            this.aXYSYCVY = zTkvew3;
            this.eLbhX59K = job;
        }

        public final UjGBKKw aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final ZTkvew3 eLbhX59K() {
            return this.aXYSYCVY;
        }

        public final IDClkQ0 eszJ2B0a() {
            return this.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return I1KGSb0S.this.oZ7qYn(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 implements PNhZ1c {
        public final /* synthetic */ I1KGSb0S aXYSYCVY;
        public final Lx1jI eszJ2B0a;

        public RFQ3AA8(I1KGSb0S i1KGSb0S, Lx1jI retryEventBus) {
            Intrinsics.checkNotNullParameter(retryEventBus, "retryEventBus");
            this.aXYSYCVY = i1KGSb0S;
            this.eszJ2B0a = retryEventBus;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class W7Cnq5 extends FunctionReferenceImpl implements Function0 {
        public W7Cnq5(Object obj) {
            super(0, obj, I1KGSb0S.class, "invalidate", "invalidate()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m300invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m300invoke() {
            ((I1KGSb0S) this.receiver).qLLw0g();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class XbU7b extends FunctionReferenceImpl implements Function0 {
        public XbU7b(Object obj) {
            super(0, obj, I1KGSb0S.class, "invalidate", "invalidate()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m301invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m301invoke() {
            ((I1KGSb0S) this.receiver).qLLw0g();
        }
    }

    public I1KGSb0S(Function1 pagingSourceFactory, Object obj, YcaGN config, ZQB7k zQB7k) {
        Intrinsics.checkNotNullParameter(pagingSourceFactory, "pagingSourceFactory");
        Intrinsics.checkNotNullParameter(config, "config");
        this.eszJ2B0a = pagingSourceFactory;
        this.aXYSYCVY = obj;
        this.eLbhX59K = config;
        this.zDWsfFRp = new Lx1jI(null, 1, null);
        this.ivfTYNl = new Lx1jI(null, 1, null);
        this.osx7Pl0E = TPlO3.eszJ2B0a(new LNd998w(zQB7k, this, null));
    }

    public final void q1ORKN() {
        this.zDWsfFRp.aXYSYCVY(Boolean.TRUE);
    }

    public final void qLLw0g() {
        this.zDWsfFRp.aXYSYCVY(Boolean.FALSE);
    }

    public final kotlinx.coroutines.flow.HicDZW rjljd6i() {
        return this.osx7Pl0E;
    }

    public final kotlinx.coroutines.flow.HicDZW zPJpxWz(UjGBKKw ujGBKKw, IDClkQ0 iDClkQ0, VX4rr vX4rr) {
        return vX4rr == null ? ujGBKKw.n84TFkA9() : androidx.paging.W7Cnq5.eszJ2B0a(iDClkQ0, new GU39Hcg(vX4rr, ujGBKKw, new GMtmhHQ(), null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object oZ7qYn(ECK8f eCK8f, Continuation continuation) {
        N1vNRFSd n1vNRFSd;
        I1KGSb0S i1KGSb0S;
        if (continuation instanceof N1vNRFSd) {
            n1vNRFSd = (N1vNRFSd) continuation;
            int i10 = n1vNRFSd.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n1vNRFSd.label = i10 - Integer.MIN_VALUE;
            } else {
                n1vNRFSd = new N1vNRFSd(continuation);
            }
        } else {
            n1vNRFSd = new N1vNRFSd(continuation);
        }
        Object objInvoke = n1vNRFSd.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            Function1 function1 = this.eszJ2B0a;
            n1vNRFSd.L$0 = this;
            n1vNRFSd.L$1 = eCK8f;
            n1vNRFSd.label = 1;
            objInvoke = function1.invoke(n1vNRFSd);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            i1KGSb0S = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException(fhlIYZ.wYdRwJEDfJs);
            }
            eCK8f = (ECK8f) n1vNRFSd.L$1;
            i1KGSb0S = (I1KGSb0S) n1vNRFSd.L$0;
            ResultKt.throwOnFailure(objInvoke);
        }
        ECK8f eCK8f2 = (ECK8f) objInvoke;
        if (eCK8f2 == eCK8f) {
            throw new IllegalStateException("An instance of PagingSource was re-used when Pager expected to create a new\ninstance. Ensure that the pagingSourceFactory passed to Pager always returns a\nnew instance of PagingSource.");
        }
        eCK8f2.dUI84(new XbU7b(i1KGSb0S));
        if (eCK8f != null) {
            eCK8f.oZ7qYn(new W7Cnq5(i1KGSb0S));
        }
        if (eCK8f != null) {
            eCK8f.ivfTYNl();
        }
        IMpOqqn iMpOqqnEszJ2B0a = PGzD6265.eszJ2B0a();
        if (iMpOqqnEszJ2B0a != null && iMpOqqnEszJ2B0a.isLoggable(3)) {
            iMpOqqnEszJ2B0a.eszJ2B0a(3, "Generated new PagingSource " + eCK8f2, null);
        }
        return eCK8f2;
    }
}
