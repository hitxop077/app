package androidx.compose.foundation.relocation;

import androidx.compose.ui.layout.Jg4Z0Io9;
import androidx.compose.ui.node.CpUzy;
import androidx.compose.ui.node.IMpOqqn;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HicDZW extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.foundation.relocation.MY3jR, IMpOqqn, CpUzy {
    public final boolean cOkM2;
    public boolean sRtu3PUY;
    public GU39Hcg xnFvJEz;
    public static final MY3jR ytgMq = new MY3jR(null);
    public static final int lw3QOa = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0<fu36n3.HicDZW> $boundsProvider;
        final /* synthetic */ Jg4Z0Io9 $childCoordinates;
        final /* synthetic */ Function0<fu36n3.HicDZW> $parentRect;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.relocation.HicDZW$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0377AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ Function0<fu36n3.HicDZW> $parentRect;
            int label;
            final /* synthetic */ HicDZW this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0377AAnYcst(HicDZW hicDZW, Function0<fu36n3.HicDZW> function0, Continuation<? super C0377AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = hicDZW;
                this.$parentRect = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0377AAnYcst(this.this$0, this.$parentRect, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                androidx.compose.foundation.relocation.MY3jR mY3jRELbhX59K;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.this$0.aaT6EaG() && (mY3jRELbhX59K = LNd998w.eLbhX59K(this.this$0)) != null) {
                        Jg4Z0Io9 jg4Z0Io9QLLw0g = androidx.compose.ui.node.Lx1jI.qLLw0g(this.this$0);
                        Function0<fu36n3.HicDZW> function0 = this.$parentRect;
                        this.label = 1;
                        if (mY3jRELbhX59K.yeAakhkZ(jg4Z0Io9QLLw0g, function0, this) == coroutine_suspended) {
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

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C0377AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Function0<fu36n3.HicDZW> $boundsProvider;
            final /* synthetic */ Jg4Z0Io9 $childCoordinates;
            int label;
            final /* synthetic */ HicDZW this$0;

            /* JADX INFO: renamed from: androidx.compose.foundation.relocation.HicDZW$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public /* synthetic */ class C0378MY3jR extends FunctionReferenceImpl implements Function0 {
                final /* synthetic */ Function0<fu36n3.HicDZW> $boundsProvider;
                final /* synthetic */ Jg4Z0Io9 $childCoordinates;
                final /* synthetic */ HicDZW this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0378MY3jR(HicDZW hicDZW, Jg4Z0Io9 jg4Z0Io9, Function0<fu36n3.HicDZW> function0) {
                    super(0, Intrinsics.Kotlin.class, "localRect", "bringChildIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;", 0);
                    this.this$0 = hicDZW;
                    this.$childCoordinates = jg4Z0Io9;
                    this.$boundsProvider = function0;
                }

                @Override // kotlin.jvm.functions.Function0
                public final fu36n3.HicDZW invoke() {
                    return HicDZW.aJzbOa5L(this.this$0, this.$childCoordinates, this.$boundsProvider);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(HicDZW hicDZW, Jg4Z0Io9 jg4Z0Io9, Function0<fu36n3.HicDZW> function0, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = hicDZW;
                this.$childCoordinates = jg4Z0Io9;
                this.$boundsProvider = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$childCoordinates, this.$boundsProvider, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    GU39Hcg gU39HcgYgu2r = this.this$0.ygu2r();
                    C0378MY3jR c0378MY3jR = new C0378MY3jR(this.this$0, this.$childCoordinates, this.$boundsProvider);
                    this.label = 1;
                    if (gU39HcgYgu2r.mdZSo(c0378MY3jR, this) == coroutine_suspended) {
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
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Jg4Z0Io9 jg4Z0Io9, Function0<fu36n3.HicDZW> function0, Function0<fu36n3.HicDZW> function1, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$childCoordinates = jg4Z0Io9;
            this.$boundsProvider = function0;
            this.$parentRect = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = HicDZW.this.new AAnYcst(this.$childCoordinates, this.$boundsProvider, this.$parentRect, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new MY3jR(HicDZW.this, this.$childCoordinates, this.$boundsProvider, null), 3, null);
            return kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new C0377AAnYcst(HicDZW.this, this.$parentRect, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super IDClkQ0> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        final /* synthetic */ Function0<fu36n3.HicDZW> $boundsProvider;
        final /* synthetic */ Jg4Z0Io9 $childCoordinates;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Jg4Z0Io9 jg4Z0Io9, Function0<fu36n3.HicDZW> function0) {
            super(0);
            this.$childCoordinates = jg4Z0Io9;
            this.$boundsProvider = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final fu36n3.HicDZW invoke() {
            fu36n3.HicDZW hicDZWAJzbOa5L = HicDZW.aJzbOa5L(HicDZW.this, this.$childCoordinates, this.$boundsProvider);
            if (hicDZWAJzbOa5L != null) {
                return HicDZW.this.ygu2r().sxIF4R1(hicDZWAJzbOa5L);
            }
            return null;
        }
    }

    public HicDZW(GU39Hcg gU39Hcg) {
        this.xnFvJEz = gU39Hcg;
    }

    public static final fu36n3.HicDZW aJzbOa5L(HicDZW hicDZW, Jg4Z0Io9 jg4Z0Io9, Function0 function0) {
        fu36n3.HicDZW hicDZW2;
        if (!hicDZW.aaT6EaG() || !hicDZW.sRtu3PUY) {
            return null;
        }
        Jg4Z0Io9 jg4Z0Io9QLLw0g = androidx.compose.ui.node.Lx1jI.qLLw0g(hicDZW);
        if (!jg4Z0Io9.oyaOvpOs()) {
            jg4Z0Io9 = null;
        }
        if (jg4Z0Io9 == null || (hicDZW2 = (fu36n3.HicDZW) function0.invoke()) == null) {
            return null;
        }
        return XbU7b.eLbhX59K(jg4Z0Io9QLLw0g, jg4Z0Io9, hicDZW2);
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public boolean dQccS3() {
        return this.cOkM2;
    }

    @Override // androidx.compose.ui.node.CpUzy
    public Object xAepMXB() {
        return ytgMq;
    }

    @Override // androidx.compose.ui.node.IMpOqqn
    public void ydGaB1bU(Jg4Z0Io9 jg4Z0Io9) {
        this.sRtu3PUY = true;
    }

    @Override // androidx.compose.foundation.relocation.MY3jR
    public Object yeAakhkZ(Jg4Z0Io9 jg4Z0Io9, Function0 function0, Continuation continuation) {
        Object objDUI84 = YcaGN.dUI84(new AAnYcst(jg4Z0Io9, function0, new RFQ3AA8(jg4Z0Io9, function0), null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final GU39Hcg ygu2r() {
        return this.xnFvJEz;
    }
}
