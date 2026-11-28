package androidx.compose.material;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.DVb0tc;
import androidx.compose.ui.graphics.XyHtCm;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ZIAa4n {
    public static final float dUI84;
    public static final androidx.compose.ui.JQAVH oZ7qYn;
    public static final float osx7Pl0E;
    public static final androidx.compose.animation.core.AjKBk rjljd6i;
    public static final float eszJ2B0a = fxz8mb.GU39Hcg.qLLw0g(10);
    public static final float aXYSYCVY = fxz8mb.GU39Hcg.qLLw0g(24);
    public static final float eLbhX59K = fxz8mb.GU39Hcg.qLLw0g(1);
    public static final float zDWsfFRp = fxz8mb.GU39Hcg.qLLw0g(6);
    public static final float ivfTYNl = fxz8mb.GU39Hcg.qLLw0g(4);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ Function1<Float, Float> $scaleToOffset;
        final /* synthetic */ ClosedFloatingPointRange<Float> $trackRange;
        final /* synthetic */ float $value;
        final /* synthetic */ ClosedFloatingPointRange<Float> $valueRange;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $valueState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function1<? super Float, Float> function1, ClosedFloatingPointRange<Float> closedFloatingPointRange, ClosedFloatingPointRange<Float> closedFloatingPointRange2, androidx.compose.runtime.FjjWA4N fjjWA4N, float f10, int i10) {
            super(2);
            this.$scaleToOffset = function1;
            this.$valueRange = closedFloatingPointRange;
            this.$trackRange = closedFloatingPointRange2;
            this.$valueState = fjjWA4N;
            this.$value = f10;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            ZIAa4n.eszJ2B0a(this.$scaleToOffset, this.$valueRange, this.$trackRange, this.$valueState, this.$value, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.foundation.gestures.XR9Xco $draggableState$inlined;
        final /* synthetic */ boolean $enabled$inlined;
        final /* synthetic */ QwG7ExJ $gestureEndAction$inlined;
        final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $interactionSource$inlined;
        final /* synthetic */ boolean $isRtl$inlined;
        final /* synthetic */ float $maxPx$inlined;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $pressOffset$inlined;
        final /* synthetic */ QwG7ExJ $rawOffset$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(androidx.compose.foundation.gestures.XR9Xco xR9Xco, androidx.compose.foundation.interaction.VVpVRy vVpVRy, float f10, boolean z10, QwG7ExJ qwG7ExJ, QwG7ExJ qwG7ExJ2, androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z11) {
            super(1);
            this.$draggableState$inlined = xR9Xco;
            this.$interactionSource$inlined = vVpVRy;
            this.$maxPx$inlined = f10;
            this.$isRtl$inlined = z10;
            this.$rawOffset$inlined = qwG7ExJ;
            this.$gestureEndAction$inlined = qwG7ExJ2;
            this.$pressOffset$inlined = fjjWA4N;
            this.$enabled$inlined = z11;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            invoke((androidx.compose.ui.platform.MCUSO) null);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.MCUSO mcuso) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function1 {
        final /* synthetic */ QwG7ExJ $activeTickColor;
        final /* synthetic */ QwG7ExJ $activeTrackColor;
        final /* synthetic */ QwG7ExJ $inactiveTickColor;
        final /* synthetic */ QwG7ExJ $inactiveTrackColor;
        final /* synthetic */ float $positionFractionEnd;
        final /* synthetic */ float $positionFractionStart;
        final /* synthetic */ float $thumbPx;
        final /* synthetic */ List<Float> $tickFractions;
        final /* synthetic */ float $trackStrokeWidth;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(float f10, QwG7ExJ qwG7ExJ, float f11, float f12, float f13, QwG7ExJ qwG7ExJ2, List<Float> list, QwG7ExJ qwG7ExJ3, QwG7ExJ qwG7ExJ4) {
            super(1);
            this.$thumbPx = f10;
            this.$inactiveTrackColor = qwG7ExJ;
            this.$trackStrokeWidth = f11;
            this.$positionFractionEnd = f12;
            this.$positionFractionStart = f13;
            this.$activeTrackColor = qwG7ExJ2;
            this.$tickFractions = list;
            this.$inactiveTickColor = qwG7ExJ3;
            this.$activeTickColor = qwG7ExJ4;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.graphics.drawscope.XbU7b) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
            boolean z10 = xbU7b.getLayoutDirection() == fxz8mb.AXWzg4r.Rtl;
            long jEszJ2B0a = fu36n3.GU39Hcg.eszJ2B0a(this.$thumbPx, fu36n3.W7Cnq5.uYRSwDm(xbU7b.gGesuy64()));
            long jEszJ2B0a2 = fu36n3.GU39Hcg.eszJ2B0a(fu36n3.VVpVRy.rjljd6i(xbU7b.eszJ2B0a()) - this.$thumbPx, fu36n3.W7Cnq5.uYRSwDm(xbU7b.gGesuy64()));
            long j10 = z10 ? jEszJ2B0a2 : jEszJ2B0a;
            long j11 = z10 ? jEszJ2B0a : jEszJ2B0a2;
            long jSMxPLer = ((androidx.compose.ui.graphics.ANa7XE) this.$inactiveTrackColor.getValue()).sMxPLer();
            float f10 = this.$trackStrokeWidth;
            DVb0tc.MY3jR mY3jR = DVb0tc.eszJ2B0a;
            androidx.compose.ui.graphics.drawscope.XbU7b.pXVfQS(xbU7b, jSMxPLer, j10, j11, f10, mY3jR.aXYSYCVY(), null, 0.0f, null, 0, 480, null);
            androidx.compose.ui.graphics.drawscope.XbU7b.pXVfQS(xbU7b, ((androidx.compose.ui.graphics.ANa7XE) this.$activeTrackColor.getValue()).sMxPLer(), fu36n3.GU39Hcg.eszJ2B0a(fu36n3.W7Cnq5.uTIfLNK0(j10) + ((fu36n3.W7Cnq5.uTIfLNK0(j11) - fu36n3.W7Cnq5.uTIfLNK0(j10)) * this.$positionFractionStart), fu36n3.W7Cnq5.uYRSwDm(xbU7b.gGesuy64())), fu36n3.GU39Hcg.eszJ2B0a(fu36n3.W7Cnq5.uTIfLNK0(j10) + ((fu36n3.W7Cnq5.uTIfLNK0(j11) - fu36n3.W7Cnq5.uTIfLNK0(j10)) * this.$positionFractionEnd), fu36n3.W7Cnq5.uYRSwDm(xbU7b.gGesuy64())), this.$trackStrokeWidth, mY3jR.aXYSYCVY(), null, 0.0f, null, 0, 480, null);
            List<Float> list = this.$tickFractions;
            float f11 = this.$positionFractionEnd;
            float f12 = this.$positionFractionStart;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : list) {
                float fFloatValue = ((Number) obj).floatValue();
                Boolean boolValueOf = Boolean.valueOf(fFloatValue > f11 || fFloatValue < f12);
                Object arrayList = linkedHashMap.get(boolValueOf);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(boolValueOf, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            QwG7ExJ qwG7ExJ = this.$inactiveTickColor;
            QwG7ExJ qwG7ExJ2 = this.$activeTickColor;
            float f13 = this.$trackStrokeWidth;
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                boolean zBooleanValue = ((Boolean) entry.getKey()).booleanValue();
                List list2 = (List) entry.getValue();
                ArrayList arrayList2 = new ArrayList(list2.size());
                int size = list2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList2.add(fu36n3.W7Cnq5.zDWsfFRp(fu36n3.GU39Hcg.eszJ2B0a(fu36n3.W7Cnq5.uTIfLNK0(fu36n3.GU39Hcg.ivfTYNl(j10, j11, ((Number) list2.get(i10)).floatValue())), fu36n3.W7Cnq5.uYRSwDm(xbU7b.gGesuy64()))));
                }
                androidx.compose.ui.graphics.drawscope.XbU7b.sgCXktTD(xbU7b, arrayList2, XyHtCm.eszJ2B0a.aXYSYCVY(), ((androidx.compose.ui.graphics.ANa7XE) (zBooleanValue ? qwG7ExJ : qwG7ExJ2).getValue()).sMxPLer(), f13, DVb0tc.eszJ2B0a.aXYSYCVY(), null, 0.0f, null, 0, 480, null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ BcXKTU $colors;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ float $positionFractionEnd;
        final /* synthetic */ float $positionFractionStart;
        final /* synthetic */ float $thumbPx;
        final /* synthetic */ List<Float> $tickFractions;
        final /* synthetic */ float $trackStrokeWidth;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(androidx.compose.ui.JQAVH jqavh, BcXKTU bcXKTU, boolean z10, float f10, float f11, List<Float> list, float f12, float f13, int i10) {
            super(2);
            this.$modifier = jqavh;
            this.$colors = bcXKTU;
            this.$enabled = z10;
            this.$positionFractionStart = f10;
            this.$positionFractionEnd = f11;
            this.$tickFractions = list;
            this.$thumbPx = f12;
            this.$trackStrokeWidth = f13;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            ZIAa4n.ivfTYNl(this.$modifier, this.$colors, this.$enabled, this.$positionFractionStart, this.$positionFractionEnd, this.$tickFractions, this.$thumbPx, this.$trackStrokeWidth, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ float $current;
        final /* synthetic */ float $target;
        final /* synthetic */ float $velocity;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ androidx.compose.foundation.gestures.NUIvmoc $$this$drag;
            final /* synthetic */ Ref.FloatRef $latestValue;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(androidx.compose.foundation.gestures.NUIvmoc nUIvmoc, Ref.FloatRef floatRef) {
                super(1);
                this.$$this$drag = nUIvmoc;
                this.$latestValue = floatRef;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.animation.core.MY3jR) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.animation.core.MY3jR mY3jR) {
                this.$$this$drag.eszJ2B0a(((Number) mY3jR.uYRSwDm()).floatValue() - this.$latestValue.element);
                this.$latestValue.element = ((Number) mY3jR.uYRSwDm()).floatValue();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(float f10, float f11, float f12, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$current = f10;
            this.$target = f11;
            this.$velocity = f12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            JQAVH jqavh = new JQAVH(this.$current, this.$target, this.$velocity, continuation);
            jqavh.L$0 = obj;
            return jqavh;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.foundation.gestures.NUIvmoc nUIvmoc, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(nUIvmoc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.foundation.gestures.NUIvmoc nUIvmoc = (androidx.compose.foundation.gestures.NUIvmoc) this.L$0;
                Ref.FloatRef floatRef = new Ref.FloatRef();
                float f10 = this.$current;
                floatRef.element = f10;
                androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f10, 0.0f, 2, null);
                Float fBoxFloat = Boxing.boxFloat(this.$target);
                androidx.compose.animation.core.AjKBk ajKBk = ZIAa4n.rjljd6i;
                Float fBoxFloat2 = Boxing.boxFloat(this.$velocity);
                MY3jR mY3jR = new MY3jR(nUIvmoc, floatRef);
                this.label = 1;
                if (mY3jRAXYSYCVY.ivfTYNl(fBoxFloat, ajKBk, fBoxFloat2, mY3jR, this) == coroutine_suspended) {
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
    public static final class LNd998w extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ BcXKTU $colors;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $interactionSource;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ Function1<Float, Unit> $onValueChange;
        final /* synthetic */ Function0<Unit> $onValueChangeFinished;
        final /* synthetic */ int $steps;
        final /* synthetic */ float $value;
        final /* synthetic */ ClosedFloatingPointRange<Float> $valueRange;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(float f10, Function1<? super Float, Unit> function1, androidx.compose.ui.JQAVH jqavh, boolean z10, ClosedFloatingPointRange<Float> closedFloatingPointRange, int i10, Function0<Unit> function0, androidx.compose.foundation.interaction.VVpVRy vVpVRy, BcXKTU bcXKTU, int i11, int i12) {
            super(2);
            this.$value = f10;
            this.$onValueChange = function1;
            this.$modifier = jqavh;
            this.$enabled = z10;
            this.$valueRange = closedFloatingPointRange;
            this.$steps = i10;
            this.$onValueChangeFinished = function0;
            this.$interactionSource = vVpVRy;
            this.$colors = bcXKTU;
            this.$$changed = i11;
            this.$$default = i12;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            ZIAa4n.aXYSYCVY(this.$value, this.$onValueChange, this.$modifier, this.$enabled, this.$valueRange, this.$steps, this.$onValueChangeFinished, this.$interactionSource, this.$colors, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends Lambda implements Function1 {
        final /* synthetic */ float $coerced;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ Function1<Float, Unit> $onValueChange;
        final /* synthetic */ Function0<Unit> $onValueChangeFinished;
        final /* synthetic */ int $steps;
        final /* synthetic */ ClosedFloatingPointRange<Float> $valueRange;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ float $coerced;
            final /* synthetic */ Function1<Float, Unit> $onValueChange;
            final /* synthetic */ Function0<Unit> $onValueChangeFinished;
            final /* synthetic */ int $steps;
            final /* synthetic */ ClosedFloatingPointRange<Float> $valueRange;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public MY3jR(ClosedFloatingPointRange<Float> closedFloatingPointRange, int i10, float f10, Function1<? super Float, Unit> function1, Function0<Unit> function0) {
                super(1);
                this.$valueRange = closedFloatingPointRange;
                this.$steps = i10;
                this.$coerced = f10;
                this.$onValueChange = function1;
                this.$onValueChangeFinished = function0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).floatValue());
            }

            public final Boolean invoke(float f10) {
                int i10;
                float fCoerceIn = RangesKt.coerceIn(f10, this.$valueRange.getStart().floatValue(), this.$valueRange.getEndInclusive().floatValue());
                int i11 = this.$steps;
                boolean z10 = false;
                if (i11 > 0 && (i10 = i11 + 1) >= 0) {
                    float fAbs = fCoerceIn;
                    float f11 = fAbs;
                    int i12 = 0;
                    while (true) {
                        float fAXYSYCVY = bz1me5.AAnYcst.aXYSYCVY(this.$valueRange.getStart().floatValue(), this.$valueRange.getEndInclusive().floatValue(), i12 / (this.$steps + 1));
                        float f12 = fAXYSYCVY - fCoerceIn;
                        if (Math.abs(f12) <= fAbs) {
                            fAbs = Math.abs(f12);
                            f11 = fAXYSYCVY;
                        }
                        if (i12 == i10) {
                            break;
                        }
                        i12++;
                    }
                    fCoerceIn = f11;
                }
                if (fCoerceIn != this.$coerced) {
                    this.$onValueChange.invoke(Float.valueOf(fCoerceIn));
                    Function0<Unit> function0 = this.$onValueChangeFinished;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public Lx1jI(boolean z10, ClosedFloatingPointRange<Float> closedFloatingPointRange, int i10, float f10, Function1<? super Float, Unit> function1, Function0<Unit> function0) {
            super(1);
            this.$enabled = z10;
            this.$valueRange = closedFloatingPointRange;
            this.$steps = i10;
            this.$coerced = f10;
            this.$onValueChange = function1;
            this.$onValueChangeFinished = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
            if (!this.$enabled) {
                androidx.compose.ui.semantics.AXWzg4r.qLLw0g(xR9Xco);
            }
            androidx.compose.ui.semantics.AXWzg4r.gbFHS2(xR9Xco, null, new MY3jR(this.$valueRange, this.$steps, this.$coerced, this.$onValueChange, this.$onValueChangeFinished), 1, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        final /* synthetic */ Function1<Float, Float> $scaleToOffset;
        final /* synthetic */ ClosedFloatingPointRange<Float> $trackRange;
        final /* synthetic */ float $value;
        final /* synthetic */ ClosedFloatingPointRange<Float> $valueRange;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $valueState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(ClosedFloatingPointRange<Float> closedFloatingPointRange, Function1<? super Float, Float> function1, float f10, androidx.compose.runtime.FjjWA4N fjjWA4N, ClosedFloatingPointRange<Float> closedFloatingPointRange2) {
            super(0);
            this.$valueRange = closedFloatingPointRange;
            this.$scaleToOffset = function1;
            this.$value = f10;
            this.$valueState = fjjWA4N;
            this.$trackRange = closedFloatingPointRange2;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m150invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m150invoke() {
            float fFloatValue = (this.$valueRange.getEndInclusive().floatValue() - this.$valueRange.getStart().floatValue()) / 1000;
            float fFloatValue2 = this.$scaleToOffset.invoke(Float.valueOf(this.$value)).floatValue();
            if (Math.abs(fFloatValue2 - ((Number) this.$valueState.getValue()).floatValue()) <= fFloatValue || !this.$trackRange.contains((Comparable) this.$valueState.getValue())) {
                return;
            }
            this.$valueState.setValue(Float.valueOf(fFloatValue2));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ BcXKTU $colors;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $interactionSource;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ float $positionFraction;
        final /* synthetic */ List<Float> $tickFractions;
        final /* synthetic */ float $width;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(boolean z10, float f10, List<Float> list, BcXKTU bcXKTU, float f11, androidx.compose.foundation.interaction.VVpVRy vVpVRy, androidx.compose.ui.JQAVH jqavh, int i10) {
            super(2);
            this.$enabled = z10;
            this.$positionFraction = f10;
            this.$tickFractions = list;
            this.$colors = bcXKTU;
            this.$width = f11;
            this.$interactionSource = vVpVRy;
            this.$modifier = jqavh;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            ZIAa4n.eLbhX59K(this.$enabled, this.$positionFraction, this.$tickFractions, this.$colors, this.$width, this.$interactionSource, this.$modifier, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function3 {
        final /* synthetic */ BcXKTU $colors;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $interactionSource;
        final /* synthetic */ Function0<Unit> $onValueChangeFinished;
        final /* synthetic */ QwG7ExJ $onValueChangeState;
        final /* synthetic */ List<Float> $tickFractions;
        final /* synthetic */ float $value;
        final /* synthetic */ ClosedFloatingPointRange<Float> $valueRange;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function3 {
            final /* synthetic */ QwG7ExJ $gestureEndAction;
            /* synthetic */ float F$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(QwG7ExJ qwG7ExJ, Continuation<? super AAnYcst> continuation) {
                super(3, continuation);
                this.$gestureEndAction = qwG7ExJ;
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
                ((Function1) this.$gestureEndAction.getValue()).invoke(Boxing.boxFloat(this.F$0));
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, float f10, Continuation<? super Unit> continuation) {
                AAnYcst aAnYcst = new AAnYcst(this.$gestureEndAction, continuation);
                aAnYcst.F$0 = f10;
                return aAnYcst.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends Lambda implements Function1 {
            final /* synthetic */ Wg91SLQ $draggableState;
            final /* synthetic */ Ref.FloatRef $maxPx;
            final /* synthetic */ Ref.FloatRef $minPx;
            final /* synthetic */ Function0<Unit> $onValueChangeFinished;
            final /* synthetic */ androidx.compose.runtime.BcXKTU $rawOffset;
            final /* synthetic */ kotlinx.coroutines.QLaNltKD $scope;
            final /* synthetic */ List<Float> $tickFractions;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ float $current;
                final /* synthetic */ Wg91SLQ $draggableState;
                final /* synthetic */ Function0<Unit> $onValueChangeFinished;
                final /* synthetic */ float $target;
                final /* synthetic */ float $velocity;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MY3jR(Wg91SLQ wg91SLQ, float f10, float f11, float f12, Function0<Unit> function0, Continuation<? super MY3jR> continuation) {
                    super(2, continuation);
                    this.$draggableState = wg91SLQ;
                    this.$current = f10;
                    this.$target = f11;
                    this.$velocity = f12;
                    this.$onValueChangeFinished = function0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new MY3jR(this.$draggableState, this.$current, this.$target, this.$velocity, this.$onValueChangeFinished, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Wg91SLQ wg91SLQ = this.$draggableState;
                        float f10 = this.$current;
                        float f11 = this.$target;
                        float f12 = this.$velocity;
                        this.label = 1;
                        if (ZIAa4n.mTWLV(wg91SLQ, f10, f11, f12, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Function0<Unit> function0 = this.$onValueChangeFinished;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LNd998w(androidx.compose.runtime.BcXKTU bcXKTU, List<Float> list, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, kotlinx.coroutines.QLaNltKD qLaNltKD, Wg91SLQ wg91SLQ, Function0<Unit> function0) {
                super(1);
                this.$rawOffset = bcXKTU;
                this.$tickFractions = list;
                this.$minPx = floatRef;
                this.$maxPx = floatRef2;
                this.$scope = qLaNltKD;
                this.$draggableState = wg91SLQ;
                this.$onValueChangeFinished = function0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f10) {
                Function0<Unit> function0;
                float fEszJ2B0a = this.$rawOffset.eszJ2B0a();
                float fBsO5Vo = ZIAa4n.bsO5Vo(fEszJ2B0a, this.$tickFractions, this.$minPx.element, this.$maxPx.element);
                if (fEszJ2B0a != fBsO5Vo) {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(this.$scope, null, null, new MY3jR(this.$draggableState, fEszJ2B0a, fBsO5Vo, f10, this.$onValueChangeFinished, null), 3, null);
                } else {
                    if (this.$draggableState.dUI84() || (function0 = this.$onValueChangeFinished) == null) {
                        return;
                    }
                    function0.invoke();
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function1 {
            final /* synthetic */ Ref.FloatRef $maxPx;
            final /* synthetic */ Ref.FloatRef $minPx;
            final /* synthetic */ ClosedFloatingPointRange<Float> $valueRange;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(ClosedFloatingPointRange<Float> closedFloatingPointRange, Ref.FloatRef floatRef, Ref.FloatRef floatRef2) {
                super(1, Intrinsics.Kotlin.class, "scaleToOffset", "invoke$scaleToOffset(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;F)F", 0);
                this.$valueRange = closedFloatingPointRange;
                this.$minPx = floatRef;
                this.$maxPx = floatRef2;
            }

            public final Float invoke(float f10) {
                return Float.valueOf(RFQ3AA8.invoke$scaleToOffset(this.$valueRange, this.$minPx, this.$maxPx, f10));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).floatValue());
            }
        }

        /* JADX INFO: renamed from: androidx.compose.material.ZIAa4n$RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0453RFQ3AA8 extends Lambda implements Function1 {
            final /* synthetic */ Ref.FloatRef $maxPx;
            final /* synthetic */ Ref.FloatRef $minPx;
            final /* synthetic */ QwG7ExJ $onValueChangeState;
            final /* synthetic */ androidx.compose.runtime.BcXKTU $pressOffset;
            final /* synthetic */ androidx.compose.runtime.BcXKTU $rawOffset;
            final /* synthetic */ ClosedFloatingPointRange<Float> $valueRange;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0453RFQ3AA8(androidx.compose.runtime.BcXKTU bcXKTU, androidx.compose.runtime.BcXKTU bcXKTU2, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, QwG7ExJ qwG7ExJ, ClosedFloatingPointRange<Float> closedFloatingPointRange) {
                super(1);
                this.$rawOffset = bcXKTU;
                this.$pressOffset = bcXKTU2;
                this.$minPx = floatRef;
                this.$maxPx = floatRef2;
                this.$onValueChangeState = qwG7ExJ;
                this.$valueRange = closedFloatingPointRange;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f10) {
                androidx.compose.runtime.BcXKTU bcXKTU = this.$rawOffset;
                bcXKTU.mTWLV(bcXKTU.eszJ2B0a() + f10 + this.$pressOffset.eszJ2B0a());
                this.$pressOffset.mTWLV(0.0f);
                ((Function1) this.$onValueChangeState.getValue()).invoke(Float.valueOf(RFQ3AA8.invoke$scaleToUserValue(this.$minPx, this.$maxPx, this.$valueRange, RangesKt.coerceIn(this.$rawOffset.eszJ2B0a(), this.$minPx.element, this.$maxPx.element))));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(ClosedFloatingPointRange<Float> closedFloatingPointRange, float f10, List<Float> list, Function0<Unit> function0, androidx.compose.foundation.interaction.VVpVRy vVpVRy, boolean z10, BcXKTU bcXKTU, QwG7ExJ qwG7ExJ) {
            super(3);
            this.$valueRange = closedFloatingPointRange;
            this.$value = f10;
            this.$tickFractions = list;
            this.$onValueChangeFinished = function0;
            this.$interactionSource = vVpVRy;
            this.$enabled = z10;
            this.$colors = bcXKTU;
            this.$onValueChangeState = qwG7ExJ;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float invoke$scaleToOffset(ClosedFloatingPointRange<Float> closedFloatingPointRange, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, float f10) {
            return ZIAa4n.rtsRj(closedFloatingPointRange.getStart().floatValue(), closedFloatingPointRange.getEndInclusive().floatValue(), f10, floatRef.element, floatRef2.element);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float invoke$scaleToUserValue(Ref.FloatRef floatRef, Ref.FloatRef floatRef2, ClosedFloatingPointRange<Float> closedFloatingPointRange, float f10) {
            return ZIAa4n.rtsRj(floatRef.element, floatRef2.element, f10, closedFloatingPointRange.getStart().floatValue(), closedFloatingPointRange.getEndInclusive().floatValue());
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((androidx.compose.foundation.layout.SFMiYa) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa, androidx.compose.runtime.SFMiYa sFMiYa2, int i10) {
            androidx.compose.foundation.layout.SFMiYa sFMiYa3;
            int i11;
            Ref.FloatRef floatRef;
            Ref.FloatRef floatRef2;
            Wg91SLQ wg91SLQ;
            Ref.FloatRef floatRef3;
            Ref.FloatRef floatRef4;
            if ((i10 & 6) == 0) {
                sFMiYa3 = sFMiYa;
                i11 = i10 | (sFMiYa2.mTWLV(sFMiYa3) ? 4 : 2);
            } else {
                sFMiYa3 = sFMiYa;
                i11 = i10;
            }
            if ((i11 & 19) == 18 && sFMiYa2.aXYSYCVY()) {
                sFMiYa2.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2085116814, i11, -1, "androidx.compose.material.Slider.<anonymous> (Slider.kt:181)");
            }
            boolean z10 = sFMiYa2.gA0EO(androidx.compose.ui.platform.CuakH3s9.q1ORKN()) == fxz8mb.AXWzg4r.Rtl;
            float fQ1ORKN = fxz8mb.AAnYcst.q1ORKN(sFMiYa3.zDWsfFRp());
            Ref.FloatRef floatRef5 = new Ref.FloatRef();
            Ref.FloatRef floatRef6 = new Ref.FloatRef();
            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa2.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            floatRef5.element = Math.max(fQ1ORKN - lNd998w.wsnPLH(ZIAa4n.jAM6dcNA()), 0.0f);
            floatRef6.element = Math.min(lNd998w.wsnPLH(ZIAa4n.jAM6dcNA()), floatRef5.element);
            Object objSgXstV = sFMiYa2.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                Object aliKj1I = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYa2));
                sFMiYa2.z3luKc(aliKj1I);
                objSgXstV = aliKj1I;
            }
            kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a();
            float f10 = this.$value;
            ClosedFloatingPointRange<Float> closedFloatingPointRange = this.$valueRange;
            Object objSgXstV2 = sFMiYa2.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(invoke$scaleToOffset(closedFloatingPointRange, floatRef6, floatRef5, f10));
                sFMiYa2.z3luKc(objSgXstV2);
            }
            androidx.compose.runtime.BcXKTU bcXKTU = (androidx.compose.runtime.BcXKTU) objSgXstV2;
            Object objSgXstV3 = sFMiYa2.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                sFMiYa2.z3luKc(objSgXstV3);
            }
            androidx.compose.runtime.BcXKTU bcXKTU2 = (androidx.compose.runtime.BcXKTU) objSgXstV3;
            boolean zOyaOvpOs = sFMiYa2.oyaOvpOs(floatRef6.element) | sFMiYa2.oyaOvpOs(floatRef5.element) | sFMiYa2.mTWLV(this.$valueRange);
            QwG7ExJ qwG7ExJ = this.$onValueChangeState;
            ClosedFloatingPointRange<Float> closedFloatingPointRange2 = this.$valueRange;
            Object objSgXstV4 = sFMiYa2.sgXstV();
            if (zOyaOvpOs || objSgXstV4 == mY3jR.eszJ2B0a()) {
                floatRef = floatRef6;
                floatRef2 = floatRef5;
                objSgXstV4 = new Wg91SLQ(new C0453RFQ3AA8(bcXKTU, bcXKTU2, floatRef6, floatRef5, qwG7ExJ, closedFloatingPointRange2));
                sFMiYa2.z3luKc(objSgXstV4);
            } else {
                floatRef2 = floatRef5;
                floatRef = floatRef6;
            }
            Wg91SLQ wg91SLQ2 = (Wg91SLQ) objSgXstV4;
            boolean zMTWLV = sFMiYa2.mTWLV(this.$valueRange) | sFMiYa2.oyaOvpOs(floatRef.element) | sFMiYa2.oyaOvpOs(floatRef2.element);
            ClosedFloatingPointRange<Float> closedFloatingPointRange3 = this.$valueRange;
            Object objSgXstV5 = sFMiYa2.sgXstV();
            if (zMTWLV || objSgXstV5 == mY3jR.eszJ2B0a()) {
                objSgXstV5 = new MY3jR(closedFloatingPointRange3, floatRef, floatRef2);
                sFMiYa2.z3luKc(objSgXstV5);
            }
            ZIAa4n.eszJ2B0a((Function1) ((KFunction) objSgXstV5), this.$valueRange, RangesKt.rangeTo(floatRef.element, floatRef2.element), bcXKTU, this.$value, sFMiYa2, 3072);
            boolean zANB31q = sFMiYa2.aNB31q(this.$tickFractions) | sFMiYa2.oyaOvpOs(floatRef.element) | sFMiYa2.oyaOvpOs(floatRef2.element) | sFMiYa2.aNB31q(qLaNltKDEszJ2B0a) | sFMiYa2.aNB31q(wg91SLQ2) | sFMiYa2.mTWLV(this.$onValueChangeFinished);
            List<Float> list = this.$tickFractions;
            Function0<Unit> function0 = this.$onValueChangeFinished;
            Object objSgXstV6 = sFMiYa2.sgXstV();
            if (zANB31q || objSgXstV6 == mY3jR.eszJ2B0a()) {
                wg91SLQ = wg91SLQ2;
                Ref.FloatRef floatRef7 = floatRef2;
                Ref.FloatRef floatRef8 = floatRef;
                Object lNd998w2 = new LNd998w(bcXKTU, list, floatRef8, floatRef7, qLaNltKDEszJ2B0a, wg91SLQ, function0);
                floatRef3 = floatRef8;
                floatRef4 = floatRef7;
                sFMiYa2.z3luKc(lNd998w2);
                objSgXstV6 = lNd998w2;
            } else {
                floatRef4 = floatRef2;
                floatRef3 = floatRef;
                wg91SLQ = wg91SLQ2;
            }
            QwG7ExJ qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA((Function1) objSgXstV6, sFMiYa2, 0);
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhN84TFkA9 = ZIAa4n.n84TFkA9(mY3jR2, wg91SLQ, this.$interactionSource, fQ1ORKN, z10, bcXKTU, qwG7ExJJAM6dcNA, bcXKTU2, this.$enabled);
            androidx.compose.foundation.gestures.AliKj1I aliKj1I2 = androidx.compose.foundation.gestures.AliKj1I.Horizontal;
            boolean zDUI84 = wg91SLQ.dUI84();
            boolean z11 = this.$enabled;
            boolean z12 = z10;
            androidx.compose.foundation.interaction.VVpVRy vVpVRy = this.$interactionSource;
            boolean zMTWLV2 = sFMiYa2.mTWLV(qwG7ExJJAM6dcNA);
            Object objSgXstV7 = sFMiYa2.sgXstV();
            if (zMTWLV2 || objSgXstV7 == mY3jR.eszJ2B0a()) {
                objSgXstV7 = new AAnYcst(qwG7ExJJAM6dcNA, null);
                sFMiYa2.z3luKc(objSgXstV7);
            }
            ZIAa4n.eLbhX59K(this.$enabled, ZIAa4n.rJCQt16(this.$valueRange.getStart().floatValue(), this.$valueRange.getEndInclusive().floatValue(), RangesKt.coerceIn(this.$value, this.$valueRange.getStart().floatValue(), this.$valueRange.getEndInclusive().floatValue())), this.$tickFractions, this.$colors, floatRef4.element - floatRef3.element, this.$interactionSource, jqavhN84TFkA9.ivfTYNl(androidx.compose.foundation.gestures.JmXmcSi.oZ7qYn(mY3jR2, wg91SLQ, aliKj1I2, z11, vVpVRy, zDUI84, null, (Function3) objSgXstV7, z12, 32, null)), sFMiYa2, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends Lambda implements Function3 {
        final /* synthetic */ androidx.compose.foundation.gestures.XR9Xco $draggableState;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ QwG7ExJ $gestureEndAction;
        final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $interactionSource;
        final /* synthetic */ boolean $isRtl;
        final /* synthetic */ float $maxPx;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $pressOffset;
        final /* synthetic */ QwG7ExJ $rawOffset;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.foundation.gestures.XR9Xco $draggableState;
            final /* synthetic */ QwG7ExJ $gestureEndAction;
            final /* synthetic */ boolean $isRtl;
            final /* synthetic */ float $maxPx;
            final /* synthetic */ androidx.compose.runtime.FjjWA4N $pressOffset;
            final /* synthetic */ QwG7ExJ $rawOffset;
            final /* synthetic */ kotlinx.coroutines.QLaNltKD $scope;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst extends Lambda implements Function1 {
                final /* synthetic */ androidx.compose.foundation.gestures.XR9Xco $draggableState;
                final /* synthetic */ QwG7ExJ $gestureEndAction;
                final /* synthetic */ kotlinx.coroutines.QLaNltKD $scope;

                /* JADX INFO: renamed from: androidx.compose.material.ZIAa4n$VVpVRy$MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C0454MY3jR extends SuspendLambda implements Function2 {
                    final /* synthetic */ androidx.compose.foundation.gestures.XR9Xco $draggableState;
                    final /* synthetic */ QwG7ExJ $gestureEndAction;
                    int label;

                    /* JADX INFO: renamed from: androidx.compose.material.ZIAa4n$VVpVRy$MY3jR$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: Obfuscated */
                    public static final class C0455MY3jR extends SuspendLambda implements Function2 {
                        private /* synthetic */ Object L$0;
                        int label;

                        public C0455MY3jR(Continuation<? super C0455MY3jR> continuation) {
                            super(2, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            C0455MY3jR c0455MY3jR = new C0455MY3jR(continuation);
                            c0455MY3jR.L$0 = obj;
                            return c0455MY3jR;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(androidx.compose.foundation.gestures.NUIvmoc nUIvmoc, Continuation<? super Unit> continuation) {
                            return ((C0455MY3jR) create(nUIvmoc, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.label != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            ((androidx.compose.foundation.gestures.NUIvmoc) this.L$0).eszJ2B0a(0.0f);
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0454MY3jR(androidx.compose.foundation.gestures.XR9Xco xR9Xco, QwG7ExJ qwG7ExJ, Continuation<? super C0454MY3jR> continuation) {
                        super(2, continuation);
                        this.$draggableState = xR9Xco;
                        this.$gestureEndAction = qwG7ExJ;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C0454MY3jR(this.$draggableState, this.$gestureEndAction, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i10 = this.label;
                        if (i10 == 0) {
                            ResultKt.throwOnFailure(obj);
                            androidx.compose.foundation.gestures.XR9Xco xR9Xco = this.$draggableState;
                            androidx.compose.foundation.ZQB7k zQB7k = androidx.compose.foundation.ZQB7k.UserInput;
                            C0455MY3jR c0455MY3jR = new C0455MY3jR(null);
                            this.label = 1;
                            if (xR9Xco.aXYSYCVY(zQB7k, c0455MY3jR, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        ((Function1) this.$gestureEndAction.getValue()).invoke(Boxing.boxFloat(0.0f));
                        return Unit.INSTANCE;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                        return ((C0454MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AAnYcst(kotlinx.coroutines.QLaNltKD qLaNltKD, androidx.compose.foundation.gestures.XR9Xco xR9Xco, QwG7ExJ qwG7ExJ) {
                    super(1);
                    this.$scope = qLaNltKD;
                    this.$draggableState = xR9Xco;
                    this.$gestureEndAction = qwG7ExJ;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m151invokek4lQ0M(((fu36n3.W7Cnq5) obj).bsO5Vo());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
                public final void m151invokek4lQ0M(long j10) {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(this.$scope, null, null, new C0454MY3jR(this.$draggableState, this.$gestureEndAction, null), 3, null);
                }
            }

            /* JADX INFO: renamed from: androidx.compose.material.ZIAa4n$VVpVRy$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0456MY3jR extends SuspendLambda implements Function3 {
                final /* synthetic */ boolean $isRtl;
                final /* synthetic */ float $maxPx;
                final /* synthetic */ androidx.compose.runtime.FjjWA4N $pressOffset;
                final /* synthetic */ QwG7ExJ $rawOffset;
                /* synthetic */ long J$0;
                private /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0456MY3jR(boolean z10, float f10, androidx.compose.runtime.FjjWA4N fjjWA4N, QwG7ExJ qwG7ExJ, Continuation<? super C0456MY3jR> continuation) {
                    super(3, continuation);
                    this.$isRtl = z10;
                    this.$maxPx = f10;
                    this.$pressOffset = fjjWA4N;
                    this.$rawOffset = qwG7ExJ;
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return m152invoked4ec7I((androidx.compose.foundation.gestures.ItX6BnZf) obj, ((fu36n3.W7Cnq5) obj2).bsO5Vo(), (Continuation) obj3);
                }

                /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
                public final Object m152invoked4ec7I(androidx.compose.foundation.gestures.ItX6BnZf itX6BnZf, long j10, Continuation<? super Unit> continuation) {
                    C0456MY3jR c0456MY3jR = new C0456MY3jR(this.$isRtl, this.$maxPx, this.$pressOffset, this.$rawOffset, continuation);
                    c0456MY3jR.L$0 = itX6BnZf;
                    c0456MY3jR.J$0 = j10;
                    return c0456MY3jR.invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    try {
                        if (i10 == 0) {
                            ResultKt.throwOnFailure(obj);
                            androidx.compose.foundation.gestures.ItX6BnZf itX6BnZf = (androidx.compose.foundation.gestures.ItX6BnZf) this.L$0;
                            long j10 = this.J$0;
                            this.$pressOffset.setValue(Boxing.boxFloat((this.$isRtl ? this.$maxPx - fu36n3.W7Cnq5.uTIfLNK0(j10) : fu36n3.W7Cnq5.uTIfLNK0(j10)) - ((Number) this.$rawOffset.getValue()).floatValue()));
                            this.label = 1;
                            if (itX6BnZf.dSqtT(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                    } catch (androidx.compose.foundation.gestures.RkdvoZ unused) {
                        this.$pressOffset.setValue(Boxing.boxFloat(0.0f));
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(boolean z10, float f10, androidx.compose.runtime.FjjWA4N fjjWA4N, QwG7ExJ qwG7ExJ, kotlinx.coroutines.QLaNltKD qLaNltKD, androidx.compose.foundation.gestures.XR9Xco xR9Xco, QwG7ExJ qwG7ExJ2, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$isRtl = z10;
                this.$maxPx = f10;
                this.$pressOffset = fjjWA4N;
                this.$rawOffset = qwG7ExJ;
                this.$scope = qLaNltKD;
                this.$draggableState = xR9Xco;
                this.$gestureEndAction = qwG7ExJ2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.$isRtl, this.$maxPx, this.$pressOffset, this.$rawOffset, this.$scope, this.$draggableState, this.$gestureEndAction, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(rNKsLmd, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd = (androidx.compose.ui.input.pointer.RNKsLmd) this.L$0;
                    C0456MY3jR c0456MY3jR = new C0456MY3jR(this.$isRtl, this.$maxPx, this.$pressOffset, this.$rawOffset, null);
                    AAnYcst aAnYcst = new AAnYcst(this.$scope, this.$draggableState, this.$gestureEndAction);
                    this.label = 1;
                    if (androidx.compose.foundation.gestures.YcaGN.zPJpxWz(rNKsLmd, null, null, c0456MY3jR, aAnYcst, this, 3, null) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(boolean z10, androidx.compose.foundation.gestures.XR9Xco xR9Xco, androidx.compose.foundation.interaction.VVpVRy vVpVRy, float f10, boolean z11, androidx.compose.runtime.FjjWA4N fjjWA4N, QwG7ExJ qwG7ExJ, QwG7ExJ qwG7ExJ2) {
            super(3);
            this.$enabled = z10;
            this.$draggableState = xR9Xco;
            this.$interactionSource = vVpVRy;
            this.$maxPx = f10;
            this.$isRtl = z11;
            this.$pressOffset = fjjWA4N;
            this.$rawOffset = qwG7ExJ;
            this.$gestureEndAction = qwG7ExJ2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((androidx.compose.ui.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final androidx.compose.ui.JQAVH invoke(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            sFMiYa.rJCQt16(1945228890);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1945228890, i10, -1, "androidx.compose.material.sliderTapModifier.<anonymous> (Slider.kt:915)");
            }
            if (this.$enabled) {
                sFMiYa.rJCQt16(-398958937);
                Object objSgXstV = sFMiYa.sgXstV();
                androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    Object aliKj1I = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYa));
                    sFMiYa.z3luKc(aliKj1I);
                    objSgXstV = aliKj1I;
                }
                kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a();
                Object[] objArr = {this.$draggableState, this.$interactionSource, Float.valueOf(this.$maxPx), Boolean.valueOf(this.$isRtl)};
                boolean zRtsRj = sFMiYa.rtsRj(this.$isRtl) | sFMiYa.oyaOvpOs(this.$maxPx) | sFMiYa.mTWLV(this.$pressOffset) | sFMiYa.mTWLV(this.$rawOffset) | sFMiYa.aNB31q(qLaNltKDEszJ2B0a) | sFMiYa.aNB31q(this.$draggableState) | sFMiYa.mTWLV(this.$gestureEndAction);
                boolean z10 = this.$isRtl;
                float f10 = this.$maxPx;
                androidx.compose.runtime.FjjWA4N fjjWA4N = this.$pressOffset;
                QwG7ExJ qwG7ExJ = this.$rawOffset;
                androidx.compose.foundation.gestures.XR9Xco xR9Xco = this.$draggableState;
                QwG7ExJ qwG7ExJ2 = this.$gestureEndAction;
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zRtsRj || objSgXstV2 == mY3jR.eszJ2B0a()) {
                    Object mY3jR2 = new MY3jR(z10, f10, fjjWA4N, qwG7ExJ, qLaNltKDEszJ2B0a, xR9Xco, qwG7ExJ2, null);
                    sFMiYa.z3luKc(mY3jR2);
                    objSgXstV2 = mY3jR2;
                }
                jqavh = androidx.compose.ui.input.pointer.BgOcqi.ivfTYNl(jqavh, objArr, (Function2) objSgXstV2);
                sFMiYa.uYRSwDm();
            } else {
                sFMiYa.rJCQt16(-397959404);
                sFMiYa.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return jqavh;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ BcXKTU $colors;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $interactionSource;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ float $offset;
        final /* synthetic */ androidx.compose.foundation.layout.Lx1jI $this_SliderThumb;
        final /* synthetic */ float $thumbSize;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(androidx.compose.foundation.layout.Lx1jI lx1jI, androidx.compose.ui.JQAVH jqavh, float f10, androidx.compose.foundation.interaction.VVpVRy vVpVRy, BcXKTU bcXKTU, boolean z10, float f11, int i10) {
            super(2);
            this.$this_SliderThumb = lx1jI;
            this.$modifier = jqavh;
            this.$offset = f10;
            this.$interactionSource = vVpVRy;
            this.$colors = bcXKTU;
            this.$enabled = z10;
            this.$thumbSize = f11;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            ZIAa4n.zDWsfFRp(this.$this_SliderThumb, this.$modifier, this.$offset, this.$interactionSource, this.$colors, this.$enabled, this.$thumbSize, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $interactionSource;
        final /* synthetic */ androidx.compose.runtime.snapshots.Jg4Z0Io9 $interactions;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ androidx.compose.runtime.snapshots.Jg4Z0Io9 njNibPNp;

            public MY3jR(androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9) {
                this.njNibPNp = jg4Z0Io9;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.compose.foundation.interaction.JQAVH jqavh, Continuation continuation) {
                if (jqavh instanceof androidx.compose.foundation.interaction.U080F.AAnYcst) {
                    this.njNibPNp.add(jqavh);
                } else if (jqavh instanceof androidx.compose.foundation.interaction.U080F.RFQ3AA8) {
                    this.njNibPNp.remove(((androidx.compose.foundation.interaction.U080F.RFQ3AA8) jqavh).eszJ2B0a());
                } else if (jqavh instanceof androidx.compose.foundation.interaction.U080F.MY3jR) {
                    this.njNibPNp.remove(((androidx.compose.foundation.interaction.U080F.MY3jR) jqavh).eszJ2B0a());
                } else if (jqavh instanceof androidx.compose.foundation.interaction.AAnYcst) {
                    this.njNibPNp.add(jqavh);
                } else if (jqavh instanceof androidx.compose.foundation.interaction.RFQ3AA8) {
                    this.njNibPNp.remove(((androidx.compose.foundation.interaction.RFQ3AA8) jqavh).eszJ2B0a());
                } else if (jqavh instanceof androidx.compose.foundation.interaction.MY3jR) {
                    this.njNibPNp.remove(((androidx.compose.foundation.interaction.MY3jR) jqavh).eszJ2B0a());
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(androidx.compose.foundation.interaction.VVpVRy vVpVRy, androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$interactionSource = vVpVRy;
            this.$interactions = jg4Z0Io9;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new XbU7b(this.$interactionSource, this.$interactions, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWELbhX59K = this.$interactionSource.eLbhX59K();
                MY3jR mY3jR = new MY3jR(this.$interactions);
                this.label = 1;
                if (hicDZWELbhX59K.collect(mY3jR, this) == coroutine_suspended) {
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
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(48);
        osx7Pl0E = fQLLw0g;
        float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(144);
        dUI84 = fQLLw0g2;
        oZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.eImdmIyv(androidx.compose.ui.JQAVH.eszJ2B0a, fQLLw0g2, 0.0f, 2, null), 0.0f, fQLLw0g, 1, null);
        rjljd6i = new androidx.compose.animation.core.AjKBk(100, 0, null, 6, null);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0117  */
    /* JADX WARN: Code duplicated, block: B:104:0x012c  */
    /* JADX WARN: Code duplicated, block: B:106:0x013a  */
    /* JADX WARN: Code duplicated, block: B:116:0x015f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x0161  */
    /* JADX WARN: Code duplicated, block: B:119:0x0166  */
    /* JADX WARN: Code duplicated, block: B:122:0x016b  */
    /* JADX WARN: Code duplicated, block: B:123:0x0175  */
    /* JADX WARN: Code duplicated, block: B:125:0x0178  */
    /* JADX WARN: Code duplicated, block: B:126:0x017a  */
    /* JADX WARN: Code duplicated, block: B:129:0x017e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0181  */
    /* JADX WARN: Code duplicated, block: B:133:0x0186  */
    /* JADX WARN: Code duplicated, block: B:136:0x018c  */
    /* JADX WARN: Code duplicated, block: B:137:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:140:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:142:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:144:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:146:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:148:0x0204  */
    /* JADX WARN: Code duplicated, block: B:150:0x0211  */
    /* JADX WARN: Code duplicated, block: B:151:0x0214  */
    /* JADX WARN: Code duplicated, block: B:154:0x021c  */
    /* JADX WARN: Code duplicated, block: B:156:0x0224  */
    /* JADX WARN: Code duplicated, block: B:159:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:163:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:165:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00da  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:94:0x0102 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x0109  */
    public static final void aXYSYCVY(float f10, Function1 function1, androidx.compose.ui.JQAVH jqavh, boolean z10, ClosedFloatingPointRange closedFloatingPointRange, int i10, Function0 function0, androidx.compose.foundation.interaction.VVpVRy vVpVRy, BcXKTU bcXKTU, androidx.compose.runtime.SFMiYa sFMiYa, int i11, int i12) {
        float f11;
        int i13;
        androidx.compose.ui.JQAVH jqavh2;
        int i14;
        boolean z11;
        int i15;
        ClosedFloatingPointRange closedFloatingPointRange2;
        int i16;
        int i17;
        int i18;
        int i19;
        Function0 function2;
        int i20;
        int i21;
        int i22;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        ClosedFloatingPointRange closedFloatingPointRangeRangeTo;
        int i23;
        Function0 function3;
        androidx.compose.foundation.interaction.VVpVRy vVpVRy2;
        int i24;
        BcXKTU bcXKTUEszJ2B0a;
        boolean z12;
        Function0 function4;
        androidx.compose.foundation.interaction.VVpVRy vVpVRy3;
        boolean z13;
        Object objSgXstV;
        androidx.compose.ui.JQAVH jqavh3;
        boolean z14;
        ClosedFloatingPointRange closedFloatingPointRange3;
        Function0 function5;
        BcXKTU bcXKTU2;
        Object objSgXstV2;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1962335196);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
            f11 = f10;
        } else if ((i11 & 6) == 0) {
            f11 = f10;
            i13 = (sFMiYaMK94T.oyaOvpOs(f11) ? 4 : 2) | i11;
        } else {
            f11 = f10;
            i13 = i11;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(function1) ? 32 : 16;
        }
        int i25 = i12 & 4;
        if (i25 == 0) {
            if ((i11 & 384) == 0) {
                jqavh2 = jqavh;
                i13 |= sFMiYaMK94T.mTWLV(jqavh2) ? 256 : 128;
            }
            i14 = i12 & 8;
            if (i14 != 0) {
                if ((i11 & 3072) == 0) {
                    z11 = z10;
                    if (sFMiYaMK94T.rtsRj(z11)) {
                        i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i13 |= i15;
                }
                if ((i11 & 24576) == 0) {
                    if ((i12 & 16) == 0) {
                        closedFloatingPointRange2 = closedFloatingPointRange;
                        int i26 = sFMiYaMK94T.mTWLV(closedFloatingPointRange2) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
                        i13 |= i26;
                    } else {
                        closedFloatingPointRange2 = closedFloatingPointRange;
                    }
                    i13 |= i26;
                } else {
                    closedFloatingPointRange2 = closedFloatingPointRange;
                }
                i16 = i12 & 32;
                if (i16 != 0) {
                    if ((196608 & i11) == 0) {
                        i17 = i10;
                        if (sFMiYaMK94T.n84TFkA9(i17)) {
                            i18 = 131072;
                        } else {
                            i18 = 65536;
                        }
                        i13 |= i18;
                    }
                    i19 = i12 & 64;
                    if (i19 != 0) {
                        i13 |= 1572864;
                        function2 = function0;
                    } else {
                        function2 = function0;
                        if ((i11 & 1572864) == 0) {
                            if (sFMiYaMK94T.aNB31q(function2)) {
                                i20 = 1048576;
                            } else {
                                i20 = 524288;
                            }
                            i13 |= i20;
                        }
                    }
                    i21 = i12 & 128;
                    if (i21 != 0) {
                        i13 |= 12582912;
                    } else if ((i11 & 12582912) == 0) {
                        if (sFMiYaMK94T.mTWLV(vVpVRy)) {
                            i22 = 8388608;
                        } else {
                            i22 = 4194304;
                        }
                        i13 |= i22;
                    }
                    if ((i11 & 100663296) != 0) {
                        i13 |= ((i12 & 256) == 0 || !sFMiYaMK94T.mTWLV(bcXKTU)) ? 33554432 : 67108864;
                    }
                    sFMiYa2 = sFMiYaMK94T;
                    if ((i13 & 38347923) == 38347922 || !sFMiYa2.aXYSYCVY()) {
                        sFMiYa2.fIz14cTt();
                        if ((i11 & 1) != 0 || sFMiYa2.q1ORKN()) {
                            if (i25 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if (i14 != 0) {
                                z11 = true;
                            }
                            if ((i12 & 16) != 0) {
                                closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                                i13 &= -57345;
                            } else {
                                closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                            }
                            if (i16 != 0) {
                                i23 = 0;
                            } else {
                                i23 = i17;
                            }
                            if (i19 != 0) {
                                function3 = null;
                            } else {
                                function3 = function2;
                            }
                            vVpVRy2 = i21 == 0 ? vVpVRy : null;
                            if ((i12 & 256) != 0) {
                                i24 = 131072;
                                i13 &= -234881025;
                                z12 = z11;
                                bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                                function4 = function3;
                                closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                            } else {
                                i24 = 131072;
                                bcXKTUEszJ2B0a = bcXKTU;
                                closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                                z12 = z11;
                                function4 = function3;
                            }
                        } else {
                            sFMiYa2.qLLw0g();
                            if ((i12 & 16) != 0) {
                                i13 &= -57345;
                            }
                            if ((i12 & 256) != 0) {
                                i13 &= -234881025;
                            }
                            vVpVRy2 = vVpVRy;
                            bcXKTUEszJ2B0a = bcXKTU;
                            z12 = z11;
                            function4 = function2;
                            i23 = i17;
                            i24 = 131072;
                        }
                        sFMiYa2.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1962335196, i13, -1, "androidx.compose.material.Slider (Slider.kt:159)");
                        }
                        if (vVpVRy2 == null) {
                            sFMiYa2.rJCQt16(246071380);
                            objSgXstV2 = sFMiYa2.sgXstV();
                            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                                sFMiYa2.z3luKc(objSgXstV2);
                            }
                            vVpVRy3 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYa2.rJCQt16(-407704861);
                            sFMiYa2.uYRSwDm();
                            vVpVRy3 = vVpVRy2;
                        }
                        if (i23 < 0) {
                            throw new IllegalArgumentException("steps should be >= 0");
                        }
                        QwG7ExJ qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function1, sFMiYa2, (i13 >> 3) & 14);
                        if ((i13 & 458752) == i24) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        objSgXstV = sFMiYa2.sgXstV();
                        if (z13 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = sMxPLer(i23);
                            sFMiYa2.z3luKc(objSgXstV);
                        }
                        List list = (List) objSgXstV;
                        androidx.compose.ui.JQAVH jqavhELbhX59K = Kuh1mAB7.eLbhX59K(jqavh2);
                        float f12 = eszJ2B0a;
                        float f13 = 2;
                        ClosedFloatingPointRange closedFloatingPointRange4 = closedFloatingPointRange2;
                        boolean z15 = z12;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(FocusableKt.eszJ2B0a(oyaOvpOs(androidx.compose.foundation.layout.Wg91SLQ.rJCQt16(jqavhELbhX59K, fxz8mb.GU39Hcg.qLLw0g(f12 * f13), fxz8mb.GU39Hcg.qLLw0g(f12 * f13), 0.0f, 0.0f, 12, null), f11, z15, function1, function4, closedFloatingPointRange4, i23), z15, vVpVRy3), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2085116814, true, new RFQ3AA8(closedFloatingPointRange4, f10, list, function4, vVpVRy3, z15, bcXKTUEszJ2B0a, qwG7ExJJAM6dcNA), sFMiYa2, 54), sFMiYa2, 3072, 6);
                        sFMiYa2 = sFMiYa2;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh3 = jqavh2;
                        z14 = z15;
                        closedFloatingPointRange3 = closedFloatingPointRange4;
                        function5 = function4;
                        bcXKTU2 = bcXKTUEszJ2B0a;
                    } else {
                        sFMiYa2.qLLw0g();
                        vVpVRy2 = vVpVRy;
                        jqavh3 = jqavh2;
                        z14 = z11;
                        closedFloatingPointRange3 = closedFloatingPointRange2;
                        function5 = function2;
                        i23 = i17;
                        bcXKTU2 = bcXKTU;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new LNd998w(f10, function1, jqavh3, z14, closedFloatingPointRange3, i23, function5, vVpVRy2, bcXKTU2, i11, i12));
                    }
                }
                i13 |= 196608;
                i17 = i10;
                i19 = i12 & 64;
                if (i19 != 0) {
                    i13 |= 1572864;
                    function2 = function0;
                } else {
                    function2 = function0;
                    if ((i11 & 1572864) == 0) {
                        if (sFMiYaMK94T.aNB31q(function2)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i13 |= i20;
                    }
                }
                i21 = i12 & 128;
                if (i21 != 0) {
                    i13 |= 12582912;
                } else if ((i11 & 12582912) == 0) {
                    if (sFMiYaMK94T.mTWLV(vVpVRy)) {
                        i22 = 8388608;
                    } else {
                        i22 = 4194304;
                    }
                    i13 |= i22;
                }
                if ((i11 & 100663296) != 0) {
                    i13 |= ((i12 & 256) == 0 || !sFMiYaMK94T.mTWLV(bcXKTU)) ? 33554432 : 67108864;
                }
                sFMiYa2 = sFMiYaMK94T;
                if ((i13 & 38347923) == 38347922) {
                    sFMiYa2.fIz14cTt();
                    if ((i11 & 1) != 0) {
                        if (i25 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            z11 = true;
                        }
                        if ((i12 & 16) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i13 &= -57345;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                        }
                        if (i16 != 0) {
                            i23 = 0;
                        } else {
                            i23 = i17;
                        }
                        if (i19 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i21 == 0) {
                        }
                        if ((i12 & 256) != 0) {
                            i24 = 131072;
                            i13 &= -234881025;
                            z12 = z11;
                            bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                            function4 = function3;
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        } else {
                            i24 = 131072;
                            bcXKTUEszJ2B0a = bcXKTU;
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                            z12 = z11;
                            function4 = function3;
                        }
                    } else {
                        if (i25 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            z11 = true;
                        }
                        if ((i12 & 16) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i13 &= -57345;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                        }
                        if (i16 != 0) {
                            i23 = 0;
                        } else {
                            i23 = i17;
                        }
                        if (i19 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i21 == 0) {
                        }
                        if ((i12 & 256) != 0) {
                            i24 = 131072;
                            i13 &= -234881025;
                            z12 = z11;
                            bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                            function4 = function3;
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        } else {
                            i24 = 131072;
                            bcXKTUEszJ2B0a = bcXKTU;
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                            z12 = z11;
                            function4 = function3;
                        }
                    }
                    sFMiYa2.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1962335196, i13, -1, "androidx.compose.material.Slider (Slider.kt:159)");
                    }
                    if (vVpVRy2 == null) {
                        sFMiYa2.rJCQt16(246071380);
                        objSgXstV2 = sFMiYa2.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                            sFMiYa2.z3luKc(objSgXstV2);
                        }
                        vVpVRy3 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYa2.rJCQt16(-407704861);
                        sFMiYa2.uYRSwDm();
                        vVpVRy3 = vVpVRy2;
                    }
                    if (i23 < 0) {
                        throw new IllegalArgumentException("steps should be >= 0");
                    }
                    QwG7ExJ qwG7ExJJAM6dcNA2 = SvaBAkIt.jAM6dcNA(function1, sFMiYa2, (i13 >> 3) & 14);
                    if ((i13 & 458752) == i24) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objSgXstV = sFMiYa2.sgXstV();
                    if (z13) {
                        objSgXstV = sMxPLer(i23);
                        sFMiYa2.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = sMxPLer(i23);
                        sFMiYa2.z3luKc(objSgXstV);
                    }
                    List list2 = (List) objSgXstV;
                    androidx.compose.ui.JQAVH jqavhELbhX59K2 = Kuh1mAB7.eLbhX59K(jqavh2);
                    float f14 = eszJ2B0a;
                    float f15 = 2;
                    ClosedFloatingPointRange closedFloatingPointRange5 = closedFloatingPointRange2;
                    boolean z16 = z12;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(FocusableKt.eszJ2B0a(oyaOvpOs(androidx.compose.foundation.layout.Wg91SLQ.rJCQt16(jqavhELbhX59K2, fxz8mb.GU39Hcg.qLLw0g(f14 * f15), fxz8mb.GU39Hcg.qLLw0g(f14 * f15), 0.0f, 0.0f, 12, null), f11, z16, function1, function4, closedFloatingPointRange5, i23), z16, vVpVRy3), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2085116814, true, new RFQ3AA8(closedFloatingPointRange5, f10, list2, function4, vVpVRy3, z16, bcXKTUEszJ2B0a, qwG7ExJJAM6dcNA2), sFMiYa2, 54), sFMiYa2, 3072, 6);
                    sFMiYa2 = sFMiYa2;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh3 = jqavh2;
                    z14 = z16;
                    closedFloatingPointRange3 = closedFloatingPointRange5;
                    function5 = function4;
                    bcXKTU2 = bcXKTUEszJ2B0a;
                } else {
                    sFMiYa2.fIz14cTt();
                    if ((i11 & 1) != 0) {
                        if (i25 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            z11 = true;
                        }
                        if ((i12 & 16) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i13 &= -57345;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                        }
                        if (i16 != 0) {
                            i23 = 0;
                        } else {
                            i23 = i17;
                        }
                        if (i19 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i21 == 0) {
                        }
                        if ((i12 & 256) != 0) {
                            i24 = 131072;
                            i13 &= -234881025;
                            z12 = z11;
                            bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                            function4 = function3;
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        } else {
                            i24 = 131072;
                            bcXKTUEszJ2B0a = bcXKTU;
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                            z12 = z11;
                            function4 = function3;
                        }
                    } else {
                        if (i25 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            z11 = true;
                        }
                        if ((i12 & 16) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i13 &= -57345;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                        }
                        if (i16 != 0) {
                            i23 = 0;
                        } else {
                            i23 = i17;
                        }
                        if (i19 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i21 == 0) {
                        }
                        if ((i12 & 256) != 0) {
                            i24 = 131072;
                            i13 &= -234881025;
                            z12 = z11;
                            bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                            function4 = function3;
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        } else {
                            i24 = 131072;
                            bcXKTUEszJ2B0a = bcXKTU;
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                            z12 = z11;
                            function4 = function3;
                        }
                    }
                    sFMiYa2.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1962335196, i13, -1, "androidx.compose.material.Slider (Slider.kt:159)");
                    }
                    if (vVpVRy2 == null) {
                        sFMiYa2.rJCQt16(246071380);
                        objSgXstV2 = sFMiYa2.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                            sFMiYa2.z3luKc(objSgXstV2);
                        }
                        vVpVRy3 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYa2.rJCQt16(-407704861);
                        sFMiYa2.uYRSwDm();
                        vVpVRy3 = vVpVRy2;
                    }
                    if (i23 < 0) {
                        throw new IllegalArgumentException("steps should be >= 0");
                    }
                    QwG7ExJ qwG7ExJJAM6dcNA3 = SvaBAkIt.jAM6dcNA(function1, sFMiYa2, (i13 >> 3) & 14);
                    if ((i13 & 458752) == i24) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objSgXstV = sFMiYa2.sgXstV();
                    if (z13) {
                        objSgXstV = sMxPLer(i23);
                        sFMiYa2.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = sMxPLer(i23);
                        sFMiYa2.z3luKc(objSgXstV);
                    }
                    List list3 = (List) objSgXstV;
                    androidx.compose.ui.JQAVH jqavhELbhX59K3 = Kuh1mAB7.eLbhX59K(jqavh2);
                    float f16 = eszJ2B0a;
                    float f17 = 2;
                    ClosedFloatingPointRange closedFloatingPointRange6 = closedFloatingPointRange2;
                    boolean z17 = z12;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(FocusableKt.eszJ2B0a(oyaOvpOs(androidx.compose.foundation.layout.Wg91SLQ.rJCQt16(jqavhELbhX59K3, fxz8mb.GU39Hcg.qLLw0g(f16 * f17), fxz8mb.GU39Hcg.qLLw0g(f16 * f17), 0.0f, 0.0f, 12, null), f11, z17, function1, function4, closedFloatingPointRange6, i23), z17, vVpVRy3), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2085116814, true, new RFQ3AA8(closedFloatingPointRange6, f10, list3, function4, vVpVRy3, z17, bcXKTUEszJ2B0a, qwG7ExJJAM6dcNA3), sFMiYa2, 54), sFMiYa2, 3072, 6);
                    sFMiYa2 = sFMiYa2;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh3 = jqavh2;
                    z14 = z17;
                    closedFloatingPointRange3 = closedFloatingPointRange6;
                    function5 = function4;
                    bcXKTU2 = bcXKTUEszJ2B0a;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new LNd998w(f10, function1, jqavh3, z14, closedFloatingPointRange3, i23, function5, vVpVRy2, bcXKTU2, i11, i12));
                }
            }
            i13 |= 3072;
            z11 = z10;
            if ((i11 & 24576) == 0) {
                if ((i12 & 16) == 0) {
                    closedFloatingPointRange2 = closedFloatingPointRange;
                    if (sFMiYaMK94T.mTWLV(closedFloatingPointRange2)) {
                    }
                    i13 |= i26;
                } else {
                    closedFloatingPointRange2 = closedFloatingPointRange;
                }
                i13 |= i26;
            } else {
                closedFloatingPointRange2 = closedFloatingPointRange;
            }
            i16 = i12 & 32;
            if (i16 != 0) {
                if ((196608 & i11) == 0) {
                    i17 = i10;
                    if (sFMiYaMK94T.n84TFkA9(i17)) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                    i13 |= i18;
                }
                i19 = i12 & 64;
                if (i19 != 0) {
                    i13 |= 1572864;
                    function2 = function0;
                } else {
                    function2 = function0;
                    if ((i11 & 1572864) == 0) {
                        if (sFMiYaMK94T.aNB31q(function2)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i13 |= i20;
                    }
                }
                i21 = i12 & 128;
                if (i21 != 0) {
                    i13 |= 12582912;
                } else if ((i11 & 12582912) == 0) {
                    if (sFMiYaMK94T.mTWLV(vVpVRy)) {
                        i22 = 8388608;
                    } else {
                        i22 = 4194304;
                    }
                    i13 |= i22;
                }
                if ((i11 & 100663296) != 0) {
                    i13 |= ((i12 & 256) == 0 || !sFMiYaMK94T.mTWLV(bcXKTU)) ? 33554432 : 67108864;
                }
                sFMiYa2 = sFMiYaMK94T;
                if ((i13 & 38347923) == 38347922) {
                    sFMiYa2.fIz14cTt();
                    if ((i11 & 1) != 0) {
                        if (i25 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            z11 = true;
                        }
                        if ((i12 & 16) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i13 &= -57345;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                        }
                        if (i16 != 0) {
                            i23 = 0;
                        } else {
                            i23 = i17;
                        }
                        if (i19 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i21 == 0) {
                        }
                        if ((i12 & 256) != 0) {
                            i24 = 131072;
                            i13 &= -234881025;
                            z12 = z11;
                            bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                            function4 = function3;
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        } else {
                            i24 = 131072;
                            bcXKTUEszJ2B0a = bcXKTU;
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                            z12 = z11;
                            function4 = function3;
                        }
                    } else {
                        if (i25 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            z11 = true;
                        }
                        if ((i12 & 16) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i13 &= -57345;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                        }
                        if (i16 != 0) {
                            i23 = 0;
                        } else {
                            i23 = i17;
                        }
                        if (i19 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i21 == 0) {
                        }
                        if ((i12 & 256) != 0) {
                            i24 = 131072;
                            i13 &= -234881025;
                            z12 = z11;
                            bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                            function4 = function3;
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        } else {
                            i24 = 131072;
                            bcXKTUEszJ2B0a = bcXKTU;
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                            z12 = z11;
                            function4 = function3;
                        }
                    }
                    sFMiYa2.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1962335196, i13, -1, "androidx.compose.material.Slider (Slider.kt:159)");
                    }
                    if (vVpVRy2 == null) {
                        sFMiYa2.rJCQt16(246071380);
                        objSgXstV2 = sFMiYa2.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                            sFMiYa2.z3luKc(objSgXstV2);
                        }
                        vVpVRy3 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYa2.rJCQt16(-407704861);
                        sFMiYa2.uYRSwDm();
                        vVpVRy3 = vVpVRy2;
                    }
                    if (i23 < 0) {
                        throw new IllegalArgumentException("steps should be >= 0");
                    }
                    QwG7ExJ qwG7ExJJAM6dcNA4 = SvaBAkIt.jAM6dcNA(function1, sFMiYa2, (i13 >> 3) & 14);
                    if ((i13 & 458752) == i24) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objSgXstV = sFMiYa2.sgXstV();
                    if (z13) {
                        objSgXstV = sMxPLer(i23);
                        sFMiYa2.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = sMxPLer(i23);
                        sFMiYa2.z3luKc(objSgXstV);
                    }
                    List list4 = (List) objSgXstV;
                    androidx.compose.ui.JQAVH jqavhELbhX59K4 = Kuh1mAB7.eLbhX59K(jqavh2);
                    float f18 = eszJ2B0a;
                    float f19 = 2;
                    ClosedFloatingPointRange closedFloatingPointRange7 = closedFloatingPointRange2;
                    boolean z18 = z12;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(FocusableKt.eszJ2B0a(oyaOvpOs(androidx.compose.foundation.layout.Wg91SLQ.rJCQt16(jqavhELbhX59K4, fxz8mb.GU39Hcg.qLLw0g(f18 * f19), fxz8mb.GU39Hcg.qLLw0g(f18 * f19), 0.0f, 0.0f, 12, null), f11, z18, function1, function4, closedFloatingPointRange7, i23), z18, vVpVRy3), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2085116814, true, new RFQ3AA8(closedFloatingPointRange7, f10, list4, function4, vVpVRy3, z18, bcXKTUEszJ2B0a, qwG7ExJJAM6dcNA4), sFMiYa2, 54), sFMiYa2, 3072, 6);
                    sFMiYa2 = sFMiYa2;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh3 = jqavh2;
                    z14 = z18;
                    closedFloatingPointRange3 = closedFloatingPointRange7;
                    function5 = function4;
                    bcXKTU2 = bcXKTUEszJ2B0a;
                } else {
                    sFMiYa2.fIz14cTt();
                    if ((i11 & 1) != 0) {
                        if (i25 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            z11 = true;
                        }
                        if ((i12 & 16) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i13 &= -57345;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                        }
                        if (i16 != 0) {
                            i23 = 0;
                        } else {
                            i23 = i17;
                        }
                        if (i19 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i21 == 0) {
                        }
                        if ((i12 & 256) != 0) {
                            i24 = 131072;
                            i13 &= -234881025;
                            z12 = z11;
                            bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                            function4 = function3;
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        } else {
                            i24 = 131072;
                            bcXKTUEszJ2B0a = bcXKTU;
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                            z12 = z11;
                            function4 = function3;
                        }
                    } else {
                        if (i25 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            z11 = true;
                        }
                        if ((i12 & 16) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i13 &= -57345;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                        }
                        if (i16 != 0) {
                            i23 = 0;
                        } else {
                            i23 = i17;
                        }
                        if (i19 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i21 == 0) {
                        }
                        if ((i12 & 256) != 0) {
                            i24 = 131072;
                            i13 &= -234881025;
                            z12 = z11;
                            bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                            function4 = function3;
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        } else {
                            i24 = 131072;
                            bcXKTUEszJ2B0a = bcXKTU;
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                            z12 = z11;
                            function4 = function3;
                        }
                    }
                    sFMiYa2.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1962335196, i13, -1, "androidx.compose.material.Slider (Slider.kt:159)");
                    }
                    if (vVpVRy2 == null) {
                        sFMiYa2.rJCQt16(246071380);
                        objSgXstV2 = sFMiYa2.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                            sFMiYa2.z3luKc(objSgXstV2);
                        }
                        vVpVRy3 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYa2.rJCQt16(-407704861);
                        sFMiYa2.uYRSwDm();
                        vVpVRy3 = vVpVRy2;
                    }
                    if (i23 < 0) {
                        throw new IllegalArgumentException("steps should be >= 0");
                    }
                    QwG7ExJ qwG7ExJJAM6dcNA5 = SvaBAkIt.jAM6dcNA(function1, sFMiYa2, (i13 >> 3) & 14);
                    if ((i13 & 458752) == i24) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objSgXstV = sFMiYa2.sgXstV();
                    if (z13) {
                        objSgXstV = sMxPLer(i23);
                        sFMiYa2.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = sMxPLer(i23);
                        sFMiYa2.z3luKc(objSgXstV);
                    }
                    List list5 = (List) objSgXstV;
                    androidx.compose.ui.JQAVH jqavhELbhX59K5 = Kuh1mAB7.eLbhX59K(jqavh2);
                    float f110 = eszJ2B0a;
                    float f111 = 2;
                    ClosedFloatingPointRange closedFloatingPointRange8 = closedFloatingPointRange2;
                    boolean z19 = z12;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(FocusableKt.eszJ2B0a(oyaOvpOs(androidx.compose.foundation.layout.Wg91SLQ.rJCQt16(jqavhELbhX59K5, fxz8mb.GU39Hcg.qLLw0g(f110 * f111), fxz8mb.GU39Hcg.qLLw0g(f110 * f111), 0.0f, 0.0f, 12, null), f11, z19, function1, function4, closedFloatingPointRange8, i23), z19, vVpVRy3), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2085116814, true, new RFQ3AA8(closedFloatingPointRange8, f10, list5, function4, vVpVRy3, z19, bcXKTUEszJ2B0a, qwG7ExJJAM6dcNA5), sFMiYa2, 54), sFMiYa2, 3072, 6);
                    sFMiYa2 = sFMiYa2;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh3 = jqavh2;
                    z14 = z19;
                    closedFloatingPointRange3 = closedFloatingPointRange8;
                    function5 = function4;
                    bcXKTU2 = bcXKTUEszJ2B0a;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new LNd998w(f10, function1, jqavh3, z14, closedFloatingPointRange3, i23, function5, vVpVRy2, bcXKTU2, i11, i12));
                }
            }
            i13 |= 196608;
            i17 = i10;
            i19 = i12 & 64;
            if (i19 != 0) {
                i13 |= 1572864;
                function2 = function0;
            } else {
                function2 = function0;
                if ((i11 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i13 |= i20;
                }
            }
            i21 = i12 & 128;
            if (i21 != 0) {
                i13 |= 12582912;
            } else if ((i11 & 12582912) == 0) {
                if (sFMiYaMK94T.mTWLV(vVpVRy)) {
                    i22 = 8388608;
                } else {
                    i22 = 4194304;
                }
                i13 |= i22;
            }
            if ((i11 & 100663296) != 0) {
                i13 |= ((i12 & 256) == 0 || !sFMiYaMK94T.mTWLV(bcXKTU)) ? 33554432 : 67108864;
            }
            sFMiYa2 = sFMiYaMK94T;
            if ((i13 & 38347923) == 38347922) {
                sFMiYa2.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i25 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i14 != 0) {
                        z11 = true;
                    }
                    if ((i12 & 16) != 0) {
                        closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                        i13 &= -57345;
                    } else {
                        closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                    }
                    if (i16 != 0) {
                        i23 = 0;
                    } else {
                        i23 = i17;
                    }
                    if (i19 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i21 == 0) {
                    }
                    if ((i12 & 256) != 0) {
                        i24 = 131072;
                        i13 &= -234881025;
                        z12 = z11;
                        bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                        function4 = function3;
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                    } else {
                        i24 = 131072;
                        bcXKTUEszJ2B0a = bcXKTU;
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        z12 = z11;
                        function4 = function3;
                    }
                } else {
                    if (i25 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i14 != 0) {
                        z11 = true;
                    }
                    if ((i12 & 16) != 0) {
                        closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                        i13 &= -57345;
                    } else {
                        closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                    }
                    if (i16 != 0) {
                        i23 = 0;
                    } else {
                        i23 = i17;
                    }
                    if (i19 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i21 == 0) {
                    }
                    if ((i12 & 256) != 0) {
                        i24 = 131072;
                        i13 &= -234881025;
                        z12 = z11;
                        bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                        function4 = function3;
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                    } else {
                        i24 = 131072;
                        bcXKTUEszJ2B0a = bcXKTU;
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        z12 = z11;
                        function4 = function3;
                    }
                }
                sFMiYa2.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1962335196, i13, -1, "androidx.compose.material.Slider (Slider.kt:159)");
                }
                if (vVpVRy2 == null) {
                    sFMiYa2.rJCQt16(246071380);
                    objSgXstV2 = sFMiYa2.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        sFMiYa2.z3luKc(objSgXstV2);
                    }
                    vVpVRy3 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                    sFMiYa2.uYRSwDm();
                } else {
                    sFMiYa2.rJCQt16(-407704861);
                    sFMiYa2.uYRSwDm();
                    vVpVRy3 = vVpVRy2;
                }
                if (i23 < 0) {
                    throw new IllegalArgumentException("steps should be >= 0");
                }
                QwG7ExJ qwG7ExJJAM6dcNA6 = SvaBAkIt.jAM6dcNA(function1, sFMiYa2, (i13 >> 3) & 14);
                if ((i13 & 458752) == i24) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objSgXstV = sFMiYa2.sgXstV();
                if (z13) {
                    objSgXstV = sMxPLer(i23);
                    sFMiYa2.z3luKc(objSgXstV);
                } else {
                    objSgXstV = sMxPLer(i23);
                    sFMiYa2.z3luKc(objSgXstV);
                }
                List list6 = (List) objSgXstV;
                androidx.compose.ui.JQAVH jqavhELbhX59K6 = Kuh1mAB7.eLbhX59K(jqavh2);
                float f112 = eszJ2B0a;
                float f113 = 2;
                ClosedFloatingPointRange closedFloatingPointRange9 = closedFloatingPointRange2;
                boolean z110 = z12;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(FocusableKt.eszJ2B0a(oyaOvpOs(androidx.compose.foundation.layout.Wg91SLQ.rJCQt16(jqavhELbhX59K6, fxz8mb.GU39Hcg.qLLw0g(f112 * f113), fxz8mb.GU39Hcg.qLLw0g(f112 * f113), 0.0f, 0.0f, 12, null), f11, z110, function1, function4, closedFloatingPointRange9, i23), z110, vVpVRy3), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2085116814, true, new RFQ3AA8(closedFloatingPointRange9, f10, list6, function4, vVpVRy3, z110, bcXKTUEszJ2B0a, qwG7ExJJAM6dcNA6), sFMiYa2, 54), sFMiYa2, 3072, 6);
                sFMiYa2 = sFMiYa2;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh3 = jqavh2;
                z14 = z110;
                closedFloatingPointRange3 = closedFloatingPointRange9;
                function5 = function4;
                bcXKTU2 = bcXKTUEszJ2B0a;
            } else {
                sFMiYa2.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i25 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i14 != 0) {
                        z11 = true;
                    }
                    if ((i12 & 16) != 0) {
                        closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                        i13 &= -57345;
                    } else {
                        closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                    }
                    if (i16 != 0) {
                        i23 = 0;
                    } else {
                        i23 = i17;
                    }
                    if (i19 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i21 == 0) {
                    }
                    if ((i12 & 256) != 0) {
                        i24 = 131072;
                        i13 &= -234881025;
                        z12 = z11;
                        bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                        function4 = function3;
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                    } else {
                        i24 = 131072;
                        bcXKTUEszJ2B0a = bcXKTU;
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        z12 = z11;
                        function4 = function3;
                    }
                } else {
                    if (i25 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i14 != 0) {
                        z11 = true;
                    }
                    if ((i12 & 16) != 0) {
                        closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                        i13 &= -57345;
                    } else {
                        closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                    }
                    if (i16 != 0) {
                        i23 = 0;
                    } else {
                        i23 = i17;
                    }
                    if (i19 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i21 == 0) {
                    }
                    if ((i12 & 256) != 0) {
                        i24 = 131072;
                        i13 &= -234881025;
                        z12 = z11;
                        bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                        function4 = function3;
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                    } else {
                        i24 = 131072;
                        bcXKTUEszJ2B0a = bcXKTU;
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        z12 = z11;
                        function4 = function3;
                    }
                }
                sFMiYa2.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1962335196, i13, -1, "androidx.compose.material.Slider (Slider.kt:159)");
                }
                if (vVpVRy2 == null) {
                    sFMiYa2.rJCQt16(246071380);
                    objSgXstV2 = sFMiYa2.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        sFMiYa2.z3luKc(objSgXstV2);
                    }
                    vVpVRy3 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                    sFMiYa2.uYRSwDm();
                } else {
                    sFMiYa2.rJCQt16(-407704861);
                    sFMiYa2.uYRSwDm();
                    vVpVRy3 = vVpVRy2;
                }
                if (i23 < 0) {
                    throw new IllegalArgumentException("steps should be >= 0");
                }
                QwG7ExJ qwG7ExJJAM6dcNA7 = SvaBAkIt.jAM6dcNA(function1, sFMiYa2, (i13 >> 3) & 14);
                if ((i13 & 458752) == i24) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objSgXstV = sFMiYa2.sgXstV();
                if (z13) {
                    objSgXstV = sMxPLer(i23);
                    sFMiYa2.z3luKc(objSgXstV);
                } else {
                    objSgXstV = sMxPLer(i23);
                    sFMiYa2.z3luKc(objSgXstV);
                }
                List list7 = (List) objSgXstV;
                androidx.compose.ui.JQAVH jqavhELbhX59K7 = Kuh1mAB7.eLbhX59K(jqavh2);
                float f114 = eszJ2B0a;
                float f115 = 2;
                ClosedFloatingPointRange closedFloatingPointRange10 = closedFloatingPointRange2;
                boolean z111 = z12;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(FocusableKt.eszJ2B0a(oyaOvpOs(androidx.compose.foundation.layout.Wg91SLQ.rJCQt16(jqavhELbhX59K7, fxz8mb.GU39Hcg.qLLw0g(f114 * f115), fxz8mb.GU39Hcg.qLLw0g(f114 * f115), 0.0f, 0.0f, 12, null), f11, z111, function1, function4, closedFloatingPointRange10, i23), z111, vVpVRy3), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2085116814, true, new RFQ3AA8(closedFloatingPointRange10, f10, list7, function4, vVpVRy3, z111, bcXKTUEszJ2B0a, qwG7ExJJAM6dcNA7), sFMiYa2, 54), sFMiYa2, 3072, 6);
                sFMiYa2 = sFMiYa2;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh3 = jqavh2;
                z14 = z111;
                closedFloatingPointRange3 = closedFloatingPointRange10;
                function5 = function4;
                bcXKTU2 = bcXKTUEszJ2B0a;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new LNd998w(f10, function1, jqavh3, z14, closedFloatingPointRange3, i23, function5, vVpVRy2, bcXKTU2, i11, i12));
            }
        }
        i13 |= 384;
        jqavh2 = jqavh;
        i14 = i12 & 8;
        if (i14 != 0) {
            if ((i11 & 3072) == 0) {
                z11 = z10;
                if (sFMiYaMK94T.rtsRj(z11)) {
                    i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i13 |= i15;
            }
            if ((i11 & 24576) == 0) {
                if ((i12 & 16) == 0) {
                    closedFloatingPointRange2 = closedFloatingPointRange;
                    if (sFMiYaMK94T.mTWLV(closedFloatingPointRange2)) {
                    }
                    i13 |= i26;
                } else {
                    closedFloatingPointRange2 = closedFloatingPointRange;
                }
                i13 |= i26;
            } else {
                closedFloatingPointRange2 = closedFloatingPointRange;
            }
            i16 = i12 & 32;
            if (i16 != 0) {
                if ((196608 & i11) == 0) {
                    i17 = i10;
                    if (sFMiYaMK94T.n84TFkA9(i17)) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                    i13 |= i18;
                }
                i19 = i12 & 64;
                if (i19 != 0) {
                    i13 |= 1572864;
                    function2 = function0;
                } else {
                    function2 = function0;
                    if ((i11 & 1572864) == 0) {
                        if (sFMiYaMK94T.aNB31q(function2)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i13 |= i20;
                    }
                }
                i21 = i12 & 128;
                if (i21 != 0) {
                    i13 |= 12582912;
                } else if ((i11 & 12582912) == 0) {
                    if (sFMiYaMK94T.mTWLV(vVpVRy)) {
                        i22 = 8388608;
                    } else {
                        i22 = 4194304;
                    }
                    i13 |= i22;
                }
                if ((i11 & 100663296) != 0) {
                    i13 |= ((i12 & 256) == 0 || !sFMiYaMK94T.mTWLV(bcXKTU)) ? 33554432 : 67108864;
                }
                sFMiYa2 = sFMiYaMK94T;
                if ((i13 & 38347923) == 38347922) {
                    sFMiYa2.fIz14cTt();
                    if ((i11 & 1) != 0) {
                        if (i25 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            z11 = true;
                        }
                        if ((i12 & 16) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i13 &= -57345;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                        }
                        if (i16 != 0) {
                            i23 = 0;
                        } else {
                            i23 = i17;
                        }
                        if (i19 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i21 == 0) {
                        }
                        if ((i12 & 256) != 0) {
                            i24 = 131072;
                            i13 &= -234881025;
                            z12 = z11;
                            bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                            function4 = function3;
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        } else {
                            i24 = 131072;
                            bcXKTUEszJ2B0a = bcXKTU;
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                            z12 = z11;
                            function4 = function3;
                        }
                    } else {
                        if (i25 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            z11 = true;
                        }
                        if ((i12 & 16) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i13 &= -57345;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                        }
                        if (i16 != 0) {
                            i23 = 0;
                        } else {
                            i23 = i17;
                        }
                        if (i19 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i21 == 0) {
                        }
                        if ((i12 & 256) != 0) {
                            i24 = 131072;
                            i13 &= -234881025;
                            z12 = z11;
                            bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                            function4 = function3;
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        } else {
                            i24 = 131072;
                            bcXKTUEszJ2B0a = bcXKTU;
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                            z12 = z11;
                            function4 = function3;
                        }
                    }
                    sFMiYa2.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1962335196, i13, -1, "androidx.compose.material.Slider (Slider.kt:159)");
                    }
                    if (vVpVRy2 == null) {
                        sFMiYa2.rJCQt16(246071380);
                        objSgXstV2 = sFMiYa2.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                            sFMiYa2.z3luKc(objSgXstV2);
                        }
                        vVpVRy3 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYa2.rJCQt16(-407704861);
                        sFMiYa2.uYRSwDm();
                        vVpVRy3 = vVpVRy2;
                    }
                    if (i23 < 0) {
                        throw new IllegalArgumentException("steps should be >= 0");
                    }
                    QwG7ExJ qwG7ExJJAM6dcNA8 = SvaBAkIt.jAM6dcNA(function1, sFMiYa2, (i13 >> 3) & 14);
                    if ((i13 & 458752) == i24) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objSgXstV = sFMiYa2.sgXstV();
                    if (z13) {
                        objSgXstV = sMxPLer(i23);
                        sFMiYa2.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = sMxPLer(i23);
                        sFMiYa2.z3luKc(objSgXstV);
                    }
                    List list8 = (List) objSgXstV;
                    androidx.compose.ui.JQAVH jqavhELbhX59K8 = Kuh1mAB7.eLbhX59K(jqavh2);
                    float f116 = eszJ2B0a;
                    float f117 = 2;
                    ClosedFloatingPointRange closedFloatingPointRange11 = closedFloatingPointRange2;
                    boolean z112 = z12;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(FocusableKt.eszJ2B0a(oyaOvpOs(androidx.compose.foundation.layout.Wg91SLQ.rJCQt16(jqavhELbhX59K8, fxz8mb.GU39Hcg.qLLw0g(f116 * f117), fxz8mb.GU39Hcg.qLLw0g(f116 * f117), 0.0f, 0.0f, 12, null), f11, z112, function1, function4, closedFloatingPointRange11, i23), z112, vVpVRy3), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2085116814, true, new RFQ3AA8(closedFloatingPointRange11, f10, list8, function4, vVpVRy3, z112, bcXKTUEszJ2B0a, qwG7ExJJAM6dcNA8), sFMiYa2, 54), sFMiYa2, 3072, 6);
                    sFMiYa2 = sFMiYa2;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh3 = jqavh2;
                    z14 = z112;
                    closedFloatingPointRange3 = closedFloatingPointRange11;
                    function5 = function4;
                    bcXKTU2 = bcXKTUEszJ2B0a;
                } else {
                    sFMiYa2.fIz14cTt();
                    if ((i11 & 1) != 0) {
                        if (i25 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            z11 = true;
                        }
                        if ((i12 & 16) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i13 &= -57345;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                        }
                        if (i16 != 0) {
                            i23 = 0;
                        } else {
                            i23 = i17;
                        }
                        if (i19 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i21 == 0) {
                        }
                        if ((i12 & 256) != 0) {
                            i24 = 131072;
                            i13 &= -234881025;
                            z12 = z11;
                            bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                            function4 = function3;
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        } else {
                            i24 = 131072;
                            bcXKTUEszJ2B0a = bcXKTU;
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                            z12 = z11;
                            function4 = function3;
                        }
                    } else {
                        if (i25 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (i14 != 0) {
                            z11 = true;
                        }
                        if ((i12 & 16) != 0) {
                            closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                            i13 &= -57345;
                        } else {
                            closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                        }
                        if (i16 != 0) {
                            i23 = 0;
                        } else {
                            i23 = i17;
                        }
                        if (i19 != 0) {
                            function3 = null;
                        } else {
                            function3 = function2;
                        }
                        if (i21 == 0) {
                        }
                        if ((i12 & 256) != 0) {
                            i24 = 131072;
                            i13 &= -234881025;
                            z12 = z11;
                            bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                            function4 = function3;
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        } else {
                            i24 = 131072;
                            bcXKTUEszJ2B0a = bcXKTU;
                            closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                            z12 = z11;
                            function4 = function3;
                        }
                    }
                    sFMiYa2.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1962335196, i13, -1, "androidx.compose.material.Slider (Slider.kt:159)");
                    }
                    if (vVpVRy2 == null) {
                        sFMiYa2.rJCQt16(246071380);
                        objSgXstV2 = sFMiYa2.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                            sFMiYa2.z3luKc(objSgXstV2);
                        }
                        vVpVRy3 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                        sFMiYa2.uYRSwDm();
                    } else {
                        sFMiYa2.rJCQt16(-407704861);
                        sFMiYa2.uYRSwDm();
                        vVpVRy3 = vVpVRy2;
                    }
                    if (i23 < 0) {
                        throw new IllegalArgumentException("steps should be >= 0");
                    }
                    QwG7ExJ qwG7ExJJAM6dcNA9 = SvaBAkIt.jAM6dcNA(function1, sFMiYa2, (i13 >> 3) & 14);
                    if ((i13 & 458752) == i24) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objSgXstV = sFMiYa2.sgXstV();
                    if (z13) {
                        objSgXstV = sMxPLer(i23);
                        sFMiYa2.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = sMxPLer(i23);
                        sFMiYa2.z3luKc(objSgXstV);
                    }
                    List list9 = (List) objSgXstV;
                    androidx.compose.ui.JQAVH jqavhELbhX59K9 = Kuh1mAB7.eLbhX59K(jqavh2);
                    float f118 = eszJ2B0a;
                    float f119 = 2;
                    ClosedFloatingPointRange closedFloatingPointRange12 = closedFloatingPointRange2;
                    boolean z113 = z12;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(FocusableKt.eszJ2B0a(oyaOvpOs(androidx.compose.foundation.layout.Wg91SLQ.rJCQt16(jqavhELbhX59K9, fxz8mb.GU39Hcg.qLLw0g(f118 * f119), fxz8mb.GU39Hcg.qLLw0g(f118 * f119), 0.0f, 0.0f, 12, null), f11, z113, function1, function4, closedFloatingPointRange12, i23), z113, vVpVRy3), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2085116814, true, new RFQ3AA8(closedFloatingPointRange12, f10, list9, function4, vVpVRy3, z113, bcXKTUEszJ2B0a, qwG7ExJJAM6dcNA9), sFMiYa2, 54), sFMiYa2, 3072, 6);
                    sFMiYa2 = sFMiYa2;
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh3 = jqavh2;
                    z14 = z113;
                    closedFloatingPointRange3 = closedFloatingPointRange12;
                    function5 = function4;
                    bcXKTU2 = bcXKTUEszJ2B0a;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new LNd998w(f10, function1, jqavh3, z14, closedFloatingPointRange3, i23, function5, vVpVRy2, bcXKTU2, i11, i12));
                }
            }
            i13 |= 196608;
            i17 = i10;
            i19 = i12 & 64;
            if (i19 != 0) {
                i13 |= 1572864;
                function2 = function0;
            } else {
                function2 = function0;
                if ((i11 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i13 |= i20;
                }
            }
            i21 = i12 & 128;
            if (i21 != 0) {
                i13 |= 12582912;
            } else if ((i11 & 12582912) == 0) {
                if (sFMiYaMK94T.mTWLV(vVpVRy)) {
                    i22 = 8388608;
                } else {
                    i22 = 4194304;
                }
                i13 |= i22;
            }
            if ((i11 & 100663296) != 0) {
                i13 |= ((i12 & 256) == 0 || !sFMiYaMK94T.mTWLV(bcXKTU)) ? 33554432 : 67108864;
            }
            sFMiYa2 = sFMiYaMK94T;
            if ((i13 & 38347923) == 38347922) {
                sFMiYa2.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i25 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i14 != 0) {
                        z11 = true;
                    }
                    if ((i12 & 16) != 0) {
                        closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                        i13 &= -57345;
                    } else {
                        closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                    }
                    if (i16 != 0) {
                        i23 = 0;
                    } else {
                        i23 = i17;
                    }
                    if (i19 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i21 == 0) {
                    }
                    if ((i12 & 256) != 0) {
                        i24 = 131072;
                        i13 &= -234881025;
                        z12 = z11;
                        bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                        function4 = function3;
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                    } else {
                        i24 = 131072;
                        bcXKTUEszJ2B0a = bcXKTU;
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        z12 = z11;
                        function4 = function3;
                    }
                } else {
                    if (i25 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i14 != 0) {
                        z11 = true;
                    }
                    if ((i12 & 16) != 0) {
                        closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                        i13 &= -57345;
                    } else {
                        closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                    }
                    if (i16 != 0) {
                        i23 = 0;
                    } else {
                        i23 = i17;
                    }
                    if (i19 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i21 == 0) {
                    }
                    if ((i12 & 256) != 0) {
                        i24 = 131072;
                        i13 &= -234881025;
                        z12 = z11;
                        bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                        function4 = function3;
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                    } else {
                        i24 = 131072;
                        bcXKTUEszJ2B0a = bcXKTU;
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        z12 = z11;
                        function4 = function3;
                    }
                }
                sFMiYa2.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1962335196, i13, -1, "androidx.compose.material.Slider (Slider.kt:159)");
                }
                if (vVpVRy2 == null) {
                    sFMiYa2.rJCQt16(246071380);
                    objSgXstV2 = sFMiYa2.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        sFMiYa2.z3luKc(objSgXstV2);
                    }
                    vVpVRy3 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                    sFMiYa2.uYRSwDm();
                } else {
                    sFMiYa2.rJCQt16(-407704861);
                    sFMiYa2.uYRSwDm();
                    vVpVRy3 = vVpVRy2;
                }
                if (i23 < 0) {
                    throw new IllegalArgumentException("steps should be >= 0");
                }
                QwG7ExJ qwG7ExJJAM6dcNA10 = SvaBAkIt.jAM6dcNA(function1, sFMiYa2, (i13 >> 3) & 14);
                if ((i13 & 458752) == i24) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objSgXstV = sFMiYa2.sgXstV();
                if (z13) {
                    objSgXstV = sMxPLer(i23);
                    sFMiYa2.z3luKc(objSgXstV);
                } else {
                    objSgXstV = sMxPLer(i23);
                    sFMiYa2.z3luKc(objSgXstV);
                }
                List list10 = (List) objSgXstV;
                androidx.compose.ui.JQAVH jqavhELbhX59K10 = Kuh1mAB7.eLbhX59K(jqavh2);
                float f1110 = eszJ2B0a;
                float f1111 = 2;
                ClosedFloatingPointRange closedFloatingPointRange13 = closedFloatingPointRange2;
                boolean z114 = z12;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(FocusableKt.eszJ2B0a(oyaOvpOs(androidx.compose.foundation.layout.Wg91SLQ.rJCQt16(jqavhELbhX59K10, fxz8mb.GU39Hcg.qLLw0g(f1110 * f1111), fxz8mb.GU39Hcg.qLLw0g(f1110 * f1111), 0.0f, 0.0f, 12, null), f11, z114, function1, function4, closedFloatingPointRange13, i23), z114, vVpVRy3), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2085116814, true, new RFQ3AA8(closedFloatingPointRange13, f10, list10, function4, vVpVRy3, z114, bcXKTUEszJ2B0a, qwG7ExJJAM6dcNA10), sFMiYa2, 54), sFMiYa2, 3072, 6);
                sFMiYa2 = sFMiYa2;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh3 = jqavh2;
                z14 = z114;
                closedFloatingPointRange3 = closedFloatingPointRange13;
                function5 = function4;
                bcXKTU2 = bcXKTUEszJ2B0a;
            } else {
                sFMiYa2.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i25 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i14 != 0) {
                        z11 = true;
                    }
                    if ((i12 & 16) != 0) {
                        closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                        i13 &= -57345;
                    } else {
                        closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                    }
                    if (i16 != 0) {
                        i23 = 0;
                    } else {
                        i23 = i17;
                    }
                    if (i19 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i21 == 0) {
                    }
                    if ((i12 & 256) != 0) {
                        i24 = 131072;
                        i13 &= -234881025;
                        z12 = z11;
                        bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                        function4 = function3;
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                    } else {
                        i24 = 131072;
                        bcXKTUEszJ2B0a = bcXKTU;
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        z12 = z11;
                        function4 = function3;
                    }
                } else {
                    if (i25 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i14 != 0) {
                        z11 = true;
                    }
                    if ((i12 & 16) != 0) {
                        closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                        i13 &= -57345;
                    } else {
                        closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                    }
                    if (i16 != 0) {
                        i23 = 0;
                    } else {
                        i23 = i17;
                    }
                    if (i19 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i21 == 0) {
                    }
                    if ((i12 & 256) != 0) {
                        i24 = 131072;
                        i13 &= -234881025;
                        z12 = z11;
                        bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                        function4 = function3;
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                    } else {
                        i24 = 131072;
                        bcXKTUEszJ2B0a = bcXKTU;
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        z12 = z11;
                        function4 = function3;
                    }
                }
                sFMiYa2.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1962335196, i13, -1, "androidx.compose.material.Slider (Slider.kt:159)");
                }
                if (vVpVRy2 == null) {
                    sFMiYa2.rJCQt16(246071380);
                    objSgXstV2 = sFMiYa2.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        sFMiYa2.z3luKc(objSgXstV2);
                    }
                    vVpVRy3 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                    sFMiYa2.uYRSwDm();
                } else {
                    sFMiYa2.rJCQt16(-407704861);
                    sFMiYa2.uYRSwDm();
                    vVpVRy3 = vVpVRy2;
                }
                if (i23 < 0) {
                    throw new IllegalArgumentException("steps should be >= 0");
                }
                QwG7ExJ qwG7ExJJAM6dcNA11 = SvaBAkIt.jAM6dcNA(function1, sFMiYa2, (i13 >> 3) & 14);
                if ((i13 & 458752) == i24) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objSgXstV = sFMiYa2.sgXstV();
                if (z13) {
                    objSgXstV = sMxPLer(i23);
                    sFMiYa2.z3luKc(objSgXstV);
                } else {
                    objSgXstV = sMxPLer(i23);
                    sFMiYa2.z3luKc(objSgXstV);
                }
                List list11 = (List) objSgXstV;
                androidx.compose.ui.JQAVH jqavhELbhX59K11 = Kuh1mAB7.eLbhX59K(jqavh2);
                float f1112 = eszJ2B0a;
                float f1113 = 2;
                ClosedFloatingPointRange closedFloatingPointRange14 = closedFloatingPointRange2;
                boolean z115 = z12;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(FocusableKt.eszJ2B0a(oyaOvpOs(androidx.compose.foundation.layout.Wg91SLQ.rJCQt16(jqavhELbhX59K11, fxz8mb.GU39Hcg.qLLw0g(f1112 * f1113), fxz8mb.GU39Hcg.qLLw0g(f1112 * f1113), 0.0f, 0.0f, 12, null), f11, z115, function1, function4, closedFloatingPointRange14, i23), z115, vVpVRy3), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2085116814, true, new RFQ3AA8(closedFloatingPointRange14, f10, list11, function4, vVpVRy3, z115, bcXKTUEszJ2B0a, qwG7ExJJAM6dcNA11), sFMiYa2, 54), sFMiYa2, 3072, 6);
                sFMiYa2 = sFMiYa2;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh3 = jqavh2;
                z14 = z115;
                closedFloatingPointRange3 = closedFloatingPointRange14;
                function5 = function4;
                bcXKTU2 = bcXKTUEszJ2B0a;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new LNd998w(f10, function1, jqavh3, z14, closedFloatingPointRange3, i23, function5, vVpVRy2, bcXKTU2, i11, i12));
            }
        }
        i13 |= 3072;
        z11 = z10;
        if ((i11 & 24576) == 0) {
            if ((i12 & 16) == 0) {
                closedFloatingPointRange2 = closedFloatingPointRange;
                if (sFMiYaMK94T.mTWLV(closedFloatingPointRange2)) {
                }
                i13 |= i26;
            } else {
                closedFloatingPointRange2 = closedFloatingPointRange;
            }
            i13 |= i26;
        } else {
            closedFloatingPointRange2 = closedFloatingPointRange;
        }
        i16 = i12 & 32;
        if (i16 != 0) {
            if ((196608 & i11) == 0) {
                i17 = i10;
                if (sFMiYaMK94T.n84TFkA9(i17)) {
                    i18 = 131072;
                } else {
                    i18 = 65536;
                }
                i13 |= i18;
            }
            i19 = i12 & 64;
            if (i19 != 0) {
                i13 |= 1572864;
                function2 = function0;
            } else {
                function2 = function0;
                if ((i11 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i13 |= i20;
                }
            }
            i21 = i12 & 128;
            if (i21 != 0) {
                i13 |= 12582912;
            } else if ((i11 & 12582912) == 0) {
                if (sFMiYaMK94T.mTWLV(vVpVRy)) {
                    i22 = 8388608;
                } else {
                    i22 = 4194304;
                }
                i13 |= i22;
            }
            if ((i11 & 100663296) != 0) {
                i13 |= ((i12 & 256) == 0 || !sFMiYaMK94T.mTWLV(bcXKTU)) ? 33554432 : 67108864;
            }
            sFMiYa2 = sFMiYaMK94T;
            if ((i13 & 38347923) == 38347922) {
                sFMiYa2.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i25 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i14 != 0) {
                        z11 = true;
                    }
                    if ((i12 & 16) != 0) {
                        closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                        i13 &= -57345;
                    } else {
                        closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                    }
                    if (i16 != 0) {
                        i23 = 0;
                    } else {
                        i23 = i17;
                    }
                    if (i19 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i21 == 0) {
                    }
                    if ((i12 & 256) != 0) {
                        i24 = 131072;
                        i13 &= -234881025;
                        z12 = z11;
                        bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                        function4 = function3;
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                    } else {
                        i24 = 131072;
                        bcXKTUEszJ2B0a = bcXKTU;
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        z12 = z11;
                        function4 = function3;
                    }
                } else {
                    if (i25 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i14 != 0) {
                        z11 = true;
                    }
                    if ((i12 & 16) != 0) {
                        closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                        i13 &= -57345;
                    } else {
                        closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                    }
                    if (i16 != 0) {
                        i23 = 0;
                    } else {
                        i23 = i17;
                    }
                    if (i19 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i21 == 0) {
                    }
                    if ((i12 & 256) != 0) {
                        i24 = 131072;
                        i13 &= -234881025;
                        z12 = z11;
                        bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                        function4 = function3;
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                    } else {
                        i24 = 131072;
                        bcXKTUEszJ2B0a = bcXKTU;
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        z12 = z11;
                        function4 = function3;
                    }
                }
                sFMiYa2.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1962335196, i13, -1, "androidx.compose.material.Slider (Slider.kt:159)");
                }
                if (vVpVRy2 == null) {
                    sFMiYa2.rJCQt16(246071380);
                    objSgXstV2 = sFMiYa2.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        sFMiYa2.z3luKc(objSgXstV2);
                    }
                    vVpVRy3 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                    sFMiYa2.uYRSwDm();
                } else {
                    sFMiYa2.rJCQt16(-407704861);
                    sFMiYa2.uYRSwDm();
                    vVpVRy3 = vVpVRy2;
                }
                if (i23 < 0) {
                    throw new IllegalArgumentException("steps should be >= 0");
                }
                QwG7ExJ qwG7ExJJAM6dcNA12 = SvaBAkIt.jAM6dcNA(function1, sFMiYa2, (i13 >> 3) & 14);
                if ((i13 & 458752) == i24) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objSgXstV = sFMiYa2.sgXstV();
                if (z13) {
                    objSgXstV = sMxPLer(i23);
                    sFMiYa2.z3luKc(objSgXstV);
                } else {
                    objSgXstV = sMxPLer(i23);
                    sFMiYa2.z3luKc(objSgXstV);
                }
                List list12 = (List) objSgXstV;
                androidx.compose.ui.JQAVH jqavhELbhX59K12 = Kuh1mAB7.eLbhX59K(jqavh2);
                float f1114 = eszJ2B0a;
                float f1115 = 2;
                ClosedFloatingPointRange closedFloatingPointRange15 = closedFloatingPointRange2;
                boolean z116 = z12;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(FocusableKt.eszJ2B0a(oyaOvpOs(androidx.compose.foundation.layout.Wg91SLQ.rJCQt16(jqavhELbhX59K12, fxz8mb.GU39Hcg.qLLw0g(f1114 * f1115), fxz8mb.GU39Hcg.qLLw0g(f1114 * f1115), 0.0f, 0.0f, 12, null), f11, z116, function1, function4, closedFloatingPointRange15, i23), z116, vVpVRy3), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2085116814, true, new RFQ3AA8(closedFloatingPointRange15, f10, list12, function4, vVpVRy3, z116, bcXKTUEszJ2B0a, qwG7ExJJAM6dcNA12), sFMiYa2, 54), sFMiYa2, 3072, 6);
                sFMiYa2 = sFMiYa2;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh3 = jqavh2;
                z14 = z116;
                closedFloatingPointRange3 = closedFloatingPointRange15;
                function5 = function4;
                bcXKTU2 = bcXKTUEszJ2B0a;
            } else {
                sFMiYa2.fIz14cTt();
                if ((i11 & 1) != 0) {
                    if (i25 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i14 != 0) {
                        z11 = true;
                    }
                    if ((i12 & 16) != 0) {
                        closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                        i13 &= -57345;
                    } else {
                        closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                    }
                    if (i16 != 0) {
                        i23 = 0;
                    } else {
                        i23 = i17;
                    }
                    if (i19 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i21 == 0) {
                    }
                    if ((i12 & 256) != 0) {
                        i24 = 131072;
                        i13 &= -234881025;
                        z12 = z11;
                        bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                        function4 = function3;
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                    } else {
                        i24 = 131072;
                        bcXKTUEszJ2B0a = bcXKTU;
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        z12 = z11;
                        function4 = function3;
                    }
                } else {
                    if (i25 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if (i14 != 0) {
                        z11 = true;
                    }
                    if ((i12 & 16) != 0) {
                        closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                        i13 &= -57345;
                    } else {
                        closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                    }
                    if (i16 != 0) {
                        i23 = 0;
                    } else {
                        i23 = i17;
                    }
                    if (i19 != 0) {
                        function3 = null;
                    } else {
                        function3 = function2;
                    }
                    if (i21 == 0) {
                    }
                    if ((i12 & 256) != 0) {
                        i24 = 131072;
                        i13 &= -234881025;
                        z12 = z11;
                        bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                        function4 = function3;
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                    } else {
                        i24 = 131072;
                        bcXKTUEszJ2B0a = bcXKTU;
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                        z12 = z11;
                        function4 = function3;
                    }
                }
                sFMiYa2.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1962335196, i13, -1, "androidx.compose.material.Slider (Slider.kt:159)");
                }
                if (vVpVRy2 == null) {
                    sFMiYa2.rJCQt16(246071380);
                    objSgXstV2 = sFMiYa2.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        sFMiYa2.z3luKc(objSgXstV2);
                    }
                    vVpVRy3 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                    sFMiYa2.uYRSwDm();
                } else {
                    sFMiYa2.rJCQt16(-407704861);
                    sFMiYa2.uYRSwDm();
                    vVpVRy3 = vVpVRy2;
                }
                if (i23 < 0) {
                    throw new IllegalArgumentException("steps should be >= 0");
                }
                QwG7ExJ qwG7ExJJAM6dcNA13 = SvaBAkIt.jAM6dcNA(function1, sFMiYa2, (i13 >> 3) & 14);
                if ((i13 & 458752) == i24) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objSgXstV = sFMiYa2.sgXstV();
                if (z13) {
                    objSgXstV = sMxPLer(i23);
                    sFMiYa2.z3luKc(objSgXstV);
                } else {
                    objSgXstV = sMxPLer(i23);
                    sFMiYa2.z3luKc(objSgXstV);
                }
                List list13 = (List) objSgXstV;
                androidx.compose.ui.JQAVH jqavhELbhX59K13 = Kuh1mAB7.eLbhX59K(jqavh2);
                float f1116 = eszJ2B0a;
                float f1117 = 2;
                ClosedFloatingPointRange closedFloatingPointRange16 = closedFloatingPointRange2;
                boolean z117 = z12;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(FocusableKt.eszJ2B0a(oyaOvpOs(androidx.compose.foundation.layout.Wg91SLQ.rJCQt16(jqavhELbhX59K13, fxz8mb.GU39Hcg.qLLw0g(f1116 * f1117), fxz8mb.GU39Hcg.qLLw0g(f1116 * f1117), 0.0f, 0.0f, 12, null), f11, z117, function1, function4, closedFloatingPointRange16, i23), z117, vVpVRy3), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2085116814, true, new RFQ3AA8(closedFloatingPointRange16, f10, list13, function4, vVpVRy3, z117, bcXKTUEszJ2B0a, qwG7ExJJAM6dcNA13), sFMiYa2, 54), sFMiYa2, 3072, 6);
                sFMiYa2 = sFMiYa2;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh3 = jqavh2;
                z14 = z117;
                closedFloatingPointRange3 = closedFloatingPointRange16;
                function5 = function4;
                bcXKTU2 = bcXKTUEszJ2B0a;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new LNd998w(f10, function1, jqavh3, z14, closedFloatingPointRange3, i23, function5, vVpVRy2, bcXKTU2, i11, i12));
            }
        }
        i13 |= 196608;
        i17 = i10;
        i19 = i12 & 64;
        if (i19 != 0) {
            i13 |= 1572864;
            function2 = function0;
        } else {
            function2 = function0;
            if ((i11 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(function2)) {
                    i20 = 1048576;
                } else {
                    i20 = 524288;
                }
                i13 |= i20;
            }
        }
        i21 = i12 & 128;
        if (i21 != 0) {
            i13 |= 12582912;
        } else if ((i11 & 12582912) == 0) {
            if (sFMiYaMK94T.mTWLV(vVpVRy)) {
                i22 = 8388608;
            } else {
                i22 = 4194304;
            }
            i13 |= i22;
        }
        if ((i11 & 100663296) != 0) {
            i13 |= ((i12 & 256) == 0 || !sFMiYaMK94T.mTWLV(bcXKTU)) ? 33554432 : 67108864;
        }
        sFMiYa2 = sFMiYaMK94T;
        if ((i13 & 38347923) == 38347922) {
            sFMiYa2.fIz14cTt();
            if ((i11 & 1) != 0) {
                if (i25 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i14 != 0) {
                    z11 = true;
                }
                if ((i12 & 16) != 0) {
                    closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                    i13 &= -57345;
                } else {
                    closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                }
                if (i16 != 0) {
                    i23 = 0;
                } else {
                    i23 = i17;
                }
                if (i19 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (i21 == 0) {
                }
                if ((i12 & 256) != 0) {
                    i24 = 131072;
                    i13 &= -234881025;
                    z12 = z11;
                    bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                    function4 = function3;
                    closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                } else {
                    i24 = 131072;
                    bcXKTUEszJ2B0a = bcXKTU;
                    closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                    z12 = z11;
                    function4 = function3;
                }
            } else {
                if (i25 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i14 != 0) {
                    z11 = true;
                }
                if ((i12 & 16) != 0) {
                    closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                    i13 &= -57345;
                } else {
                    closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                }
                if (i16 != 0) {
                    i23 = 0;
                } else {
                    i23 = i17;
                }
                if (i19 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (i21 == 0) {
                }
                if ((i12 & 256) != 0) {
                    i24 = 131072;
                    i13 &= -234881025;
                    z12 = z11;
                    bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                    function4 = function3;
                    closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                } else {
                    i24 = 131072;
                    bcXKTUEszJ2B0a = bcXKTU;
                    closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                    z12 = z11;
                    function4 = function3;
                }
            }
            sFMiYa2.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1962335196, i13, -1, "androidx.compose.material.Slider (Slider.kt:159)");
            }
            if (vVpVRy2 == null) {
                sFMiYa2.rJCQt16(246071380);
                objSgXstV2 = sFMiYa2.sgXstV();
                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYa2.z3luKc(objSgXstV2);
                }
                vVpVRy3 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                sFMiYa2.uYRSwDm();
            } else {
                sFMiYa2.rJCQt16(-407704861);
                sFMiYa2.uYRSwDm();
                vVpVRy3 = vVpVRy2;
            }
            if (i23 < 0) {
                throw new IllegalArgumentException("steps should be >= 0");
            }
            QwG7ExJ qwG7ExJJAM6dcNA14 = SvaBAkIt.jAM6dcNA(function1, sFMiYa2, (i13 >> 3) & 14);
            if ((i13 & 458752) == i24) {
                z13 = true;
            } else {
                z13 = false;
            }
            objSgXstV = sFMiYa2.sgXstV();
            if (z13) {
                objSgXstV = sMxPLer(i23);
                sFMiYa2.z3luKc(objSgXstV);
            } else {
                objSgXstV = sMxPLer(i23);
                sFMiYa2.z3luKc(objSgXstV);
            }
            List list14 = (List) objSgXstV;
            androidx.compose.ui.JQAVH jqavhELbhX59K14 = Kuh1mAB7.eLbhX59K(jqavh2);
            float f1118 = eszJ2B0a;
            float f1119 = 2;
            ClosedFloatingPointRange closedFloatingPointRange17 = closedFloatingPointRange2;
            boolean z118 = z12;
            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(FocusableKt.eszJ2B0a(oyaOvpOs(androidx.compose.foundation.layout.Wg91SLQ.rJCQt16(jqavhELbhX59K14, fxz8mb.GU39Hcg.qLLw0g(f1118 * f1119), fxz8mb.GU39Hcg.qLLw0g(f1118 * f1119), 0.0f, 0.0f, 12, null), f11, z118, function1, function4, closedFloatingPointRange17, i23), z118, vVpVRy3), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2085116814, true, new RFQ3AA8(closedFloatingPointRange17, f10, list14, function4, vVpVRy3, z118, bcXKTUEszJ2B0a, qwG7ExJJAM6dcNA14), sFMiYa2, 54), sFMiYa2, 3072, 6);
            sFMiYa2 = sFMiYa2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh3 = jqavh2;
            z14 = z118;
            closedFloatingPointRange3 = closedFloatingPointRange17;
            function5 = function4;
            bcXKTU2 = bcXKTUEszJ2B0a;
        } else {
            sFMiYa2.fIz14cTt();
            if ((i11 & 1) != 0) {
                if (i25 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i14 != 0) {
                    z11 = true;
                }
                if ((i12 & 16) != 0) {
                    closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                    i13 &= -57345;
                } else {
                    closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                }
                if (i16 != 0) {
                    i23 = 0;
                } else {
                    i23 = i17;
                }
                if (i19 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (i21 == 0) {
                }
                if ((i12 & 256) != 0) {
                    i24 = 131072;
                    i13 &= -234881025;
                    z12 = z11;
                    bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                    function4 = function3;
                    closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                } else {
                    i24 = 131072;
                    bcXKTUEszJ2B0a = bcXKTU;
                    closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                    z12 = z11;
                    function4 = function3;
                }
            } else {
                if (i25 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (i14 != 0) {
                    z11 = true;
                }
                if ((i12 & 16) != 0) {
                    closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 1.0f);
                    i13 &= -57345;
                } else {
                    closedFloatingPointRangeRangeTo = closedFloatingPointRange2;
                }
                if (i16 != 0) {
                    i23 = 0;
                } else {
                    i23 = i17;
                }
                if (i19 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (i21 == 0) {
                }
                if ((i12 & 256) != 0) {
                    i24 = 131072;
                    i13 &= -234881025;
                    z12 = z11;
                    bcXKTUEszJ2B0a = AjKBk.eszJ2B0a.eszJ2B0a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, 6, 1023);
                    function4 = function3;
                    closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                } else {
                    i24 = 131072;
                    bcXKTUEszJ2B0a = bcXKTU;
                    closedFloatingPointRange2 = closedFloatingPointRangeRangeTo;
                    z12 = z11;
                    function4 = function3;
                }
            }
            sFMiYa2.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1962335196, i13, -1, "androidx.compose.material.Slider (Slider.kt:159)");
            }
            if (vVpVRy2 == null) {
                sFMiYa2.rJCQt16(246071380);
                objSgXstV2 = sFMiYa2.sgXstV();
                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYa2.z3luKc(objSgXstV2);
                }
                vVpVRy3 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                sFMiYa2.uYRSwDm();
            } else {
                sFMiYa2.rJCQt16(-407704861);
                sFMiYa2.uYRSwDm();
                vVpVRy3 = vVpVRy2;
            }
            if (i23 < 0) {
                throw new IllegalArgumentException("steps should be >= 0");
            }
            QwG7ExJ qwG7ExJJAM6dcNA15 = SvaBAkIt.jAM6dcNA(function1, sFMiYa2, (i13 >> 3) & 14);
            if ((i13 & 458752) == i24) {
                z13 = true;
            } else {
                z13 = false;
            }
            objSgXstV = sFMiYa2.sgXstV();
            if (z13) {
                objSgXstV = sMxPLer(i23);
                sFMiYa2.z3luKc(objSgXstV);
            } else {
                objSgXstV = sMxPLer(i23);
                sFMiYa2.z3luKc(objSgXstV);
            }
            List list15 = (List) objSgXstV;
            androidx.compose.ui.JQAVH jqavhELbhX59K15 = Kuh1mAB7.eLbhX59K(jqavh2);
            float f11110 = eszJ2B0a;
            float f11111 = 2;
            ClosedFloatingPointRange closedFloatingPointRange18 = closedFloatingPointRange2;
            boolean z119 = z12;
            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(FocusableKt.eszJ2B0a(oyaOvpOs(androidx.compose.foundation.layout.Wg91SLQ.rJCQt16(jqavhELbhX59K15, fxz8mb.GU39Hcg.qLLw0g(f11110 * f11111), fxz8mb.GU39Hcg.qLLw0g(f11110 * f11111), 0.0f, 0.0f, 12, null), f11, z119, function1, function4, closedFloatingPointRange18, i23), z119, vVpVRy3), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2085116814, true, new RFQ3AA8(closedFloatingPointRange18, f10, list15, function4, vVpVRy3, z119, bcXKTUEszJ2B0a, qwG7ExJJAM6dcNA15), sFMiYa2, 54), sFMiYa2, 3072, 6);
            sFMiYa2 = sFMiYa2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh3 = jqavh2;
            z14 = z119;
            closedFloatingPointRange3 = closedFloatingPointRange18;
            function5 = function4;
            bcXKTU2 = bcXKTUEszJ2B0a;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new LNd998w(f10, function1, jqavh3, z14, closedFloatingPointRange3, i23, function5, vVpVRy2, bcXKTU2, i11, i12));
        }
    }

    public static final float bsO5Vo(float f10, List list, float f11, float f12) {
        Object obj;
        if (list.isEmpty()) {
            obj = null;
        } else {
            Object obj2 = list.get(0);
            float fAbs = Math.abs(bz1me5.AAnYcst.aXYSYCVY(f11, f12, ((Number) obj2).floatValue()) - f10);
            int lastIndex = CollectionsKt.getLastIndex(list);
            int i10 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    Object obj3 = list.get(i10);
                    float fAbs2 = Math.abs(bz1me5.AAnYcst.aXYSYCVY(f11, f12, ((Number) obj3).floatValue()) - f10);
                    if (Float.compare(fAbs, fAbs2) > 0) {
                        obj2 = obj3;
                        fAbs = fAbs2;
                    }
                    if (i10 == lastIndex) {
                        break;
                    }
                    i10++;
                }
            }
            obj = obj2;
        }
        Float f13 = (Float) obj;
        return f13 != null ? bz1me5.AAnYcst.aXYSYCVY(f11, f12, f13.floatValue()) : f10;
    }

    public static final void eLbhX59K(boolean z10, float f10, List list, BcXKTU bcXKTU, float f11, androidx.compose.foundation.interaction.VVpVRy vVpVRy, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        List list2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1679682785);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.rtsRj(z10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.oyaOvpOs(f10) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            list2 = list;
            i11 |= sFMiYaMK94T.aNB31q(list2) ? 256 : 128;
        } else {
            list2 = list;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(bcXKTU) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            i11 |= sFMiYaMK94T.oyaOvpOs(f11) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(vVpVRy) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(jqavh) ? 1048576 : 524288;
        }
        int i12 = i11;
        if ((599187 & i12) == 599186 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1679682785, i12, -1, "androidx.compose.material.SliderImpl (Slider.kt:592)");
            }
            androidx.compose.ui.JQAVH jqavhIvfTYNl = jqavh.ivfTYNl(oZ7qYn);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            float fWsnPLH = lNd998w.wsnPLH(ivfTYNl);
            float f12 = eszJ2B0a;
            float fWsnPLH2 = lNd998w.wsnPLH(f12);
            float fU4hrVG5i = lNd998w.u4hrVG5i(f11);
            float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(f12 * 2);
            float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(fU4hrVG5i * f10);
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            int i13 = i12 >> 6;
            int i14 = i12 << 9;
            ivfTYNl(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR2, 0.0f, 1, null), bcXKTU, z10, 0.0f, f10, list2, fWsnPLH2, fWsnPLH, sFMiYaMK94T, (i14 & 458752) | (i13 & 112) | 3078 | ((i12 << 6) & 896) | (i14 & 57344));
            zDWsfFRp(bv3FS, mY3jR2, fQLLw0g2, vVpVRy, bcXKTU, z10, fQLLw0g, sFMiYaMK94T, (i13 & 7168) | 1572918 | ((i12 << 3) & 57344) | ((i12 << 15) & 458752));
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new N1vNRFSd(z10, f10, list, bcXKTU, f11, vVpVRy, jqavh, i10));
        }
    }

    public static final void eszJ2B0a(Function1 function1, ClosedFloatingPointRange closedFloatingPointRange, ClosedFloatingPointRange closedFloatingPointRange2, androidx.compose.runtime.FjjWA4N fjjWA4N, float f10, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        float f11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-743965752);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(function1) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(closedFloatingPointRange) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(closedFloatingPointRange2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(fjjWA4N) ? 2048 : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            f11 = f10;
            i11 |= sFMiYaMK94T.oyaOvpOs(f11) ? 16384 : 8192;
        } else {
            f11 = f10;
        }
        if ((i11 & 9363) == 9362 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-743965752, i11, -1, "androidx.compose.material.CorrectValueSideEffect (Slider.kt:847)");
            }
            boolean z10 = ((i11 & 112) == 32) | ((i11 & 14) == 4) | ((57344 & i11) == 16384) | ((i11 & 7168) == 2048) | ((i11 & 896) == 256);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                MY3jR mY3jR = new MY3jR(closedFloatingPointRange, function1, f11, fjjWA4N, closedFloatingPointRange2);
                sFMiYaMK94T.z3luKc(mY3jR);
                objSgXstV = mY3jR;
            }
            androidx.compose.runtime.CWlPQz9u.rjljd6i((Function0) objSgXstV, sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(function1, closedFloatingPointRange, closedFloatingPointRange2, fjjWA4N, f10, i10));
        }
    }

    public static final void ivfTYNl(androidx.compose.ui.JQAVH jqavh, BcXKTU bcXKTU, boolean z10, float f10, float f11, List list, float f12, float f13, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        float f14;
        float f15;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1833126050);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(bcXKTU) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.rtsRj(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.oyaOvpOs(f10) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            f14 = f11;
            i11 |= sFMiYaMK94T.oyaOvpOs(f14) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        } else {
            f14 = f11;
        }
        if ((196608 & i10) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(list) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            f15 = f12;
            i11 |= sFMiYaMK94T.oyaOvpOs(f15) ? 1048576 : 524288;
        } else {
            f15 = f12;
        }
        if ((12582912 & i10) == 0) {
            i11 |= sFMiYaMK94T.oyaOvpOs(f13) ? 8388608 : 4194304;
        }
        if ((i11 & 4793491) == 4793490 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1833126050, i11, -1, "androidx.compose.material.Track (Slider.kt:747)");
            }
            int i12 = ((i11 >> 6) & 14) | 48 | ((i11 << 3) & 896);
            QwG7ExJ qwG7ExJEszJ2B0a = bcXKTU.eszJ2B0a(z10, false, sFMiYaMK94T, i12);
            QwG7ExJ qwG7ExJEszJ2B0a2 = bcXKTU.eszJ2B0a(z10, true, sFMiYaMK94T, i12);
            QwG7ExJ qwG7ExJAXYSYCVY = bcXKTU.aXYSYCVY(z10, false, sFMiYaMK94T, i12);
            QwG7ExJ qwG7ExJAXYSYCVY2 = bcXKTU.aXYSYCVY(z10, true, sFMiYaMK94T, i12);
            boolean zMTWLV = ((29360128 & i11) == 8388608) | ((i11 & 3670016) == 1048576) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a) | ((57344 & i11) == 16384) | ((i11 & 7168) == 2048) | sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a2) | sFMiYaMK94T.aNB31q(list) | sFMiYaMK94T.mTWLV(qwG7ExJAXYSYCVY) | sFMiYaMK94T.mTWLV(qwG7ExJAXYSYCVY2);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                Object gU39Hcg = new GU39Hcg(f15, qwG7ExJEszJ2B0a, f13, f14, f10, qwG7ExJEszJ2B0a2, list, qwG7ExJAXYSYCVY, qwG7ExJAXYSYCVY2);
                sFMiYaMK94T.z3luKc(gU39Hcg);
                objSgXstV = gU39Hcg;
            }
            androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavh, (Function1) objSgXstV, sFMiYaMK94T, i11 & 14);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new HicDZW(jqavh, bcXKTU, z10, f10, f11, list, f12, f13, i10));
        }
    }

    public static final float jAM6dcNA() {
        return eszJ2B0a;
    }

    public static final Object mTWLV(androidx.compose.foundation.gestures.XR9Xco xR9Xco, float f10, float f11, float f12, Continuation continuation) {
        Object objEszJ2B0a = androidx.compose.foundation.gestures.XR9Xco.eszJ2B0a(xR9Xco, null, new JQAVH(f10, f11, f12, null), continuation, 1, null);
        return objEszJ2B0a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEszJ2B0a : Unit.INSTANCE;
    }

    public static final androidx.compose.ui.JQAVH n84TFkA9(androidx.compose.ui.JQAVH jqavh, androidx.compose.foundation.gestures.XR9Xco xR9Xco, androidx.compose.foundation.interaction.VVpVRy vVpVRy, float f10, boolean z10, QwG7ExJ qwG7ExJ, QwG7ExJ qwG7ExJ2, androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z11) {
        return androidx.compose.ui.GU39Hcg.aXYSYCVY(jqavh, androidx.compose.ui.platform.Ctz0A.aXYSYCVY() ? new Bv3FS(xR9Xco, vVpVRy, f10, z10, qwG7ExJ, qwG7ExJ2, fjjWA4N, z11) : androidx.compose.ui.platform.Ctz0A.eszJ2B0a(), new VVpVRy(z11, xR9Xco, vVpVRy, f10, z10, fjjWA4N, qwG7ExJ, qwG7ExJ2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final androidx.compose.ui.JQAVH oyaOvpOs(androidx.compose.ui.JQAVH jqavh, float f10, boolean z10, Function1 function1, Function0 function0, ClosedFloatingPointRange closedFloatingPointRange, int i10) {
        return androidx.compose.foundation.FtRxP0tp.aXYSYCVY(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh, false, new Lx1jI(z10, closedFloatingPointRange, i10, RangesKt.coerceIn(f10, ((Number) closedFloatingPointRange.getStart()).floatValue(), ((Number) closedFloatingPointRange.getEndInclusive()).floatValue()), function1, function0), 1, null), f10, closedFloatingPointRange, i10);
    }

    public static final float rJCQt16(float f10, float f11, float f12) {
        float f13 = f11 - f10;
        float f14 = f13 == 0.0f ? 0.0f : (f12 - f10) / f13;
        float f15 = f14 >= 0.0f ? f14 : 0.0f;
        if (f15 > 1.0f) {
            return 1.0f;
        }
        return f15;
    }

    public static final float rtsRj(float f10, float f11, float f12, float f13, float f14) {
        return bz1me5.AAnYcst.aXYSYCVY(f13, f14, rJCQt16(f10, f11, f12));
    }

    public static final List sMxPLer(int i10) {
        if (i10 == 0) {
            return CollectionsKt.emptyList();
        }
        int i11 = i10 + 2;
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            arrayList.add(Float.valueOf(i12 / (i10 + 1)));
        }
        return arrayList;
    }

    public static final void zDWsfFRp(androidx.compose.foundation.layout.Lx1jI lx1jI, androidx.compose.ui.JQAVH jqavh, float f10, androidx.compose.foundation.interaction.VVpVRy vVpVRy, BcXKTU bcXKTU, boolean z10, float f11, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(428907178);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(lx1jI) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(jqavh) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.oyaOvpOs(f10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(vVpVRy) ? 2048 : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(bcXKTU) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= sFMiYaMK94T.rtsRj(z10) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= sFMiYaMK94T.oyaOvpOs(f11) ? 1048576 : 524288;
        }
        if ((599187 & i11) == 599186 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(428907178, i11, -1, "androidx.compose.material.SliderThumb (Slider.kt:696)");
            }
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, f10, 0.0f, 0.0f, 0.0f, 14, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhDUI84 = lx1jI.dUI84(jqavhUYRSwDm, mY3jR.oZ7qYn());
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI84);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR3 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR3.eszJ2B0a()) {
                objSgXstV = SvaBAkIt.osx7Pl0E();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9 = (androidx.compose.runtime.snapshots.Jg4Z0Io9) objSgXstV;
            boolean z11 = (i11 & 7168) == 2048;
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z11 || objSgXstV2 == mY3jR3.eszJ2B0a()) {
                objSgXstV2 = new XbU7b(vVpVRy, jg4Z0Io9, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            int i12 = i11 >> 9;
            androidx.compose.runtime.CWlPQz9u.dUI84(vVpVRy, (Function2) objSgXstV2, sFMiYaMK94T, i12 & 14);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.ui.draw.AXWzg4r.aXYSYCVY(androidx.compose.foundation.QChIE25g.aXYSYCVY(androidx.compose.foundation.CWlPQz9u.aXYSYCVY(androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(jqavh, f11, f11), vVpVRy, D4KLUvX.dUI84(false, aXYSYCVY, 0L, sFMiYaMK94T, 54, 4)), vVpVRy, false, 2, null), z10 ? !jg4Z0Io9.isEmpty() ? zDWsfFRp : eLbhX59K : fxz8mb.GU39Hcg.qLLw0g(0), r11p5ikb.GU39Hcg.oZ7qYn(), false, 0L, 0L, 24, null), ((androidx.compose.ui.graphics.ANa7XE) bcXKTU.eLbhX59K(z10, sFMiYaMK94T, ((i11 >> 15) & 14) | (i12 & 112)).getValue()).sMxPLer(), r11p5ikb.GU39Hcg.oZ7qYn()), sFMiYaMK94T, 0);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new W7Cnq5(lx1jI, jqavh, f10, vVpVRy, bcXKTU, z10, f11, i10));
        }
    }
}
