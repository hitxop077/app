package androidx.compose.foundation.text.selection;

import androidx.compose.animation.core.CuakH3s9;
import androidx.compose.animation.core.FjjWA4N;
import androidx.compose.animation.core.Wg91SLQ;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LksRT6 {
    public static final long eLbhX59K;
    public static final CuakH3s9 zDWsfFRp;
    public static final androidx.compose.animation.core.SFMiYa eszJ2B0a = new androidx.compose.animation.core.SFMiYa(Float.NaN, Float.NaN);
    public static final Wg91SLQ aXYSYCVY = FjjWA4N.eszJ2B0a(MY3jR.INSTANCE, AAnYcst.INSTANCE);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return fu36n3.W7Cnq5.zDWsfFRp(m121invoketuRUvjQ((androidx.compose.animation.core.SFMiYa) obj));
        }

        /* JADX INFO: renamed from: invoke-tuRUvjQ, reason: not valid java name */
        public final long m121invoketuRUvjQ(androidx.compose.animation.core.SFMiYa sFMiYa) {
            return fu36n3.GU39Hcg.eszJ2B0a(sFMiYa.osx7Pl0E(), sFMiYa.dUI84());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.animation.core.MY3jR $animatable;
        final /* synthetic */ QwG7ExJ $targetValue$delegate;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ androidx.compose.animation.core.MY3jR njNibPNp;
            public final /* synthetic */ QLaNltKD vo5p9AUA;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ androidx.compose.animation.core.MY3jR $animatable;
                final /* synthetic */ long $targetValue;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MY3jR(androidx.compose.animation.core.MY3jR mY3jR, long j10, Continuation<? super MY3jR> continuation) {
                    super(2, continuation);
                    this.$animatable = mY3jR;
                    this.$targetValue = j10;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new MY3jR(this.$animatable, this.$targetValue, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        androidx.compose.animation.core.MY3jR mY3jR = this.$animatable;
                        fu36n3.W7Cnq5 w7Cnq5ZDWsfFRp = fu36n3.W7Cnq5.zDWsfFRp(this.$targetValue);
                        CuakH3s9 cuakH3s9IvfTYNl = LksRT6.ivfTYNl();
                        this.label = 1;
                        if (androidx.compose.animation.core.MY3jR.osx7Pl0E(mY3jR, w7Cnq5ZDWsfFRp, cuakH3s9IvfTYNl, null, null, this, 12, null) == coroutine_suspended) {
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

            public AAnYcst(androidx.compose.animation.core.MY3jR mY3jR, QLaNltKD qLaNltKD) {
                this.njNibPNp = mY3jR;
                this.vo5p9AUA = qLaNltKD;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return eszJ2B0a(((fu36n3.W7Cnq5) obj).bsO5Vo(), continuation);
            }

            public final Object eszJ2B0a(long j10, Continuation continuation) {
                if (fu36n3.GU39Hcg.eLbhX59K(((fu36n3.W7Cnq5) this.njNibPNp.uYRSwDm()).bsO5Vo()) && fu36n3.GU39Hcg.eLbhX59K(j10) && fu36n3.W7Cnq5.uYRSwDm(((fu36n3.W7Cnq5) this.njNibPNp.uYRSwDm()).bsO5Vo()) != fu36n3.W7Cnq5.uYRSwDm(j10)) {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(this.vo5p9AUA, null, null, new MY3jR(this.njNibPNp, j10, null), 3, null);
                    return Unit.INSTANCE;
                }
                Object objN84TFkA9 = this.njNibPNp.n84TFkA9(fu36n3.W7Cnq5.zDWsfFRp(j10), continuation);
                return objN84TFkA9 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objN84TFkA9 : Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function0 {
            final /* synthetic */ QwG7ExJ $targetValue$delegate;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(QwG7ExJ qwG7ExJ) {
                super(0);
                this.$targetValue$delegate = qwG7ExJ;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                return fu36n3.W7Cnq5.zDWsfFRp(m122invokeF1C5BW0());
            }

            /* JADX INFO: renamed from: invoke-F1C5BW0, reason: not valid java name */
            public final long m122invokeF1C5BW0() {
                return LksRT6.dUI84(this.$targetValue$delegate);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(QwG7ExJ qwG7ExJ, androidx.compose.animation.core.MY3jR mY3jR, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$targetValue$delegate = qwG7ExJ;
            this.$animatable = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            LNd998w lNd998w = new LNd998w(this.$targetValue$delegate, this.$animatable, continuation);
            lNd998w.L$0 = obj;
            return lNd998w;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
                kotlinx.coroutines.flow.HicDZW hicDZWRtsRj = SvaBAkIt.rtsRj(new MY3jR(this.$targetValue$delegate));
                AAnYcst aAnYcst = new AAnYcst(this.$animatable, qLaNltKD);
                this.label = 1;
                if (hicDZWRtsRj.collect(aAnYcst, this) == coroutine_suspended) {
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
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return m123invokek4lQ0M(((fu36n3.W7Cnq5) obj).bsO5Vo());
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final androidx.compose.animation.core.SFMiYa m123invokek4lQ0M(long j10) {
            return fu36n3.GU39Hcg.eLbhX59K(j10) ? new androidx.compose.animation.core.SFMiYa(fu36n3.W7Cnq5.uTIfLNK0(j10), fu36n3.W7Cnq5.uYRSwDm(j10)) : LksRT6.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function3 {
        final /* synthetic */ Function0<fu36n3.W7Cnq5> $magnifierCenter;
        final /* synthetic */ Function1<Function0<fu36n3.W7Cnq5>, androidx.compose.ui.JQAVH> $platformMagnifier;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function0 {
            final /* synthetic */ QwG7ExJ $animatedCenter$delegate;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(QwG7ExJ qwG7ExJ) {
                super(0);
                this.$animatedCenter$delegate = qwG7ExJ;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                return fu36n3.W7Cnq5.zDWsfFRp(m124invokeF1C5BW0());
            }

            /* JADX INFO: renamed from: invoke-F1C5BW0, reason: not valid java name */
            public final long m124invokeF1C5BW0() {
                return RFQ3AA8.invoke$lambda$0(this.$animatedCenter$delegate);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(Function0<fu36n3.W7Cnq5> function0, Function1<? super Function0<fu36n3.W7Cnq5>, ? extends androidx.compose.ui.JQAVH> function1) {
            super(3);
            this.$magnifierCenter = function0;
            this.$platformMagnifier = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final long invoke$lambda$0(QwG7ExJ qwG7ExJ) {
            return ((fu36n3.W7Cnq5) qwG7ExJ.getValue()).bsO5Vo();
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((androidx.compose.ui.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final androidx.compose.ui.JQAVH invoke(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            sFMiYa.rJCQt16(759876635);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(759876635, i10, -1, "androidx.compose.foundation.text.selection.animatedSelectionMagnifier.<anonymous> (SelectionMagnifier.kt:65)");
            }
            QwG7ExJ qwG7ExJOsx7Pl0E = LksRT6.osx7Pl0E(this.$magnifierCenter, sFMiYa, 0);
            Function1<Function0<fu36n3.W7Cnq5>, androidx.compose.ui.JQAVH> function1 = this.$platformMagnifier;
            boolean zMTWLV = sFMiYa.mTWLV(qwG7ExJOsx7Pl0E);
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new MY3jR(qwG7ExJOsx7Pl0E);
                sFMiYa.z3luKc(objSgXstV);
            }
            androidx.compose.ui.JQAVH jqavhInvoke = function1.invoke((Function0) objSgXstV);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return jqavhInvoke;
        }
    }

    static {
        long jEszJ2B0a = fu36n3.GU39Hcg.eszJ2B0a(0.01f, 0.01f);
        eLbhX59K = jEszJ2B0a;
        zDWsfFRp = new CuakH3s9(0.0f, 0.0f, fu36n3.W7Cnq5.zDWsfFRp(jEszJ2B0a), 3, null);
    }

    public static final long dUI84(QwG7ExJ qwG7ExJ) {
        return ((fu36n3.W7Cnq5) qwG7ExJ.getValue()).bsO5Vo();
    }

    public static final CuakH3s9 ivfTYNl() {
        return zDWsfFRp;
    }

    public static final QwG7ExJ osx7Pl0E(Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1589795249, i10, -1, "androidx.compose.foundation.text.selection.rememberAnimatedMagnifierPosition (SelectionMagnifier.kt:76)");
        }
        Object objSgXstV = sFMiYa.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR.eszJ2B0a()) {
            objSgXstV = SvaBAkIt.ivfTYNl(function0);
            sFMiYa.z3luKc(objSgXstV);
        }
        QwG7ExJ qwG7ExJ = (QwG7ExJ) objSgXstV;
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
            Object mY3jR2 = new androidx.compose.animation.core.MY3jR(fu36n3.W7Cnq5.zDWsfFRp(dUI84(qwG7ExJ)), aXYSYCVY, fu36n3.W7Cnq5.zDWsfFRp(eLbhX59K), null, 8, null);
            sFMiYa.z3luKc(mY3jR2);
            objSgXstV2 = mY3jR2;
        }
        androidx.compose.animation.core.MY3jR mY3jR3 = (androidx.compose.animation.core.MY3jR) objSgXstV2;
        Unit unit = Unit.INSTANCE;
        boolean zANB31q = sFMiYa.aNB31q(mY3jR3);
        Object objSgXstV3 = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV3 == mY3jR.eszJ2B0a()) {
            objSgXstV3 = new LNd998w(qwG7ExJ, mY3jR3, null);
            sFMiYa.z3luKc(objSgXstV3);
        }
        CWlPQz9u.dUI84(unit, (Function2) objSgXstV3, sFMiYa, 6);
        QwG7ExJ qwG7ExJDUI84 = mY3jR3.dUI84();
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return qwG7ExJDUI84;
    }

    public static final androidx.compose.ui.JQAVH zDWsfFRp(androidx.compose.ui.JQAVH jqavh, Function0 function0, Function1 function1) {
        return androidx.compose.ui.GU39Hcg.eLbhX59K(jqavh, null, new RFQ3AA8(function0, function1), 1, null);
    }
}
