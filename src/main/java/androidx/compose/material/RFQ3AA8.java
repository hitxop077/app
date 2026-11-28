package androidx.compose.material;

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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function4 {
        final /* synthetic */ androidx.compose.material.LNd998w $this_animateTo;
        final /* synthetic */ float $velocity;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function2 {
            final /* synthetic */ androidx.compose.material.AAnYcst $$this$anchoredDrag;
            final /* synthetic */ Ref.FloatRef $prev;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(androidx.compose.material.AAnYcst aAnYcst, Ref.FloatRef floatRef) {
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
        public AAnYcst(androidx.compose.material.LNd998w lNd998w, float f10, Continuation<? super AAnYcst> continuation) {
            super(4, continuation);
            this.$this_animateTo = lNd998w;
            this.$velocity = f10;
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(androidx.compose.material.AAnYcst aAnYcst, RkdvoZ rkdvoZ, Object obj, Continuation<? super Unit> continuation) {
            AAnYcst aAnYcst2 = new AAnYcst(this.$this_animateTo, this.$velocity, continuation);
            aAnYcst2.L$0 = aAnYcst;
            aAnYcst2.L$1 = rkdvoZ;
            aAnYcst2.L$2 = obj;
            return aAnYcst2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.material.AAnYcst aAnYcst = (androidx.compose.material.AAnYcst) this.L$0;
                float fIvfTYNl = ((RkdvoZ) this.L$1).ivfTYNl(this.L$2);
                if (!Float.isNaN(fIvfTYNl)) {
                    Ref.FloatRef floatRef = new Ref.FloatRef();
                    float fBsO5Vo = Float.isNaN(this.$this_animateTo.bsO5Vo()) ? 0.0f : this.$this_animateTo.bsO5Vo();
                    floatRef.element = fBsO5Vo;
                    float f10 = this.$velocity;
                    androidx.compose.animation.core.HicDZW hicDZWYxejkub = this.$this_animateTo.yxejkub();
                    MY3jR mY3jR = new MY3jR(aAnYcst, floatRef);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 1;
                    if (androidx.compose.animation.core.PNhZ1c.aXYSYCVY(fBsO5Vo, fIvfTYNl, f10, hicDZWYxejkub, mY3jR, this) == coroutine_suspended) {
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<Object, Continuation<? super Unit>, Object> $block;
        final /* synthetic */ Function0<Object> $inputs;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ Function2 gmzPK;
            public final /* synthetic */ Ref.ObjectRef njNibPNp;
            public final /* synthetic */ kotlinx.coroutines.QLaNltKD vo5p9AUA;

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

            /* JADX INFO: renamed from: androidx.compose.material.RFQ3AA8$LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0449MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ kotlinx.coroutines.QLaNltKD $$this$coroutineScope;
                final /* synthetic */ Function2<Object, Continuation<? super Unit>, Object> $block;
                final /* synthetic */ Object $latestInputs;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0449MY3jR(Function2<Object, ? super Continuation<? super Unit>, ? extends Object> function2, Object obj, kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super C0449MY3jR> continuation) {
                    super(2, continuation);
                    this.$block = function2;
                    this.$latestInputs = obj;
                    this.$$this$coroutineScope = qLaNltKD;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0449MY3jR(this.$block, this.$latestInputs, this.$$this$coroutineScope, continuation);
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
                    kotlinx.coroutines.YcaGN.zDWsfFRp(this.$$this$coroutineScope, new androidx.compose.material.MY3jR());
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C0449MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            public MY3jR(Ref.ObjectRef objectRef, kotlinx.coroutines.QLaNltKD qLaNltKD, Function2 function2) {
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
                    kotlinx.coroutines.IDClkQ0 iDClkQ0 = (kotlinx.coroutines.IDClkQ0) this.njNibPNp.element;
                    if (iDClkQ0 != null) {
                        iDClkQ0.dUI84(new androidx.compose.material.MY3jR());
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
                kotlinx.coroutines.QLaNltKD qLaNltKD = mY3jR.vo5p9AUA;
                objectRef.element = kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, kotlinx.coroutines.CWlPQz9u.UNDISPATCHED, new C0449MY3jR(mY3jR.gmzPK, obj, qLaNltKD, null), 1, null);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(Function0<Object> function0, Function2<Object, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$inputs = function0;
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            LNd998w lNd998w = new LNd998w(this.$inputs, this.$block, continuation);
            lNd998w.L$0 = obj;
            return lNd998w;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function3 {
        final /* synthetic */ androidx.compose.material.LNd998w $state;
        /* synthetic */ float F$0;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.material.RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0450MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.material.LNd998w $state;
            final /* synthetic */ float $velocity;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0450MY3jR(androidx.compose.material.LNd998w lNd998w, float f10, Continuation<? super C0450MY3jR> continuation) {
                super(2, continuation);
                this.$state = lNd998w;
                this.$velocity = f10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0450MY3jR(this.$state, this.$velocity, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.compose.material.LNd998w lNd998w = this.$state;
                    float f10 = this.$velocity;
                    this.label = 1;
                    if (lNd998w.fk0tr(f10, this) == coroutine_suspended) {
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
                return ((C0450MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.material.LNd998w lNd998w, Continuation<? super MY3jR> continuation) {
            super(3, continuation);
            this.$state = lNd998w;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((kotlinx.coroutines.QLaNltKD) obj, ((Number) obj2).floatValue(), (Continuation<? super Unit>) obj3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.Lx1jI.zDWsfFRp((kotlinx.coroutines.QLaNltKD) this.L$0, null, null, new C0450MY3jR(this.$state, this.F$0, null), 3, null);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, float f10, Continuation<? super Unit> continuation) {
            MY3jR mY3jR = new MY3jR(this.$state, continuation);
            mY3jR.L$0 = qLaNltKD;
            mY3jR.F$0 = f10;
            return mY3jR.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0451RFQ3AA8 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C0451RFQ3AA8(Continuation<? super C0451RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.rjljd6i(null, null, this);
        }
    }

    public static /* synthetic */ Object dUI84(androidx.compose.material.LNd998w lNd998w, Object obj, float f10, Continuation continuation, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            f10 = lNd998w.n84TFkA9();
        }
        return osx7Pl0E(lNd998w, obj, f10, continuation);
    }

    public static final RkdvoZ eszJ2B0a(Function1 function1) {
        IMpOqqn iMpOqqn = new IMpOqqn();
        function1.invoke(iMpOqqn);
        return new ZTkvew3(iMpOqqn.aXYSYCVY());
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH ivfTYNl(androidx.compose.ui.JQAVH jqavh, androidx.compose.material.LNd998w lNd998w, androidx.compose.foundation.gestures.AliKj1I aliKj1I, boolean z10, boolean z11, androidx.compose.foundation.interaction.VVpVRy vVpVRy, boolean z12, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        boolean z13 = z10;
        if ((i10 & 8) != 0) {
            z11 = false;
        }
        boolean z14 = z11;
        if ((i10 & 16) != 0) {
            vVpVRy = null;
        }
        androidx.compose.foundation.interaction.VVpVRy vVpVRy2 = vVpVRy;
        if ((i10 & 32) != 0) {
            z12 = lNd998w.c1pvtY();
        }
        return zDWsfFRp(jqavh, lNd998w, aliKj1I, z13, z14, vVpVRy2, z12);
    }

    public static final ZTkvew3 oZ7qYn() {
        return new ZTkvew3(MapsKt.emptyMap());
    }

    public static final Object osx7Pl0E(androidx.compose.material.LNd998w lNd998w, Object obj, float f10, Continuation continuation) throws Throwable {
        Object objQLLw0g = androidx.compose.material.LNd998w.qLLw0g(lNd998w, obj, null, new AAnYcst(lNd998w, f10, null), continuation, 2, null);
        return objQLLw0g == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objQLLw0g : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object rjljd6i(Function0 function0, Function2 function2, Continuation continuation) {
        C0451RFQ3AA8 c0451rfq3aa8;
        if (continuation instanceof C0451RFQ3AA8) {
            c0451rfq3aa8 = (C0451RFQ3AA8) continuation;
            int i10 = c0451rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0451rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                c0451rfq3aa8 = new C0451RFQ3AA8(continuation);
            }
        } else {
            c0451rfq3aa8 = new C0451RFQ3AA8(continuation);
        }
        Object obj = c0451rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c0451rfq3aa8.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                LNd998w lNd998w = new LNd998w(function0, function2, null);
                c0451rfq3aa8.label = 1;
                if (kotlinx.coroutines.YcaGN.dUI84(lNd998w, c0451rfq3aa8) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (androidx.compose.material.MY3jR unused) {
        }
        return Unit.INSTANCE;
    }

    public static final androidx.compose.ui.JQAVH zDWsfFRp(androidx.compose.ui.JQAVH jqavh, androidx.compose.material.LNd998w lNd998w, androidx.compose.foundation.gestures.AliKj1I aliKj1I, boolean z10, boolean z11, androidx.compose.foundation.interaction.VVpVRy vVpVRy, boolean z12) {
        return androidx.compose.foundation.gestures.JmXmcSi.oZ7qYn(jqavh, lNd998w.oyaOvpOs(), aliKj1I, z10, vVpVRy, z12, null, new MY3jR(lNd998w, null), z11, 32, null);
    }
}
