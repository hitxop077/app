package androidx.compose.animation.core;

import androidx.compose.animation.core.ROakya.LNd998w;
import androidx.compose.animation.core.ROakya.MY3jR;
import androidx.compose.runtime.QwG7ExJ;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class CPitRVD {
    public static final Function1 eszJ2B0a = AAnYcst.INSTANCE;
    public static final Lazy aXYSYCVY = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) MY3jR.INSTANCE);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            invoke((DrXCNOo9) null);
            return Unit.INSTANCE;
        }

        public final void invoke(DrXCNOo9 drXCNOo9) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.animation.core.ROakya.MY3jR $lazyAnim;
        final /* synthetic */ ROakya $this_createDeferredAnimation;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements androidx.compose.runtime.UvR31Td {
            public final /* synthetic */ ROakya.MY3jR aXYSYCVY;
            public final /* synthetic */ ROakya eszJ2B0a;

            public MY3jR(ROakya rOakya, ROakya.MY3jR mY3jR) {
                this.eszJ2B0a = rOakya;
                this.aXYSYCVY = mY3jR;
            }

            @Override // androidx.compose.runtime.UvR31Td
            public void dispose() {
                this.eszJ2B0a.wtGiK9b(this.aXYSYCVY);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(ROakya rOakya, androidx.compose.animation.core.ROakya.MY3jR mY3jR) {
            super(1);
            this.$this_createDeferredAnimation = rOakya;
            this.$lazyAnim = mY3jR;
        }

        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.runtime.UvR31Td invoke(androidx.compose.runtime.O0DWnU o0DWnU) {
            return new MY3jR(this.$this_createDeferredAnimation, this.$lazyAnim);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        /* JADX INFO: renamed from: androidx.compose.animation.core.CPitRVD$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0315MY3jR extends Lambda implements Function1 {
            public static final C0315MY3jR INSTANCE = new C0315MY3jR();

            public C0315MY3jR() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Function0<Unit>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Function0<Unit> function0) {
                function0.invoke();
            }
        }

        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.compose.runtime.snapshots.RkdvoZ invoke() {
            androidx.compose.runtime.snapshots.RkdvoZ rkdvoZ = new androidx.compose.runtime.snapshots.RkdvoZ(C0315MY3jR.INSTANCE);
            rkdvoZ.rtsRj();
            return rkdvoZ;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        final /* synthetic */ ROakya $this_createTransitionAnimation;
        final /* synthetic */ androidx.compose.animation.core.ROakya.LNd998w $transitionAnimation;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements androidx.compose.runtime.UvR31Td {
            public final /* synthetic */ ROakya.LNd998w aXYSYCVY;
            public final /* synthetic */ ROakya eszJ2B0a;

            public MY3jR(ROakya rOakya, ROakya.LNd998w lNd998w) {
                this.eszJ2B0a = rOakya;
                this.aXYSYCVY = lNd998w;
            }

            @Override // androidx.compose.runtime.UvR31Td
            public void dispose() {
                this.eszJ2B0a.jdF33N(this.aXYSYCVY);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(ROakya rOakya, androidx.compose.animation.core.ROakya.LNd998w lNd998w) {
            super(1);
            this.$this_createTransitionAnimation = rOakya;
            this.$transitionAnimation = lNd998w;
        }

        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.runtime.UvR31Td invoke(androidx.compose.runtime.O0DWnU o0DWnU) {
            this.$this_createTransitionAnimation.eLbhX59K(this.$transitionAnimation);
            return new MY3jR(this.$this_createTransitionAnimation, this.$transitionAnimation);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ ROakya $this_createChildTransitionInternal;
        final /* synthetic */ ROakya $transition;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements androidx.compose.runtime.UvR31Td {
            public final /* synthetic */ ROakya aXYSYCVY;
            public final /* synthetic */ ROakya eszJ2B0a;

            public MY3jR(ROakya rOakya, ROakya rOakya2) {
                this.eszJ2B0a = rOakya;
                this.aXYSYCVY = rOakya2;
            }

            @Override // androidx.compose.runtime.UvR31Td
            public void dispose() {
                this.eszJ2B0a.gA0EO(this.aXYSYCVY);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(ROakya rOakya, ROakya rOakya2) {
            super(1);
            this.$this_createChildTransitionInternal = rOakya;
            this.$transition = rOakya2;
        }

        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.runtime.UvR31Td invoke(androidx.compose.runtime.O0DWnU o0DWnU) {
            this.$this_createChildTransitionInternal.zDWsfFRp(this.$transition);
            return new MY3jR(this.$this_createChildTransitionInternal, this.$transition);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function1 {
        final /* synthetic */ ROakya $transition;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements androidx.compose.runtime.UvR31Td {
            public final /* synthetic */ ROakya eszJ2B0a;

            public MY3jR(ROakya rOakya) {
                this.eszJ2B0a = rOakya;
            }

            @Override // androidx.compose.runtime.UvR31Td
            public void dispose() {
                this.eszJ2B0a.c1pvtY();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(ROakya rOakya) {
            super(1);
            this.$transition = rOakya;
        }

        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.runtime.UvR31Td invoke(androidx.compose.runtime.O0DWnU o0DWnU) {
            return new MY3jR(this.$transition);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function1 {
        final /* synthetic */ ROakya $transition;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements androidx.compose.runtime.UvR31Td {
            public final /* synthetic */ ROakya eszJ2B0a;

            public MY3jR(ROakya rOakya) {
                this.eszJ2B0a = rOakya;
            }

            @Override // androidx.compose.runtime.UvR31Td
            public void dispose() {
                this.eszJ2B0a.c1pvtY();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(ROakya rOakya) {
            super(1);
            this.$transition = rOakya;
        }

        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.runtime.UvR31Td invoke(androidx.compose.runtime.O0DWnU o0DWnU) {
            return new MY3jR(this.$transition);
        }
    }

    public static final ROakya.MY3jR aXYSYCVY(ROakya rOakya, Wg91SLQ wg91SLQ, String str, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        if ((i11 & 2) != 0) {
            str = "DeferredAnimation";
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1714122528, i10, -1, "androidx.compose.animation.core.createDeferredAnimation (Transition.kt:1779)");
        }
        int i12 = (i10 & 14) ^ 6;
        boolean z10 = true;
        boolean z11 = (i12 > 4 && sFMiYa.mTWLV(rOakya)) || (i10 & 6) == 4;
        Object objSgXstV = sFMiYa.sgXstV();
        if (z11 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = rOakya.new MY3jR(wg91SLQ, str);
            sFMiYa.z3luKc(objSgXstV);
        }
        ROakya.MY3jR mY3jR = (ROakya.MY3jR) objSgXstV;
        if ((i12 <= 4 || !sFMiYa.mTWLV(rOakya)) && (i10 & 6) != 4) {
            z10 = false;
        }
        boolean zANB31q = sFMiYa.aNB31q(mY3jR) | z10;
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV2 = new LNd998w(rOakya, mY3jR);
            sFMiYa.z3luKc(objSgXstV2);
        }
        androidx.compose.runtime.CWlPQz9u.eLbhX59K(mY3jR, (Function1) objSgXstV2, sFMiYa, 0);
        if (rOakya.bsO5Vo()) {
            mY3jR.zDWsfFRp();
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return mY3jR;
    }

    public static final QwG7ExJ eLbhX59K(ROakya rOakya, Object obj, Object obj2, EY5bX eY5bX, Wg91SLQ wg91SLQ, String str, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-304821198, i10, -1, "androidx.compose.animation.core.createTransitionAnimation (Transition.kt:1900)");
        }
        int i11 = (i10 & 14) ^ 6;
        boolean z10 = true;
        boolean z11 = (i11 > 4 && sFMiYa.mTWLV(rOakya)) || (i10 & 6) == 4;
        Object objSgXstV = sFMiYa.sgXstV();
        if (z11 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            Object lNd998w = rOakya.new LNd998w(obj, Bv3FS.rjljd6i(wg91SLQ, obj2), wg91SLQ, str);
            sFMiYa.z3luKc(lNd998w);
            objSgXstV = lNd998w;
        }
        ROakya.LNd998w lNd998w2 = (ROakya.LNd998w) objSgXstV;
        if (rOakya.bsO5Vo()) {
            lNd998w2.hOK23P5(obj, obj2, eY5bX);
        } else {
            lNd998w2.yiLiUsMh(obj2, eY5bX);
        }
        if ((i11 <= 4 || !sFMiYa.mTWLV(rOakya)) && (i10 & 6) != 4) {
            z10 = false;
        }
        boolean zMTWLV = sFMiYa.mTWLV(lNd998w2) | z10;
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV2 = new N1vNRFSd(rOakya, lNd998w2);
            sFMiYa.z3luKc(objSgXstV2);
        }
        androidx.compose.runtime.CWlPQz9u.eLbhX59K(lNd998w2, (Function1) objSgXstV2, sFMiYa, 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return lNd998w2;
    }

    public static final ROakya eszJ2B0a(ROakya rOakya, Object obj, Object obj2, String str, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-198307638, i10, -1, "androidx.compose.animation.core.createChildTransitionInternal (Transition.kt:1825)");
        }
        int i11 = (i10 & 14) ^ 6;
        boolean z10 = true;
        boolean z11 = (i11 > 4 && sFMiYa.mTWLV(rOakya)) || (i10 & 6) == 4;
        Object objSgXstV = sFMiYa.sgXstV();
        if (z11 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new ROakya(new Kuh1mAB7(obj), rOakya, rOakya.zPJpxWz() + " > " + str);
            sFMiYa.z3luKc(objSgXstV);
        }
        ROakya rOakya2 = (ROakya) objSgXstV;
        if ((i11 <= 4 || !sFMiYa.mTWLV(rOakya)) && (i10 & 6) != 4) {
            z10 = false;
        }
        boolean zMTWLV = sFMiYa.mTWLV(rOakya2) | z10;
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV2 = new RFQ3AA8(rOakya, rOakya2);
            sFMiYa.z3luKc(objSgXstV2);
        }
        androidx.compose.runtime.CWlPQz9u.eLbhX59K(rOakya2, (Function1) objSgXstV2, sFMiYa, 0);
        if (rOakya.bsO5Vo()) {
            rOakya2.z3luKc(obj, obj2, rOakya.qLLw0g());
        } else {
            rOakya2.aNB31q(obj2);
            rOakya2.ceTXybVl(false);
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return rOakya2;
    }

    public static final ROakya ivfTYNl(Kuh1mAB7 kuh1mAB7, String str, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(882913843, i10, -1, "androidx.compose.animation.core.updateTransition (Transition.kt:873)");
        }
        ROakya rOakyaZDWsfFRp = zDWsfFRp(kuh1mAB7, str, sFMiYa, i10 & 126, 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return rOakyaZDWsfFRp;
    }

    public static final ROakya osx7Pl0E(Object obj, String str, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(2029166765, i10, -1, "androidx.compose.animation.core.updateTransition (Transition.kt:91)");
        }
        Object objSgXstV = sFMiYa.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR.eszJ2B0a()) {
            objSgXstV = new ROakya(obj, str);
            sFMiYa.z3luKc(objSgXstV);
        }
        ROakya rOakya = (ROakya) objSgXstV;
        rOakya.ivfTYNl(obj, sFMiYa, (i10 & 8) | 48 | (i10 & 14));
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
            objSgXstV2 = new W7Cnq5(rOakya);
            sFMiYa.z3luKc(objSgXstV2);
        }
        androidx.compose.runtime.CWlPQz9u.eLbhX59K(rOakya, (Function1) objSgXstV2, sFMiYa, 54);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return rOakya;
    }

    public static final ROakya zDWsfFRp(BcXKTU bcXKTU, String str, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1643203617, i10, -1, "androidx.compose.animation.core.rememberTransition (Transition.kt:820)");
        }
        boolean z10 = (((i10 & 14) ^ 6) > 4 && sFMiYa.mTWLV(bcXKTU)) || (i10 & 6) == 4;
        Object objSgXstV = sFMiYa.sgXstV();
        if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new ROakya(bcXKTU, str);
            sFMiYa.z3luKc(objSgXstV);
        }
        ROakya rOakya = (ROakya) objSgXstV;
        sFMiYa.rJCQt16(1030875195);
        rOakya.ivfTYNl(bcXKTU.aXYSYCVY(), sFMiYa, 0);
        sFMiYa.uYRSwDm();
        boolean zMTWLV = sFMiYa.mTWLV(rOakya);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV2 = new XbU7b(rOakya);
            sFMiYa.z3luKc(objSgXstV2);
        }
        androidx.compose.runtime.CWlPQz9u.eLbhX59K(rOakya, (Function1) objSgXstV2, sFMiYa, 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return rOakya;
    }
}
