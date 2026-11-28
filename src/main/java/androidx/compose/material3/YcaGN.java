package androidx.compose.material3;

import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.H2DWl;
import androidx.compose.ui.graphics.JmDWKvbs;
import androidx.compose.ui.graphics.Y1YjOjK6;
import com.paytm.network.utils.RedirectTrail;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class YcaGN {
    public static final float eszJ2B0a = fxz8mb.GU39Hcg.qLLw0g(48);
    public static final float aXYSYCVY = fxz8mb.GU39Hcg.qLLw0g(24);
    public static final long eLbhX59K = Y1YjOjK6.eszJ2B0a(0.5f, 0.0f);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        final /* synthetic */ Function0<Unit> $onDismissRequest;
        final /* synthetic */ androidx.compose.animation.core.MY3jR $predictiveBackProgress;
        final /* synthetic */ kotlinx.coroutines.QLaNltKD $scope;
        final /* synthetic */ VaiTyLF $sheetState;

        /* JADX INFO: renamed from: androidx.compose.material3.YcaGN$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0477AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ VaiTyLF $sheetState;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0477AAnYcst(VaiTyLF vaiTyLF, Continuation<? super C0477AAnYcst> continuation) {
                super(2, continuation);
                this.$sheetState = vaiTyLF;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0477AAnYcst(this.$sheetState, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    VaiTyLF vaiTyLF = this.$sheetState;
                    this.label = 1;
                    if (vaiTyLF.q1ORKN(this) == coroutine_suspended) {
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
                return ((C0477AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends Lambda implements Function1 {
            final /* synthetic */ Function0<Unit> $onDismissRequest;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LNd998w(Function0<Unit> function0) {
                super(1);
                this.$onDismissRequest = function0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable th2) {
                this.$onDismissRequest.invoke();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.animation.core.MY3jR $predictiveBackProgress;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(androidx.compose.animation.core.MY3jR mY3jR, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$predictiveBackProgress = mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$predictiveBackProgress, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.compose.animation.core.MY3jR mY3jR = this.$predictiveBackProgress;
                    Float fBoxFloat = Boxing.boxFloat(0.0f);
                    this.label = 1;
                    if (androidx.compose.animation.core.MY3jR.osx7Pl0E(mY3jR, fBoxFloat, null, null, null, this, 14, null) == coroutine_suspended) {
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

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
            final /* synthetic */ VaiTyLF $sheetState;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(VaiTyLF vaiTyLF, Continuation<? super RFQ3AA8> continuation) {
                super(2, continuation);
                this.$sheetState = vaiTyLF;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new RFQ3AA8(this.$sheetState, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    VaiTyLF vaiTyLF = this.$sheetState;
                    this.label = 1;
                    if (vaiTyLF.zPJpxWz(this) == coroutine_suspended) {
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
                return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(VaiTyLF vaiTyLF, kotlinx.coroutines.QLaNltKD qLaNltKD, androidx.compose.animation.core.MY3jR mY3jR, Function0<Unit> function0) {
            super(0);
            this.$sheetState = vaiTyLF;
            this.$scope = qLaNltKD;
            this.$predictiveBackProgress = mY3jR;
            this.$onDismissRequest = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m166invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m166invoke() {
            if (this.$sheetState.ivfTYNl() != ROakya.Expanded || !this.$sheetState.dUI84()) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(this.$scope, null, null, new RFQ3AA8(this.$sheetState, null), 3, null).q1ORKN(new LNd998w(this.$onDismissRequest));
            } else {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(this.$scope, null, null, new MY3jR(this.$predictiveBackProgress, null), 3, null);
                kotlinx.coroutines.Lx1jI.zDWsfFRp(this.$scope, null, null, new C0477AAnYcst(this.$sheetState, null), 3, null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.animation.core.MY3jR $predictiveBackProgress;
        final /* synthetic */ VaiTyLF $sheetState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(VaiTyLF vaiTyLF, androidx.compose.animation.core.MY3jR mY3jR) {
            super(1);
            this.$sheetState = vaiTyLF;
            this.$predictiveBackProgress = mY3jR;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((JmDWKvbs) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(JmDWKvbs jmDWKvbs) {
            float fSMxPLer = this.$sheetState.zDWsfFRp().sMxPLer();
            float fDUI84 = fu36n3.VVpVRy.dUI84(jmDWKvbs.eszJ2B0a());
            if (Float.isNaN(fSMxPLer) || Float.isNaN(fDUI84) || fDUI84 == 0.0f) {
                return;
            }
            float fFloatValue = ((Number) this.$predictiveBackProgress.uYRSwDm()).floatValue();
            jmDWKvbs.zPJpxWz(YcaGN.zPJpxWz(jmDWKvbs, fFloatValue));
            jmDWKvbs.q1ORKN(YcaGN.qLLw0g(jmDWKvbs, fFloatValue));
            jmDWKvbs.oqgjooY(Y1YjOjK6.eszJ2B0a(0.5f, (fSMxPLer + fDUI84) / fDUI84));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function2 {
        public static final GU39Hcg INSTANCE = new GU39Hcg();

        public GU39Hcg() {
            super(2);
        }

        public final androidx.compose.foundation.layout.ANa7XE invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            sFMiYa.rJCQt16(-11444670);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-11444670, i10, -1, "androidx.compose.material3.ModalBottomSheetContent.<anonymous> (ModalBottomSheet.kt:212)");
            }
            androidx.compose.foundation.layout.ANa7XE aNa7XEDUI84 = androidx.compose.material3.LNd998w.eszJ2B0a.dUI84(sFMiYa, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return aNa7XEDUI84;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0<Unit> $onDismissRequest;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ Function0<Unit> $onDismissRequest;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Function0<Unit> function0) {
                super(1);
                this.$onDismissRequest = function0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m167invokek4lQ0M(((fu36n3.W7Cnq5) obj).bsO5Vo());
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
            public final void m167invokek4lQ0M(long j10) {
                this.$onDismissRequest.invoke();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Gyx10a(Function0<Unit> function0, Continuation<? super Gyx10a> continuation) {
            super(2, continuation);
            this.$onDismissRequest = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Gyx10a gyx10a = new Gyx10a(this.$onDismissRequest, continuation);
            gyx10a.L$0 = obj;
            return gyx10a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Continuation<? super Unit> continuation) {
            return ((Gyx10a) create(rNKsLmd, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd = (androidx.compose.ui.input.pointer.RNKsLmd) this.L$0;
                MY3jR mY3jR = new MY3jR(this.$onDismissRequest);
                this.label = 1;
                if (androidx.compose.foundation.gestures.YcaGN.zPJpxWz(rNKsLmd, null, null, null, mY3jR, this, 7, null) == coroutine_suspended) {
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
    public static final class HicDZW extends Lambda implements Function2 {
        final /* synthetic */ VaiTyLF $sheetState;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function1 {
            final /* synthetic */ float $fullHeight;
            final /* synthetic */ long $sheetSize;
            final /* synthetic */ VaiTyLF $sheetState;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(float f10, long j10, VaiTyLF vaiTyLF) {
                super(1);
                this.$fullHeight = f10;
                this.$sheetSize = j10;
                this.$sheetState = vaiTyLF;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.material3.internal.HicDZW) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.material3.internal.HicDZW hicDZW) {
                hicDZW.eszJ2B0a(ROakya.Hidden, this.$fullHeight);
                if (fxz8mb.NUIvmoc.osx7Pl0E(this.$sheetSize) > this.$fullHeight / 2 && !this.$sheetState.oZ7qYn()) {
                    hicDZW.eszJ2B0a(ROakya.PartiallyExpanded, this.$fullHeight / 2.0f);
                }
                if (fxz8mb.NUIvmoc.osx7Pl0E(this.$sheetSize) != 0) {
                    hicDZW.eszJ2B0a(ROakya.Expanded, Math.max(0.0f, this.$fullHeight - fxz8mb.NUIvmoc.osx7Pl0E(this.$sheetSize)));
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[ROakya.values().length];
                try {
                    iArr[ROakya.Hidden.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ROakya.PartiallyExpanded.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ROakya.Expanded.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                eszJ2B0a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(VaiTyLF vaiTyLF) {
            super(2);
            this.$sheetState = vaiTyLF;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m168invokeGpV2Q24(((fxz8mb.NUIvmoc) obj).zPJpxWz(), ((fxz8mb.AAnYcst) obj2).jAM6dcNA());
        }

        /* JADX INFO: renamed from: invoke-GpV2Q24, reason: not valid java name */
        public final Pair<androidx.compose.material3.internal.GU39Hcg, ROakya> m168invokeGpV2Q24(long j10, long j11) {
            ROakya rOakya;
            androidx.compose.material3.internal.GU39Hcg gU39HcgEszJ2B0a = androidx.compose.material3.internal.RFQ3AA8.eszJ2B0a(new AAnYcst(fxz8mb.AAnYcst.qLLw0g(j11), j10, this.$sheetState));
            int i10 = MY3jR.eszJ2B0a[((ROakya) this.$sheetState.zDWsfFRp().c1pvtY()).ordinal()];
            if (i10 == 1) {
                rOakya = ROakya.Hidden;
            } else {
                if (i10 != 2 && i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                rOakya = ROakya.PartiallyExpanded;
                if (!gU39HcgEszJ2B0a.eLbhX59K(rOakya)) {
                    rOakya = ROakya.Expanded;
                    if (!gU39HcgEszJ2B0a.eLbhX59K(rOakya)) {
                        rOakya = ROakya.Hidden;
                    }
                }
            }
            return TuplesKt.to(gU39HcgEszJ2B0a, rOakya);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function3 {
        final /* synthetic */ Function1<Float, Unit> $settleToDismiss;
        /* synthetic */ float F$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public JQAVH(Function1<? super Float, Unit> function1, Continuation<? super JQAVH> continuation) {
            super(3, continuation);
            this.$settleToDismiss = function1;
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
            this.$settleToDismiss.invoke(Boxing.boxFloat(this.F$0));
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, float f10, Continuation<? super Unit> continuation) {
            JQAVH jqavh = new JQAVH(this.$settleToDismiss, continuation);
            jqavh.F$0 = f10;
            return jqavh.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ VaiTyLF $sheetState;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(VaiTyLF vaiTyLF, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$sheetState = vaiTyLF;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$sheetState, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VaiTyLF vaiTyLF = this.$sheetState;
                this.label = 1;
                if (vaiTyLF.yxejkub(this) == coroutine_suspended) {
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
    public static final class Lx1jI extends Lambda implements Function1 {
        final /* synthetic */ String $bottomSheetPaneTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(String str) {
            super(1);
            this.$bottomSheetPaneTitle = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
            androidx.compose.ui.semantics.AXWzg4r.zlPyDfl(xR9Xco, this.$bottomSheetPaneTitle);
            androidx.compose.ui.semantics.AXWzg4r.sgCXktTD(xR9Xco, 0.0f);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(2);
        }

        public final androidx.compose.foundation.layout.ANa7XE invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            sFMiYa.rJCQt16(58488196);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(58488196, i10, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.kt:129)");
            }
            androidx.compose.foundation.layout.ANa7XE aNa7XEDUI84 = androidx.compose.material3.LNd998w.eszJ2B0a.dUI84(sFMiYa, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return aNa7XEDUI84;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$changed1;
        final /* synthetic */ int $$default;
        final /* synthetic */ long $containerColor;
        final /* synthetic */ Function3<androidx.compose.foundation.layout.NUIvmoc, androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ long $contentColor;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, androidx.compose.foundation.layout.ANa7XE> $contentWindowInsets;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $dragHandle;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ Function0<Unit> $onDismissRequest;
        final /* synthetic */ CWlPQz9u $properties;
        final /* synthetic */ long $scrimColor;
        final /* synthetic */ H2DWl $shape;
        final /* synthetic */ float $sheetMaxWidth;
        final /* synthetic */ VaiTyLF $sheetState;
        final /* synthetic */ float $tonalElevation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public N1vNRFSd(Function0<Unit> function0, androidx.compose.ui.JQAVH jqavh, VaiTyLF vaiTyLF, float f10, H2DWl h2DWl, long j10, long j11, float f11, long j12, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, ? extends androidx.compose.foundation.layout.ANa7XE> function3, CWlPQz9u cWlPQz9u, Function3<? super androidx.compose.foundation.layout.NUIvmoc, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function4, int i10, int i11, int i12) {
            super(2);
            this.$onDismissRequest = function0;
            this.$modifier = jqavh;
            this.$sheetState = vaiTyLF;
            this.$sheetMaxWidth = f10;
            this.$shape = h2DWl;
            this.$containerColor = j10;
            this.$contentColor = j11;
            this.$tonalElevation = f11;
            this.$scrimColor = j12;
            this.$dragHandle = function2;
            this.$contentWindowInsets = function3;
            this.$properties = cWlPQz9u;
            this.$content = function4;
            this.$$changed = i10;
            this.$$changed1 = i11;
            this.$$default = i12;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            YcaGN.eszJ2B0a(this.$onDismissRequest, this.$modifier, this.$sheetState, this.$sheetMaxWidth, this.$shape, this.$containerColor, this.$contentColor, this.$tonalElevation, this.$scrimColor, this.$dragHandle, this.$contentWindowInsets, this.$properties, this.$content, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1), androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends Lambda implements Function1 {
        final /* synthetic */ String $closeSheet;
        final /* synthetic */ Function0<Unit> $onDismissRequest;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function0 {
            final /* synthetic */ Function0<Unit> $onDismissRequest;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Function0<Unit> function0) {
                super(0);
                this.$onDismissRequest = function0;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                this.$onDismissRequest.invoke();
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NUIvmoc(String str, Function0<Unit> function0) {
            super(1);
            this.$closeSheet = str;
            this.$onDismissRequest = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
            androidx.compose.ui.semantics.AXWzg4r.sgCXktTD(xR9Xco, 1.0f);
            androidx.compose.ui.semantics.AXWzg4r.akPTh9t(xR9Xco, this.$closeSheet);
            androidx.compose.ui.semantics.AXWzg4r.mK94T(xR9Xco, null, new MY3jR(this.$onDismissRequest), 1, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 extends Lambda implements Function1 {
        public static final O5Z56VT6 INSTANCE = new O5Z56VT6();

        public O5Z56VT6() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(ROakya rOakya) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function2 {
        final /* synthetic */ Function0<Unit> $animateToDismiss;
        final /* synthetic */ long $containerColor;
        final /* synthetic */ Function3<androidx.compose.foundation.layout.NUIvmoc, androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ long $contentColor;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, androidx.compose.foundation.layout.ANa7XE> $contentWindowInsets;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $dragHandle;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ androidx.compose.animation.core.MY3jR $predictiveBackProgress;
        final /* synthetic */ kotlinx.coroutines.QLaNltKD $scope;
        final /* synthetic */ long $scrimColor;
        final /* synthetic */ Function1<Float, Unit> $settleToDismiss;
        final /* synthetic */ H2DWl $shape;
        final /* synthetic */ float $sheetMaxWidth;
        final /* synthetic */ VaiTyLF $sheetState;
        final /* synthetic */ float $tonalElevation;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            public static final MY3jR INSTANCE = new MY3jR();

            public MY3jR() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.semantics.XR9Xco) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
                androidx.compose.ui.semantics.AXWzg4r.aB0u11(xR9Xco, true);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(long j10, Function0<Unit> function0, VaiTyLF vaiTyLF, androidx.compose.animation.core.MY3jR mY3jR, kotlinx.coroutines.QLaNltKD qLaNltKD, Function1<? super Float, Unit> function1, androidx.compose.ui.JQAVH jqavh, float f10, H2DWl h2DWl, long j11, long j12, float f11, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, ? extends androidx.compose.foundation.layout.ANa7XE> function3, Function3<? super androidx.compose.foundation.layout.NUIvmoc, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function4) {
            super(2);
            this.$scrimColor = j10;
            this.$animateToDismiss = function0;
            this.$sheetState = vaiTyLF;
            this.$predictiveBackProgress = mY3jR;
            this.$scope = qLaNltKD;
            this.$settleToDismiss = function1;
            this.$modifier = jqavh;
            this.$sheetMaxWidth = f10;
            this.$shape = h2DWl;
            this.$containerColor = j11;
            this.$contentColor = j12;
            this.$tonalElevation = f11;
            this.$dragHandle = function2;
            this.$contentWindowInsets = function3;
            this.$content = function4;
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
                androidx.compose.runtime.Gyx10a.rrOpSI(-314673510, i10, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.kt:168)");
            }
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(androidx.compose.foundation.layout.PI2oT3rO.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null)), false, MY3jR.INSTANCE, 1, null);
            long j10 = this.$scrimColor;
            Function0<Unit> function0 = this.$animateToDismiss;
            VaiTyLF vaiTyLF = this.$sheetState;
            androidx.compose.animation.core.MY3jR mY3jR = this.$predictiveBackProgress;
            kotlinx.coroutines.QLaNltKD qLaNltKD = this.$scope;
            Function1<Float, Unit> function1 = this.$settleToDismiss;
            androidx.compose.ui.JQAVH jqavh = this.$modifier;
            float f10 = this.$sheetMaxWidth;
            H2DWl h2DWl = this.$shape;
            long j11 = this.$containerColor;
            long j12 = this.$contentColor;
            float f11 = this.$tonalElevation;
            Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> function2 = this.$dragHandle;
            Function2<androidx.compose.runtime.SFMiYa, Integer, androidx.compose.foundation.layout.ANa7XE> function3 = this.$contentWindowInsets;
            Function3<androidx.compose.foundation.layout.NUIvmoc, androidx.compose.runtime.SFMiYa, Integer, Unit> function4 = this.$content;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhZDWsfFRp);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            YcaGN.eLbhX59K(j10, function0, vaiTyLF.rjljd6i() != ROakya.Hidden, sFMiYa, 0);
            YcaGN.aXYSYCVY(bv3FS, mY3jR, qLaNltKD, function0, function1, jqavh, vaiTyLF, f10, h2DWl, j11, j12, f11, function2, function3, function4, sFMiYa, (androidx.compose.animation.core.MY3jR.uTIfLNK0 << 3) | 6, 0, 0);
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$changed1;
        final /* synthetic */ int $$default;
        final /* synthetic */ Function0<Unit> $animateToDismiss;
        final /* synthetic */ long $containerColor;
        final /* synthetic */ Function3<androidx.compose.foundation.layout.NUIvmoc, androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ long $contentColor;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, androidx.compose.foundation.layout.ANa7XE> $contentWindowInsets;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $dragHandle;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ androidx.compose.animation.core.MY3jR $predictiveBackProgress;
        final /* synthetic */ kotlinx.coroutines.QLaNltKD $scope;
        final /* synthetic */ Function1<Float, Unit> $settleToDismiss;
        final /* synthetic */ H2DWl $shape;
        final /* synthetic */ float $sheetMaxWidth;
        final /* synthetic */ VaiTyLF $sheetState;
        final /* synthetic */ androidx.compose.foundation.layout.Lx1jI $this_ModalBottomSheetContent;
        final /* synthetic */ float $tonalElevation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public SFMiYa(androidx.compose.foundation.layout.Lx1jI lx1jI, androidx.compose.animation.core.MY3jR mY3jR, kotlinx.coroutines.QLaNltKD qLaNltKD, Function0<Unit> function0, Function1<? super Float, Unit> function1, androidx.compose.ui.JQAVH jqavh, VaiTyLF vaiTyLF, float f10, H2DWl h2DWl, long j10, long j11, float f11, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, ? extends androidx.compose.foundation.layout.ANa7XE> function3, Function3<? super androidx.compose.foundation.layout.NUIvmoc, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function4, int i10, int i11, int i12) {
            super(2);
            this.$this_ModalBottomSheetContent = lx1jI;
            this.$predictiveBackProgress = mY3jR;
            this.$scope = qLaNltKD;
            this.$animateToDismiss = function0;
            this.$settleToDismiss = function1;
            this.$modifier = jqavh;
            this.$sheetState = vaiTyLF;
            this.$sheetMaxWidth = f10;
            this.$shape = h2DWl;
            this.$containerColor = j10;
            this.$contentColor = j11;
            this.$tonalElevation = f11;
            this.$dragHandle = function2;
            this.$contentWindowInsets = function3;
            this.$content = function4;
            this.$$changed = i10;
            this.$$changed1 = i11;
            this.$$default = i12;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            YcaGN.aXYSYCVY(this.$this_ModalBottomSheetContent, this.$predictiveBackProgress, this.$scope, this.$animateToDismiss, this.$settleToDismiss, this.$modifier, this.$sheetState, this.$sheetMaxWidth, this.$shape, this.$containerColor, this.$contentColor, this.$tonalElevation, this.$dragHandle, this.$contentWindowInsets, this.$content, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1), androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends Lambda implements Function1 {
        final /* synthetic */ QwG7ExJ $alpha$delegate;
        final /* synthetic */ long $color;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public U080F(long j10, QwG7ExJ qwG7ExJ) {
            super(1);
            this.$color = j10;
            this.$alpha$delegate = qwG7ExJ;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.graphics.drawscope.XbU7b) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
            androidx.compose.ui.graphics.drawscope.XbU7b.rE2D9ww(xbU7b, this.$color, 0L, 0L, RangesKt.coerceIn(YcaGN.zDWsfFRp(this.$alpha$delegate), 0.0f, 1.0f), null, null, 0, 118, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ long $color;
        final /* synthetic */ Function0<Unit> $onDismissRequest;
        final /* synthetic */ boolean $visible;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VI3TfJlk(long j10, Function0<Unit> function0, boolean z10, int i10) {
            super(2);
            this.$color = j10;
            this.$onDismissRequest = function0;
            this.$visible = z10;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            YcaGN.eLbhX59K(this.$color, this.$onDismissRequest, this.$visible, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends Lambda implements Function2 {
        final /* synthetic */ Function0<Unit> $animateToDismiss;
        final /* synthetic */ Function3<androidx.compose.foundation.layout.NUIvmoc, androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, androidx.compose.foundation.layout.ANa7XE> $contentWindowInsets;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $dragHandle;
        final /* synthetic */ androidx.compose.animation.core.MY3jR $predictiveBackProgress;
        final /* synthetic */ kotlinx.coroutines.QLaNltKD $scope;
        final /* synthetic */ VaiTyLF $sheetState;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function1 {
            final /* synthetic */ Function0<Unit> $animateToDismiss;
            final /* synthetic */ String $collapseActionLabel;
            final /* synthetic */ String $dismissActionLabel;
            final /* synthetic */ String $expandActionLabel;
            final /* synthetic */ kotlinx.coroutines.QLaNltKD $scope;
            final /* synthetic */ VaiTyLF $sheetState;

            /* JADX INFO: renamed from: androidx.compose.material3.YcaGN$VVpVRy$AAnYcst$AAnYcst, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0478AAnYcst extends Lambda implements Function0 {
                final /* synthetic */ kotlinx.coroutines.QLaNltKD $scope;
                final /* synthetic */ VaiTyLF $sheetState;
                final /* synthetic */ VaiTyLF $this_with;

                /* JADX INFO: renamed from: androidx.compose.material3.YcaGN$VVpVRy$AAnYcst$AAnYcst$MY3jR */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class MY3jR extends SuspendLambda implements Function2 {
                    final /* synthetic */ VaiTyLF $sheetState;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public MY3jR(VaiTyLF vaiTyLF, Continuation<? super MY3jR> continuation) {
                        super(2, continuation);
                        this.$sheetState = vaiTyLF;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new MY3jR(this.$sheetState, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i10 = this.label;
                        if (i10 == 0) {
                            ResultKt.throwOnFailure(obj);
                            VaiTyLF vaiTyLF = this.$sheetState;
                            this.label = 1;
                            if (vaiTyLF.eLbhX59K(this) == coroutine_suspended) {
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
                public C0478AAnYcst(VaiTyLF vaiTyLF, kotlinx.coroutines.QLaNltKD qLaNltKD, VaiTyLF vaiTyLF2) {
                    super(0);
                    this.$this_with = vaiTyLF;
                    this.$scope = qLaNltKD;
                    this.$sheetState = vaiTyLF2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    if (((Boolean) this.$this_with.zDWsfFRp().jAM6dcNA().invoke(ROakya.Expanded)).booleanValue()) {
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.$scope, null, null, new MY3jR(this.$sheetState, null), 3, null);
                    }
                    return Boolean.TRUE;
                }
            }

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR extends Lambda implements Function0 {
                final /* synthetic */ Function0<Unit> $animateToDismiss;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MY3jR(Function0<Unit> function0) {
                    super(0);
                    this.$animateToDismiss = function0;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    this.$animateToDismiss.invoke();
                    return Boolean.TRUE;
                }
            }

            /* JADX INFO: compiled from: Obfuscated */
            public static final class RFQ3AA8 extends Lambda implements Function0 {
                final /* synthetic */ kotlinx.coroutines.QLaNltKD $scope;
                final /* synthetic */ VaiTyLF $this_with;

                /* JADX INFO: compiled from: Obfuscated */
                public static final class MY3jR extends SuspendLambda implements Function2 {
                    final /* synthetic */ VaiTyLF $this_with;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public MY3jR(VaiTyLF vaiTyLF, Continuation<? super MY3jR> continuation) {
                        super(2, continuation);
                        this.$this_with = vaiTyLF;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new MY3jR(this.$this_with, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i10 = this.label;
                        if (i10 == 0) {
                            ResultKt.throwOnFailure(obj);
                            VaiTyLF vaiTyLF = this.$this_with;
                            this.label = 1;
                            if (vaiTyLF.q1ORKN(this) == coroutine_suspended) {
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
                public RFQ3AA8(VaiTyLF vaiTyLF, kotlinx.coroutines.QLaNltKD qLaNltKD) {
                    super(0);
                    this.$this_with = vaiTyLF;
                    this.$scope = qLaNltKD;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    if (((Boolean) this.$this_with.zDWsfFRp().jAM6dcNA().invoke(ROakya.PartiallyExpanded)).booleanValue()) {
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.$scope, null, null, new MY3jR(this.$this_with, null), 3, null);
                    }
                    return Boolean.TRUE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(VaiTyLF vaiTyLF, String str, String str2, String str3, Function0<Unit> function0, kotlinx.coroutines.QLaNltKD qLaNltKD) {
                super(1);
                this.$sheetState = vaiTyLF;
                this.$dismissActionLabel = str;
                this.$expandActionLabel = str2;
                this.$collapseActionLabel = str3;
                this.$animateToDismiss = function0;
                this.$scope = qLaNltKD;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.semantics.XR9Xco) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
                VaiTyLF vaiTyLF = this.$sheetState;
                String str = this.$dismissActionLabel;
                String str2 = this.$expandActionLabel;
                String str3 = this.$collapseActionLabel;
                Function0<Unit> function0 = this.$animateToDismiss;
                kotlinx.coroutines.QLaNltKD qLaNltKD = this.$scope;
                androidx.compose.ui.semantics.AXWzg4r.q1ORKN(xR9Xco, str, new MY3jR(function0));
                if (vaiTyLF.ivfTYNl() == ROakya.PartiallyExpanded) {
                    androidx.compose.ui.semantics.AXWzg4r.yxejkub(xR9Xco, str2, new C0478AAnYcst(vaiTyLF, qLaNltKD, vaiTyLF));
                } else if (vaiTyLF.dUI84()) {
                    androidx.compose.ui.semantics.AXWzg4r.ivfTYNl(xR9Xco, str3, new RFQ3AA8(vaiTyLF, qLaNltKD));
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ androidx.compose.animation.core.MY3jR $predictiveBackProgress;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(androidx.compose.animation.core.MY3jR mY3jR) {
                super(1);
                this.$predictiveBackProgress = mY3jR;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((JmDWKvbs) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(JmDWKvbs jmDWKvbs) {
                float fFloatValue = ((Number) this.$predictiveBackProgress.uYRSwDm()).floatValue();
                float fZPJpxWz = YcaGN.zPJpxWz(jmDWKvbs, fFloatValue);
                float fQLLw0g = YcaGN.qLLw0g(jmDWKvbs, fFloatValue);
                jmDWKvbs.q1ORKN(fQLLw0g == 0.0f ? 1.0f : fZPJpxWz / fQLLw0g);
                jmDWKvbs.oqgjooY(YcaGN.eLbhX59K);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public VVpVRy(Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, ? extends androidx.compose.foundation.layout.ANa7XE> function2, androidx.compose.animation.core.MY3jR mY3jR, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3, VaiTyLF vaiTyLF, Function0<Unit> function0, kotlinx.coroutines.QLaNltKD qLaNltKD, Function3<? super androidx.compose.foundation.layout.NUIvmoc, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function4) {
            super(2);
            this.$contentWindowInsets = function2;
            this.$predictiveBackProgress = mY3jR;
            this.$dragHandle = function3;
            this.$sheetState = vaiTyLF;
            this.$animateToDismiss = function0;
            this.$scope = qLaNltKD;
            this.$content = function4;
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
                androidx.compose.runtime.Gyx10a.rrOpSI(-692668920, i10, -1, "androidx.compose.material3.ModalBottomSheetContent.<anonymous> (ModalBottomSheet.kt:289)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.layout.IDClkQ0.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), this.$contentWindowInsets.invoke(sFMiYa, 0));
            boolean zANB31q = sFMiYa.aNB31q(this.$predictiveBackProgress);
            androidx.compose.animation.core.MY3jR mY3jR2 = this.$predictiveBackProgress;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new MY3jR(mY3jR2);
                sFMiYa.z3luKc(objSgXstV);
            }
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavhELbhX59K, (Function1) objSgXstV);
            Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> function2 = this.$dragHandle;
            VaiTyLF vaiTyLF = this.$sheetState;
            Function0<Unit> function0 = this.$animateToDismiss;
            kotlinx.coroutines.QLaNltKD qLaNltKD = this.$scope;
            Function3<androidx.compose.foundation.layout.NUIvmoc, androidx.compose.runtime.SFMiYa, Integer, Unit> function3 = this.$content;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR3.qLLw0g(), sFMiYa, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhEszJ2B0a);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR4.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR4.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
            Function2 function2AXYSYCVY = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR4.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYa.rJCQt16(-1636564008);
            if (function2 != null) {
                androidx.compose.material3.internal.AXWzg4r.MY3jR mY3jR5 = androidx.compose.material3.internal.AXWzg4r.eszJ2B0a;
                String strEszJ2B0a = androidx.compose.material3.internal.JmXmcSi.eszJ2B0a(androidx.compose.material3.internal.AXWzg4r.eszJ2B0a(AL02fFI.m3c_bottom_sheet_collapse_description), sFMiYa, 0);
                String strEszJ2B0a2 = androidx.compose.material3.internal.JmXmcSi.eszJ2B0a(androidx.compose.material3.internal.AXWzg4r.eszJ2B0a(AL02fFI.m3c_bottom_sheet_dismiss_description), sFMiYa, 0);
                String strEszJ2B0a3 = androidx.compose.material3.internal.JmXmcSi.eszJ2B0a(androidx.compose.material3.internal.AXWzg4r.eszJ2B0a(AL02fFI.m3c_bottom_sheet_expand_description), sFMiYa, 0);
                androidx.compose.ui.JQAVH jqavhELbhX59K2 = o5z56vt6.eLbhX59K(mY3jR, mY3jR3.dUI84());
                boolean zMTWLV = sFMiYa.mTWLV(vaiTyLF) | sFMiYa.mTWLV(strEszJ2B0a2) | sFMiYa.mTWLV(function0) | sFMiYa.mTWLV(strEszJ2B0a3) | sFMiYa.aNB31q(qLaNltKD) | sFMiYa.mTWLV(strEszJ2B0a);
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zMTWLV || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new AAnYcst(vaiTyLF, strEszJ2B0a2, strEszJ2B0a3, strEszJ2B0a, function0, qLaNltKD);
                    sFMiYa.z3luKc(objSgXstV2);
                }
                androidx.compose.ui.JQAVH jqavhELbhX59K3 = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhELbhX59K2, true, (Function1) objSgXstV2);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.yxejkub(), false);
                int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhELbhX59K3);
                Function0 function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
                if (sFMiYa.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa.rjljd6i();
                if (sFMiYa.eImdmIyv()) {
                    sFMiYa.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYa.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
                Function2 function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                function2.invoke(sFMiYa, 0);
                sFMiYa.dUI84();
            }
            sFMiYa.uYRSwDm();
            function3.invoke(o5z56vt6, sFMiYa, 6);
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function1 {
        final /* synthetic */ Function0<Unit> $onDismissRequest;
        final /* synthetic */ kotlinx.coroutines.QLaNltKD $scope;
        final /* synthetic */ VaiTyLF $sheetState;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function1 {
            final /* synthetic */ Function0<Unit> $onDismissRequest;
            final /* synthetic */ VaiTyLF $sheetState;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(VaiTyLF vaiTyLF, Function0<Unit> function0) {
                super(1);
                this.$sheetState = vaiTyLF;
                this.$onDismissRequest = function0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable th2) {
                if (this.$sheetState.qLLw0g()) {
                    return;
                }
                this.$onDismissRequest.invoke();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ float $it;
            final /* synthetic */ VaiTyLF $sheetState;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(VaiTyLF vaiTyLF, float f10, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$sheetState = vaiTyLF;
                this.$it = f10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$sheetState, this.$it, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    VaiTyLF vaiTyLF = this.$sheetState;
                    float f10 = this.$it;
                    this.label = 1;
                    if (vaiTyLF.uYRSwDm(f10, this) == coroutine_suspended) {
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
        public W7Cnq5(kotlinx.coroutines.QLaNltKD qLaNltKD, VaiTyLF vaiTyLF, Function0<Unit> function0) {
            super(1);
            this.$scope = qLaNltKD;
            this.$sheetState = vaiTyLF;
            this.$onDismissRequest = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Number) obj).floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f10) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(this.$scope, null, null, new MY3jR(this.$sheetState, f10, null), 3, null).q1ORKN(new AAnYcst(this.$sheetState, this.$onDismissRequest));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function0 {
        final /* synthetic */ Function0<Unit> $onDismissRequest;
        final /* synthetic */ kotlinx.coroutines.QLaNltKD $scope;
        final /* synthetic */ VaiTyLF $sheetState;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function1 {
            final /* synthetic */ Function0<Unit> $onDismissRequest;
            final /* synthetic */ VaiTyLF $sheetState;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(VaiTyLF vaiTyLF, Function0<Unit> function0) {
                super(1);
                this.$sheetState = vaiTyLF;
                this.$onDismissRequest = function0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable th2) {
                if (this.$sheetState.qLLw0g()) {
                    return;
                }
                this.$onDismissRequest.invoke();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ VaiTyLF $sheetState;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(VaiTyLF vaiTyLF, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$sheetState = vaiTyLF;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$sheetState, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    VaiTyLF vaiTyLF = this.$sheetState;
                    this.label = 1;
                    if (vaiTyLF.zPJpxWz(this) == coroutine_suspended) {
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
        public XbU7b(VaiTyLF vaiTyLF, kotlinx.coroutines.QLaNltKD qLaNltKD, Function0<Unit> function0) {
            super(0);
            this.$sheetState = vaiTyLF;
            this.$scope = qLaNltKD;
            this.$onDismissRequest = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m169invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m169invoke() {
            if (((Boolean) this.$sheetState.zDWsfFRp().jAM6dcNA().invoke(ROakya.Hidden)).booleanValue()) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(this.$scope, null, null, new MY3jR(this.$sheetState, null), 3, null).q1ORKN(new AAnYcst(this.$sheetState, this.$onDismissRequest));
            }
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r0v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v15 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v16 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v18 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v38 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v38 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v39 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v39 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v12 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v13 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v13 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v14 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v4 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v5 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v6 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v7 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v9 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v10 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r28v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r28v5 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v4 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r31v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r31v3 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r61v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r61v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r62v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r62v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r61v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r61v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r62v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r62v0 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r20v2 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public static final void aXYSYCVY(androidx.compose.foundation.layout.Lx1jI r43, androidx.compose.animation.core.MY3jR r44, kotlinx.coroutines.QLaNltKD r45, kotlin.jvm.functions.Function0 r46, kotlin.jvm.functions.Function1 r47, androidx.compose.ui.JQAVH r48, androidx.compose.material3.VaiTyLF r49, float r50, androidx.compose.ui.graphics.H2DWl r51, long r52, long r54, float r56, kotlin.jvm.functions.Function2 r57, kotlin.jvm.functions.Function2 r58, kotlin.jvm.functions.Function3 r59, androidx.compose.runtime.SFMiYa r60, int r61, int r62, int r63) {
        /*
            Method dump skipped, instruction units count: 1234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.YcaGN.aXYSYCVY(androidx.compose.foundation.layout.Lx1jI, androidx.compose.animation.core.MY3jR, kotlinx.coroutines.QLaNltKD, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.ui.JQAVH, androidx.compose.material3.VaiTyLF, float, androidx.compose.ui.graphics.H2DWl, long, long, float, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, androidx.compose.runtime.SFMiYa, int, int, int):void");
    }

    public static final void eLbhX59K(long j10, Function0 function0, boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        androidx.compose.ui.JQAVH jqavhELbhX59K;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(951870469);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.bsO5Vo(j10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function0) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.rtsRj(z10) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(951870469, i11, -1, "androidx.compose.material3.Scrim (ModalBottomSheet.kt:407)");
            }
            if (j10 != 16) {
                int i12 = i11;
                QwG7ExJ qwG7ExJZDWsfFRp = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(z10 ? 1.0f : 0.0f, new androidx.compose.animation.core.AjKBk(0, 0, null, 7, null), 0.0f, null, null, sFMiYaMK94T, 48, 28);
                androidx.compose.material3.internal.AXWzg4r.MY3jR mY3jR = androidx.compose.material3.internal.AXWzg4r.eszJ2B0a;
                String strEszJ2B0a = androidx.compose.material3.internal.JmXmcSi.eszJ2B0a(androidx.compose.material3.internal.AXWzg4r.eszJ2B0a(androidx.compose.ui.U080F.close_sheet), sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(-1785653838);
                if (z10) {
                    androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    int i13 = i12 & 112;
                    boolean z11 = i13 == 32;
                    Object objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z11 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Gyx10a(function0, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.input.pointer.BgOcqi.zDWsfFRp(mY3jR2, function0, (Function2) objSgXstV);
                    boolean zMTWLV = sFMiYaMK94T.mTWLV(strEszJ2B0a) | (i13 == 32);
                    Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new NUIvmoc(strEszJ2B0a, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    jqavhELbhX59K = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhZDWsfFRp, true, (Function1) objSgXstV2);
                } else {
                    jqavhELbhX59K = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null).ivfTYNl(jqavhELbhX59K);
                boolean zMTWLV2 = sFMiYaMK94T.mTWLV(qwG7ExJZDWsfFRp) | ((i12 & 14) == 4);
                Object objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zMTWLV2 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new U080F(j10, qwG7ExJZDWsfFRp);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhIvfTYNl, (Function1) objSgXstV3, sFMiYaMK94T, 0);
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new VI3TfJlk(j10, function0, z10, i10));
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0113  */
    /* JADX WARN: Code duplicated, block: B:101:0x0116  */
    /* JADX WARN: Code duplicated, block: B:103:0x011a  */
    /* JADX WARN: Code duplicated, block: B:105:0x0124  */
    /* JADX WARN: Code duplicated, block: B:106:0x0127  */
    /* JADX WARN: Code duplicated, block: B:109:0x012e  */
    /* JADX WARN: Code duplicated, block: B:112:0x0137  */
    /* JADX WARN: Code duplicated, block: B:114:0x013d  */
    /* JADX WARN: Code duplicated, block: B:117:0x0148 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:120:0x014f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0159  */
    /* JADX WARN: Code duplicated, block: B:125:0x0160  */
    /* JADX WARN: Code duplicated, block: B:127:0x0164  */
    /* JADX WARN: Code duplicated, block: B:129:0x016e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0171  */
    /* JADX WARN: Code duplicated, block: B:132:0x0176  */
    /* JADX WARN: Code duplicated, block: B:135:0x017f  */
    /* JADX WARN: Code duplicated, block: B:137:0x0184  */
    /* JADX WARN: Code duplicated, block: B:139:0x0188  */
    /* JADX WARN: Code duplicated, block: B:141:0x0190  */
    /* JADX WARN: Code duplicated, block: B:142:0x0193  */
    /* JADX WARN: Code duplicated, block: B:146:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:152:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:154:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:176:0x0218 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:177:0x021a  */
    /* JADX WARN: Code duplicated, block: B:180:0x0221  */
    /* JADX WARN: Code duplicated, block: B:182:0x022c  */
    /* JADX WARN: Code duplicated, block: B:183:0x0233  */
    /* JADX WARN: Code duplicated, block: B:186:0x0238  */
    /* JADX WARN: Code duplicated, block: B:187:0x0242  */
    /* JADX WARN: Code duplicated, block: B:190:0x0248  */
    /* JADX WARN: Code duplicated, block: B:191:0x0255  */
    /* JADX WARN: Code duplicated, block: B:194:0x025b  */
    /* JADX WARN: Code duplicated, block: B:197:0x026c  */
    /* JADX WARN: Code duplicated, block: B:198:0x0272  */
    /* JADX WARN: Code duplicated, block: B:201:0x0278  */
    /* JADX WARN: Code duplicated, block: B:202:0x0287  */
    /* JADX WARN: Code duplicated, block: B:204:0x028f  */
    /* JADX WARN: Code duplicated, block: B:205:0x0296  */
    /* JADX WARN: Code duplicated, block: B:208:0x029c  */
    /* JADX WARN: Code duplicated, block: B:209:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:211:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:213:0x02be  */
    /* JADX WARN: Code duplicated, block: B:216:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:219:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:222:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:224:0x0304  */
    /* JADX WARN: Code duplicated, block: B:230:0x0315  */
    /* JADX WARN: Code duplicated, block: B:231:0x0317  */
    /* JADX WARN: Code duplicated, block: B:234:0x031f  */
    /* JADX WARN: Code duplicated, block: B:236:0x0325  */
    /* JADX WARN: Code duplicated, block: B:239:0x0339  */
    /* JADX WARN: Code duplicated, block: B:241:0x033f  */
    /* JADX WARN: Code duplicated, block: B:247:0x034a  */
    /* JADX WARN: Code duplicated, block: B:248:0x034c  */
    /* JADX WARN: Code duplicated, block: B:251:0x0354  */
    /* JADX WARN: Code duplicated, block: B:253:0x035a  */
    /* JADX WARN: Code duplicated, block: B:256:0x0370  */
    /* JADX WARN: Code duplicated, block: B:259:0x0381  */
    /* JADX WARN: Code duplicated, block: B:261:0x0387  */
    /* JADX WARN: Code duplicated, block: B:267:0x039b  */
    /* JADX WARN: Code duplicated, block: B:268:0x039d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:271:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:273:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:276:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:278:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:280:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:286:0x0405  */
    /* JADX WARN: Code duplicated, block: B:288:0x040b  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:292:0x0425  */
    /* JADX WARN: Code duplicated, block: B:296:0x0441  */
    /* JADX WARN: Code duplicated, block: B:298:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00da  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:93:0x0100  */
    /* JADX WARN: Code duplicated, block: B:94:0x0103  */
    /* JADX WARN: Code duplicated, block: B:97:0x010a  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void eszJ2B0a(Function0 function0, androidx.compose.ui.JQAVH jqavh, VaiTyLF vaiTyLF, float f10, H2DWl h2DWl, long j10, long j11, float f11, long j12, Function2 function2, Function2 function3, CWlPQz9u cWlPQz9u, Function3 function4, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11, int i12) {
        int i13;
        androidx.compose.ui.JQAVH jqavh2;
        VaiTyLF vaiTyLFQ1ORKN;
        int i14;
        float f12;
        int i15;
        H2DWl h2DWl2;
        long jELbhX59K;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        Function3 function5;
        int i27;
        float fOsx7Pl0E;
        int i28;
        H2DWl h2DWlZDWsfFRp;
        long jAXYSYCVY;
        int i29;
        float fQLLw0g;
        long jIvfTYNl;
        Function2 function2EszJ2B0a;
        Function2 function6;
        CWlPQz9u cWlPQz9uEszJ2B0a;
        float f13;
        Function2 function7;
        Function2 function8;
        H2DWl h2DWl3;
        long j13;
        androidx.compose.ui.JQAVH jqavh3;
        long j14;
        long j15;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a;
        int i30;
        boolean z10;
        int i31;
        boolean z11;
        boolean z12;
        Object objSgXstV2;
        boolean z13;
        boolean z14;
        Object objSgXstV3;
        Object objSgXstV4;
        androidx.compose.animation.core.MY3jR mY3jR2;
        boolean z15;
        boolean z16;
        Object objSgXstV5;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        VaiTyLF vaiTyLF2;
        CWlPQz9u cWlPQz9u2;
        float f14;
        H2DWl h2DWl4;
        long j16;
        long j17;
        float f15;
        Function2 function9;
        Function2 function10;
        Object objSgXstV6;
        OTtpwH oTtpwHNyeBEo;
        int i32;
        int i33;
        int i34;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(2132719801);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (sFMiYaMK94T.aNB31q(function0) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        int i35 = i12 & 2;
        if (i35 == 0) {
            if ((i10 & 48) == 0) {
                jqavh2 = jqavh;
                i13 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            if ((i10 & 384) == 0) {
                if ((i12 & 4) == 0) {
                    vaiTyLFQ1ORKN = vaiTyLF;
                    int i36 = sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN) ? 256 : 128;
                    i13 |= i36;
                } else {
                    vaiTyLFQ1ORKN = vaiTyLF;
                }
                i13 |= i36;
            } else {
                vaiTyLFQ1ORKN = vaiTyLF;
            }
            i14 = i12 & 8;
            if (i14 != 0) {
                if ((i10 & 3072) == 0) {
                    f12 = f10;
                    if (sFMiYaMK94T.oyaOvpOs(f12)) {
                        i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i13 |= i15;
                }
                if ((i10 & 24576) == 0) {
                    if ((i12 & 16) == 0) {
                        h2DWl2 = h2DWl;
                        int i37 = sFMiYaMK94T.mTWLV(h2DWl2) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
                        i13 |= i37;
                    } else {
                        h2DWl2 = h2DWl;
                    }
                    i13 |= i37;
                } else {
                    h2DWl2 = h2DWl;
                }
                if ((i10 & 196608) != 0) {
                    if ((i12 & 32) == 0 || !sFMiYaMK94T.bsO5Vo(j10)) {
                        i34 = 65536;
                    } else {
                        i34 = 131072;
                    }
                    i13 |= i34;
                }
                if ((i10 & 1572864) == 0) {
                    jELbhX59K = j11;
                    if ((i12 & 64) == 0 || !sFMiYaMK94T.bsO5Vo(jELbhX59K)) {
                        i33 = 524288;
                    } else {
                        i33 = 1048576;
                    }
                    i13 |= i33;
                } else {
                    jELbhX59K = j11;
                }
                i16 = i12 & 128;
                if (i16 != 0) {
                    i13 |= 12582912;
                } else if ((i10 & 12582912) == 0) {
                    if (sFMiYaMK94T.oyaOvpOs(f11)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i13 |= i17;
                }
                if ((i10 & 100663296) == 0) {
                    if ((i12 & 256) == 0) {
                        i32 = i13;
                        int i38 = sFMiYaMK94T.bsO5Vo(j12) ? 67108864 : 33554432;
                        i18 = i32 | i38;
                    } else {
                        i32 = i13;
                    }
                    i18 = i32 | i38;
                } else {
                    i18 = i13;
                }
                i19 = i12 & ConstantsKt.MINIMUM_BLOCK_SIZE;
                if (i19 != 0) {
                    i21 = i18 | 805306368;
                } else {
                    if ((i10 & 805306368) == 0) {
                        int i39 = i18;
                        if (sFMiYaMK94T.aNB31q(function2)) {
                            i22 = 536870912;
                        } else {
                            i22 = 268435456;
                        }
                        i20 = i39 | i22;
                    } else {
                        i20 = i18;
                    }
                    i21 = i20;
                }
                if ((i11 & 6) == 0) {
                    i23 = i11 | (((i12 & RedirectTrail.MAX_SERIALIZED_LEN) == 0 || !sFMiYaMK94T.aNB31q(function3)) ? 2 : 4);
                } else {
                    i23 = i11;
                }
                i24 = i12 & EmiUtil.EMI_PLAN_REQUEST_CODE;
                if (i24 != 0) {
                    i23 |= 48;
                } else if ((i11 & 48) != 0) {
                    if (sFMiYaMK94T.mTWLV(cWlPQz9u)) {
                        i25 = 32;
                    } else {
                        i25 = 16;
                    }
                    i23 |= i25;
                }
                i26 = i23;
                if ((i12 & 4096) != 0) {
                    if ((i11 & 384) == 0) {
                        function5 = function4;
                        if (sFMiYaMK94T.aNB31q(function5)) {
                            i27 = 256;
                        } else {
                            i27 = 128;
                        }
                        i26 |= i27;
                    }
                    if ((306783379 & i21) != 306783378 && (i26 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
                        sFMiYaMK94T.qLLw0g();
                        j16 = j10;
                        j15 = j12;
                        sFMiYa2 = sFMiYaMK94T;
                        f14 = f12;
                        h2DWl4 = h2DWl2;
                        vaiTyLF2 = vaiTyLFQ1ORKN;
                        j17 = jELbhX59K;
                        f15 = f11;
                        function9 = function2;
                        function10 = function3;
                        cWlPQz9u2 = cWlPQz9u;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                            if (i35 != 0) {
                                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            }
                            if ((i12 & 4) != 0) {
                                i21 &= -897;
                                vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                            }
                            if (i14 != 0) {
                                fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                            } else {
                                fOsx7Pl0E = f12;
                            }
                            if ((i12 & 16) != 0) {
                                i28 = 6;
                                h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                                i21 &= -57345;
                            } else {
                                i28 = 6;
                                h2DWlZDWsfFRp = h2DWl2;
                            }
                            if ((i12 & 32) != 0) {
                                i21 &= -458753;
                                jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                            } else {
                                jAXYSYCVY = j10;
                            }
                            if ((i12 & 64) != 0) {
                                jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                                i21 &= -3670017;
                            }
                            i29 = i21;
                            if (i16 != 0) {
                                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                            } else {
                                fQLLw0g = f11;
                            }
                            if ((i12 & 256) != 0) {
                                jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                                i21 = i29 & (-234881025);
                            } else {
                                i21 = i29;
                                jIvfTYNl = j12;
                            }
                            if (i19 != 0) {
                                function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                            } else {
                                function2EszJ2B0a = function2;
                            }
                            if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                                function6 = MY3jR.INSTANCE;
                                i26 &= -15;
                            } else {
                                function6 = function3;
                            }
                            if (i24 != 0) {
                                cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                            } else {
                                cWlPQz9uEszJ2B0a = cWlPQz9u;
                            }
                            f13 = fOsx7Pl0E;
                            function7 = function2EszJ2B0a;
                            function8 = function6;
                            h2DWl3 = h2DWlZDWsfFRp;
                            j13 = jAXYSYCVY;
                            jqavh3 = jqavh2;
                            j14 = jELbhX59K;
                            j15 = jIvfTYNl;
                        } else {
                            sFMiYaMK94T.qLLw0g();
                            if ((i12 & 4) != 0) {
                                i21 &= -897;
                            }
                            if ((i12 & 16) != 0) {
                                i21 &= -57345;
                            }
                            if ((i12 & 32) != 0) {
                                i21 &= -458753;
                            }
                            if ((i12 & 64) != 0) {
                                i21 &= -3670017;
                            }
                            if ((i12 & 256) != 0) {
                                i21 &= -234881025;
                            }
                            if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                                i26 &= -15;
                            }
                            j13 = j10;
                            fQLLw0g = f11;
                            j15 = j12;
                            function7 = function2;
                            function8 = function3;
                            cWlPQz9uEszJ2B0a = cWlPQz9u;
                            f13 = f12;
                            h2DWl3 = h2DWl2;
                            jqavh3 = jqavh2;
                            j14 = jELbhX59K;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(2132719801, i21, i26, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:132)");
                        }
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            androidx.compose.runtime.AliKj1I aliKj1I = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                            sFMiYaMK94T.z3luKc(aliKj1I);
                            objSgXstV = aliKj1I;
                        }
                        qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a();
                        i30 = (i21 & 896) ^ 384;
                        z10 = true;
                        boolean zANB31q = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a);
                        i31 = i21 & 14;
                        if (i31 == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = zANB31q | z11;
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (z12 || objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        Function0 function1 = (Function0) objSgXstV2;
                        boolean zANB31q2 = sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256);
                        if (i31 == 4) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        z14 = zANB31q2 | z13;
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (z14 || objSgXstV3 == mY3jR.eszJ2B0a()) {
                            objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        Function1 function11 = (Function1) objSgXstV3;
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                            objSgXstV4 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV4;
                        boolean zANB31q3 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | sFMiYaMK94T.aNB31q(mY3jR2);
                        if (i31 == 4) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        z16 = z15 | zANB31q3;
                        objSgXstV5 = sFMiYaMK94T.sgXstV();
                        if (z16 || objSgXstV5 == mY3jR.eszJ2B0a()) {
                            objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                            sFMiYaMK94T.z3luKc(objSgXstV5);
                        }
                        BgOcqi.eszJ2B0a((Function0) objSgXstV5, cWlPQz9uEszJ2B0a, mY3jR2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-314673510, true, new RFQ3AA8(j15, function1, vaiTyLFQ1ORKN, mY3jR2, qLaNltKDEszJ2B0a, function11, jqavh3, f13, h2DWl3, j13, j14, fQLLw0g, function7, function8, function5), sFMiYaMK94T, 54), sFMiYaMK94T, (i26 & 112) | 3072 | (androidx.compose.animation.core.MY3jR.uTIfLNK0 << 6));
                        sFMiYa2 = sFMiYaMK94T;
                        if (vaiTyLFQ1ORKN.osx7Pl0E()) {
                            if ((i30 > 256 || !sFMiYa2.mTWLV(vaiTyLFQ1ORKN)) && (i21 & 384) != 256) {
                            }
                            objSgXstV6 = sFMiYa2.sgXstV();
                            if (z10 || objSgXstV6 == mY3jR.eszJ2B0a()) {
                                objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                                sFMiYa2.z3luKc(objSgXstV6);
                            }
                            androidx.compose.runtime.CWlPQz9u.dUI84(vaiTyLFQ1ORKN, (Function2) objSgXstV6, sFMiYa2, (i21 >> 6) & 14);
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        vaiTyLF2 = vaiTyLFQ1ORKN;
                        cWlPQz9u2 = cWlPQz9uEszJ2B0a;
                        jqavh2 = jqavh3;
                        f14 = f13;
                        h2DWl4 = h2DWl3;
                        j16 = j13;
                        j17 = j14;
                        f15 = fQLLw0g;
                        function9 = function7;
                        function10 = function8;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new N1vNRFSd(function0, jqavh2, vaiTyLF2, f14, h2DWl4, j16, j17, f15, j15, function9, function10, cWlPQz9u2, function4, i10, i11, i12));
                    }
                }
                i26 |= 384;
                function5 = function4;
                if ((306783379 & i21) != 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i35 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if ((i12 & 4) != 0) {
                            i21 &= -897;
                            vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                        }
                        if (i14 != 0) {
                            fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                        } else {
                            fOsx7Pl0E = f12;
                        }
                        if ((i12 & 16) != 0) {
                            i28 = 6;
                            h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i21 &= -57345;
                        } else {
                            i28 = 6;
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if ((i12 & 32) != 0) {
                            i21 &= -458753;
                            jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                        } else {
                            jAXYSYCVY = j10;
                        }
                        if ((i12 & 64) != 0) {
                            jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                            i21 &= -3670017;
                        }
                        i29 = i21;
                        if (i16 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f11;
                        }
                        if ((i12 & 256) != 0) {
                            jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                            i21 = i29 & (-234881025);
                        } else {
                            i21 = i29;
                            jIvfTYNl = j12;
                        }
                        if (i19 != 0) {
                            function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                            function6 = MY3jR.INSTANCE;
                            i26 &= -15;
                        } else {
                            function6 = function3;
                        }
                        if (i24 != 0) {
                            cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                        } else {
                            cWlPQz9uEszJ2B0a = cWlPQz9u;
                        }
                        f13 = fOsx7Pl0E;
                        function7 = function2EszJ2B0a;
                        function8 = function6;
                        h2DWl3 = h2DWlZDWsfFRp;
                        j13 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        j14 = jELbhX59K;
                        j15 = jIvfTYNl;
                    } else {
                        if (i35 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if ((i12 & 4) != 0) {
                            i21 &= -897;
                            vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                        }
                        if (i14 != 0) {
                            fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                        } else {
                            fOsx7Pl0E = f12;
                        }
                        if ((i12 & 16) != 0) {
                            i28 = 6;
                            h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i21 &= -57345;
                        } else {
                            i28 = 6;
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if ((i12 & 32) != 0) {
                            i21 &= -458753;
                            jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                        } else {
                            jAXYSYCVY = j10;
                        }
                        if ((i12 & 64) != 0) {
                            jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                            i21 &= -3670017;
                        }
                        i29 = i21;
                        if (i16 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f11;
                        }
                        if ((i12 & 256) != 0) {
                            jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                            i21 = i29 & (-234881025);
                        } else {
                            i21 = i29;
                            jIvfTYNl = j12;
                        }
                        if (i19 != 0) {
                            function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                            function6 = MY3jR.INSTANCE;
                            i26 &= -15;
                        } else {
                            function6 = function3;
                        }
                        if (i24 != 0) {
                            cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                        } else {
                            cWlPQz9uEszJ2B0a = cWlPQz9u;
                        }
                        f13 = fOsx7Pl0E;
                        function7 = function2EszJ2B0a;
                        function8 = function6;
                        h2DWl3 = h2DWlZDWsfFRp;
                        j13 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        j14 = jELbhX59K;
                        j15 = jIvfTYNl;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(2132719801, i21, i26, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:132)");
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        androidx.compose.runtime.AliKj1I aliKj1I2 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I2);
                        objSgXstV = aliKj1I2;
                    }
                    qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a();
                    i30 = (i21 & 896) ^ 384;
                    z10 = true;
                    boolean zANB31q4 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a);
                    i31 = i21 & 14;
                    if (i31 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = zANB31q4 | z11;
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z12) {
                        objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    Function0 function12 = (Function0) objSgXstV2;
                    boolean zANB31q5 = sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256);
                    if (i31 == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zANB31q5 | z13;
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (z14) {
                        objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    Function1 function13 = (Function1) objSgXstV3;
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV4;
                    boolean zANB31q6 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | sFMiYaMK94T.aNB31q(mY3jR2);
                    if (i31 == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | zANB31q6;
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    BgOcqi.eszJ2B0a((Function0) objSgXstV5, cWlPQz9uEszJ2B0a, mY3jR2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-314673510, true, new RFQ3AA8(j15, function12, vaiTyLFQ1ORKN, mY3jR2, qLaNltKDEszJ2B0a, function13, jqavh3, f13, h2DWl3, j13, j14, fQLLw0g, function7, function8, function5), sFMiYaMK94T, 54), sFMiYaMK94T, (i26 & 112) | 3072 | (androidx.compose.animation.core.MY3jR.uTIfLNK0 << 6));
                    sFMiYa2 = sFMiYaMK94T;
                    if (vaiTyLFQ1ORKN.osx7Pl0E()) {
                        z10 = i30 > 256 ? false : false;
                        objSgXstV6 = sFMiYa2.sgXstV();
                        if (z10) {
                            objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                            sFMiYa2.z3luKc(objSgXstV6);
                        } else {
                            objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                            sFMiYa2.z3luKc(objSgXstV6);
                        }
                        androidx.compose.runtime.CWlPQz9u.dUI84(vaiTyLFQ1ORKN, (Function2) objSgXstV6, sFMiYa2, (i21 >> 6) & 14);
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    vaiTyLF2 = vaiTyLFQ1ORKN;
                    cWlPQz9u2 = cWlPQz9uEszJ2B0a;
                    jqavh2 = jqavh3;
                    f14 = f13;
                    h2DWl4 = h2DWl3;
                    j16 = j13;
                    j17 = j14;
                    f15 = fQLLw0g;
                    function9 = function7;
                    function10 = function8;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i35 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if ((i12 & 4) != 0) {
                            i21 &= -897;
                            vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                        }
                        if (i14 != 0) {
                            fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                        } else {
                            fOsx7Pl0E = f12;
                        }
                        if ((i12 & 16) != 0) {
                            i28 = 6;
                            h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i21 &= -57345;
                        } else {
                            i28 = 6;
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if ((i12 & 32) != 0) {
                            i21 &= -458753;
                            jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                        } else {
                            jAXYSYCVY = j10;
                        }
                        if ((i12 & 64) != 0) {
                            jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                            i21 &= -3670017;
                        }
                        i29 = i21;
                        if (i16 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f11;
                        }
                        if ((i12 & 256) != 0) {
                            jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                            i21 = i29 & (-234881025);
                        } else {
                            i21 = i29;
                            jIvfTYNl = j12;
                        }
                        if (i19 != 0) {
                            function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                            function6 = MY3jR.INSTANCE;
                            i26 &= -15;
                        } else {
                            function6 = function3;
                        }
                        if (i24 != 0) {
                            cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                        } else {
                            cWlPQz9uEszJ2B0a = cWlPQz9u;
                        }
                        f13 = fOsx7Pl0E;
                        function7 = function2EszJ2B0a;
                        function8 = function6;
                        h2DWl3 = h2DWlZDWsfFRp;
                        j13 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        j14 = jELbhX59K;
                        j15 = jIvfTYNl;
                    } else {
                        if (i35 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if ((i12 & 4) != 0) {
                            i21 &= -897;
                            vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                        }
                        if (i14 != 0) {
                            fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                        } else {
                            fOsx7Pl0E = f12;
                        }
                        if ((i12 & 16) != 0) {
                            i28 = 6;
                            h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i21 &= -57345;
                        } else {
                            i28 = 6;
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if ((i12 & 32) != 0) {
                            i21 &= -458753;
                            jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                        } else {
                            jAXYSYCVY = j10;
                        }
                        if ((i12 & 64) != 0) {
                            jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                            i21 &= -3670017;
                        }
                        i29 = i21;
                        if (i16 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f11;
                        }
                        if ((i12 & 256) != 0) {
                            jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                            i21 = i29 & (-234881025);
                        } else {
                            i21 = i29;
                            jIvfTYNl = j12;
                        }
                        if (i19 != 0) {
                            function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                            function6 = MY3jR.INSTANCE;
                            i26 &= -15;
                        } else {
                            function6 = function3;
                        }
                        if (i24 != 0) {
                            cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                        } else {
                            cWlPQz9uEszJ2B0a = cWlPQz9u;
                        }
                        f13 = fOsx7Pl0E;
                        function7 = function2EszJ2B0a;
                        function8 = function6;
                        h2DWl3 = h2DWlZDWsfFRp;
                        j13 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        j14 = jELbhX59K;
                        j15 = jIvfTYNl;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(2132719801, i21, i26, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:132)");
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        androidx.compose.runtime.AliKj1I aliKj1I3 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I3);
                        objSgXstV = aliKj1I3;
                    }
                    qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a();
                    i30 = (i21 & 896) ^ 384;
                    z10 = true;
                    boolean zANB31q7 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a);
                    i31 = i21 & 14;
                    if (i31 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = zANB31q7 | z11;
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z12) {
                        objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    Function0 function14 = (Function0) objSgXstV2;
                    boolean zANB31q8 = sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256);
                    if (i31 == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zANB31q8 | z13;
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (z14) {
                        objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    Function1 function15 = (Function1) objSgXstV3;
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV4;
                    boolean zANB31q9 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | sFMiYaMK94T.aNB31q(mY3jR2);
                    if (i31 == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | zANB31q9;
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    BgOcqi.eszJ2B0a((Function0) objSgXstV5, cWlPQz9uEszJ2B0a, mY3jR2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-314673510, true, new RFQ3AA8(j15, function14, vaiTyLFQ1ORKN, mY3jR2, qLaNltKDEszJ2B0a, function15, jqavh3, f13, h2DWl3, j13, j14, fQLLw0g, function7, function8, function5), sFMiYaMK94T, 54), sFMiYaMK94T, (i26 & 112) | 3072 | (androidx.compose.animation.core.MY3jR.uTIfLNK0 << 6));
                    sFMiYa2 = sFMiYaMK94T;
                    if (vaiTyLFQ1ORKN.osx7Pl0E()) {
                        if (i30 > 256) {
                        }
                        objSgXstV6 = sFMiYa2.sgXstV();
                        if (z10) {
                            objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                            sFMiYa2.z3luKc(objSgXstV6);
                        } else {
                            objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                            sFMiYa2.z3luKc(objSgXstV6);
                        }
                        androidx.compose.runtime.CWlPQz9u.dUI84(vaiTyLFQ1ORKN, (Function2) objSgXstV6, sFMiYa2, (i21 >> 6) & 14);
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    vaiTyLF2 = vaiTyLFQ1ORKN;
                    cWlPQz9u2 = cWlPQz9uEszJ2B0a;
                    jqavh2 = jqavh3;
                    f14 = f13;
                    h2DWl4 = h2DWl3;
                    j16 = j13;
                    j17 = j14;
                    f15 = fQLLw0g;
                    function9 = function7;
                    function10 = function8;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new N1vNRFSd(function0, jqavh2, vaiTyLF2, f14, h2DWl4, j16, j17, f15, j15, function9, function10, cWlPQz9u2, function4, i10, i11, i12));
                }
            }
            i13 |= 3072;
            f12 = f10;
            if ((i10 & 24576) == 0) {
                if ((i12 & 16) == 0) {
                    h2DWl2 = h2DWl;
                    if (sFMiYaMK94T.mTWLV(h2DWl2)) {
                    }
                    i13 |= i37;
                } else {
                    h2DWl2 = h2DWl;
                }
                i13 |= i37;
            } else {
                h2DWl2 = h2DWl;
            }
            if ((i10 & 196608) != 0) {
                if ((i12 & 32) == 0) {
                    i34 = 65536;
                } else {
                    i34 = 65536;
                }
                i13 |= i34;
            }
            if ((i10 & 1572864) == 0) {
                jELbhX59K = j11;
                if ((i12 & 64) == 0) {
                    i33 = 524288;
                } else {
                    i33 = 524288;
                }
                i13 |= i33;
            } else {
                jELbhX59K = j11;
            }
            i16 = i12 & 128;
            if (i16 != 0) {
                i13 |= 12582912;
            } else if ((i10 & 12582912) == 0) {
                if (sFMiYaMK94T.oyaOvpOs(f11)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i13 |= i17;
            }
            if ((i10 & 100663296) == 0) {
                if ((i12 & 256) == 0) {
                    i32 = i13;
                    if (sFMiYaMK94T.bsO5Vo(j12)) {
                    }
                    i18 = i32 | i38;
                } else {
                    i32 = i13;
                }
                i18 = i32 | i38;
            } else {
                i18 = i13;
            }
            i19 = i12 & ConstantsKt.MINIMUM_BLOCK_SIZE;
            if (i19 != 0) {
                i21 = i18 | 805306368;
            } else {
                if ((i10 & 805306368) == 0) {
                    int i310 = i18;
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i20 = i310 | i22;
                } else {
                    i20 = i18;
                }
                i21 = i20;
            }
            if ((i11 & 6) == 0) {
                i23 = i11 | (((i12 & RedirectTrail.MAX_SERIALIZED_LEN) == 0 || !sFMiYaMK94T.aNB31q(function3)) ? 2 : 4);
            } else {
                i23 = i11;
            }
            i24 = i12 & EmiUtil.EMI_PLAN_REQUEST_CODE;
            if (i24 != 0) {
                i23 |= 48;
            } else if ((i11 & 48) != 0) {
                if (sFMiYaMK94T.mTWLV(cWlPQz9u)) {
                    i25 = 32;
                } else {
                    i25 = 16;
                }
                i23 |= i25;
            }
            i26 = i23;
            if ((i12 & 4096) != 0) {
                if ((i11 & 384) == 0) {
                    function5 = function4;
                    if (sFMiYaMK94T.aNB31q(function5)) {
                        i27 = 256;
                    } else {
                        i27 = 128;
                    }
                    i26 |= i27;
                }
                if ((306783379 & i21) != 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i35 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if ((i12 & 4) != 0) {
                            i21 &= -897;
                            vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                        }
                        if (i14 != 0) {
                            fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                        } else {
                            fOsx7Pl0E = f12;
                        }
                        if ((i12 & 16) != 0) {
                            i28 = 6;
                            h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i21 &= -57345;
                        } else {
                            i28 = 6;
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if ((i12 & 32) != 0) {
                            i21 &= -458753;
                            jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                        } else {
                            jAXYSYCVY = j10;
                        }
                        if ((i12 & 64) != 0) {
                            jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                            i21 &= -3670017;
                        }
                        i29 = i21;
                        if (i16 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f11;
                        }
                        if ((i12 & 256) != 0) {
                            jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                            i21 = i29 & (-234881025);
                        } else {
                            i21 = i29;
                            jIvfTYNl = j12;
                        }
                        if (i19 != 0) {
                            function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                            function6 = MY3jR.INSTANCE;
                            i26 &= -15;
                        } else {
                            function6 = function3;
                        }
                        if (i24 != 0) {
                            cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                        } else {
                            cWlPQz9uEszJ2B0a = cWlPQz9u;
                        }
                        f13 = fOsx7Pl0E;
                        function7 = function2EszJ2B0a;
                        function8 = function6;
                        h2DWl3 = h2DWlZDWsfFRp;
                        j13 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        j14 = jELbhX59K;
                        j15 = jIvfTYNl;
                    } else {
                        if (i35 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if ((i12 & 4) != 0) {
                            i21 &= -897;
                            vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                        }
                        if (i14 != 0) {
                            fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                        } else {
                            fOsx7Pl0E = f12;
                        }
                        if ((i12 & 16) != 0) {
                            i28 = 6;
                            h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i21 &= -57345;
                        } else {
                            i28 = 6;
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if ((i12 & 32) != 0) {
                            i21 &= -458753;
                            jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                        } else {
                            jAXYSYCVY = j10;
                        }
                        if ((i12 & 64) != 0) {
                            jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                            i21 &= -3670017;
                        }
                        i29 = i21;
                        if (i16 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f11;
                        }
                        if ((i12 & 256) != 0) {
                            jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                            i21 = i29 & (-234881025);
                        } else {
                            i21 = i29;
                            jIvfTYNl = j12;
                        }
                        if (i19 != 0) {
                            function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                            function6 = MY3jR.INSTANCE;
                            i26 &= -15;
                        } else {
                            function6 = function3;
                        }
                        if (i24 != 0) {
                            cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                        } else {
                            cWlPQz9uEszJ2B0a = cWlPQz9u;
                        }
                        f13 = fOsx7Pl0E;
                        function7 = function2EszJ2B0a;
                        function8 = function6;
                        h2DWl3 = h2DWlZDWsfFRp;
                        j13 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        j14 = jELbhX59K;
                        j15 = jIvfTYNl;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(2132719801, i21, i26, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:132)");
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        androidx.compose.runtime.AliKj1I aliKj1I4 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I4);
                        objSgXstV = aliKj1I4;
                    }
                    qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a();
                    i30 = (i21 & 896) ^ 384;
                    z10 = true;
                    boolean zANB31q10 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a);
                    i31 = i21 & 14;
                    if (i31 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = zANB31q10 | z11;
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z12) {
                        objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    Function0 function16 = (Function0) objSgXstV2;
                    boolean zANB31q11 = sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256);
                    if (i31 == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zANB31q11 | z13;
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (z14) {
                        objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    Function1 function17 = (Function1) objSgXstV3;
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV4;
                    boolean zANB31q12 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | sFMiYaMK94T.aNB31q(mY3jR2);
                    if (i31 == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | zANB31q12;
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    BgOcqi.eszJ2B0a((Function0) objSgXstV5, cWlPQz9uEszJ2B0a, mY3jR2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-314673510, true, new RFQ3AA8(j15, function16, vaiTyLFQ1ORKN, mY3jR2, qLaNltKDEszJ2B0a, function17, jqavh3, f13, h2DWl3, j13, j14, fQLLw0g, function7, function8, function5), sFMiYaMK94T, 54), sFMiYaMK94T, (i26 & 112) | 3072 | (androidx.compose.animation.core.MY3jR.uTIfLNK0 << 6));
                    sFMiYa2 = sFMiYaMK94T;
                    if (vaiTyLFQ1ORKN.osx7Pl0E()) {
                        if (i30 > 256) {
                        }
                        objSgXstV6 = sFMiYa2.sgXstV();
                        if (z10) {
                            objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                            sFMiYa2.z3luKc(objSgXstV6);
                        } else {
                            objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                            sFMiYa2.z3luKc(objSgXstV6);
                        }
                        androidx.compose.runtime.CWlPQz9u.dUI84(vaiTyLFQ1ORKN, (Function2) objSgXstV6, sFMiYa2, (i21 >> 6) & 14);
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    vaiTyLF2 = vaiTyLFQ1ORKN;
                    cWlPQz9u2 = cWlPQz9uEszJ2B0a;
                    jqavh2 = jqavh3;
                    f14 = f13;
                    h2DWl4 = h2DWl3;
                    j16 = j13;
                    j17 = j14;
                    f15 = fQLLw0g;
                    function9 = function7;
                    function10 = function8;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i35 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if ((i12 & 4) != 0) {
                            i21 &= -897;
                            vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                        }
                        if (i14 != 0) {
                            fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                        } else {
                            fOsx7Pl0E = f12;
                        }
                        if ((i12 & 16) != 0) {
                            i28 = 6;
                            h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i21 &= -57345;
                        } else {
                            i28 = 6;
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if ((i12 & 32) != 0) {
                            i21 &= -458753;
                            jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                        } else {
                            jAXYSYCVY = j10;
                        }
                        if ((i12 & 64) != 0) {
                            jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                            i21 &= -3670017;
                        }
                        i29 = i21;
                        if (i16 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f11;
                        }
                        if ((i12 & 256) != 0) {
                            jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                            i21 = i29 & (-234881025);
                        } else {
                            i21 = i29;
                            jIvfTYNl = j12;
                        }
                        if (i19 != 0) {
                            function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                            function6 = MY3jR.INSTANCE;
                            i26 &= -15;
                        } else {
                            function6 = function3;
                        }
                        if (i24 != 0) {
                            cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                        } else {
                            cWlPQz9uEszJ2B0a = cWlPQz9u;
                        }
                        f13 = fOsx7Pl0E;
                        function7 = function2EszJ2B0a;
                        function8 = function6;
                        h2DWl3 = h2DWlZDWsfFRp;
                        j13 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        j14 = jELbhX59K;
                        j15 = jIvfTYNl;
                    } else {
                        if (i35 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if ((i12 & 4) != 0) {
                            i21 &= -897;
                            vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                        }
                        if (i14 != 0) {
                            fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                        } else {
                            fOsx7Pl0E = f12;
                        }
                        if ((i12 & 16) != 0) {
                            i28 = 6;
                            h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i21 &= -57345;
                        } else {
                            i28 = 6;
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if ((i12 & 32) != 0) {
                            i21 &= -458753;
                            jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                        } else {
                            jAXYSYCVY = j10;
                        }
                        if ((i12 & 64) != 0) {
                            jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                            i21 &= -3670017;
                        }
                        i29 = i21;
                        if (i16 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f11;
                        }
                        if ((i12 & 256) != 0) {
                            jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                            i21 = i29 & (-234881025);
                        } else {
                            i21 = i29;
                            jIvfTYNl = j12;
                        }
                        if (i19 != 0) {
                            function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                            function6 = MY3jR.INSTANCE;
                            i26 &= -15;
                        } else {
                            function6 = function3;
                        }
                        if (i24 != 0) {
                            cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                        } else {
                            cWlPQz9uEszJ2B0a = cWlPQz9u;
                        }
                        f13 = fOsx7Pl0E;
                        function7 = function2EszJ2B0a;
                        function8 = function6;
                        h2DWl3 = h2DWlZDWsfFRp;
                        j13 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        j14 = jELbhX59K;
                        j15 = jIvfTYNl;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(2132719801, i21, i26, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:132)");
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        androidx.compose.runtime.AliKj1I aliKj1I5 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I5);
                        objSgXstV = aliKj1I5;
                    }
                    qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a();
                    i30 = (i21 & 896) ^ 384;
                    z10 = true;
                    boolean zANB31q13 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a);
                    i31 = i21 & 14;
                    if (i31 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = zANB31q13 | z11;
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z12) {
                        objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    Function0 function18 = (Function0) objSgXstV2;
                    boolean zANB31q14 = sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256);
                    if (i31 == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zANB31q14 | z13;
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (z14) {
                        objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    Function1 function19 = (Function1) objSgXstV3;
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV4;
                    boolean zANB31q15 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | sFMiYaMK94T.aNB31q(mY3jR2);
                    if (i31 == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | zANB31q15;
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    BgOcqi.eszJ2B0a((Function0) objSgXstV5, cWlPQz9uEszJ2B0a, mY3jR2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-314673510, true, new RFQ3AA8(j15, function18, vaiTyLFQ1ORKN, mY3jR2, qLaNltKDEszJ2B0a, function19, jqavh3, f13, h2DWl3, j13, j14, fQLLw0g, function7, function8, function5), sFMiYaMK94T, 54), sFMiYaMK94T, (i26 & 112) | 3072 | (androidx.compose.animation.core.MY3jR.uTIfLNK0 << 6));
                    sFMiYa2 = sFMiYaMK94T;
                    if (vaiTyLFQ1ORKN.osx7Pl0E()) {
                        if (i30 > 256) {
                        }
                        objSgXstV6 = sFMiYa2.sgXstV();
                        if (z10) {
                            objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                            sFMiYa2.z3luKc(objSgXstV6);
                        } else {
                            objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                            sFMiYa2.z3luKc(objSgXstV6);
                        }
                        androidx.compose.runtime.CWlPQz9u.dUI84(vaiTyLFQ1ORKN, (Function2) objSgXstV6, sFMiYa2, (i21 >> 6) & 14);
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    vaiTyLF2 = vaiTyLFQ1ORKN;
                    cWlPQz9u2 = cWlPQz9uEszJ2B0a;
                    jqavh2 = jqavh3;
                    f14 = f13;
                    h2DWl4 = h2DWl3;
                    j16 = j13;
                    j17 = j14;
                    f15 = fQLLw0g;
                    function9 = function7;
                    function10 = function8;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new N1vNRFSd(function0, jqavh2, vaiTyLF2, f14, h2DWl4, j16, j17, f15, j15, function9, function10, cWlPQz9u2, function4, i10, i11, i12));
                }
            }
            i26 |= 384;
            function5 = function4;
            if ((306783379 & i21) != 306783378) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i35 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        i21 &= -897;
                        vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                    }
                    if (i14 != 0) {
                        fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                    } else {
                        fOsx7Pl0E = f12;
                    }
                    if ((i12 & 16) != 0) {
                        i28 = 6;
                        h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i21 &= -57345;
                    } else {
                        i28 = 6;
                        h2DWlZDWsfFRp = h2DWl2;
                    }
                    if ((i12 & 32) != 0) {
                        i21 &= -458753;
                        jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                    } else {
                        jAXYSYCVY = j10;
                    }
                    if ((i12 & 64) != 0) {
                        jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                        i21 &= -3670017;
                    }
                    i29 = i21;
                    if (i16 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f11;
                    }
                    if ((i12 & 256) != 0) {
                        jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                        i21 = i29 & (-234881025);
                    } else {
                        i21 = i29;
                        jIvfTYNl = j12;
                    }
                    if (i19 != 0) {
                        function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                        function6 = MY3jR.INSTANCE;
                        i26 &= -15;
                    } else {
                        function6 = function3;
                    }
                    if (i24 != 0) {
                        cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                    } else {
                        cWlPQz9uEszJ2B0a = cWlPQz9u;
                    }
                    f13 = fOsx7Pl0E;
                    function7 = function2EszJ2B0a;
                    function8 = function6;
                    h2DWl3 = h2DWlZDWsfFRp;
                    j13 = jAXYSYCVY;
                    jqavh3 = jqavh2;
                    j14 = jELbhX59K;
                    j15 = jIvfTYNl;
                } else {
                    if (i35 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        i21 &= -897;
                        vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                    }
                    if (i14 != 0) {
                        fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                    } else {
                        fOsx7Pl0E = f12;
                    }
                    if ((i12 & 16) != 0) {
                        i28 = 6;
                        h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i21 &= -57345;
                    } else {
                        i28 = 6;
                        h2DWlZDWsfFRp = h2DWl2;
                    }
                    if ((i12 & 32) != 0) {
                        i21 &= -458753;
                        jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                    } else {
                        jAXYSYCVY = j10;
                    }
                    if ((i12 & 64) != 0) {
                        jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                        i21 &= -3670017;
                    }
                    i29 = i21;
                    if (i16 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f11;
                    }
                    if ((i12 & 256) != 0) {
                        jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                        i21 = i29 & (-234881025);
                    } else {
                        i21 = i29;
                        jIvfTYNl = j12;
                    }
                    if (i19 != 0) {
                        function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                        function6 = MY3jR.INSTANCE;
                        i26 &= -15;
                    } else {
                        function6 = function3;
                    }
                    if (i24 != 0) {
                        cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                    } else {
                        cWlPQz9uEszJ2B0a = cWlPQz9u;
                    }
                    f13 = fOsx7Pl0E;
                    function7 = function2EszJ2B0a;
                    function8 = function6;
                    h2DWl3 = h2DWlZDWsfFRp;
                    j13 = jAXYSYCVY;
                    jqavh3 = jqavh2;
                    j14 = jELbhX59K;
                    j15 = jIvfTYNl;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2132719801, i21, i26, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:132)");
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    androidx.compose.runtime.AliKj1I aliKj1I6 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                    sFMiYaMK94T.z3luKc(aliKj1I6);
                    objSgXstV = aliKj1I6;
                }
                qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a();
                i30 = (i21 & 896) ^ 384;
                z10 = true;
                boolean zANB31q16 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a);
                i31 = i21 & 14;
                if (i31 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = zANB31q16 | z11;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z12) {
                    objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                Function0 function110 = (Function0) objSgXstV2;
                boolean zANB31q17 = sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256);
                if (i31 == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zANB31q17 | z13;
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z14) {
                    objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                Function1 function111 = (Function1) objSgXstV3;
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV4;
                boolean zANB31q18 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | sFMiYaMK94T.aNB31q(mY3jR2);
                if (i31 == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z15 | zANB31q18;
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (z16) {
                    objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                BgOcqi.eszJ2B0a((Function0) objSgXstV5, cWlPQz9uEszJ2B0a, mY3jR2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-314673510, true, new RFQ3AA8(j15, function110, vaiTyLFQ1ORKN, mY3jR2, qLaNltKDEszJ2B0a, function111, jqavh3, f13, h2DWl3, j13, j14, fQLLw0g, function7, function8, function5), sFMiYaMK94T, 54), sFMiYaMK94T, (i26 & 112) | 3072 | (androidx.compose.animation.core.MY3jR.uTIfLNK0 << 6));
                sFMiYa2 = sFMiYaMK94T;
                if (vaiTyLFQ1ORKN.osx7Pl0E()) {
                    if (i30 > 256) {
                    }
                    objSgXstV6 = sFMiYa2.sgXstV();
                    if (z10) {
                        objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                        sFMiYa2.z3luKc(objSgXstV6);
                    } else {
                        objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                        sFMiYa2.z3luKc(objSgXstV6);
                    }
                    androidx.compose.runtime.CWlPQz9u.dUI84(vaiTyLFQ1ORKN, (Function2) objSgXstV6, sFMiYa2, (i21 >> 6) & 14);
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                vaiTyLF2 = vaiTyLFQ1ORKN;
                cWlPQz9u2 = cWlPQz9uEszJ2B0a;
                jqavh2 = jqavh3;
                f14 = f13;
                h2DWl4 = h2DWl3;
                j16 = j13;
                j17 = j14;
                f15 = fQLLw0g;
                function9 = function7;
                function10 = function8;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i35 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        i21 &= -897;
                        vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                    }
                    if (i14 != 0) {
                        fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                    } else {
                        fOsx7Pl0E = f12;
                    }
                    if ((i12 & 16) != 0) {
                        i28 = 6;
                        h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i21 &= -57345;
                    } else {
                        i28 = 6;
                        h2DWlZDWsfFRp = h2DWl2;
                    }
                    if ((i12 & 32) != 0) {
                        i21 &= -458753;
                        jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                    } else {
                        jAXYSYCVY = j10;
                    }
                    if ((i12 & 64) != 0) {
                        jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                        i21 &= -3670017;
                    }
                    i29 = i21;
                    if (i16 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f11;
                    }
                    if ((i12 & 256) != 0) {
                        jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                        i21 = i29 & (-234881025);
                    } else {
                        i21 = i29;
                        jIvfTYNl = j12;
                    }
                    if (i19 != 0) {
                        function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                        function6 = MY3jR.INSTANCE;
                        i26 &= -15;
                    } else {
                        function6 = function3;
                    }
                    if (i24 != 0) {
                        cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                    } else {
                        cWlPQz9uEszJ2B0a = cWlPQz9u;
                    }
                    f13 = fOsx7Pl0E;
                    function7 = function2EszJ2B0a;
                    function8 = function6;
                    h2DWl3 = h2DWlZDWsfFRp;
                    j13 = jAXYSYCVY;
                    jqavh3 = jqavh2;
                    j14 = jELbhX59K;
                    j15 = jIvfTYNl;
                } else {
                    if (i35 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        i21 &= -897;
                        vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                    }
                    if (i14 != 0) {
                        fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                    } else {
                        fOsx7Pl0E = f12;
                    }
                    if ((i12 & 16) != 0) {
                        i28 = 6;
                        h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i21 &= -57345;
                    } else {
                        i28 = 6;
                        h2DWlZDWsfFRp = h2DWl2;
                    }
                    if ((i12 & 32) != 0) {
                        i21 &= -458753;
                        jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                    } else {
                        jAXYSYCVY = j10;
                    }
                    if ((i12 & 64) != 0) {
                        jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                        i21 &= -3670017;
                    }
                    i29 = i21;
                    if (i16 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f11;
                    }
                    if ((i12 & 256) != 0) {
                        jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                        i21 = i29 & (-234881025);
                    } else {
                        i21 = i29;
                        jIvfTYNl = j12;
                    }
                    if (i19 != 0) {
                        function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                        function6 = MY3jR.INSTANCE;
                        i26 &= -15;
                    } else {
                        function6 = function3;
                    }
                    if (i24 != 0) {
                        cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                    } else {
                        cWlPQz9uEszJ2B0a = cWlPQz9u;
                    }
                    f13 = fOsx7Pl0E;
                    function7 = function2EszJ2B0a;
                    function8 = function6;
                    h2DWl3 = h2DWlZDWsfFRp;
                    j13 = jAXYSYCVY;
                    jqavh3 = jqavh2;
                    j14 = jELbhX59K;
                    j15 = jIvfTYNl;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2132719801, i21, i26, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:132)");
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    androidx.compose.runtime.AliKj1I aliKj1I7 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                    sFMiYaMK94T.z3luKc(aliKj1I7);
                    objSgXstV = aliKj1I7;
                }
                qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a();
                i30 = (i21 & 896) ^ 384;
                z10 = true;
                boolean zANB31q19 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a);
                i31 = i21 & 14;
                if (i31 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = zANB31q19 | z11;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z12) {
                    objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                Function0 function112 = (Function0) objSgXstV2;
                boolean zANB31q110 = sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256);
                if (i31 == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zANB31q110 | z13;
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z14) {
                    objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                Function1 function113 = (Function1) objSgXstV3;
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV4;
                boolean zANB31q111 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | sFMiYaMK94T.aNB31q(mY3jR2);
                if (i31 == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z15 | zANB31q111;
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (z16) {
                    objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                BgOcqi.eszJ2B0a((Function0) objSgXstV5, cWlPQz9uEszJ2B0a, mY3jR2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-314673510, true, new RFQ3AA8(j15, function112, vaiTyLFQ1ORKN, mY3jR2, qLaNltKDEszJ2B0a, function113, jqavh3, f13, h2DWl3, j13, j14, fQLLw0g, function7, function8, function5), sFMiYaMK94T, 54), sFMiYaMK94T, (i26 & 112) | 3072 | (androidx.compose.animation.core.MY3jR.uTIfLNK0 << 6));
                sFMiYa2 = sFMiYaMK94T;
                if (vaiTyLFQ1ORKN.osx7Pl0E()) {
                    if (i30 > 256) {
                    }
                    objSgXstV6 = sFMiYa2.sgXstV();
                    if (z10) {
                        objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                        sFMiYa2.z3luKc(objSgXstV6);
                    } else {
                        objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                        sFMiYa2.z3luKc(objSgXstV6);
                    }
                    androidx.compose.runtime.CWlPQz9u.dUI84(vaiTyLFQ1ORKN, (Function2) objSgXstV6, sFMiYa2, (i21 >> 6) & 14);
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                vaiTyLF2 = vaiTyLFQ1ORKN;
                cWlPQz9u2 = cWlPQz9uEszJ2B0a;
                jqavh2 = jqavh3;
                f14 = f13;
                h2DWl4 = h2DWl3;
                j16 = j13;
                j17 = j14;
                f15 = fQLLw0g;
                function9 = function7;
                function10 = function8;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new N1vNRFSd(function0, jqavh2, vaiTyLF2, f14, h2DWl4, j16, j17, f15, j15, function9, function10, cWlPQz9u2, function4, i10, i11, i12));
            }
        }
        i13 |= 48;
        jqavh2 = jqavh;
        if ((i10 & 384) == 0) {
            if ((i12 & 4) == 0) {
                vaiTyLFQ1ORKN = vaiTyLF;
                if (sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) {
                }
                i13 |= i36;
            } else {
                vaiTyLFQ1ORKN = vaiTyLF;
            }
            i13 |= i36;
        } else {
            vaiTyLFQ1ORKN = vaiTyLF;
        }
        i14 = i12 & 8;
        if (i14 != 0) {
            if ((i10 & 3072) == 0) {
                f12 = f10;
                if (sFMiYaMK94T.oyaOvpOs(f12)) {
                    i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i13 |= i15;
            }
            if ((i10 & 24576) == 0) {
                if ((i12 & 16) == 0) {
                    h2DWl2 = h2DWl;
                    if (sFMiYaMK94T.mTWLV(h2DWl2)) {
                    }
                    i13 |= i37;
                } else {
                    h2DWl2 = h2DWl;
                }
                i13 |= i37;
            } else {
                h2DWl2 = h2DWl;
            }
            if ((i10 & 196608) != 0) {
                if ((i12 & 32) == 0) {
                    i34 = 65536;
                } else {
                    i34 = 65536;
                }
                i13 |= i34;
            }
            if ((i10 & 1572864) == 0) {
                jELbhX59K = j11;
                if ((i12 & 64) == 0) {
                    i33 = 524288;
                } else {
                    i33 = 524288;
                }
                i13 |= i33;
            } else {
                jELbhX59K = j11;
            }
            i16 = i12 & 128;
            if (i16 != 0) {
                i13 |= 12582912;
            } else if ((i10 & 12582912) == 0) {
                if (sFMiYaMK94T.oyaOvpOs(f11)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i13 |= i17;
            }
            if ((i10 & 100663296) == 0) {
                if ((i12 & 256) == 0) {
                    i32 = i13;
                    if (sFMiYaMK94T.bsO5Vo(j12)) {
                    }
                    i18 = i32 | i38;
                } else {
                    i32 = i13;
                }
                i18 = i32 | i38;
            } else {
                i18 = i13;
            }
            i19 = i12 & ConstantsKt.MINIMUM_BLOCK_SIZE;
            if (i19 != 0) {
                i21 = i18 | 805306368;
            } else {
                if ((i10 & 805306368) == 0) {
                    int i311 = i18;
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i20 = i311 | i22;
                } else {
                    i20 = i18;
                }
                i21 = i20;
            }
            if ((i11 & 6) == 0) {
                i23 = i11 | (((i12 & RedirectTrail.MAX_SERIALIZED_LEN) == 0 || !sFMiYaMK94T.aNB31q(function3)) ? 2 : 4);
            } else {
                i23 = i11;
            }
            i24 = i12 & EmiUtil.EMI_PLAN_REQUEST_CODE;
            if (i24 != 0) {
                i23 |= 48;
            } else if ((i11 & 48) != 0) {
                if (sFMiYaMK94T.mTWLV(cWlPQz9u)) {
                    i25 = 32;
                } else {
                    i25 = 16;
                }
                i23 |= i25;
            }
            i26 = i23;
            if ((i12 & 4096) != 0) {
                if ((i11 & 384) == 0) {
                    function5 = function4;
                    if (sFMiYaMK94T.aNB31q(function5)) {
                        i27 = 256;
                    } else {
                        i27 = 128;
                    }
                    i26 |= i27;
                }
                if ((306783379 & i21) != 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i35 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if ((i12 & 4) != 0) {
                            i21 &= -897;
                            vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                        }
                        if (i14 != 0) {
                            fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                        } else {
                            fOsx7Pl0E = f12;
                        }
                        if ((i12 & 16) != 0) {
                            i28 = 6;
                            h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i21 &= -57345;
                        } else {
                            i28 = 6;
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if ((i12 & 32) != 0) {
                            i21 &= -458753;
                            jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                        } else {
                            jAXYSYCVY = j10;
                        }
                        if ((i12 & 64) != 0) {
                            jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                            i21 &= -3670017;
                        }
                        i29 = i21;
                        if (i16 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f11;
                        }
                        if ((i12 & 256) != 0) {
                            jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                            i21 = i29 & (-234881025);
                        } else {
                            i21 = i29;
                            jIvfTYNl = j12;
                        }
                        if (i19 != 0) {
                            function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                            function6 = MY3jR.INSTANCE;
                            i26 &= -15;
                        } else {
                            function6 = function3;
                        }
                        if (i24 != 0) {
                            cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                        } else {
                            cWlPQz9uEszJ2B0a = cWlPQz9u;
                        }
                        f13 = fOsx7Pl0E;
                        function7 = function2EszJ2B0a;
                        function8 = function6;
                        h2DWl3 = h2DWlZDWsfFRp;
                        j13 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        j14 = jELbhX59K;
                        j15 = jIvfTYNl;
                    } else {
                        if (i35 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if ((i12 & 4) != 0) {
                            i21 &= -897;
                            vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                        }
                        if (i14 != 0) {
                            fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                        } else {
                            fOsx7Pl0E = f12;
                        }
                        if ((i12 & 16) != 0) {
                            i28 = 6;
                            h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i21 &= -57345;
                        } else {
                            i28 = 6;
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if ((i12 & 32) != 0) {
                            i21 &= -458753;
                            jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                        } else {
                            jAXYSYCVY = j10;
                        }
                        if ((i12 & 64) != 0) {
                            jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                            i21 &= -3670017;
                        }
                        i29 = i21;
                        if (i16 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f11;
                        }
                        if ((i12 & 256) != 0) {
                            jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                            i21 = i29 & (-234881025);
                        } else {
                            i21 = i29;
                            jIvfTYNl = j12;
                        }
                        if (i19 != 0) {
                            function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                            function6 = MY3jR.INSTANCE;
                            i26 &= -15;
                        } else {
                            function6 = function3;
                        }
                        if (i24 != 0) {
                            cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                        } else {
                            cWlPQz9uEszJ2B0a = cWlPQz9u;
                        }
                        f13 = fOsx7Pl0E;
                        function7 = function2EszJ2B0a;
                        function8 = function6;
                        h2DWl3 = h2DWlZDWsfFRp;
                        j13 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        j14 = jELbhX59K;
                        j15 = jIvfTYNl;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(2132719801, i21, i26, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:132)");
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        androidx.compose.runtime.AliKj1I aliKj1I8 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I8);
                        objSgXstV = aliKj1I8;
                    }
                    qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a();
                    i30 = (i21 & 896) ^ 384;
                    z10 = true;
                    boolean zANB31q112 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a);
                    i31 = i21 & 14;
                    if (i31 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = zANB31q112 | z11;
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z12) {
                        objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    Function0 function114 = (Function0) objSgXstV2;
                    boolean zANB31q113 = sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256);
                    if (i31 == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zANB31q113 | z13;
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (z14) {
                        objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    Function1 function115 = (Function1) objSgXstV3;
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV4;
                    boolean zANB31q114 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | sFMiYaMK94T.aNB31q(mY3jR2);
                    if (i31 == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | zANB31q114;
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    BgOcqi.eszJ2B0a((Function0) objSgXstV5, cWlPQz9uEszJ2B0a, mY3jR2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-314673510, true, new RFQ3AA8(j15, function114, vaiTyLFQ1ORKN, mY3jR2, qLaNltKDEszJ2B0a, function115, jqavh3, f13, h2DWl3, j13, j14, fQLLw0g, function7, function8, function5), sFMiYaMK94T, 54), sFMiYaMK94T, (i26 & 112) | 3072 | (androidx.compose.animation.core.MY3jR.uTIfLNK0 << 6));
                    sFMiYa2 = sFMiYaMK94T;
                    if (vaiTyLFQ1ORKN.osx7Pl0E()) {
                        if (i30 > 256) {
                        }
                        objSgXstV6 = sFMiYa2.sgXstV();
                        if (z10) {
                            objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                            sFMiYa2.z3luKc(objSgXstV6);
                        } else {
                            objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                            sFMiYa2.z3luKc(objSgXstV6);
                        }
                        androidx.compose.runtime.CWlPQz9u.dUI84(vaiTyLFQ1ORKN, (Function2) objSgXstV6, sFMiYa2, (i21 >> 6) & 14);
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    vaiTyLF2 = vaiTyLFQ1ORKN;
                    cWlPQz9u2 = cWlPQz9uEszJ2B0a;
                    jqavh2 = jqavh3;
                    f14 = f13;
                    h2DWl4 = h2DWl3;
                    j16 = j13;
                    j17 = j14;
                    f15 = fQLLw0g;
                    function9 = function7;
                    function10 = function8;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i35 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if ((i12 & 4) != 0) {
                            i21 &= -897;
                            vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                        }
                        if (i14 != 0) {
                            fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                        } else {
                            fOsx7Pl0E = f12;
                        }
                        if ((i12 & 16) != 0) {
                            i28 = 6;
                            h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i21 &= -57345;
                        } else {
                            i28 = 6;
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if ((i12 & 32) != 0) {
                            i21 &= -458753;
                            jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                        } else {
                            jAXYSYCVY = j10;
                        }
                        if ((i12 & 64) != 0) {
                            jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                            i21 &= -3670017;
                        }
                        i29 = i21;
                        if (i16 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f11;
                        }
                        if ((i12 & 256) != 0) {
                            jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                            i21 = i29 & (-234881025);
                        } else {
                            i21 = i29;
                            jIvfTYNl = j12;
                        }
                        if (i19 != 0) {
                            function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                            function6 = MY3jR.INSTANCE;
                            i26 &= -15;
                        } else {
                            function6 = function3;
                        }
                        if (i24 != 0) {
                            cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                        } else {
                            cWlPQz9uEszJ2B0a = cWlPQz9u;
                        }
                        f13 = fOsx7Pl0E;
                        function7 = function2EszJ2B0a;
                        function8 = function6;
                        h2DWl3 = h2DWlZDWsfFRp;
                        j13 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        j14 = jELbhX59K;
                        j15 = jIvfTYNl;
                    } else {
                        if (i35 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if ((i12 & 4) != 0) {
                            i21 &= -897;
                            vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                        }
                        if (i14 != 0) {
                            fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                        } else {
                            fOsx7Pl0E = f12;
                        }
                        if ((i12 & 16) != 0) {
                            i28 = 6;
                            h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i21 &= -57345;
                        } else {
                            i28 = 6;
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if ((i12 & 32) != 0) {
                            i21 &= -458753;
                            jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                        } else {
                            jAXYSYCVY = j10;
                        }
                        if ((i12 & 64) != 0) {
                            jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                            i21 &= -3670017;
                        }
                        i29 = i21;
                        if (i16 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = f11;
                        }
                        if ((i12 & 256) != 0) {
                            jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                            i21 = i29 & (-234881025);
                        } else {
                            i21 = i29;
                            jIvfTYNl = j12;
                        }
                        if (i19 != 0) {
                            function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                        } else {
                            function2EszJ2B0a = function2;
                        }
                        if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                            function6 = MY3jR.INSTANCE;
                            i26 &= -15;
                        } else {
                            function6 = function3;
                        }
                        if (i24 != 0) {
                            cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                        } else {
                            cWlPQz9uEszJ2B0a = cWlPQz9u;
                        }
                        f13 = fOsx7Pl0E;
                        function7 = function2EszJ2B0a;
                        function8 = function6;
                        h2DWl3 = h2DWlZDWsfFRp;
                        j13 = jAXYSYCVY;
                        jqavh3 = jqavh2;
                        j14 = jELbhX59K;
                        j15 = jIvfTYNl;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(2132719801, i21, i26, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:132)");
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        androidx.compose.runtime.AliKj1I aliKj1I9 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I9);
                        objSgXstV = aliKj1I9;
                    }
                    qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a();
                    i30 = (i21 & 896) ^ 384;
                    z10 = true;
                    boolean zANB31q115 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a);
                    i31 = i21 & 14;
                    if (i31 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = zANB31q115 | z11;
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z12) {
                        objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    Function0 function116 = (Function0) objSgXstV2;
                    boolean zANB31q116 = sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256);
                    if (i31 == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zANB31q116 | z13;
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (z14) {
                        objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    Function1 function117 = (Function1) objSgXstV3;
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV4;
                    boolean zANB31q117 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | sFMiYaMK94T.aNB31q(mY3jR2);
                    if (i31 == 4) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | zANB31q117;
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (z16) {
                        objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    BgOcqi.eszJ2B0a((Function0) objSgXstV5, cWlPQz9uEszJ2B0a, mY3jR2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-314673510, true, new RFQ3AA8(j15, function116, vaiTyLFQ1ORKN, mY3jR2, qLaNltKDEszJ2B0a, function117, jqavh3, f13, h2DWl3, j13, j14, fQLLw0g, function7, function8, function5), sFMiYaMK94T, 54), sFMiYaMK94T, (i26 & 112) | 3072 | (androidx.compose.animation.core.MY3jR.uTIfLNK0 << 6));
                    sFMiYa2 = sFMiYaMK94T;
                    if (vaiTyLFQ1ORKN.osx7Pl0E()) {
                        if (i30 > 256) {
                        }
                        objSgXstV6 = sFMiYa2.sgXstV();
                        if (z10) {
                            objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                            sFMiYa2.z3luKc(objSgXstV6);
                        } else {
                            objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                            sFMiYa2.z3luKc(objSgXstV6);
                        }
                        androidx.compose.runtime.CWlPQz9u.dUI84(vaiTyLFQ1ORKN, (Function2) objSgXstV6, sFMiYa2, (i21 >> 6) & 14);
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    vaiTyLF2 = vaiTyLFQ1ORKN;
                    cWlPQz9u2 = cWlPQz9uEszJ2B0a;
                    jqavh2 = jqavh3;
                    f14 = f13;
                    h2DWl4 = h2DWl3;
                    j16 = j13;
                    j17 = j14;
                    f15 = fQLLw0g;
                    function9 = function7;
                    function10 = function8;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new N1vNRFSd(function0, jqavh2, vaiTyLF2, f14, h2DWl4, j16, j17, f15, j15, function9, function10, cWlPQz9u2, function4, i10, i11, i12));
                }
            }
            i26 |= 384;
            function5 = function4;
            if ((306783379 & i21) != 306783378) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i35 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        i21 &= -897;
                        vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                    }
                    if (i14 != 0) {
                        fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                    } else {
                        fOsx7Pl0E = f12;
                    }
                    if ((i12 & 16) != 0) {
                        i28 = 6;
                        h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i21 &= -57345;
                    } else {
                        i28 = 6;
                        h2DWlZDWsfFRp = h2DWl2;
                    }
                    if ((i12 & 32) != 0) {
                        i21 &= -458753;
                        jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                    } else {
                        jAXYSYCVY = j10;
                    }
                    if ((i12 & 64) != 0) {
                        jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                        i21 &= -3670017;
                    }
                    i29 = i21;
                    if (i16 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f11;
                    }
                    if ((i12 & 256) != 0) {
                        jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                        i21 = i29 & (-234881025);
                    } else {
                        i21 = i29;
                        jIvfTYNl = j12;
                    }
                    if (i19 != 0) {
                        function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                        function6 = MY3jR.INSTANCE;
                        i26 &= -15;
                    } else {
                        function6 = function3;
                    }
                    if (i24 != 0) {
                        cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                    } else {
                        cWlPQz9uEszJ2B0a = cWlPQz9u;
                    }
                    f13 = fOsx7Pl0E;
                    function7 = function2EszJ2B0a;
                    function8 = function6;
                    h2DWl3 = h2DWlZDWsfFRp;
                    j13 = jAXYSYCVY;
                    jqavh3 = jqavh2;
                    j14 = jELbhX59K;
                    j15 = jIvfTYNl;
                } else {
                    if (i35 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        i21 &= -897;
                        vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                    }
                    if (i14 != 0) {
                        fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                    } else {
                        fOsx7Pl0E = f12;
                    }
                    if ((i12 & 16) != 0) {
                        i28 = 6;
                        h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i21 &= -57345;
                    } else {
                        i28 = 6;
                        h2DWlZDWsfFRp = h2DWl2;
                    }
                    if ((i12 & 32) != 0) {
                        i21 &= -458753;
                        jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                    } else {
                        jAXYSYCVY = j10;
                    }
                    if ((i12 & 64) != 0) {
                        jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                        i21 &= -3670017;
                    }
                    i29 = i21;
                    if (i16 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f11;
                    }
                    if ((i12 & 256) != 0) {
                        jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                        i21 = i29 & (-234881025);
                    } else {
                        i21 = i29;
                        jIvfTYNl = j12;
                    }
                    if (i19 != 0) {
                        function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                        function6 = MY3jR.INSTANCE;
                        i26 &= -15;
                    } else {
                        function6 = function3;
                    }
                    if (i24 != 0) {
                        cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                    } else {
                        cWlPQz9uEszJ2B0a = cWlPQz9u;
                    }
                    f13 = fOsx7Pl0E;
                    function7 = function2EszJ2B0a;
                    function8 = function6;
                    h2DWl3 = h2DWlZDWsfFRp;
                    j13 = jAXYSYCVY;
                    jqavh3 = jqavh2;
                    j14 = jELbhX59K;
                    j15 = jIvfTYNl;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2132719801, i21, i26, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:132)");
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    androidx.compose.runtime.AliKj1I aliKj1I10 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                    sFMiYaMK94T.z3luKc(aliKj1I10);
                    objSgXstV = aliKj1I10;
                }
                qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a();
                i30 = (i21 & 896) ^ 384;
                z10 = true;
                boolean zANB31q118 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a);
                i31 = i21 & 14;
                if (i31 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = zANB31q118 | z11;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z12) {
                    objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                Function0 function118 = (Function0) objSgXstV2;
                boolean zANB31q119 = sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256);
                if (i31 == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zANB31q119 | z13;
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z14) {
                    objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                Function1 function119 = (Function1) objSgXstV3;
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV4;
                boolean zANB31q1110 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | sFMiYaMK94T.aNB31q(mY3jR2);
                if (i31 == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z15 | zANB31q1110;
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (z16) {
                    objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                BgOcqi.eszJ2B0a((Function0) objSgXstV5, cWlPQz9uEszJ2B0a, mY3jR2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-314673510, true, new RFQ3AA8(j15, function118, vaiTyLFQ1ORKN, mY3jR2, qLaNltKDEszJ2B0a, function119, jqavh3, f13, h2DWl3, j13, j14, fQLLw0g, function7, function8, function5), sFMiYaMK94T, 54), sFMiYaMK94T, (i26 & 112) | 3072 | (androidx.compose.animation.core.MY3jR.uTIfLNK0 << 6));
                sFMiYa2 = sFMiYaMK94T;
                if (vaiTyLFQ1ORKN.osx7Pl0E()) {
                    if (i30 > 256) {
                    }
                    objSgXstV6 = sFMiYa2.sgXstV();
                    if (z10) {
                        objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                        sFMiYa2.z3luKc(objSgXstV6);
                    } else {
                        objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                        sFMiYa2.z3luKc(objSgXstV6);
                    }
                    androidx.compose.runtime.CWlPQz9u.dUI84(vaiTyLFQ1ORKN, (Function2) objSgXstV6, sFMiYa2, (i21 >> 6) & 14);
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                vaiTyLF2 = vaiTyLFQ1ORKN;
                cWlPQz9u2 = cWlPQz9uEszJ2B0a;
                jqavh2 = jqavh3;
                f14 = f13;
                h2DWl4 = h2DWl3;
                j16 = j13;
                j17 = j14;
                f15 = fQLLw0g;
                function9 = function7;
                function10 = function8;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i35 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        i21 &= -897;
                        vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                    }
                    if (i14 != 0) {
                        fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                    } else {
                        fOsx7Pl0E = f12;
                    }
                    if ((i12 & 16) != 0) {
                        i28 = 6;
                        h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i21 &= -57345;
                    } else {
                        i28 = 6;
                        h2DWlZDWsfFRp = h2DWl2;
                    }
                    if ((i12 & 32) != 0) {
                        i21 &= -458753;
                        jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                    } else {
                        jAXYSYCVY = j10;
                    }
                    if ((i12 & 64) != 0) {
                        jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                        i21 &= -3670017;
                    }
                    i29 = i21;
                    if (i16 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f11;
                    }
                    if ((i12 & 256) != 0) {
                        jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                        i21 = i29 & (-234881025);
                    } else {
                        i21 = i29;
                        jIvfTYNl = j12;
                    }
                    if (i19 != 0) {
                        function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                        function6 = MY3jR.INSTANCE;
                        i26 &= -15;
                    } else {
                        function6 = function3;
                    }
                    if (i24 != 0) {
                        cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                    } else {
                        cWlPQz9uEszJ2B0a = cWlPQz9u;
                    }
                    f13 = fOsx7Pl0E;
                    function7 = function2EszJ2B0a;
                    function8 = function6;
                    h2DWl3 = h2DWlZDWsfFRp;
                    j13 = jAXYSYCVY;
                    jqavh3 = jqavh2;
                    j14 = jELbhX59K;
                    j15 = jIvfTYNl;
                } else {
                    if (i35 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        i21 &= -897;
                        vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                    }
                    if (i14 != 0) {
                        fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                    } else {
                        fOsx7Pl0E = f12;
                    }
                    if ((i12 & 16) != 0) {
                        i28 = 6;
                        h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i21 &= -57345;
                    } else {
                        i28 = 6;
                        h2DWlZDWsfFRp = h2DWl2;
                    }
                    if ((i12 & 32) != 0) {
                        i21 &= -458753;
                        jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                    } else {
                        jAXYSYCVY = j10;
                    }
                    if ((i12 & 64) != 0) {
                        jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                        i21 &= -3670017;
                    }
                    i29 = i21;
                    if (i16 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f11;
                    }
                    if ((i12 & 256) != 0) {
                        jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                        i21 = i29 & (-234881025);
                    } else {
                        i21 = i29;
                        jIvfTYNl = j12;
                    }
                    if (i19 != 0) {
                        function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                        function6 = MY3jR.INSTANCE;
                        i26 &= -15;
                    } else {
                        function6 = function3;
                    }
                    if (i24 != 0) {
                        cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                    } else {
                        cWlPQz9uEszJ2B0a = cWlPQz9u;
                    }
                    f13 = fOsx7Pl0E;
                    function7 = function2EszJ2B0a;
                    function8 = function6;
                    h2DWl3 = h2DWlZDWsfFRp;
                    j13 = jAXYSYCVY;
                    jqavh3 = jqavh2;
                    j14 = jELbhX59K;
                    j15 = jIvfTYNl;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2132719801, i21, i26, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:132)");
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    androidx.compose.runtime.AliKj1I aliKj1I11 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                    sFMiYaMK94T.z3luKc(aliKj1I11);
                    objSgXstV = aliKj1I11;
                }
                qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a();
                i30 = (i21 & 896) ^ 384;
                z10 = true;
                boolean zANB31q1111 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a);
                i31 = i21 & 14;
                if (i31 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = zANB31q1111 | z11;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z12) {
                    objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                Function0 function1110 = (Function0) objSgXstV2;
                boolean zANB31q1112 = sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256);
                if (i31 == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zANB31q1112 | z13;
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z14) {
                    objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                Function1 function1111 = (Function1) objSgXstV3;
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV4;
                boolean zANB31q1113 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | sFMiYaMK94T.aNB31q(mY3jR2);
                if (i31 == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z15 | zANB31q1113;
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (z16) {
                    objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                BgOcqi.eszJ2B0a((Function0) objSgXstV5, cWlPQz9uEszJ2B0a, mY3jR2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-314673510, true, new RFQ3AA8(j15, function1110, vaiTyLFQ1ORKN, mY3jR2, qLaNltKDEszJ2B0a, function1111, jqavh3, f13, h2DWl3, j13, j14, fQLLw0g, function7, function8, function5), sFMiYaMK94T, 54), sFMiYaMK94T, (i26 & 112) | 3072 | (androidx.compose.animation.core.MY3jR.uTIfLNK0 << 6));
                sFMiYa2 = sFMiYaMK94T;
                if (vaiTyLFQ1ORKN.osx7Pl0E()) {
                    if (i30 > 256) {
                    }
                    objSgXstV6 = sFMiYa2.sgXstV();
                    if (z10) {
                        objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                        sFMiYa2.z3luKc(objSgXstV6);
                    } else {
                        objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                        sFMiYa2.z3luKc(objSgXstV6);
                    }
                    androidx.compose.runtime.CWlPQz9u.dUI84(vaiTyLFQ1ORKN, (Function2) objSgXstV6, sFMiYa2, (i21 >> 6) & 14);
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                vaiTyLF2 = vaiTyLFQ1ORKN;
                cWlPQz9u2 = cWlPQz9uEszJ2B0a;
                jqavh2 = jqavh3;
                f14 = f13;
                h2DWl4 = h2DWl3;
                j16 = j13;
                j17 = j14;
                f15 = fQLLw0g;
                function9 = function7;
                function10 = function8;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new N1vNRFSd(function0, jqavh2, vaiTyLF2, f14, h2DWl4, j16, j17, f15, j15, function9, function10, cWlPQz9u2, function4, i10, i11, i12));
            }
        }
        i13 |= 3072;
        f12 = f10;
        if ((i10 & 24576) == 0) {
            if ((i12 & 16) == 0) {
                h2DWl2 = h2DWl;
                if (sFMiYaMK94T.mTWLV(h2DWl2)) {
                }
                i13 |= i37;
            } else {
                h2DWl2 = h2DWl;
            }
            i13 |= i37;
        } else {
            h2DWl2 = h2DWl;
        }
        if ((i10 & 196608) != 0) {
            if ((i12 & 32) == 0) {
                i34 = 65536;
            } else {
                i34 = 65536;
            }
            i13 |= i34;
        }
        if ((i10 & 1572864) == 0) {
            jELbhX59K = j11;
            if ((i12 & 64) == 0) {
                i33 = 524288;
            } else {
                i33 = 524288;
            }
            i13 |= i33;
        } else {
            jELbhX59K = j11;
        }
        i16 = i12 & 128;
        if (i16 != 0) {
            i13 |= 12582912;
        } else if ((i10 & 12582912) == 0) {
            if (sFMiYaMK94T.oyaOvpOs(f11)) {
                i17 = 8388608;
            } else {
                i17 = 4194304;
            }
            i13 |= i17;
        }
        if ((i10 & 100663296) == 0) {
            if ((i12 & 256) == 0) {
                i32 = i13;
                if (sFMiYaMK94T.bsO5Vo(j12)) {
                }
                i18 = i32 | i38;
            } else {
                i32 = i13;
            }
            i18 = i32 | i38;
        } else {
            i18 = i13;
        }
        i19 = i12 & ConstantsKt.MINIMUM_BLOCK_SIZE;
        if (i19 != 0) {
            i21 = i18 | 805306368;
        } else {
            if ((i10 & 805306368) == 0) {
                int i312 = i18;
                if (sFMiYaMK94T.aNB31q(function2)) {
                    i22 = 536870912;
                } else {
                    i22 = 268435456;
                }
                i20 = i312 | i22;
            } else {
                i20 = i18;
            }
            i21 = i20;
        }
        if ((i11 & 6) == 0) {
            i23 = i11 | (((i12 & RedirectTrail.MAX_SERIALIZED_LEN) == 0 || !sFMiYaMK94T.aNB31q(function3)) ? 2 : 4);
        } else {
            i23 = i11;
        }
        i24 = i12 & EmiUtil.EMI_PLAN_REQUEST_CODE;
        if (i24 != 0) {
            i23 |= 48;
        } else if ((i11 & 48) != 0) {
            if (sFMiYaMK94T.mTWLV(cWlPQz9u)) {
                i25 = 32;
            } else {
                i25 = 16;
            }
            i23 |= i25;
        }
        i26 = i23;
        if ((i12 & 4096) != 0) {
            if ((i11 & 384) == 0) {
                function5 = function4;
                if (sFMiYaMK94T.aNB31q(function5)) {
                    i27 = 256;
                } else {
                    i27 = 128;
                }
                i26 |= i27;
            }
            if ((306783379 & i21) != 306783378) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i35 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        i21 &= -897;
                        vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                    }
                    if (i14 != 0) {
                        fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                    } else {
                        fOsx7Pl0E = f12;
                    }
                    if ((i12 & 16) != 0) {
                        i28 = 6;
                        h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i21 &= -57345;
                    } else {
                        i28 = 6;
                        h2DWlZDWsfFRp = h2DWl2;
                    }
                    if ((i12 & 32) != 0) {
                        i21 &= -458753;
                        jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                    } else {
                        jAXYSYCVY = j10;
                    }
                    if ((i12 & 64) != 0) {
                        jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                        i21 &= -3670017;
                    }
                    i29 = i21;
                    if (i16 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f11;
                    }
                    if ((i12 & 256) != 0) {
                        jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                        i21 = i29 & (-234881025);
                    } else {
                        i21 = i29;
                        jIvfTYNl = j12;
                    }
                    if (i19 != 0) {
                        function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                        function6 = MY3jR.INSTANCE;
                        i26 &= -15;
                    } else {
                        function6 = function3;
                    }
                    if (i24 != 0) {
                        cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                    } else {
                        cWlPQz9uEszJ2B0a = cWlPQz9u;
                    }
                    f13 = fOsx7Pl0E;
                    function7 = function2EszJ2B0a;
                    function8 = function6;
                    h2DWl3 = h2DWlZDWsfFRp;
                    j13 = jAXYSYCVY;
                    jqavh3 = jqavh2;
                    j14 = jELbhX59K;
                    j15 = jIvfTYNl;
                } else {
                    if (i35 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        i21 &= -897;
                        vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                    }
                    if (i14 != 0) {
                        fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                    } else {
                        fOsx7Pl0E = f12;
                    }
                    if ((i12 & 16) != 0) {
                        i28 = 6;
                        h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i21 &= -57345;
                    } else {
                        i28 = 6;
                        h2DWlZDWsfFRp = h2DWl2;
                    }
                    if ((i12 & 32) != 0) {
                        i21 &= -458753;
                        jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                    } else {
                        jAXYSYCVY = j10;
                    }
                    if ((i12 & 64) != 0) {
                        jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                        i21 &= -3670017;
                    }
                    i29 = i21;
                    if (i16 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f11;
                    }
                    if ((i12 & 256) != 0) {
                        jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                        i21 = i29 & (-234881025);
                    } else {
                        i21 = i29;
                        jIvfTYNl = j12;
                    }
                    if (i19 != 0) {
                        function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                        function6 = MY3jR.INSTANCE;
                        i26 &= -15;
                    } else {
                        function6 = function3;
                    }
                    if (i24 != 0) {
                        cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                    } else {
                        cWlPQz9uEszJ2B0a = cWlPQz9u;
                    }
                    f13 = fOsx7Pl0E;
                    function7 = function2EszJ2B0a;
                    function8 = function6;
                    h2DWl3 = h2DWlZDWsfFRp;
                    j13 = jAXYSYCVY;
                    jqavh3 = jqavh2;
                    j14 = jELbhX59K;
                    j15 = jIvfTYNl;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2132719801, i21, i26, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:132)");
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    androidx.compose.runtime.AliKj1I aliKj1I12 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                    sFMiYaMK94T.z3luKc(aliKj1I12);
                    objSgXstV = aliKj1I12;
                }
                qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a();
                i30 = (i21 & 896) ^ 384;
                z10 = true;
                boolean zANB31q1114 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a);
                i31 = i21 & 14;
                if (i31 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = zANB31q1114 | z11;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z12) {
                    objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                Function0 function1112 = (Function0) objSgXstV2;
                boolean zANB31q1115 = sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256);
                if (i31 == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zANB31q1115 | z13;
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z14) {
                    objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                Function1 function1113 = (Function1) objSgXstV3;
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV4;
                boolean zANB31q1116 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | sFMiYaMK94T.aNB31q(mY3jR2);
                if (i31 == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z15 | zANB31q1116;
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (z16) {
                    objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                BgOcqi.eszJ2B0a((Function0) objSgXstV5, cWlPQz9uEszJ2B0a, mY3jR2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-314673510, true, new RFQ3AA8(j15, function1112, vaiTyLFQ1ORKN, mY3jR2, qLaNltKDEszJ2B0a, function1113, jqavh3, f13, h2DWl3, j13, j14, fQLLw0g, function7, function8, function5), sFMiYaMK94T, 54), sFMiYaMK94T, (i26 & 112) | 3072 | (androidx.compose.animation.core.MY3jR.uTIfLNK0 << 6));
                sFMiYa2 = sFMiYaMK94T;
                if (vaiTyLFQ1ORKN.osx7Pl0E()) {
                    if (i30 > 256) {
                    }
                    objSgXstV6 = sFMiYa2.sgXstV();
                    if (z10) {
                        objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                        sFMiYa2.z3luKc(objSgXstV6);
                    } else {
                        objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                        sFMiYa2.z3luKc(objSgXstV6);
                    }
                    androidx.compose.runtime.CWlPQz9u.dUI84(vaiTyLFQ1ORKN, (Function2) objSgXstV6, sFMiYa2, (i21 >> 6) & 14);
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                vaiTyLF2 = vaiTyLFQ1ORKN;
                cWlPQz9u2 = cWlPQz9uEszJ2B0a;
                jqavh2 = jqavh3;
                f14 = f13;
                h2DWl4 = h2DWl3;
                j16 = j13;
                j17 = j14;
                f15 = fQLLw0g;
                function9 = function7;
                function10 = function8;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i35 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        i21 &= -897;
                        vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                    }
                    if (i14 != 0) {
                        fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                    } else {
                        fOsx7Pl0E = f12;
                    }
                    if ((i12 & 16) != 0) {
                        i28 = 6;
                        h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i21 &= -57345;
                    } else {
                        i28 = 6;
                        h2DWlZDWsfFRp = h2DWl2;
                    }
                    if ((i12 & 32) != 0) {
                        i21 &= -458753;
                        jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                    } else {
                        jAXYSYCVY = j10;
                    }
                    if ((i12 & 64) != 0) {
                        jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                        i21 &= -3670017;
                    }
                    i29 = i21;
                    if (i16 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f11;
                    }
                    if ((i12 & 256) != 0) {
                        jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                        i21 = i29 & (-234881025);
                    } else {
                        i21 = i29;
                        jIvfTYNl = j12;
                    }
                    if (i19 != 0) {
                        function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                        function6 = MY3jR.INSTANCE;
                        i26 &= -15;
                    } else {
                        function6 = function3;
                    }
                    if (i24 != 0) {
                        cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                    } else {
                        cWlPQz9uEszJ2B0a = cWlPQz9u;
                    }
                    f13 = fOsx7Pl0E;
                    function7 = function2EszJ2B0a;
                    function8 = function6;
                    h2DWl3 = h2DWlZDWsfFRp;
                    j13 = jAXYSYCVY;
                    jqavh3 = jqavh2;
                    j14 = jELbhX59K;
                    j15 = jIvfTYNl;
                } else {
                    if (i35 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    }
                    if ((i12 & 4) != 0) {
                        i21 &= -897;
                        vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                    }
                    if (i14 != 0) {
                        fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                    } else {
                        fOsx7Pl0E = f12;
                    }
                    if ((i12 & 16) != 0) {
                        i28 = 6;
                        h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i21 &= -57345;
                    } else {
                        i28 = 6;
                        h2DWlZDWsfFRp = h2DWl2;
                    }
                    if ((i12 & 32) != 0) {
                        i21 &= -458753;
                        jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                    } else {
                        jAXYSYCVY = j10;
                    }
                    if ((i12 & 64) != 0) {
                        jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                        i21 &= -3670017;
                    }
                    i29 = i21;
                    if (i16 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g = f11;
                    }
                    if ((i12 & 256) != 0) {
                        jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                        i21 = i29 & (-234881025);
                    } else {
                        i21 = i29;
                        jIvfTYNl = j12;
                    }
                    if (i19 != 0) {
                        function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                    } else {
                        function2EszJ2B0a = function2;
                    }
                    if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                        function6 = MY3jR.INSTANCE;
                        i26 &= -15;
                    } else {
                        function6 = function3;
                    }
                    if (i24 != 0) {
                        cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                    } else {
                        cWlPQz9uEszJ2B0a = cWlPQz9u;
                    }
                    f13 = fOsx7Pl0E;
                    function7 = function2EszJ2B0a;
                    function8 = function6;
                    h2DWl3 = h2DWlZDWsfFRp;
                    j13 = jAXYSYCVY;
                    jqavh3 = jqavh2;
                    j14 = jELbhX59K;
                    j15 = jIvfTYNl;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(2132719801, i21, i26, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:132)");
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    androidx.compose.runtime.AliKj1I aliKj1I13 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                    sFMiYaMK94T.z3luKc(aliKj1I13);
                    objSgXstV = aliKj1I13;
                }
                qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a();
                i30 = (i21 & 896) ^ 384;
                z10 = true;
                boolean zANB31q1117 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a);
                i31 = i21 & 14;
                if (i31 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = zANB31q1117 | z11;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z12) {
                    objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                Function0 function1114 = (Function0) objSgXstV2;
                boolean zANB31q1118 = sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256);
                if (i31 == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zANB31q1118 | z13;
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z14) {
                    objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                Function1 function1115 = (Function1) objSgXstV3;
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV4;
                boolean zANB31q1119 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | sFMiYaMK94T.aNB31q(mY3jR2);
                if (i31 == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z15 | zANB31q1119;
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (z16) {
                    objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                BgOcqi.eszJ2B0a((Function0) objSgXstV5, cWlPQz9uEszJ2B0a, mY3jR2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-314673510, true, new RFQ3AA8(j15, function1114, vaiTyLFQ1ORKN, mY3jR2, qLaNltKDEszJ2B0a, function1115, jqavh3, f13, h2DWl3, j13, j14, fQLLw0g, function7, function8, function5), sFMiYaMK94T, 54), sFMiYaMK94T, (i26 & 112) | 3072 | (androidx.compose.animation.core.MY3jR.uTIfLNK0 << 6));
                sFMiYa2 = sFMiYaMK94T;
                if (vaiTyLFQ1ORKN.osx7Pl0E()) {
                    if (i30 > 256) {
                    }
                    objSgXstV6 = sFMiYa2.sgXstV();
                    if (z10) {
                        objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                        sFMiYa2.z3luKc(objSgXstV6);
                    } else {
                        objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                        sFMiYa2.z3luKc(objSgXstV6);
                    }
                    androidx.compose.runtime.CWlPQz9u.dUI84(vaiTyLFQ1ORKN, (Function2) objSgXstV6, sFMiYa2, (i21 >> 6) & 14);
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                vaiTyLF2 = vaiTyLFQ1ORKN;
                cWlPQz9u2 = cWlPQz9uEszJ2B0a;
                jqavh2 = jqavh3;
                f14 = f13;
                h2DWl4 = h2DWl3;
                j16 = j13;
                j17 = j14;
                f15 = fQLLw0g;
                function9 = function7;
                function10 = function8;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new N1vNRFSd(function0, jqavh2, vaiTyLF2, f14, h2DWl4, j16, j17, f15, j15, function9, function10, cWlPQz9u2, function4, i10, i11, i12));
            }
        }
        i26 |= 384;
        function5 = function4;
        if ((306783379 & i21) != 306783378) {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i35 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i12 & 4) != 0) {
                    i21 &= -897;
                    vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                }
                if (i14 != 0) {
                    fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                } else {
                    fOsx7Pl0E = f12;
                }
                if ((i12 & 16) != 0) {
                    i28 = 6;
                    h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                    i21 &= -57345;
                } else {
                    i28 = 6;
                    h2DWlZDWsfFRp = h2DWl2;
                }
                if ((i12 & 32) != 0) {
                    i21 &= -458753;
                    jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                } else {
                    jAXYSYCVY = j10;
                }
                if ((i12 & 64) != 0) {
                    jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                    i21 &= -3670017;
                }
                i29 = i21;
                if (i16 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                } else {
                    fQLLw0g = f11;
                }
                if ((i12 & 256) != 0) {
                    jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                    i21 = i29 & (-234881025);
                } else {
                    i21 = i29;
                    jIvfTYNl = j12;
                }
                if (i19 != 0) {
                    function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                } else {
                    function2EszJ2B0a = function2;
                }
                if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                    function6 = MY3jR.INSTANCE;
                    i26 &= -15;
                } else {
                    function6 = function3;
                }
                if (i24 != 0) {
                    cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                } else {
                    cWlPQz9uEszJ2B0a = cWlPQz9u;
                }
                f13 = fOsx7Pl0E;
                function7 = function2EszJ2B0a;
                function8 = function6;
                h2DWl3 = h2DWlZDWsfFRp;
                j13 = jAXYSYCVY;
                jqavh3 = jqavh2;
                j14 = jELbhX59K;
                j15 = jIvfTYNl;
            } else {
                if (i35 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i12 & 4) != 0) {
                    i21 &= -897;
                    vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                }
                if (i14 != 0) {
                    fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                } else {
                    fOsx7Pl0E = f12;
                }
                if ((i12 & 16) != 0) {
                    i28 = 6;
                    h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                    i21 &= -57345;
                } else {
                    i28 = 6;
                    h2DWlZDWsfFRp = h2DWl2;
                }
                if ((i12 & 32) != 0) {
                    i21 &= -458753;
                    jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                } else {
                    jAXYSYCVY = j10;
                }
                if ((i12 & 64) != 0) {
                    jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                    i21 &= -3670017;
                }
                i29 = i21;
                if (i16 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                } else {
                    fQLLw0g = f11;
                }
                if ((i12 & 256) != 0) {
                    jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                    i21 = i29 & (-234881025);
                } else {
                    i21 = i29;
                    jIvfTYNl = j12;
                }
                if (i19 != 0) {
                    function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                } else {
                    function2EszJ2B0a = function2;
                }
                if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                    function6 = MY3jR.INSTANCE;
                    i26 &= -15;
                } else {
                    function6 = function3;
                }
                if (i24 != 0) {
                    cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                } else {
                    cWlPQz9uEszJ2B0a = cWlPQz9u;
                }
                f13 = fOsx7Pl0E;
                function7 = function2EszJ2B0a;
                function8 = function6;
                h2DWl3 = h2DWlZDWsfFRp;
                j13 = jAXYSYCVY;
                jqavh3 = jqavh2;
                j14 = jELbhX59K;
                j15 = jIvfTYNl;
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2132719801, i21, i26, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:132)");
            }
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                androidx.compose.runtime.AliKj1I aliKj1I14 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                sFMiYaMK94T.z3luKc(aliKj1I14);
                objSgXstV = aliKj1I14;
            }
            qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a();
            i30 = (i21 & 896) ^ 384;
            z10 = true;
            boolean zANB31q11110 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a);
            i31 = i21 & 14;
            if (i31 == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = zANB31q11110 | z11;
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z12) {
                objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            Function0 function1116 = (Function0) objSgXstV2;
            boolean zANB31q11111 = sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256);
            if (i31 == 4) {
                z13 = true;
            } else {
                z13 = false;
            }
            z14 = zANB31q11111 | z13;
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (z14) {
                objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            Function1 function1117 = (Function1) objSgXstV3;
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV4;
            boolean zANB31q11112 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | sFMiYaMK94T.aNB31q(mY3jR2);
            if (i31 == 4) {
                z15 = true;
            } else {
                z15 = false;
            }
            z16 = z15 | zANB31q11112;
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (z16) {
                objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            } else {
                objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            BgOcqi.eszJ2B0a((Function0) objSgXstV5, cWlPQz9uEszJ2B0a, mY3jR2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-314673510, true, new RFQ3AA8(j15, function1116, vaiTyLFQ1ORKN, mY3jR2, qLaNltKDEszJ2B0a, function1117, jqavh3, f13, h2DWl3, j13, j14, fQLLw0g, function7, function8, function5), sFMiYaMK94T, 54), sFMiYaMK94T, (i26 & 112) | 3072 | (androidx.compose.animation.core.MY3jR.uTIfLNK0 << 6));
            sFMiYa2 = sFMiYaMK94T;
            if (vaiTyLFQ1ORKN.osx7Pl0E()) {
                if (i30 > 256) {
                }
                objSgXstV6 = sFMiYa2.sgXstV();
                if (z10) {
                    objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                    sFMiYa2.z3luKc(objSgXstV6);
                } else {
                    objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                    sFMiYa2.z3luKc(objSgXstV6);
                }
                androidx.compose.runtime.CWlPQz9u.dUI84(vaiTyLFQ1ORKN, (Function2) objSgXstV6, sFMiYa2, (i21 >> 6) & 14);
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            vaiTyLF2 = vaiTyLFQ1ORKN;
            cWlPQz9u2 = cWlPQz9uEszJ2B0a;
            jqavh2 = jqavh3;
            f14 = f13;
            h2DWl4 = h2DWl3;
            j16 = j13;
            j17 = j14;
            f15 = fQLLw0g;
            function9 = function7;
            function10 = function8;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i35 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i12 & 4) != 0) {
                    i21 &= -897;
                    vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                }
                if (i14 != 0) {
                    fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                } else {
                    fOsx7Pl0E = f12;
                }
                if ((i12 & 16) != 0) {
                    i28 = 6;
                    h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                    i21 &= -57345;
                } else {
                    i28 = 6;
                    h2DWlZDWsfFRp = h2DWl2;
                }
                if ((i12 & 32) != 0) {
                    i21 &= -458753;
                    jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                } else {
                    jAXYSYCVY = j10;
                }
                if ((i12 & 64) != 0) {
                    jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                    i21 &= -3670017;
                }
                i29 = i21;
                if (i16 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                } else {
                    fQLLw0g = f11;
                }
                if ((i12 & 256) != 0) {
                    jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                    i21 = i29 & (-234881025);
                } else {
                    i21 = i29;
                    jIvfTYNl = j12;
                }
                if (i19 != 0) {
                    function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                } else {
                    function2EszJ2B0a = function2;
                }
                if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                    function6 = MY3jR.INSTANCE;
                    i26 &= -15;
                } else {
                    function6 = function3;
                }
                if (i24 != 0) {
                    cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                } else {
                    cWlPQz9uEszJ2B0a = cWlPQz9u;
                }
                f13 = fOsx7Pl0E;
                function7 = function2EszJ2B0a;
                function8 = function6;
                h2DWl3 = h2DWlZDWsfFRp;
                j13 = jAXYSYCVY;
                jqavh3 = jqavh2;
                j14 = jELbhX59K;
                j15 = jIvfTYNl;
            } else {
                if (i35 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i12 & 4) != 0) {
                    i21 &= -897;
                    vaiTyLFQ1ORKN = q1ORKN(false, null, sFMiYaMK94T, 0, 3);
                }
                if (i14 != 0) {
                    fOsx7Pl0E = androidx.compose.material3.LNd998w.eszJ2B0a.osx7Pl0E();
                } else {
                    fOsx7Pl0E = f12;
                }
                if ((i12 & 16) != 0) {
                    i28 = 6;
                    h2DWlZDWsfFRp = androidx.compose.material3.LNd998w.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                    i21 &= -57345;
                } else {
                    i28 = 6;
                    h2DWlZDWsfFRp = h2DWl2;
                }
                if ((i12 & 32) != 0) {
                    i21 &= -458753;
                    jAXYSYCVY = androidx.compose.material3.LNd998w.eszJ2B0a.aXYSYCVY(sFMiYaMK94T, i28);
                } else {
                    jAXYSYCVY = j10;
                }
                if ((i12 & 64) != 0) {
                    jELbhX59K = androidx.compose.material3.O5Z56VT6.eLbhX59K(jAXYSYCVY, sFMiYaMK94T, (i21 >> 15) & 14);
                    i21 &= -3670017;
                }
                i29 = i21;
                if (i16 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                } else {
                    fQLLw0g = f11;
                }
                if ((i12 & 256) != 0) {
                    jIvfTYNl = androidx.compose.material3.LNd998w.eszJ2B0a.ivfTYNl(sFMiYaMK94T, 6);
                    i21 = i29 & (-234881025);
                } else {
                    i21 = i29;
                    jIvfTYNl = j12;
                }
                if (i19 != 0) {
                    function2EszJ2B0a = JmXmcSi.eszJ2B0a.eszJ2B0a();
                } else {
                    function2EszJ2B0a = function2;
                }
                if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                    function6 = MY3jR.INSTANCE;
                    i26 &= -15;
                } else {
                    function6 = function3;
                }
                if (i24 != 0) {
                    cWlPQz9uEszJ2B0a = QChIE25g.eszJ2B0a.eszJ2B0a();
                } else {
                    cWlPQz9uEszJ2B0a = cWlPQz9u;
                }
                f13 = fOsx7Pl0E;
                function7 = function2EszJ2B0a;
                function8 = function6;
                h2DWl3 = h2DWlZDWsfFRp;
                j13 = jAXYSYCVY;
                jqavh3 = jqavh2;
                j14 = jELbhX59K;
                j15 = jIvfTYNl;
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2132719801, i21, i26, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:132)");
            }
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                androidx.compose.runtime.AliKj1I aliKj1I15 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                sFMiYaMK94T.z3luKc(aliKj1I15);
                objSgXstV = aliKj1I15;
            }
            qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a();
            i30 = (i21 & 896) ^ 384;
            z10 = true;
            boolean zANB31q11113 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a);
            i31 = i21 & 14;
            if (i31 == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = zANB31q11113 | z11;
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z12) {
                objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new XbU7b(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, function0);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            Function0 function1118 = (Function0) objSgXstV2;
            boolean zANB31q11114 = sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256);
            if (i31 == 4) {
                z13 = true;
            } else {
                z13 = false;
            }
            z14 = zANB31q11114 | z13;
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (z14) {
                objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new W7Cnq5(qLaNltKDEszJ2B0a, vaiTyLFQ1ORKN, function0);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            Function1 function1119 = (Function1) objSgXstV3;
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV4;
            boolean zANB31q11115 = ((i30 <= 256 && sFMiYaMK94T.mTWLV(vaiTyLFQ1ORKN)) || (i21 & 384) == 256) | sFMiYaMK94T.aNB31q(qLaNltKDEszJ2B0a) | sFMiYaMK94T.aNB31q(mY3jR2);
            if (i31 == 4) {
                z15 = true;
            } else {
                z15 = false;
            }
            z16 = z15 | zANB31q11115;
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (z16) {
                objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            } else {
                objSgXstV5 = new AAnYcst(vaiTyLFQ1ORKN, qLaNltKDEszJ2B0a, mY3jR2, function0);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            BgOcqi.eszJ2B0a((Function0) objSgXstV5, cWlPQz9uEszJ2B0a, mY3jR2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-314673510, true, new RFQ3AA8(j15, function1118, vaiTyLFQ1ORKN, mY3jR2, qLaNltKDEszJ2B0a, function1119, jqavh3, f13, h2DWl3, j13, j14, fQLLw0g, function7, function8, function5), sFMiYaMK94T, 54), sFMiYaMK94T, (i26 & 112) | 3072 | (androidx.compose.animation.core.MY3jR.uTIfLNK0 << 6));
            sFMiYa2 = sFMiYaMK94T;
            if (vaiTyLFQ1ORKN.osx7Pl0E()) {
                if (i30 > 256) {
                }
                objSgXstV6 = sFMiYa2.sgXstV();
                if (z10) {
                    objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                    sFMiYa2.z3luKc(objSgXstV6);
                } else {
                    objSgXstV6 = new LNd998w(vaiTyLFQ1ORKN, null);
                    sFMiYa2.z3luKc(objSgXstV6);
                }
                androidx.compose.runtime.CWlPQz9u.dUI84(vaiTyLFQ1ORKN, (Function2) objSgXstV6, sFMiYa2, (i21 >> 6) & 14);
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            vaiTyLF2 = vaiTyLFQ1ORKN;
            cWlPQz9u2 = cWlPQz9uEszJ2B0a;
            jqavh2 = jqavh3;
            f14 = f13;
            h2DWl4 = h2DWl3;
            j16 = j13;
            j17 = j14;
            f15 = fQLLw0g;
            function9 = function7;
            function10 = function8;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new N1vNRFSd(function0, jqavh2, vaiTyLF2, f14, h2DWl4, j16, j17, f15, j15, function9, function10, cWlPQz9u2, function4, i10, i11, i12));
        }
    }

    public static final VaiTyLF q1ORKN(boolean z10, Function1 function1, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        boolean z11 = z10;
        if ((i11 & 2) != 0) {
            function1 = O5Z56VT6.INSTANCE;
        }
        Function1 function2 = function1;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-778250030, i10, -1, "androidx.compose.material3.rememberModalBottomSheetState (ModalBottomSheet.kt:400)");
        }
        VaiTyLF vaiTyLFZDWsfFRp = PNhZ1c.zDWsfFRp(z11, function2, ROakya.Hidden, false, sFMiYa, (i10 & 14) | 384 | (i10 & 112), 8);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return vaiTyLFZDWsfFRp;
    }

    public static final float qLLw0g(JmDWKvbs jmDWKvbs, float f10) {
        float fDUI84 = fu36n3.VVpVRy.dUI84(jmDWKvbs.eszJ2B0a());
        if (Float.isNaN(fDUI84) || fDUI84 == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (bz1me5.AAnYcst.aXYSYCVY(0.0f, Math.min(jmDWKvbs.wsnPLH(aXYSYCVY), fDUI84), f10) / fDUI84);
    }

    public static final float zDWsfFRp(QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).floatValue();
    }

    public static final float zPJpxWz(JmDWKvbs jmDWKvbs, float f10) {
        float fRjljd6i = fu36n3.VVpVRy.rjljd6i(jmDWKvbs.eszJ2B0a());
        if (Float.isNaN(fRjljd6i) || fRjljd6i == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (bz1me5.AAnYcst.aXYSYCVY(0.0f, Math.min(jmDWKvbs.wsnPLH(eszJ2B0a), fRjljd6i), f10) / fRjljd6i);
    }
}
