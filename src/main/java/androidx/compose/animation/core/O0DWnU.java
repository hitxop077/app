package androidx.compose.animation.core;

import androidx.compose.animation.core.UvR31Td.MY3jR;
import androidx.compose.runtime.QwG7ExJ;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class O0DWnU {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ UvR31Td $this_animateValue;
        final /* synthetic */ UvR31Td.MY3jR $transitionAnimation;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements androidx.compose.runtime.UvR31Td {
            public final /* synthetic */ UvR31Td.MY3jR aXYSYCVY;
            public final /* synthetic */ UvR31Td eszJ2B0a;

            public MY3jR(UvR31Td uvR31Td, UvR31Td.MY3jR mY3jR) {
                this.eszJ2B0a = uvR31Td;
                this.aXYSYCVY = mY3jR;
            }

            @Override // androidx.compose.runtime.UvR31Td
            public void dispose() {
                this.eszJ2B0a.q1ORKN(this.aXYSYCVY);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(UvR31Td uvR31Td, UvR31Td.MY3jR mY3jR) {
            super(1);
            this.$this_animateValue = uvR31Td;
            this.$transitionAnimation = mY3jR;
        }

        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.runtime.UvR31Td invoke(androidx.compose.runtime.O0DWnU o0DWnU) {
            this.$this_animateValue.osx7Pl0E(this.$transitionAnimation);
            return new MY3jR(this.$this_animateValue, this.$transitionAnimation);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        final /* synthetic */ QChIE25g $animationSpec;
        final /* synthetic */ Object $initialValue;
        final /* synthetic */ Object $targetValue;
        final /* synthetic */ UvR31Td.MY3jR $transitionAnimation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Object obj, UvR31Td.MY3jR mY3jR, Object obj2, QChIE25g qChIE25g) {
            super(0);
            this.$initialValue = obj;
            this.$transitionAnimation = mY3jR;
            this.$targetValue = obj2;
            this.$animationSpec = qChIE25g;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m48invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m48invoke() {
            if (Intrinsics.areEqual(this.$initialValue, this.$transitionAnimation.yxejkub()) && Intrinsics.areEqual(this.$targetValue, this.$transitionAnimation.sMxPLer())) {
                return;
            }
            this.$transitionAnimation.d3penA(this.$initialValue, this.$targetValue, this.$animationSpec);
        }
    }

    public static final QwG7ExJ aXYSYCVY(UvR31Td uvR31Td, Object obj, Object obj2, Wg91SLQ wg91SLQ, QChIE25g qChIE25g, String str, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        UvR31Td uvR31Td2;
        Object obj3;
        Object obj4;
        QChIE25g qChIE25g2;
        if ((i11 & 16) != 0) {
            str = "ValueAnimation";
        }
        String str2 = str;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1062847727, i10, -1, "androidx.compose.animation.core.animateValue (InfiniteTransition.kt:260)");
        }
        Object objSgXstV = sFMiYa.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR.eszJ2B0a()) {
            uvR31Td2 = uvR31Td;
            obj3 = obj;
            obj4 = obj2;
            qChIE25g2 = qChIE25g;
            UvR31Td.MY3jR mY3jR2 = uvR31Td2.new MY3jR(obj3, obj4, wg91SLQ, qChIE25g2, str2);
            sFMiYa.z3luKc(mY3jR2);
            objSgXstV = mY3jR2;
        } else {
            uvR31Td2 = uvR31Td;
            obj3 = obj;
            obj4 = obj2;
            qChIE25g2 = qChIE25g;
        }
        UvR31Td.MY3jR mY3jR3 = (UvR31Td.MY3jR) objSgXstV;
        boolean z10 = true;
        boolean z11 = ((((i10 & 112) ^ 48) > 32 && sFMiYa.aNB31q(obj3)) || (i10 & 48) == 32) | ((((i10 & 896) ^ 384) > 256 && sFMiYa.aNB31q(obj4)) || (i10 & 384) == 256);
        if ((((57344 & i10) ^ 24576) <= 16384 || !sFMiYa.aNB31q(qChIE25g2)) && (i10 & 24576) != 16384) {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (z12 || objSgXstV2 == mY3jR.eszJ2B0a()) {
            objSgXstV2 = new MY3jR(obj3, mY3jR3, obj4, qChIE25g2);
            sFMiYa.z3luKc(objSgXstV2);
        }
        androidx.compose.runtime.CWlPQz9u.rjljd6i((Function0) objSgXstV2, sFMiYa, 0);
        boolean zANB31q = sFMiYa.aNB31q(uvR31Td2);
        Object objSgXstV3 = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV3 == mY3jR.eszJ2B0a()) {
            objSgXstV3 = new AAnYcst(uvR31Td2, mY3jR3);
            sFMiYa.z3luKc(objSgXstV3);
        }
        androidx.compose.runtime.CWlPQz9u.eLbhX59K(mY3jR3, (Function1) objSgXstV3, sFMiYa, 6);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return mY3jR3;
    }

    public static final UvR31Td eLbhX59K(String str, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        if ((i11 & 1) != 0) {
            str = "InfiniteTransition";
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1013651573, i10, -1, "androidx.compose.animation.core.rememberInfiniteTransition (InfiniteTransition.kt:44)");
        }
        Object objSgXstV = sFMiYa.sgXstV();
        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new UvR31Td(str);
            sFMiYa.z3luKc(objSgXstV);
        }
        UvR31Td uvR31Td = (UvR31Td) objSgXstV;
        uvR31Td.uTIfLNK0(sFMiYa, 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return uvR31Td;
    }

    public static final QwG7ExJ eszJ2B0a(UvR31Td uvR31Td, float f10, float f11, QChIE25g qChIE25g, String str, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        if ((i11 & 8) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-644770905, i10, -1, "androidx.compose.animation.core.animateFloat (InfiniteTransition.kt:316)");
        }
        int i12 = i10 << 3;
        QwG7ExJ qwG7ExJAXYSYCVY = aXYSYCVY(uvR31Td, Float.valueOf(f10), Float.valueOf(f11), FjjWA4N.rjljd6i(FloatCompanionObject.INSTANCE), qChIE25g, str2, sFMiYa, (i10 & 1022) | (57344 & i12) | (i12 & 458752), 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return qwG7ExJAXYSYCVY;
    }
}
