package androidx.compose.material3.internal;

import androidx.compose.animation.core.PNhZ1c;
import androidx.compose.runtime.SvaBAkIt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CWlPQz9u;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.oZ7qYn(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function4 {
        final /* synthetic */ LNd998w $this_animateTo;
        final /* synthetic */ float $velocity;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        int label;

        /* JADX INFO: renamed from: androidx.compose.material3.internal.RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0480MY3jR extends Lambda implements Function2 {
            final /* synthetic */ androidx.compose.material3.internal.AAnYcst $$this$anchoredDrag;
            final /* synthetic */ Ref.FloatRef $prev;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0480MY3jR(androidx.compose.material3.internal.AAnYcst aAnYcst, Ref.FloatRef floatRef) {
                super(2);
                this.$$this$anchoredDrag = aAnYcst;
                this.$prev = floatRef;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f10, float f11) {
                this.$$this$anchoredDrag.eszJ2B0a(f10, f11);
                this.$prev.element = f10;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(LNd998w lNd998w, float f10, Continuation<? super MY3jR> continuation) {
            super(4, continuation);
            this.$this_animateTo = lNd998w;
            this.$velocity = f10;
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(androidx.compose.material3.internal.AAnYcst aAnYcst, GU39Hcg gU39Hcg, Object obj, Continuation<? super Unit> continuation) {
            MY3jR mY3jR = new MY3jR(this.$this_animateTo, this.$velocity, continuation);
            mY3jR.L$0 = aAnYcst;
            mY3jR.L$1 = gU39Hcg;
            mY3jR.L$2 = obj;
            return mY3jR.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.material3.internal.AAnYcst aAnYcst = (androidx.compose.material3.internal.AAnYcst) this.L$0;
                float fIvfTYNl = ((GU39Hcg) this.L$1).ivfTYNl(this.L$2);
                if (!Float.isNaN(fIvfTYNl)) {
                    Ref.FloatRef floatRef = new Ref.FloatRef();
                    float fSMxPLer = Float.isNaN(this.$this_animateTo.sMxPLer()) ? 0.0f : this.$this_animateTo.sMxPLer();
                    floatRef.element = fSMxPLer;
                    float f10 = this.$velocity;
                    androidx.compose.animation.core.HicDZW hicDZWMTWLV = this.$this_animateTo.mTWLV();
                    C0480MY3jR c0480MY3jR = new C0480MY3jR(aAnYcst, floatRef);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 1;
                    if (PNhZ1c.aXYSYCVY(fSMxPLer, fIvfTYNl, f10, hicDZWMTWLV, c0480MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    /* JADX INFO: renamed from: androidx.compose.material3.internal.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0481RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<Object, Continuation<? super Unit>, Object> $block;
        final /* synthetic */ Function0<Object> $inputs;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.material3.internal.RFQ3AA8$RFQ3AA8$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ Function2 gmzPK;
            public final /* synthetic */ Ref.ObjectRef njNibPNp;
            public final /* synthetic */ QLaNltKD vo5p9AUA;

            /* JADX INFO: renamed from: androidx.compose.material3.internal.RFQ3AA8$RFQ3AA8$MY3jR$AAnYcst */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst extends ContinuationImpl {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                /* synthetic */ Object result;

                public AAnYcst(Continuation<? super AAnYcst> continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            /* JADX INFO: renamed from: androidx.compose.material3.internal.RFQ3AA8$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0482MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ QLaNltKD $$this$coroutineScope;
                final /* synthetic */ Function2<Object, Continuation<? super Unit>, Object> $block;
                final /* synthetic */ Object $latestInputs;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0482MY3jR(Function2<Object, ? super Continuation<? super Unit>, ? extends Object> function2, Object obj, QLaNltKD qLaNltKD, Continuation<? super C0482MY3jR> continuation) {
                    super(2, continuation);
                    this.$block = function2;
                    this.$latestInputs = obj;
                    this.$$this$coroutineScope = qLaNltKD;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0482MY3jR(this.$block, this.$latestInputs, this.$$this$coroutineScope, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Function2<Object, Continuation<? super Unit>, Object> function2 = this.$block;
                        Object obj2 = this.$latestInputs;
                        this.label = 1;
                        if (function2.invoke(obj2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    YcaGN.zDWsfFRp(this.$$this$coroutineScope, new androidx.compose.material3.internal.MY3jR());
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C0482MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            public MY3jR(Ref.ObjectRef objectRef, QLaNltKD qLaNltKD, Function2 function2) {
                this.njNibPNp = objectRef;
                this.vo5p9AUA = qLaNltKD;
                this.gmzPK = function2;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Type inference failed for: r8v2, types: [T, kotlinx.coroutines.IDClkQ0] */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                AAnYcst aAnYcst;
                MY3jR mY3jR;
                if (continuation instanceof AAnYcst) {
                    aAnYcst = (AAnYcst) continuation;
                    int i10 = aAnYcst.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        aAnYcst.label = i10 - Integer.MIN_VALUE;
                    } else {
                        aAnYcst = new AAnYcst(continuation);
                    }
                } else {
                    aAnYcst = new AAnYcst(continuation);
                }
                Object obj2 = aAnYcst.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = aAnYcst.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    IDClkQ0 iDClkQ0 = (IDClkQ0) this.njNibPNp.element;
                    if (iDClkQ0 != null) {
                        iDClkQ0.dUI84(new androidx.compose.material3.internal.MY3jR());
                        aAnYcst.L$0 = this;
                        aAnYcst.L$1 = obj;
                        aAnYcst.L$2 = iDClkQ0;
                        aAnYcst.label = 1;
                        if (iDClkQ0.rrOpSI(aAnYcst) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    mY3jR = this;
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = aAnYcst.L$1;
                    mY3jR = (MY3jR) aAnYcst.L$0;
                    ResultKt.throwOnFailure(obj2);
                }
                Ref.ObjectRef objectRef = mY3jR.njNibPNp;
                QLaNltKD qLaNltKD = mY3jR.vo5p9AUA;
                objectRef.element = kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, CWlPQz9u.UNDISPATCHED, new C0482MY3jR(mY3jR.gmzPK, obj, qLaNltKD, null), 1, null);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0481RFQ3AA8(Function0<Object> function0, Function2<Object, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0481RFQ3AA8> continuation) {
            super(2, continuation);
            this.$inputs = function0;
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0481RFQ3AA8 c0481rfq3aa8 = new C0481RFQ3AA8(this.$inputs, this.$block, continuation);
            c0481rfq3aa8.L$0 = obj;
            return c0481rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                kotlinx.coroutines.flow.HicDZW hicDZWRtsRj = SvaBAkIt.rtsRj(this.$inputs);
                MY3jR mY3jR = new MY3jR(objectRef, qLaNltKD, this.$block);
                this.label = 1;
                if (hicDZWRtsRj.collect(mY3jR, this) == coroutine_suspended) {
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
            return ((C0481RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final U080F dUI84() {
        return new U080F(MapsKt.emptyMap());
    }

    public static final GU39Hcg eszJ2B0a(Function1 function1) {
        HicDZW hicDZW = new HicDZW();
        function1.invoke(hicDZW);
        return new U080F(hicDZW.aXYSYCVY());
    }

    public static /* synthetic */ Object ivfTYNl(LNd998w lNd998w, Object obj, float f10, Continuation continuation, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            f10 = lNd998w.bsO5Vo();
        }
        return zDWsfFRp(lNd998w, obj, f10, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object oZ7qYn(Function0 function0, Function2 function2, Continuation continuation) {
        AAnYcst aAnYcst;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object obj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                C0481RFQ3AA8 c0481rfq3aa8 = new C0481RFQ3AA8(function0, function2, null);
                aAnYcst.label = 1;
                if (YcaGN.dUI84(c0481rfq3aa8, aAnYcst) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (androidx.compose.material3.internal.MY3jR unused) {
        }
        return Unit.INSTANCE;
    }

    public static final androidx.compose.ui.JQAVH osx7Pl0E(androidx.compose.ui.JQAVH jqavh, LNd998w lNd998w, androidx.compose.foundation.gestures.AliKj1I aliKj1I, Function2 function2) {
        return jqavh.ivfTYNl(new DraggableAnchorsElement(lNd998w, function2, aliKj1I));
    }

    public static final Object zDWsfFRp(LNd998w lNd998w, Object obj, float f10, Continuation continuation) throws Throwable {
        Object objQLLw0g = LNd998w.qLLw0g(lNd998w, obj, null, new MY3jR(lNd998w, f10, null), continuation, 2, null);
        return objQLLw0g == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objQLLw0g : Unit.INSTANCE;
    }
}
