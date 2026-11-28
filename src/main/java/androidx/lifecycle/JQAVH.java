package androidx.lifecycle;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class JQAVH {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ VI3TfJlk $lifecycle;
        final /* synthetic */ VI3TfJlk.AAnYcst $minActiveState;
        final /* synthetic */ kotlinx.coroutines.flow.HicDZW $this_flowWithLifecycle;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.lifecycle.JQAVH$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0604MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ kotlinx.coroutines.channels.JmXmcSi $$this$callbackFlow;
            final /* synthetic */ kotlinx.coroutines.flow.HicDZW $this_flowWithLifecycle;
            int label;

            /* JADX INFO: renamed from: androidx.lifecycle.JQAVH$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0605MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ kotlinx.coroutines.channels.JmXmcSi njNibPNp;

                public C0605MY3jR(kotlinx.coroutines.channels.JmXmcSi jmXmcSi) {
                    this.njNibPNp = jmXmcSi;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                public final Object emit(Object obj, Continuation continuation) {
                    Object objNyeBEo = this.njNibPNp.nyeBEo(obj, continuation);
                    return objNyeBEo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objNyeBEo : Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0604MY3jR(kotlinx.coroutines.flow.HicDZW hicDZW, kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Continuation<? super C0604MY3jR> continuation) {
                super(2, continuation);
                this.$this_flowWithLifecycle = hicDZW;
                this.$$this$callbackFlow = jmXmcSi;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0604MY3jR(this.$this_flowWithLifecycle, this.$$this$callbackFlow, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.HicDZW hicDZW = this.$this_flowWithLifecycle;
                    C0605MY3jR c0605MY3jR = new C0605MY3jR(this.$$this$callbackFlow);
                    this.label = 1;
                    if (hicDZW.collect(c0605MY3jR, this) == coroutine_suspended) {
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
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C0604MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(VI3TfJlk vI3TfJlk, VI3TfJlk.AAnYcst aAnYcst, kotlinx.coroutines.flow.HicDZW hicDZW, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$lifecycle = vI3TfJlk;
            this.$minActiveState = aAnYcst;
            this.$this_flowWithLifecycle = hicDZW;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$lifecycle, this.$minActiveState, this.$this_flowWithLifecycle, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.channels.JmXmcSi jmXmcSi;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.channels.JmXmcSi jmXmcSi2 = (kotlinx.coroutines.channels.JmXmcSi) this.L$0;
                VI3TfJlk vI3TfJlk = this.$lifecycle;
                VI3TfJlk.AAnYcst aAnYcst = this.$minActiveState;
                C0604MY3jR c0604MY3jR = new C0604MY3jR(this.$this_flowWithLifecycle, jmXmcSi2, null);
                this.L$0 = jmXmcSi2;
                this.label = 1;
                if (YcaGN.eszJ2B0a(vI3TfJlk, aAnYcst, c0604MY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                jmXmcSi = jmXmcSi2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jmXmcSi = (kotlinx.coroutines.channels.JmXmcSi) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            kotlinx.coroutines.channels.H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi, null, 1, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static /* synthetic */ kotlinx.coroutines.flow.HicDZW aXYSYCVY(kotlinx.coroutines.flow.HicDZW hicDZW, VI3TfJlk vI3TfJlk, VI3TfJlk.AAnYcst aAnYcst, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aAnYcst = VI3TfJlk.AAnYcst.STARTED;
        }
        return eszJ2B0a(hicDZW, vI3TfJlk, aAnYcst);
    }

    public static final kotlinx.coroutines.flow.HicDZW eszJ2B0a(kotlinx.coroutines.flow.HicDZW hicDZW, VI3TfJlk lifecycle, VI3TfJlk.AAnYcst minActiveState) {
        Intrinsics.checkNotNullParameter(hicDZW, "<this>");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(minActiveState, "minActiveState");
        return kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new MY3jR(lifecycle, minActiveState, hicDZW, null));
    }
}
