package androidx.lifecycle.compose;

import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.IGmZk;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.runtime.SvaBAkIt;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import androidx.lifecycle.YcaGN;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {

    /* JADX INFO: renamed from: androidx.lifecycle.compose.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0613MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ CoroutineContext $context;
        final /* synthetic */ VI3TfJlk $lifecycle;
        final /* synthetic */ VI3TfJlk.AAnYcst $minActiveState;
        final /* synthetic */ HicDZW $this_collectAsStateWithLifecycle;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.lifecycle.compose.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0614MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ IGmZk $$this$produceState;
            final /* synthetic */ CoroutineContext $context;
            final /* synthetic */ HicDZW $this_collectAsStateWithLifecycle;
            int label;

            /* JADX INFO: renamed from: androidx.lifecycle.compose.MY3jR$MY3jR$MY3jR$AAnYcst */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst extends SuspendLambda implements Function2 {
                final /* synthetic */ IGmZk $$this$produceState;
                final /* synthetic */ HicDZW $this_collectAsStateWithLifecycle;
                int label;

                /* JADX INFO: renamed from: androidx.lifecycle.compose.MY3jR$MY3jR$MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C0615MY3jR implements JQAVH {
                    public final /* synthetic */ IGmZk njNibPNp;

                    public C0615MY3jR(IGmZk iGmZk) {
                        this.njNibPNp = iGmZk;
                    }

                    @Override // kotlinx.coroutines.flow.JQAVH
                    public final Object emit(Object obj, Continuation continuation) {
                        this.njNibPNp.setValue(obj);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AAnYcst(HicDZW hicDZW, IGmZk iGmZk, Continuation<? super AAnYcst> continuation) {
                    super(2, continuation);
                    this.$this_collectAsStateWithLifecycle = hicDZW;
                    this.$$this$produceState = iGmZk;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AAnYcst(this.$this_collectAsStateWithLifecycle, this.$$this$produceState, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        HicDZW hicDZW = this.$this_collectAsStateWithLifecycle;
                        C0615MY3jR c0615MY3jR = new C0615MY3jR(this.$$this$produceState);
                        this.label = 1;
                        if (hicDZW.collect(c0615MY3jR, this) == coroutine_suspended) {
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
                    return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: androidx.lifecycle.compose.MY3jR$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0616MY3jR implements JQAVH {
                public final /* synthetic */ IGmZk njNibPNp;

                public C0616MY3jR(IGmZk iGmZk) {
                    this.njNibPNp = iGmZk;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                public final Object emit(Object obj, Continuation continuation) {
                    this.njNibPNp.setValue(obj);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0614MY3jR(CoroutineContext coroutineContext, HicDZW hicDZW, IGmZk iGmZk, Continuation<? super C0614MY3jR> continuation) {
                super(2, continuation);
                this.$context = coroutineContext;
                this.$this_collectAsStateWithLifecycle = hicDZW;
                this.$$this$produceState = iGmZk;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0614MY3jR(this.$context, this.$this_collectAsStateWithLifecycle, this.$$this$produceState, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
            
                if (r7.collect(r1, r6) == r0) goto L17;
             */
            /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
            
                if (kotlinx.coroutines.HicDZW.dUI84(r7, r1, r6) == r0) goto L17;
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
            
                return r0;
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
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1b
                    if (r1 == r3) goto L17
                    if (r1 != r2) goto Lf
                    goto L17
                Lf:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r0)
                    throw r7
                L17:
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L4f
                L1b:
                    kotlin.ResultKt.throwOnFailure(r7)
                    kotlin.coroutines.CoroutineContext r7 = r6.$context
                    kotlin.coroutines.EmptyCoroutineContext r1 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
                    boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r1)
                    if (r7 == 0) goto L3a
                    kotlinx.coroutines.flow.HicDZW r7 = r6.$this_collectAsStateWithLifecycle
                    androidx.lifecycle.compose.MY3jR$MY3jR$MY3jR$MY3jR r1 = new androidx.lifecycle.compose.MY3jR$MY3jR$MY3jR$MY3jR
                    androidx.compose.runtime.IGmZk r2 = r6.$$this$produceState
                    r1.<init>(r2)
                    r6.label = r3
                    java.lang.Object r7 = r7.collect(r1, r6)
                    if (r7 != r0) goto L4f
                    goto L4e
                L3a:
                    kotlin.coroutines.CoroutineContext r7 = r6.$context
                    androidx.lifecycle.compose.MY3jR$MY3jR$MY3jR$AAnYcst r1 = new androidx.lifecycle.compose.MY3jR$MY3jR$MY3jR$AAnYcst
                    kotlinx.coroutines.flow.HicDZW r3 = r6.$this_collectAsStateWithLifecycle
                    androidx.compose.runtime.IGmZk r4 = r6.$$this$produceState
                    r5 = 0
                    r1.<init>(r3, r4, r5)
                    r6.label = r2
                    java.lang.Object r7 = kotlinx.coroutines.HicDZW.dUI84(r7, r1, r6)
                    if (r7 != r0) goto L4f
                L4e:
                    return r0
                L4f:
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.compose.MY3jR.C0613MY3jR.C0614MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C0614MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0613MY3jR(VI3TfJlk vI3TfJlk, VI3TfJlk.AAnYcst aAnYcst, CoroutineContext coroutineContext, HicDZW hicDZW, Continuation<? super C0613MY3jR> continuation) {
            super(2, continuation);
            this.$lifecycle = vI3TfJlk;
            this.$minActiveState = aAnYcst;
            this.$context = coroutineContext;
            this.$this_collectAsStateWithLifecycle = hicDZW;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0613MY3jR c0613MY3jR = new C0613MY3jR(this.$lifecycle, this.$minActiveState, this.$context, this.$this_collectAsStateWithLifecycle, continuation);
            c0613MY3jR.L$0 = obj;
            return c0613MY3jR;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(IGmZk iGmZk, Continuation<? super Unit> continuation) {
            return ((C0613MY3jR) create(iGmZk, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                IGmZk iGmZk = (IGmZk) this.L$0;
                VI3TfJlk vI3TfJlk = this.$lifecycle;
                VI3TfJlk.AAnYcst aAnYcst = this.$minActiveState;
                C0614MY3jR c0614MY3jR = new C0614MY3jR(this.$context, this.$this_collectAsStateWithLifecycle, iGmZk, null);
                this.label = 1;
                if (YcaGN.eszJ2B0a(vI3TfJlk, aAnYcst, c0614MY3jR, this) == coroutine_suspended) {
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

    public static final QwG7ExJ aXYSYCVY(HicDZW hicDZW, Object obj, RkdvoZ rkdvoZ, VI3TfJlk.AAnYcst aAnYcst, CoroutineContext coroutineContext, SFMiYa sFMiYa, int i10, int i11) {
        if ((i11 & 2) != 0) {
            rkdvoZ = (RkdvoZ) sFMiYa.gA0EO(RFQ3AA8.eLbhX59K());
        }
        if ((i11 & 4) != 0) {
            aAnYcst = VI3TfJlk.AAnYcst.STARTED;
        }
        VI3TfJlk.AAnYcst aAnYcst2 = aAnYcst;
        if ((i11 & 8) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-1485997211, i10, -1, "androidx.lifecycle.compose.collectAsStateWithLifecycle (FlowExt.kt:138)");
        }
        QwG7ExJ qwG7ExJEszJ2B0a = eszJ2B0a(hicDZW, obj, rkdvoZ.getLifecycle(), aAnYcst2, coroutineContext2, sFMiYa, (i10 & 14) | (((i10 >> 3) & 8) << 3) | (i10 & 112) | (i10 & 7168) | (57344 & i10), 0);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return qwG7ExJEszJ2B0a;
    }

    public static final QwG7ExJ eLbhX59K(CWlPQz9u cWlPQz9u, RkdvoZ rkdvoZ, VI3TfJlk.AAnYcst aAnYcst, CoroutineContext coroutineContext, SFMiYa sFMiYa, int i10, int i11) {
        if ((i11 & 1) != 0) {
            rkdvoZ = (RkdvoZ) sFMiYa.gA0EO(RFQ3AA8.eLbhX59K());
        }
        if ((i11 & 2) != 0) {
            aAnYcst = VI3TfJlk.AAnYcst.STARTED;
        }
        VI3TfJlk.AAnYcst aAnYcst2 = aAnYcst;
        if ((i11 & 4) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(743249048, i10, -1, "androidx.lifecycle.compose.collectAsStateWithLifecycle (FlowExt.kt:62)");
        }
        int i12 = i10 << 3;
        QwG7ExJ qwG7ExJEszJ2B0a = eszJ2B0a(cWlPQz9u, cWlPQz9u.getValue(), rkdvoZ.getLifecycle(), aAnYcst2, coroutineContext2, sFMiYa, (i10 & 14) | (i12 & 7168) | (i12 & 57344), 0);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return qwG7ExJEszJ2B0a;
    }

    public static final QwG7ExJ eszJ2B0a(HicDZW hicDZW, Object obj, VI3TfJlk vI3TfJlk, VI3TfJlk.AAnYcst aAnYcst, CoroutineContext coroutineContext, SFMiYa sFMiYa, int i10, int i11) {
        if ((i11 & 4) != 0) {
            aAnYcst = VI3TfJlk.AAnYcst.STARTED;
        }
        VI3TfJlk.AAnYcst aAnYcst2 = aAnYcst;
        if ((i11 & 8) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        CoroutineContext coroutineContext2 = coroutineContext;
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(1977777920, i10, -1, "androidx.lifecycle.compose.collectAsStateWithLifecycle (FlowExt.kt:174)");
        }
        Object[] objArr = {hicDZW, vI3TfJlk, aAnYcst2, coroutineContext2};
        boolean zANB31q = sFMiYa.aNB31q(vI3TfJlk) | ((((i10 & 7168) ^ 3072) > 2048 && sFMiYa.n84TFkA9(aAnYcst2.ordinal())) || (i10 & 3072) == 2048) | sFMiYa.aNB31q(coroutineContext2) | sFMiYa.aNB31q(hicDZW);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
            C0613MY3jR c0613MY3jR = new C0613MY3jR(vI3TfJlk, aAnYcst2, coroutineContext2, hicDZW, null);
            sFMiYa.z3luKc(c0613MY3jR);
            objSgXstV = c0613MY3jR;
        }
        QwG7ExJ qwG7ExJMTWLV = SvaBAkIt.mTWLV(obj, objArr, (Function2) objSgXstV, sFMiYa, (i10 >> 3) & 14);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return qwG7ExJMTWLV;
    }
}
