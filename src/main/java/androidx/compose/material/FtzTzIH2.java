package androidx.compose.material;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class FtzTzIH2 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        final /* synthetic */ androidx.compose.animation.core.HicDZW $animationSpec;
        final /* synthetic */ Function1<Object, Boolean> $confirmStateChange;
        final /* synthetic */ Object $initialValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Object obj, androidx.compose.animation.core.HicDZW hicDZW, Function1<Object, Boolean> function1) {
            super(0);
            this.$initialValue = obj;
            this.$animationSpec = hicDZW;
            this.$confirmStateChange = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final HUx1xD invoke() {
            return new HUx1xD(this.$initialValue, this.$animationSpec, this.$confirmStateChange);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function3 {
        final /* synthetic */ Map<Float, Object> $anchors;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $interactionSource;
        final /* synthetic */ androidx.compose.foundation.gestures.AliKj1I $orientation;
        final /* synthetic */ Q5YIo $resistance;
        final /* synthetic */ boolean $reverseDirection;
        final /* synthetic */ HUx1xD $state;
        final /* synthetic */ Function2<Object, Object, GJpNs6> $thresholds;
        final /* synthetic */ float $velocityThreshold;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function3 {
            final /* synthetic */ HUx1xD $state;
            /* synthetic */ float F$0;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ HUx1xD $state;
                final /* synthetic */ float $velocity;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MY3jR(HUx1xD hUx1xD, float f10, Continuation<? super MY3jR> continuation) {
                    super(2, continuation);
                    this.$state = hUx1xD;
                    this.$velocity = f10;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new MY3jR(this.$state, this.$velocity, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        HUx1xD hUx1xD = this.$state;
                        float f10 = this.$velocity;
                        this.label = 1;
                        if (hUx1xD.mK94T(f10, this) == coroutine_suspended) {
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
                    return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(HUx1xD hUx1xD, Continuation<? super AAnYcst> continuation) {
                super(3, continuation);
                this.$state = hUx1xD;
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
                kotlinx.coroutines.Lx1jI.zDWsfFRp((kotlinx.coroutines.QLaNltKD) this.L$0, null, null, new MY3jR(this.$state, this.F$0, null), 3, null);
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, float f10, Continuation<? super Unit> continuation) {
                AAnYcst aAnYcst = new AAnYcst(this.$state, continuation);
                aAnYcst.L$0 = qLaNltKD;
                aAnYcst.F$0 = f10;
                return aAnYcst.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Map<Float, Object> $anchors;
            final /* synthetic */ fxz8mb.LNd998w $density;
            final /* synthetic */ Q5YIo $resistance;
            final /* synthetic */ HUx1xD $state;
            final /* synthetic */ Function2<Object, Object, GJpNs6> $thresholds;
            final /* synthetic */ float $velocityThreshold;
            int label;

            /* JADX INFO: renamed from: androidx.compose.material.FtzTzIH2$LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0436MY3jR extends Lambda implements Function2 {
                final /* synthetic */ Map<Float, Object> $anchors;
                final /* synthetic */ fxz8mb.LNd998w $density;
                final /* synthetic */ Function2<Object, Object, GJpNs6> $thresholds;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0436MY3jR(Map<Float, Object> map, Function2<Object, Object, ? extends GJpNs6> function2, fxz8mb.LNd998w lNd998w) {
                    super(2);
                    this.$anchors = map;
                    this.$thresholds = function2;
                    this.$density = lNd998w;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke(((Number) obj).floatValue(), ((Number) obj2).floatValue());
                }

                public final Float invoke(float f10, float f11) {
                    return Float.valueOf(this.$thresholds.invoke(MapsKt.getValue(this.$anchors, Float.valueOf(f10)), MapsKt.getValue(this.$anchors, Float.valueOf(f11))).eszJ2B0a(this.$density, f10, f11));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public MY3jR(HUx1xD hUx1xD, Map<Float, Object> map, Q5YIo q5YIo, fxz8mb.LNd998w lNd998w, Function2<Object, Object, ? extends GJpNs6> function2, float f10, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$state = hUx1xD;
                this.$anchors = map;
                this.$resistance = q5YIo;
                this.$density = lNd998w;
                this.$thresholds = function2;
                this.$velocityThreshold = f10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$state, this.$anchors, this.$resistance, this.$density, this.$thresholds, this.$velocityThreshold, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Map mapQ1ORKN = this.$state.q1ORKN();
                    this.$state.nyeBEo(this.$anchors);
                    this.$state.gA0EO(this.$resistance);
                    this.$state.fk0tr(new C0436MY3jR(this.$anchors, this.$thresholds, this.$density));
                    this.$state.z3luKc(this.$density.wsnPLH(this.$velocityThreshold));
                    HUx1xD hUx1xD = this.$state;
                    Map<Float, Object> map = this.$anchors;
                    this.label = 1;
                    if (hUx1xD.eTQUrp(mapQ1ORKN, map, this) == coroutine_suspended) {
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
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(Map<Float, Object> map, HUx1xD hUx1xD, Q5YIo q5YIo, Function2<Object, Object, ? extends GJpNs6> function2, float f10, androidx.compose.foundation.gestures.AliKj1I aliKj1I, boolean z10, androidx.compose.foundation.interaction.VVpVRy vVpVRy, boolean z11) {
            super(3);
            this.$anchors = map;
            this.$state = hUx1xD;
            this.$resistance = q5YIo;
            this.$thresholds = function2;
            this.$velocityThreshold = f10;
            this.$orientation = aliKj1I;
            this.$enabled = z10;
            this.$interactionSource = vVpVRy;
            this.$reverseDirection = z11;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((androidx.compose.ui.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final androidx.compose.ui.JQAVH invoke(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            sFMiYa.rJCQt16(43594985);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(43594985, i10, -1, "androidx.compose.material.swipeable.<anonymous> (Swipeable.kt:596)");
            }
            if (this.$anchors.isEmpty()) {
                throw new IllegalArgumentException("You must have at least one anchor.");
            }
            if (CollectionsKt.distinct(this.$anchors.values()).size() != this.$anchors.size()) {
                throw new IllegalArgumentException("You cannot have two anchors mapped to the same state.");
            }
            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            this.$state.qLLw0g(this.$anchors);
            Map<Float, Object> map = this.$anchors;
            Object obj = this.$state;
            boolean zMTWLV = sFMiYa.mTWLV(obj) | sFMiYa.aNB31q(this.$anchors) | sFMiYa.mTWLV(this.$resistance) | sFMiYa.mTWLV(this.$thresholds) | sFMiYa.mTWLV(lNd998w) | sFMiYa.oyaOvpOs(this.$velocityThreshold);
            HUx1xD hUx1xD = this.$state;
            Map<Float, Object> map2 = this.$anchors;
            Q5YIo q5YIo = this.$resistance;
            Function2<Object, Object, GJpNs6> function2 = this.$thresholds;
            float f10 = this.$velocityThreshold;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                Object mY3jR = new MY3jR(hUx1xD, map2, q5YIo, lNd998w, function2, f10, null);
                sFMiYa.z3luKc(mY3jR);
                objSgXstV = mY3jR;
            }
            androidx.compose.runtime.CWlPQz9u.osx7Pl0E(map, obj, (Function2) objSgXstV, sFMiYa, 0);
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            boolean zEImdmIyv = this.$state.eImdmIyv();
            androidx.compose.foundation.gestures.XR9Xco xR9XcoRJCQt16 = this.$state.rJCQt16();
            androidx.compose.foundation.gestures.AliKj1I aliKj1I = this.$orientation;
            boolean z10 = this.$enabled;
            androidx.compose.foundation.interaction.VVpVRy vVpVRy = this.$interactionSource;
            boolean zMTWLV2 = sFMiYa.mTWLV(this.$state);
            HUx1xD hUx1xD2 = this.$state;
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new AAnYcst(hUx1xD2, null);
                sFMiYa.z3luKc(objSgXstV2);
            }
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.gestures.JmXmcSi.oZ7qYn(mY3jR2, xR9XcoRJCQt16, aliKj1I, z10, vVpVRy, zEImdmIyv, null, (Function3) objSgXstV2, this.$reverseDirection, 32, null);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return jqavhOZ7qYn;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(Object obj) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        final /* synthetic */ Map $anchors$inlined;
        final /* synthetic */ boolean $enabled$inlined;
        final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $interactionSource$inlined;
        final /* synthetic */ androidx.compose.foundation.gestures.AliKj1I $orientation$inlined;
        final /* synthetic */ Q5YIo $resistance$inlined;
        final /* synthetic */ boolean $reverseDirection$inlined;
        final /* synthetic */ HUx1xD $state$inlined;
        final /* synthetic */ Function2 $thresholds$inlined;
        final /* synthetic */ float $velocityThreshold$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(HUx1xD hUx1xD, Map map, androidx.compose.foundation.gestures.AliKj1I aliKj1I, boolean z10, boolean z11, androidx.compose.foundation.interaction.VVpVRy vVpVRy, Function2 function2, Q5YIo q5YIo, float f10) {
            super(1);
            this.$state$inlined = hUx1xD;
            this.$anchors$inlined = map;
            this.$orientation$inlined = aliKj1I;
            this.$enabled$inlined = z10;
            this.$reverseDirection$inlined = z11;
            this.$interactionSource$inlined = vVpVRy;
            this.$thresholds$inlined = function2;
            this.$resistance$inlined = q5YIo;
            this.$velocityThreshold$inlined = f10;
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
    public static final class RFQ3AA8 extends Lambda implements Function2 {
        public static final RFQ3AA8 INSTANCE = new RFQ3AA8();

        public RFQ3AA8() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final UvR31Td invoke(Object obj, Object obj2) {
            return new UvR31Td(fxz8mb.GU39Hcg.qLLw0g(56), null);
        }
    }

    public static final HUx1xD dUI84(Object obj, androidx.compose.animation.core.HicDZW hicDZW, Function1 function1, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        if ((i11 & 2) != 0) {
            hicDZW = IGmZk.eszJ2B0a.eszJ2B0a();
        }
        if ((i11 & 4) != 0) {
            function1 = MY3jR.INSTANCE;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1237755169, i10, -1, "androidx.compose.material.rememberSwipeableState (Swipeable.kt:479)");
        }
        Object[] objArr = new Object[0];
        androidx.compose.runtime.saveable.JQAVH jqavhEszJ2B0a = HUx1xD.rJCQt16.eszJ2B0a(hicDZW, function1);
        boolean zANB31q = ((((i10 & 14) ^ 6) > 4 && sFMiYa.aNB31q(obj)) || (i10 & 6) == 4) | sFMiYa.aNB31q(hicDZW) | ((((i10 & 896) ^ 384) > 256 && sFMiYa.mTWLV(function1)) || (i10 & 384) == 256);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new AAnYcst(obj, hicDZW, function1);
            sFMiYa.z3luKc(objSgXstV);
        }
        HUx1xD hUx1xD = (HUx1xD) androidx.compose.runtime.saveable.AAnYcst.eLbhX59K(objArr, jqavhEszJ2B0a, null, (Function0) objSgXstV, sFMiYa, 0, 4);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return hUx1xD;
    }

    public static final List ivfTYNl(float f10, Set set) {
        Object obj;
        Set set2 = set;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : set2) {
            if (((Number) obj2).floatValue() <= ((double) f10) + 0.001d) {
                arrayList.add(obj2);
            }
        }
        Object obj3 = null;
        int i10 = 1;
        if (!arrayList.isEmpty()) {
            obj = arrayList.get(0);
            float fFloatValue = ((Number) obj).floatValue();
            int lastIndex = CollectionsKt.getLastIndex(arrayList);
            if (1 <= lastIndex) {
                int i11 = 1;
                while (true) {
                    Object obj4 = arrayList.get(i11);
                    float fFloatValue2 = ((Number) obj4).floatValue();
                    if (Float.compare(fFloatValue, fFloatValue2) < 0) {
                        obj = obj4;
                        fFloatValue = fFloatValue2;
                    }
                    if (i11 == lastIndex) {
                        break;
                    }
                    i11++;
                }
            }
        } else {
            obj = null;
        }
        Float f11 = (Float) obj;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj5 : set2) {
            if (((Number) obj5).floatValue() >= ((double) f10) - 0.001d) {
                arrayList2.add(obj5);
            }
        }
        if (!arrayList2.isEmpty()) {
            Object obj6 = arrayList2.get(0);
            float fFloatValue3 = ((Number) obj6).floatValue();
            int lastIndex2 = CollectionsKt.getLastIndex(arrayList2);
            if (1 <= lastIndex2) {
                while (true) {
                    Object obj7 = arrayList2.get(i10);
                    float fFloatValue4 = ((Number) obj7).floatValue();
                    if (Float.compare(fFloatValue3, fFloatValue4) > 0) {
                        obj6 = obj7;
                        fFloatValue3 = fFloatValue4;
                    }
                    if (i10 == lastIndex2) {
                        break;
                    }
                    i10++;
                }
            }
            obj3 = obj6;
        }
        Float f12 = (Float) obj3;
        if (f11 == null) {
            return CollectionsKt.listOfNotNull(f12);
        }
        if (f12 == null) {
            return CollectionsKt.listOf(f11);
        }
        return Intrinsics.areEqual(f11, f12) ? CollectionsKt.listOf(f11) : CollectionsKt.listOf((Object[]) new Float[]{f11, f12});
    }

    public static final androidx.compose.ui.JQAVH oZ7qYn(androidx.compose.ui.JQAVH jqavh, HUx1xD hUx1xD, Map map, androidx.compose.foundation.gestures.AliKj1I aliKj1I, boolean z10, boolean z11, androidx.compose.foundation.interaction.VVpVRy vVpVRy, Function2 function2, Q5YIo q5YIo, float f10) {
        return androidx.compose.ui.GU39Hcg.aXYSYCVY(jqavh, androidx.compose.ui.platform.Ctz0A.aXYSYCVY() ? new N1vNRFSd(hUx1xD, map, aliKj1I, z10, z11, vVpVRy, function2, q5YIo, f10) : androidx.compose.ui.platform.Ctz0A.eszJ2B0a(), new LNd998w(map, hUx1xD, q5YIo, function2, f10, aliKj1I, z10, vVpVRy, z11));
    }

    public static final Float osx7Pl0E(Map map, Object obj) {
        Object next;
        Iterator it2 = map.entrySet().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.areEqual(((Map.Entry) next).getValue(), obj));
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (Float) entry.getKey();
        }
        return null;
    }

    public static final float zDWsfFRp(float f10, float f11, Set set, Function2 function2, float f12, float f13) {
        List listIvfTYNl = ivfTYNl(f10, set);
        int size = listIvfTYNl.size();
        if (size == 0) {
            return f11;
        }
        if (size == 1) {
            return ((Number) listIvfTYNl.get(0)).floatValue();
        }
        float fFloatValue = ((Number) listIvfTYNl.get(0)).floatValue();
        float fFloatValue2 = ((Number) listIvfTYNl.get(1)).floatValue();
        return (f11 > f10 ? f12 > (-f13) && f10 > ((Number) function2.invoke(Float.valueOf(fFloatValue2), Float.valueOf(fFloatValue))).floatValue() : f12 >= f13 || f10 >= ((Number) function2.invoke(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2))).floatValue()) ? fFloatValue2 : fFloatValue;
    }
}
