package androidx.compose.foundation.pager;

import androidx.compose.animation.core.PNhZ1c;
import androidx.compose.foundation.gestures.Qq2TyU2J;
import androidx.compose.ui.layout.O0DWnU;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ItX6BnZf {
    public static final float eszJ2B0a = fxz8mb.GU39Hcg.qLLw0g(56);
    public static final JmXmcSi aXYSYCVY = new JmXmcSi(CollectionsKt.emptyList(), 0, 0, 0, androidx.compose.foundation.gestures.AliKj1I.Horizontal, 0, 0, false, 0, null, null, 0.0f, 0, false, androidx.compose.foundation.gestures.snapping.Lx1jI.MY3jR.eszJ2B0a, new MY3jR(), false, null, null, YcaGN.eszJ2B0a(EmptyCoroutineContext.INSTANCE), 393216, null);
    public static final AAnYcst eLbhX59K = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements fxz8mb.LNd998w {
        public final float njNibPNp = 1.0f;
        public final float vo5p9AUA = 1.0f;

        @Override // fxz8mb.LNd998w
        public float getDensity() {
            return this.njNibPNp;
        }

        @Override // fxz8mb.Bv3FS
        public float hdY4U1I() {
            return this.vo5p9AUA;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function0 {
        final /* synthetic */ int $initialPage;
        final /* synthetic */ float $initialPageOffsetFraction;
        final /* synthetic */ Function0<Integer> $pageCount;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(int i10, float f10, Function0<Integer> function0) {
            super(0);
            this.$initialPage = i10;
            this.$initialPageOffsetFraction = f10;
            this.$pageCount = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.compose.foundation.pager.AAnYcst invoke() {
            return new androidx.compose.foundation.pager.AAnYcst(this.$initialPage, this.$initialPageOffsetFraction, this.$pageCount);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.animation.core.HicDZW $animationSpec;
        final /* synthetic */ int $targetPage;
        final /* synthetic */ float $targetPageOffsetToSnappedPosition;
        final /* synthetic */ androidx.compose.foundation.lazy.layout.GU39Hcg $this_animateScrollToPage;
        final /* synthetic */ Function2<Qq2TyU2J, Integer, Unit> $updateTargetPage;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function2 {
            final /* synthetic */ Qq2TyU2J $$this$scroll;
            final /* synthetic */ Ref.FloatRef $previousValue;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Ref.FloatRef floatRef, Qq2TyU2J qq2TyU2J) {
                super(2);
                this.$previousValue = floatRef;
                this.$$this$scroll = qq2TyU2J;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f10, float f11) {
                this.$previousValue.element += this.$$this$scroll.eszJ2B0a(f10 - this.$previousValue.element);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(Function2<? super Qq2TyU2J, ? super Integer, Unit> function2, int i10, androidx.compose.foundation.lazy.layout.GU39Hcg gU39Hcg, float f10, androidx.compose.animation.core.HicDZW hicDZW, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$updateTargetPage = function2;
            this.$targetPage = i10;
            this.$this_animateScrollToPage = gU39Hcg;
            this.$targetPageOffsetToSnappedPosition = f10;
            this.$animationSpec = hicDZW;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.$updateTargetPage, this.$targetPage, this.$this_animateScrollToPage, this.$targetPageOffsetToSnappedPosition, this.$animationSpec, continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Qq2TyU2J qq2TyU2J, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qq2TyU2J, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Qq2TyU2J qq2TyU2J = (Qq2TyU2J) this.L$0;
                this.$updateTargetPage.invoke(qq2TyU2J, Boxing.boxInt(this.$targetPage));
                boolean z10 = this.$targetPage > this.$this_animateScrollToPage.eszJ2B0a();
                int iELbhX59K = (this.$this_animateScrollToPage.eLbhX59K() - this.$this_animateScrollToPage.eszJ2B0a()) + 1;
                if (((z10 && this.$targetPage > this.$this_animateScrollToPage.eLbhX59K()) || (!z10 && this.$targetPage < this.$this_animateScrollToPage.eszJ2B0a())) && Math.abs(this.$targetPage - this.$this_animateScrollToPage.eszJ2B0a()) >= 3) {
                    this.$this_animateScrollToPage.aXYSYCVY(qq2TyU2J, z10 ? RangesKt.coerceAtLeast(this.$targetPage - iELbhX59K, this.$this_animateScrollToPage.eszJ2B0a()) : RangesKt.coerceAtMost(this.$targetPage + iELbhX59K, this.$this_animateScrollToPage.eszJ2B0a()), 0);
                }
                float fZDWsfFRp = this.$this_animateScrollToPage.zDWsfFRp(this.$targetPage) + this.$targetPageOffsetToSnappedPosition;
                Ref.FloatRef floatRef = new Ref.FloatRef();
                androidx.compose.animation.core.HicDZW hicDZW = this.$animationSpec;
                MY3jR mY3jR = new MY3jR(floatRef, qq2TyU2J);
                this.label = 1;
                if (PNhZ1c.ivfTYNl(0.0f, fZDWsfFRp, 0.0f, hicDZW, mY3jR, this, 4, null) == coroutine_suspended) {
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

    public static final long dUI84(SFMiYa sFMiYa, int i10) {
        long jQLLw0g = (((long) i10) * ((long) (sFMiYa.qLLw0g() + sFMiYa.rjljd6i()))) + ((long) sFMiYa.osx7Pl0E()) + ((long) sFMiYa.eLbhX59K());
        int iDUI84 = sFMiYa.eszJ2B0a() == androidx.compose.foundation.gestures.AliKj1I.Horizontal ? fxz8mb.NUIvmoc.dUI84(sFMiYa.aXYSYCVY()) : fxz8mb.NUIvmoc.osx7Pl0E(sFMiYa.aXYSYCVY());
        return RangesKt.coerceAtLeast(jQLLw0g - ((long) (iDUI84 - RangesKt.coerceIn(sFMiYa.dUI84().eszJ2B0a(iDUI84, sFMiYa.rjljd6i(), sFMiYa.osx7Pl0E(), sFMiYa.eLbhX59K(), i10 - 1, i10), 0, iDUI84))), 0L);
    }

    public static final Object ivfTYNl(AliKj1I aliKj1I, Continuation continuation) {
        if (aliKj1I.bsO5Vo() + 1 >= aliKj1I.fk0tr()) {
            return Unit.INSTANCE;
        }
        Object objUYRSwDm = AliKj1I.uYRSwDm(aliKj1I, aliKj1I.bsO5Vo() + 1, 0.0f, null, continuation, 6, null);
        return objUYRSwDm == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUYRSwDm : Unit.INSTANCE;
    }

    public static final long oZ7qYn(JmXmcSi jmXmcSi, int i10) {
        int iDUI84 = jmXmcSi.eszJ2B0a() == androidx.compose.foundation.gestures.AliKj1I.Horizontal ? fxz8mb.NUIvmoc.dUI84(jmXmcSi.aXYSYCVY()) : fxz8mb.NUIvmoc.osx7Pl0E(jmXmcSi.aXYSYCVY());
        return RangesKt.coerceIn(jmXmcSi.dUI84().eszJ2B0a(iDUI84, jmXmcSi.rjljd6i(), jmXmcSi.osx7Pl0E(), jmXmcSi.eLbhX59K(), 0, i10), 0, iDUI84);
    }

    public static final Object osx7Pl0E(AliKj1I aliKj1I, Continuation continuation) {
        if (aliKj1I.bsO5Vo() - 1 < 0) {
            return Unit.INSTANCE;
        }
        Object objUYRSwDm = AliKj1I.uYRSwDm(aliKj1I, aliKj1I.bsO5Vo() - 1, 0.0f, null, continuation, 6, null);
        return objUYRSwDm == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUYRSwDm : Unit.INSTANCE;
    }

    public static final AliKj1I qLLw0g(int i10, float f10, Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, int i11, int i12) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            f10 = 0.0f;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1210768637, i11, -1, "androidx.compose.foundation.pager.rememberPagerState (PagerState.kt:86)");
        }
        Object[] objArr = new Object[0];
        androidx.compose.runtime.saveable.JQAVH jqavhEszJ2B0a = androidx.compose.foundation.pager.AAnYcst.myMyVU.eszJ2B0a();
        boolean z10 = ((((i11 & 14) ^ 6) > 4 && sFMiYa.n84TFkA9(i10)) || (i11 & 6) == 4) | ((((i11 & 112) ^ 48) > 32 && sFMiYa.oyaOvpOs(f10)) || (i11 & 48) == 32) | ((((i11 & 896) ^ 384) > 256 && sFMiYa.mTWLV(function0)) || (i11 & 384) == 256);
        Object objSgXstV = sFMiYa.sgXstV();
        if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new LNd998w(i10, f10, function0);
            sFMiYa.z3luKc(objSgXstV);
        }
        androidx.compose.foundation.pager.AAnYcst aAnYcst = (androidx.compose.foundation.pager.AAnYcst) androidx.compose.runtime.saveable.AAnYcst.eLbhX59K(objArr, jqavhEszJ2B0a, null, (Function0) objSgXstV, sFMiYa, 0, 4);
        aAnYcst.e13FQ6().setValue(function0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return aAnYcst;
    }

    public static final float rjljd6i() {
        return eszJ2B0a;
    }

    public static final Object zDWsfFRp(androidx.compose.foundation.lazy.layout.GU39Hcg gU39Hcg, int i10, float f10, androidx.compose.animation.core.HicDZW hicDZW, Function2 function2, Continuation continuation) {
        Object objIvfTYNl = gU39Hcg.ivfTYNl(new RFQ3AA8(function2, i10, gU39Hcg, f10, hicDZW, null), continuation);
        return objIvfTYNl == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIvfTYNl : Unit.INSTANCE;
    }

    public static final JmXmcSi zPJpxWz() {
        return aXYSYCVY;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements O0DWnU {
        public final int aXYSYCVY;
        public final Map eLbhX59K = MapsKt.emptyMap();
        public final int eszJ2B0a;

        @Override // androidx.compose.ui.layout.O0DWnU
        public int getHeight() {
            return this.aXYSYCVY;
        }

        @Override // androidx.compose.ui.layout.O0DWnU
        public int getWidth() {
            return this.eszJ2B0a;
        }

        @Override // androidx.compose.ui.layout.O0DWnU
        public Map jAM6dcNA() {
            return this.eLbhX59K;
        }

        @Override // androidx.compose.ui.layout.O0DWnU
        public void oyaOvpOs() {
        }
    }
}
