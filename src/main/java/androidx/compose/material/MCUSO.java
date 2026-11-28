package androidx.compose.material;

import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.ui.graphics.WEiZIW;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MCUSO {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ Function3<FjjWA4N, androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ FjjWA4N $item;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function3<? super FjjWA4N, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3, FjjWA4N fjjWA4N) {
            super(2);
            this.$content = function3;
            this.$item = fjjWA4N;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2041982076, i10, -1, "androidx.compose.material.FadeInFadeOutWithScale.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SnackbarHost.kt:327)");
            }
            Function3<FjjWA4N, androidx.compose.runtime.SFMiYa, Integer, Unit> function3 = this.$content;
            FjjWA4N fjjWA4N = this.$item;
            Intrinsics.checkNotNull(fjjWA4N);
            function3.invoke(fjjWA4N, sFMiYa, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.animation.core.MY3jR $alpha;
        final /* synthetic */ androidx.compose.animation.core.HicDZW $animation;
        final /* synthetic */ Function0<Unit> $onAnimationFinish;
        final /* synthetic */ boolean $visible;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(androidx.compose.animation.core.MY3jR mY3jR, boolean z10, androidx.compose.animation.core.HicDZW hicDZW, Function0<Unit> function0, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$alpha = mY3jR;
            this.$visible = z10;
            this.$animation = hicDZW;
            this.$onAnimationFinish = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new GU39Hcg(this.$alpha, this.$visible, this.$animation, this.$onAnimationFinish, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            GU39Hcg gU39Hcg;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.animation.core.MY3jR mY3jR = this.$alpha;
                Float fBoxFloat = Boxing.boxFloat(this.$visible ? 1.0f : 0.0f);
                androidx.compose.animation.core.HicDZW hicDZW = this.$animation;
                this.label = 1;
                gU39Hcg = this;
                if (androidx.compose.animation.core.MY3jR.osx7Pl0E(mY3jR, fBoxFloat, hicDZW, null, null, gU39Hcg, 12, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                gU39Hcg = this;
            }
            gU39Hcg.$onAnimationFinish.invoke();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.animation.core.HicDZW $animation;
        final /* synthetic */ androidx.compose.animation.core.MY3jR $scale;
        final /* synthetic */ boolean $visible;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(androidx.compose.animation.core.MY3jR mY3jR, boolean z10, androidx.compose.animation.core.HicDZW hicDZW, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$scale = mY3jR;
            this.$visible = z10;
            this.$animation = hicDZW;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new HicDZW(this.$scale, this.$visible, this.$animation, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.animation.core.MY3jR mY3jR = this.$scale;
                Float fBoxFloat = Boxing.boxFloat(this.$visible ? 1.0f : 0.8f);
                androidx.compose.animation.core.HicDZW hicDZW = this.$animation;
                this.label = 1;
                if (androidx.compose.animation.core.MY3jR.osx7Pl0E(mY3jR, fBoxFloat, hicDZW, null, null, this, 12, null) == coroutine_suspended) {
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
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.ui.platform.GU39Hcg $accessibilityManager;
        final /* synthetic */ FjjWA4N $currentSnackbarData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(FjjWA4N fjjWA4N, androidx.compose.ui.platform.GU39Hcg gU39Hcg, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$currentSnackbarData = fjjWA4N;
            this.$accessibilityManager = gU39Hcg;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$currentSnackbarData, this.$accessibilityManager, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                FjjWA4N fjjWA4N = this.$currentSnackbarData;
                if (fjjWA4N != null) {
                    long jOZ7qYn = MCUSO.oZ7qYn(fjjWA4N.aXYSYCVY(), this.$currentSnackbarData.ivfTYNl() != null, this.$accessibilityManager);
                    this.label = 1;
                    if (kotlinx.coroutines.VX4rr.aXYSYCVY(jOZ7qYn, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$currentSnackbarData.dismiss();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function3 {
        final /* synthetic */ FjjWA4N $current;
        final /* synthetic */ FjjWA4N $key;
        final /* synthetic */ List<FjjWA4N> $keys;
        final /* synthetic */ QChIE25g $state;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function0 {
            final /* synthetic */ FjjWA4N $key;
            final /* synthetic */ QChIE25g $state;

            /* JADX INFO: renamed from: androidx.compose.material.MCUSO$MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0445MY3jR extends Lambda implements Function1 {
                final /* synthetic */ FjjWA4N $key;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0445MY3jR(FjjWA4N fjjWA4N) {
                    super(1);
                    this.$key = fjjWA4N;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(UjGBKKw ujGBKKw) {
                    return Boolean.valueOf(Intrinsics.areEqual(ujGBKKw.eLbhX59K(), this.$key));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(FjjWA4N fjjWA4N, QChIE25g qChIE25g) {
                super(0);
                this.$key = fjjWA4N;
                this.$state = qChIE25g;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m147invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m147invoke() {
                if (Intrinsics.areEqual(this.$key, this.$state.eszJ2B0a())) {
                    return;
                }
                CollectionsKt.removeAll(this.$state.aXYSYCVY(), (Function1) new C0445MY3jR(this.$key));
                androidx.compose.runtime.GJpNs6 gJpNs6ELbhX59K = this.$state.eLbhX59K();
                if (gJpNs6ELbhX59K != null) {
                    gJpNs6ELbhX59K.invalidate();
                }
            }
        }

        /* JADX INFO: renamed from: androidx.compose.material.MCUSO$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0446MY3jR extends Lambda implements Function1 {
            final /* synthetic */ FjjWA4N $key;

            /* JADX INFO: renamed from: androidx.compose.material.MCUSO$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0447MY3jR extends Lambda implements Function0 {
                final /* synthetic */ FjjWA4N $key;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0447MY3jR(FjjWA4N fjjWA4N) {
                    super(0);
                    this.$key = fjjWA4N;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    this.$key.dismiss();
                    return Boolean.TRUE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0446MY3jR(FjjWA4N fjjWA4N) {
                super(1);
                this.$key = fjjWA4N;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.semantics.XR9Xco) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
                androidx.compose.ui.semantics.AXWzg4r.baBvqf(xR9Xco, androidx.compose.ui.semantics.N1vNRFSd.aXYSYCVY.aXYSYCVY());
                androidx.compose.ui.semantics.AXWzg4r.uTIfLNK0(xR9Xco, null, new C0447MY3jR(this.$key), 1, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(FjjWA4N fjjWA4N, FjjWA4N fjjWA4N2, List<FjjWA4N> list, QChIE25g qChIE25g) {
            super(3);
            this.$key = fjjWA4N;
            this.$current = fjjWA4N2;
            this.$keys = list;
            this.$state = qChIE25g;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit>) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            int i11;
            if ((i10 & 6) == 0) {
                i11 = i10 | (sFMiYa.aNB31q(function2) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if ((i11 & 19) == 18 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1471040642, i11, -1, "androidx.compose.material.FadeInFadeOutWithScale.<anonymous>.<anonymous> (SnackbarHost.kt:274)");
            }
            boolean zAreEqual = Intrinsics.areEqual(this.$key, this.$current);
            int i12 = zAreEqual ? 150 : 75;
            int i13 = (!zAreEqual || bz1me5.MY3jR.aXYSYCVY(this.$keys).size() == 1) ? 0 : 75;
            androidx.compose.animation.core.AjKBk ajKBkUTIfLNK0 = androidx.compose.animation.core.JQAVH.uTIfLNK0(i12, i13, androidx.compose.animation.core.ZKBAd.ivfTYNl());
            boolean zANB31q = sFMiYa.aNB31q(this.$key) | sFMiYa.aNB31q(this.$state);
            FjjWA4N fjjWA4N = this.$key;
            QChIE25g qChIE25g = this.$state;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new AAnYcst(fjjWA4N, qChIE25g);
                sFMiYa.z3luKc(objSgXstV);
            }
            QwG7ExJ qwG7ExJOsx7Pl0E = MCUSO.osx7Pl0E(ajKBkUTIfLNK0, zAreEqual, (Function0) objSgXstV, sFMiYa, 0, 0);
            QwG7ExJ qwG7ExJDUI84 = MCUSO.dUI84(androidx.compose.animation.core.JQAVH.uTIfLNK0(i12, i13, androidx.compose.animation.core.ZKBAd.zDWsfFRp()), zAreEqual, sFMiYa, 0);
            androidx.compose.ui.JQAVH jqavhELbhX59K = WEiZIW.eLbhX59K(androidx.compose.ui.JQAVH.eszJ2B0a, ((Number) qwG7ExJDUI84.getValue()).floatValue(), ((Number) qwG7ExJDUI84.getValue()).floatValue(), ((Number) qwG7ExJOsx7Pl0E.getValue()).floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131064, null);
            boolean zANB31q2 = sFMiYa.aNB31q(this.$key);
            FjjWA4N fjjWA4N2 = this.$key;
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new C0446MY3jR(fjjWA4N2);
                sFMiYa.z3luKc(objSgXstV2);
            }
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhELbhX59K, false, (Function1) objSgXstV2, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhZDWsfFRp);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            function2.invoke(sFMiYa, Integer.valueOf(i11 & 14));
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ HUwff $hostState;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ Function3<FjjWA4N, androidx.compose.runtime.SFMiYa, Integer, Unit> $snackbar;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public N1vNRFSd(HUwff hUwff, androidx.compose.ui.JQAVH jqavh, Function3<? super FjjWA4N, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3, int i10, int i11) {
            super(2);
            this.$hostState = hUwff;
            this.$modifier = jqavh;
            this.$snackbar = function3;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            MCUSO.aXYSYCVY(this.$hostState, this.$modifier, this.$snackbar, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ Function3<FjjWA4N, androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ FjjWA4N $current;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(FjjWA4N fjjWA4N, androidx.compose.ui.JQAVH jqavh, Function3<? super FjjWA4N, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3, int i10, int i11) {
            super(2);
            this.$current = fjjWA4N;
            this.$modifier = jqavh;
            this.$content = function3;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            MCUSO.eszJ2B0a(this.$current, this.$modifier, this.$content, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function0 {
        public static final W7Cnq5 INSTANCE = new W7Cnq5();

        public W7Cnq5() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m148invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m148invoke() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class XbU7b {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[OhhnIqrf.values().length];
            try {
                iArr[OhhnIqrf.Indefinite.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OhhnIqrf.Long.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OhhnIqrf.Short.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final void aXYSYCVY(HUwff hUwff, androidx.compose.ui.JQAVH jqavh, Function3 function3, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        Function3 function4;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(431012348);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(hUwff) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(jqavh) ? 32 : 16;
        }
        int i14 = i11 & 4;
        if (i14 != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function3) ? 256 : 128;
        }
        if ((i12 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh2 = jqavh;
            function4 = function3;
        } else {
            if (i13 != 0) {
                jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (i14 != 0) {
                function3 = SFMiYa.eszJ2B0a.eszJ2B0a();
            }
            Function3 function5 = function3;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(431012348, i12, -1, "androidx.compose.material.SnackbarHost (SnackbarHost.kt:157)");
            }
            FjjWA4N fjjWA4NAXYSYCVY = hUwff.aXYSYCVY();
            androidx.compose.ui.platform.GU39Hcg gU39Hcg = (androidx.compose.ui.platform.GU39Hcg) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.eLbhX59K());
            boolean zANB31q = sFMiYaMK94T.aNB31q(fjjWA4NAXYSYCVY) | sFMiYaMK94T.aNB31q(gU39Hcg);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new LNd998w(fjjWA4NAXYSYCVY, gU39Hcg, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.runtime.CWlPQz9u.dUI84(fjjWA4NAXYSYCVY, (Function2) objSgXstV, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavh3 = jqavh;
            eszJ2B0a(hUwff.aXYSYCVY(), jqavh3, function5, sFMiYaMK94T, i12 & 1008, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh3;
            function4 = function5;
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new N1vNRFSd(hUwff, jqavh2, function4, i10, i11));
        }
    }

    public static final QwG7ExJ dUI84(androidx.compose.animation.core.HicDZW hicDZW, boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(2003504988, i10, -1, "androidx.compose.material.animatedScale (SnackbarHost.kt:366)");
        }
        Object objSgXstV = sFMiYa.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR.eszJ2B0a()) {
            objSgXstV = androidx.compose.animation.core.AAnYcst.aXYSYCVY(!z10 ? 1.0f : 0.8f, 0.0f, 2, null);
            sFMiYa.z3luKc(objSgXstV);
        }
        androidx.compose.animation.core.MY3jR mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
        Boolean boolValueOf = Boolean.valueOf(z10);
        boolean zANB31q = sFMiYa.aNB31q(mY3jR2) | ((((i10 & 112) ^ 48) > 32 && sFMiYa.rtsRj(z10)) || (i10 & 48) == 32) | sFMiYa.aNB31q(hicDZW);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
            objSgXstV2 = new HicDZW(mY3jR2, z10, hicDZW, null);
            sFMiYa.z3luKc(objSgXstV2);
        }
        androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf, (Function2) objSgXstV2, sFMiYa, (i10 >> 3) & 14);
        QwG7ExJ qwG7ExJDUI84 = mY3jR2.dUI84();
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return qwG7ExJDUI84;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0062  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x0095  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c8 A[LOOP:0: B:55:0x00c6->B:56:0x00c8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:59:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00fe A[LOOP:1: B:61:0x00fc->B:62:0x00fe, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x0128  */
    /* JADX WARN: Code duplicated, block: B:67:0x0156  */
    /* JADX WARN: Code duplicated, block: B:70:0x0162  */
    /* JADX WARN: Code duplicated, block: B:71:0x0166  */
    /* JADX WARN: Code duplicated, block: B:74:0x0185  */
    /* JADX WARN: Code duplicated, block: B:76:0x0193  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c3 A[LOOP:2: B:78:0x01c1->B:79:0x01c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:85:0x0208  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    public static final void eszJ2B0a(FjjWA4N fjjWA4N, androidx.compose.ui.JQAVH jqavh, Function3 function3, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        Object objSgXstV;
        QChIE25g qChIE25g;
        int i14;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        List listAXYSYCVY;
        int size;
        int i15;
        List listAXYSYCVY2;
        ArrayList arrayList;
        int size2;
        int i16;
        List mutableList;
        List listAXYSYCVY3;
        List listAXYSYCVY4;
        int size3;
        int i17;
        androidx.compose.ui.JQAVH jqavh3;
        OTtpwH oTtpwHNyeBEo;
        FjjWA4N fjjWA4N2 = fjjWA4N;
        int i18 = 6;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(2036134589);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? sFMiYaMK94T.mTWLV(fjjWA4N2) : sFMiYaMK94T.aNB31q(fjjWA4N2) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i19 = i11 & 2;
        if (i19 == 0) {
            if ((i10 & 48) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            if ((i11 & 4) != 0) {
                i12 |= 384;
            } else if ((i10 & 384) == 0) {
                if (sFMiYaMK94T.aNB31q(function3)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i12 |= i13;
            }
            if ((i12 & 147) == 146 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i19 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2036134589, i12, -1, "androidx.compose.material.FadeInFadeOutWithScale (SnackbarHost.kt:263)");
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new QChIE25g();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                qChIE25g = (QChIE25g) objSgXstV;
                if (Intrinsics.areEqual(fjjWA4N2, qChIE25g.eszJ2B0a())) {
                    i14 = 6;
                    sFMiYaMK94T.rJCQt16(1524065801);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(1521898746);
                    qChIE25g.zDWsfFRp(fjjWA4N2);
                    listAXYSYCVY2 = qChIE25g.aXYSYCVY();
                    arrayList = new ArrayList(listAXYSYCVY2.size());
                    size2 = listAXYSYCVY2.size();
                    for (i16 = 0; i16 < size2; i16++) {
                        arrayList.add((FjjWA4N) ((UjGBKKw) listAXYSYCVY2.get(i16)).eLbhX59K());
                    }
                    mutableList = CollectionsKt.toMutableList((Collection) arrayList);
                    if (!mutableList.contains(fjjWA4N2)) {
                        mutableList.add(fjjWA4N2);
                    }
                    qChIE25g.aXYSYCVY().clear();
                    listAXYSYCVY3 = bz1me5.MY3jR.aXYSYCVY(mutableList);
                    listAXYSYCVY4 = qChIE25g.aXYSYCVY();
                    size3 = listAXYSYCVY3.size();
                    i17 = 0;
                    while (i17 < size3) {
                        FjjWA4N fjjWA4N3 = (FjjWA4N) listAXYSYCVY3.get(i17);
                        listAXYSYCVY4.add(new UjGBKKw(fjjWA4N3, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1471040642, true, new MY3jR(fjjWA4N3, fjjWA4N2, mutableList, qChIE25g), sFMiYaMK94T, 54)));
                        i17++;
                        fjjWA4N2 = fjjWA4N;
                        i18 = i18;
                    }
                    i14 = i18;
                    sFMiYaMK94T.uYRSwDm();
                }
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh2);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                function2AXYSYCVY = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                qChIE25g.ivfTYNl(androidx.compose.runtime.Lx1jI.aXYSYCVY(sFMiYaMK94T, 0));
                sFMiYaMK94T.rJCQt16(1801432280);
                listAXYSYCVY = qChIE25g.aXYSYCVY();
                size = listAXYSYCVY.size();
                for (i15 = 0; i15 < size; i15++) {
                    UjGBKKw ujGBKKw = (UjGBKKw) listAXYSYCVY.get(i15);
                    FjjWA4N fjjWA4N4 = (FjjWA4N) ujGBKKw.eszJ2B0a();
                    Function3 function3AXYSYCVY = ujGBKKw.aXYSYCVY();
                    sFMiYaMK94T.sVizei(2123976768, fjjWA4N4);
                    function3AXYSYCVY.invoke(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2041982076, true, new AAnYcst(function3, fjjWA4N4), sFMiYaMK94T, 54), sFMiYaMK94T, Integer.valueOf(i14));
                    sFMiYaMK94T.gOqrBax();
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                sFMiYaMK94T.qLLw0g();
            }
            jqavh3 = jqavh2;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new RFQ3AA8(fjjWA4N, jqavh3, function3, i10, i11));
            }
        }
        i12 |= 48;
        jqavh2 = jqavh;
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            if (sFMiYaMK94T.aNB31q(function3)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i12 |= i13;
        }
        if ((i12 & 147) == 146) {
            if (i19 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2036134589, i12, -1, "androidx.compose.material.FadeInFadeOutWithScale (SnackbarHost.kt:263)");
            }
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new QChIE25g();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            qChIE25g = (QChIE25g) objSgXstV;
            if (Intrinsics.areEqual(fjjWA4N2, qChIE25g.eszJ2B0a())) {
                sFMiYaMK94T.rJCQt16(1521898746);
                qChIE25g.zDWsfFRp(fjjWA4N2);
                listAXYSYCVY2 = qChIE25g.aXYSYCVY();
                arrayList = new ArrayList(listAXYSYCVY2.size());
                size2 = listAXYSYCVY2.size();
                while (i16 < size2) {
                    arrayList.add((FjjWA4N) ((UjGBKKw) listAXYSYCVY2.get(i16)).eLbhX59K());
                }
                mutableList = CollectionsKt.toMutableList((Collection) arrayList);
                if (!mutableList.contains(fjjWA4N2)) {
                    mutableList.add(fjjWA4N2);
                }
                qChIE25g.aXYSYCVY().clear();
                listAXYSYCVY3 = bz1me5.MY3jR.aXYSYCVY(mutableList);
                listAXYSYCVY4 = qChIE25g.aXYSYCVY();
                size3 = listAXYSYCVY3.size();
                i17 = 0;
                while (i17 < size3) {
                    FjjWA4N fjjWA4N5 = (FjjWA4N) listAXYSYCVY3.get(i17);
                    listAXYSYCVY4.add(new UjGBKKw(fjjWA4N5, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1471040642, true, new MY3jR(fjjWA4N5, fjjWA4N2, mutableList, qChIE25g), sFMiYaMK94T, 54)));
                    i17++;
                    fjjWA4N2 = fjjWA4N;
                    i18 = i18;
                }
                i14 = i18;
                sFMiYaMK94T.uYRSwDm();
            } else {
                i14 = 6;
                sFMiYaMK94T.rJCQt16(1524065801);
                sFMiYaMK94T.uYRSwDm();
            }
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh2);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn2, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
            function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            qChIE25g.ivfTYNl(androidx.compose.runtime.Lx1jI.aXYSYCVY(sFMiYaMK94T, 0));
            sFMiYaMK94T.rJCQt16(1801432280);
            listAXYSYCVY = qChIE25g.aXYSYCVY();
            size = listAXYSYCVY.size();
            while (i15 < size) {
                UjGBKKw ujGBKKw2 = (UjGBKKw) listAXYSYCVY.get(i15);
                FjjWA4N fjjWA4N6 = (FjjWA4N) ujGBKKw2.eszJ2B0a();
                Function3 function3AXYSYCVY2 = ujGBKKw2.aXYSYCVY();
                sFMiYaMK94T.sVizei(2123976768, fjjWA4N6);
                function3AXYSYCVY2.invoke(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2041982076, true, new AAnYcst(function3, fjjWA4N6), sFMiYaMK94T, 54), sFMiYaMK94T, Integer.valueOf(i14));
                sFMiYaMK94T.gOqrBax();
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        } else {
            if (i19 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2036134589, i12, -1, "androidx.compose.material.FadeInFadeOutWithScale (SnackbarHost.kt:263)");
            }
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new QChIE25g();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            qChIE25g = (QChIE25g) objSgXstV;
            if (Intrinsics.areEqual(fjjWA4N2, qChIE25g.eszJ2B0a())) {
                sFMiYaMK94T.rJCQt16(1521898746);
                qChIE25g.zDWsfFRp(fjjWA4N2);
                listAXYSYCVY2 = qChIE25g.aXYSYCVY();
                arrayList = new ArrayList(listAXYSYCVY2.size());
                size2 = listAXYSYCVY2.size();
                while (i16 < size2) {
                    arrayList.add((FjjWA4N) ((UjGBKKw) listAXYSYCVY2.get(i16)).eLbhX59K());
                }
                mutableList = CollectionsKt.toMutableList((Collection) arrayList);
                if (!mutableList.contains(fjjWA4N2)) {
                    mutableList.add(fjjWA4N2);
                }
                qChIE25g.aXYSYCVY().clear();
                listAXYSYCVY3 = bz1me5.MY3jR.aXYSYCVY(mutableList);
                listAXYSYCVY4 = qChIE25g.aXYSYCVY();
                size3 = listAXYSYCVY3.size();
                i17 = 0;
                while (i17 < size3) {
                    FjjWA4N fjjWA4N7 = (FjjWA4N) listAXYSYCVY3.get(i17);
                    listAXYSYCVY4.add(new UjGBKKw(fjjWA4N7, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1471040642, true, new MY3jR(fjjWA4N7, fjjWA4N2, mutableList, qChIE25g), sFMiYaMK94T, 54)));
                    i17++;
                    fjjWA4N2 = fjjWA4N;
                    i18 = i18;
                }
                i14 = i18;
                sFMiYaMK94T.uYRSwDm();
            } else {
                i14 = 6;
                sFMiYaMK94T.rJCQt16(1524065801);
                sFMiYaMK94T.uYRSwDm();
            }
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh2);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn3, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
            function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            qChIE25g.ivfTYNl(androidx.compose.runtime.Lx1jI.aXYSYCVY(sFMiYaMK94T, 0));
            sFMiYaMK94T.rJCQt16(1801432280);
            listAXYSYCVY = qChIE25g.aXYSYCVY();
            size = listAXYSYCVY.size();
            while (i15 < size) {
                UjGBKKw ujGBKKw3 = (UjGBKKw) listAXYSYCVY.get(i15);
                FjjWA4N fjjWA4N8 = (FjjWA4N) ujGBKKw3.eszJ2B0a();
                Function3 function3AXYSYCVY3 = ujGBKKw3.aXYSYCVY();
                sFMiYaMK94T.sVizei(2123976768, fjjWA4N8);
                function3AXYSYCVY3.invoke(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2041982076, true, new AAnYcst(function3, fjjWA4N8), sFMiYaMK94T, 54), sFMiYaMK94T, Integer.valueOf(i14));
                sFMiYaMK94T.gOqrBax();
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        jqavh3 = jqavh2;
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new RFQ3AA8(fjjWA4N, jqavh3, function3, i10, i11));
        }
    }

    public static final long oZ7qYn(OhhnIqrf ohhnIqrf, boolean z10, androidx.compose.ui.platform.GU39Hcg gU39Hcg) {
        long j10;
        int i10 = XbU7b.eszJ2B0a[ohhnIqrf.ordinal()];
        if (i10 == 1) {
            j10 = LongCompanionObject.MAX_VALUE;
        } else if (i10 == 2) {
            j10 = 10000;
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            j10 = 4000;
        }
        long j11 = j10;
        return gU39Hcg == null ? j11 : gU39Hcg.eszJ2B0a(j11, true, true, z10);
    }

    public static final QwG7ExJ osx7Pl0E(androidx.compose.animation.core.HicDZW hicDZW, boolean z10, Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        if ((i11 & 4) != 0) {
            function0 = W7Cnq5.INSTANCE;
        }
        Function0 function1 = function0;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1016418159, i10, -1, "androidx.compose.material.animatedOpacity (SnackbarHost.kt:353)");
        }
        Object objSgXstV = sFMiYa.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR.eszJ2B0a()) {
            objSgXstV = androidx.compose.animation.core.AAnYcst.aXYSYCVY(!z10 ? 1.0f : 0.0f, 0.0f, 2, null);
            sFMiYa.z3luKc(objSgXstV);
        }
        androidx.compose.animation.core.MY3jR mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
        Boolean boolValueOf = Boolean.valueOf(z10);
        boolean zANB31q = sFMiYa.aNB31q(mY3jR2) | ((((i10 & 112) ^ 48) > 32 && sFMiYa.rtsRj(z10)) || (i10 & 48) == 32) | sFMiYa.aNB31q(hicDZW) | ((((i10 & 896) ^ 384) > 256 && sFMiYa.mTWLV(function1)) || (i10 & 384) == 256);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
            Object gU39Hcg = new GU39Hcg(mY3jR2, z10, hicDZW, function1, null);
            sFMiYa.z3luKc(gU39Hcg);
            objSgXstV2 = gU39Hcg;
        }
        androidx.compose.runtime.CWlPQz9u.dUI84(boolValueOf, (Function2) objSgXstV2, sFMiYa, (i10 >> 3) & 14);
        QwG7ExJ qwG7ExJDUI84 = mY3jR2.dUI84();
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return qwG7ExJDUI84;
    }
}
