package androidx.compose.material;

import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.H2DWl;
import com.paytm.network.utils.RedirectTrail;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AliKj1I {
    public static final float aXYSYCVY;
    public static final float eszJ2B0a;
    public static final float eLbhX59K = fxz8mb.GU39Hcg.qLLw0g(400);
    public static final androidx.compose.animation.core.AjKBk zDWsfFRp = new androidx.compose.animation.core.AjKBk(256, 0, null, 6, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ long $drawerBackgroundColor;
        final /* synthetic */ Function3<androidx.compose.foundation.layout.NUIvmoc, androidx.compose.runtime.SFMiYa, Integer, Unit> $drawerContent;
        final /* synthetic */ long $drawerContentColor;
        final /* synthetic */ float $drawerElevation;
        final /* synthetic */ H2DWl $drawerShape;
        final /* synthetic */ ItX6BnZf $drawerState;
        final /* synthetic */ boolean $gesturesEnabled;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ long $scrimColor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function3<? super androidx.compose.foundation.layout.NUIvmoc, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3, androidx.compose.ui.JQAVH jqavh, ItX6BnZf itX6BnZf, boolean z10, H2DWl h2DWl, float f10, long j10, long j11, long j12, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, int i10, int i11) {
            super(2);
            this.$drawerContent = function3;
            this.$modifier = jqavh;
            this.$drawerState = itX6BnZf;
            this.$gesturesEnabled = z10;
            this.$drawerShape = h2DWl;
            this.$drawerElevation = f10;
            this.$drawerBackgroundColor = j10;
            this.$drawerContentColor = j11;
            this.$scrimColor = j12;
            this.$content = function2;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            AliKj1I.eszJ2B0a(this.$drawerContent, this.$modifier, this.$drawerState, this.$gesturesEnabled, this.$drawerShape, this.$drawerElevation, this.$drawerBackgroundColor, this.$drawerContentColor, this.$scrimColor, this.$content, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function0 {
        final /* synthetic */ Function1<GMtmhHQ, Boolean> $confirmStateChange;
        final /* synthetic */ GMtmhHQ $initialValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public GU39Hcg(GMtmhHQ gMtmhHQ, Function1<? super GMtmhHQ, Boolean> function1) {
            super(0);
            this.$initialValue = gMtmhHQ;
            this.$confirmStateChange = function1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ItX6BnZf invoke() {
            return new ItX6BnZf(this.$initialValue, this.$confirmStateChange);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ long $color;
        final /* synthetic */ Function0<Float> $fraction;
        final /* synthetic */ Function0<Unit> $onClose;
        final /* synthetic */ boolean $open;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(boolean z10, Function0<Unit> function0, Function0<Float> function1, long j10, int i10) {
            super(2);
            this.$open = z10;
            this.$onClose = function0;
            this.$fraction = function1;
            this.$color = j10;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            AliKj1I.aXYSYCVY(this.$open, this.$onClose, this.$fraction, this.$color, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function3 {
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ long $drawerBackgroundColor;
        final /* synthetic */ Function3<androidx.compose.foundation.layout.NUIvmoc, androidx.compose.runtime.SFMiYa, Integer, Unit> $drawerContent;
        final /* synthetic */ long $drawerContentColor;
        final /* synthetic */ float $drawerElevation;
        final /* synthetic */ H2DWl $drawerShape;
        final /* synthetic */ ItX6BnZf $drawerState;
        final /* synthetic */ boolean $gesturesEnabled;
        final /* synthetic */ kotlinx.coroutines.QLaNltKD $scope;
        final /* synthetic */ long $scrimColor;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function0 {
            final /* synthetic */ ItX6BnZf $drawerState;
            final /* synthetic */ boolean $gesturesEnabled;
            final /* synthetic */ kotlinx.coroutines.QLaNltKD $scope;

            /* JADX INFO: renamed from: androidx.compose.material.AliKj1I$MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0430MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ ItX6BnZf $drawerState;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0430MY3jR(ItX6BnZf itX6BnZf, Continuation<? super C0430MY3jR> continuation) {
                    super(2, continuation);
                    this.$drawerState = itX6BnZf;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0430MY3jR(this.$drawerState, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        ItX6BnZf itX6BnZf = this.$drawerState;
                        this.label = 1;
                        if (itX6BnZf.aXYSYCVY(this) == coroutine_suspended) {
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
                    return ((C0430MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(boolean z10, ItX6BnZf itX6BnZf, kotlinx.coroutines.QLaNltKD qLaNltKD) {
                super(0);
                this.$gesturesEnabled = z10;
                this.$drawerState = itX6BnZf;
                this.$scope = qLaNltKD;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m137invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m137invoke() {
                if (this.$gesturesEnabled && ((Boolean) this.$drawerState.eLbhX59K().rJCQt16().invoke(GMtmhHQ.Closed)).booleanValue()) {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(this.$scope, null, null, new C0430MY3jR(this.$drawerState, null), 3, null);
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends Lambda implements Function1 {
            final /* synthetic */ ItX6BnZf $drawerState;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LNd998w(ItX6BnZf itX6BnZf) {
                super(1);
                this.$drawerState = itX6BnZf;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return fxz8mb.SFMiYa.aXYSYCVY(m138invokeBjo55l4((fxz8mb.LNd998w) obj));
            }

            /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
            public final long m138invokeBjo55l4(fxz8mb.LNd998w lNd998w) {
                return fxz8mb.U080F.eszJ2B0a(MathKt.roundToInt(this.$drawerState.dUI84()), 0);
            }
        }

        /* JADX INFO: renamed from: androidx.compose.material.AliKj1I$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0431MY3jR extends Lambda implements Function0 {
            final /* synthetic */ fxz8mb.LNd998w $density;
            final /* synthetic */ ItX6BnZf $drawerState;
            final /* synthetic */ float $maxValue;
            final /* synthetic */ float $minValue;

            /* JADX INFO: renamed from: androidx.compose.material.AliKj1I$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0432MY3jR extends Lambda implements Function1 {
                final /* synthetic */ float $maxValue;
                final /* synthetic */ float $minValue;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0432MY3jR(float f10, float f11) {
                    super(1);
                    this.$minValue = f10;
                    this.$maxValue = f11;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((IMpOqqn) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(IMpOqqn iMpOqqn) {
                    iMpOqqn.eszJ2B0a(GMtmhHQ.Closed, this.$minValue);
                    iMpOqqn.eszJ2B0a(GMtmhHQ.Open, this.$maxValue);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0431MY3jR(ItX6BnZf itX6BnZf, fxz8mb.LNd998w lNd998w, float f10, float f11) {
                super(0);
                this.$drawerState = itX6BnZf;
                this.$density = lNd998w;
                this.$minValue = f10;
                this.$maxValue = f11;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m139invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m139invoke() {
                this.$drawerState.oZ7qYn(this.$density);
                androidx.compose.material.LNd998w.ceTXybVl(this.$drawerState.eLbhX59K(), androidx.compose.material.RFQ3AA8.eszJ2B0a(new C0432MY3jR(this.$minValue, this.$maxValue)), null, 2, null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd extends Lambda implements Function1 {
            final /* synthetic */ ItX6BnZf $drawerState;
            final /* synthetic */ String $navigationMenu;
            final /* synthetic */ kotlinx.coroutines.QLaNltKD $scope;

            /* JADX INFO: renamed from: androidx.compose.material.AliKj1I$MY3jR$N1vNRFSd$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0433MY3jR extends Lambda implements Function0 {
                final /* synthetic */ ItX6BnZf $drawerState;
                final /* synthetic */ kotlinx.coroutines.QLaNltKD $scope;

                /* JADX INFO: renamed from: androidx.compose.material.AliKj1I$MY3jR$N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C0434MY3jR extends SuspendLambda implements Function2 {
                    final /* synthetic */ ItX6BnZf $drawerState;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0434MY3jR(ItX6BnZf itX6BnZf, Continuation<? super C0434MY3jR> continuation) {
                        super(2, continuation);
                        this.$drawerState = itX6BnZf;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C0434MY3jR(this.$drawerState, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i10 = this.label;
                        if (i10 == 0) {
                            ResultKt.throwOnFailure(obj);
                            ItX6BnZf itX6BnZf = this.$drawerState;
                            this.label = 1;
                            if (itX6BnZf.aXYSYCVY(this) == coroutine_suspended) {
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
                        return ((C0434MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0433MY3jR(ItX6BnZf itX6BnZf, kotlinx.coroutines.QLaNltKD qLaNltKD) {
                    super(0);
                    this.$drawerState = itX6BnZf;
                    this.$scope = qLaNltKD;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    if (((Boolean) this.$drawerState.eLbhX59K().rJCQt16().invoke(GMtmhHQ.Closed)).booleanValue()) {
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.$scope, null, null, new C0434MY3jR(this.$drawerState, null), 3, null);
                    }
                    return Boolean.TRUE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public N1vNRFSd(String str, ItX6BnZf itX6BnZf, kotlinx.coroutines.QLaNltKD qLaNltKD) {
                super(1);
                this.$navigationMenu = str;
                this.$drawerState = itX6BnZf;
                this.$scope = qLaNltKD;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.semantics.XR9Xco) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
                androidx.compose.ui.semantics.AXWzg4r.zlPyDfl(xR9Xco, this.$navigationMenu);
                if (this.$drawerState.ivfTYNl()) {
                    androidx.compose.ui.semantics.AXWzg4r.uTIfLNK0(xR9Xco, null, new C0433MY3jR(this.$drawerState, this.$scope), 1, null);
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends Lambda implements Function0 {
            final /* synthetic */ ItX6BnZf $drawerState;
            final /* synthetic */ float $maxValue;
            final /* synthetic */ float $minValue;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(float f10, float f11, ItX6BnZf itX6BnZf) {
                super(0);
                this.$minValue = f10;
                this.$maxValue = f11;
                this.$drawerState = itX6BnZf;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Float invoke() {
                return Float.valueOf(AliKj1I.rjljd6i(this.$minValue, this.$maxValue, this.$drawerState.dUI84()));
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b extends Lambda implements Function2 {
            final /* synthetic */ Function3<androidx.compose.foundation.layout.NUIvmoc, androidx.compose.runtime.SFMiYa, Integer, Unit> $drawerContent;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public XbU7b(Function3<? super androidx.compose.foundation.layout.NUIvmoc, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3) {
                super(2);
                this.$drawerContent = function3;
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
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1941234439, i10, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:586)");
                }
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                Function3<androidx.compose.foundation.layout.NUIvmoc, androidx.compose.runtime.SFMiYa, Integer, Unit> function3 = this.$drawerContent;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYa, 0);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhOsx7Pl0E);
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
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR.osx7Pl0E());
                function3.invoke(androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a, sFMiYa, 6);
                sFMiYa.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(ItX6BnZf itX6BnZf, boolean z10, kotlinx.coroutines.QLaNltKD qLaNltKD, long j10, H2DWl h2DWl, long j11, long j12, float f10, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, Function3<? super androidx.compose.foundation.layout.NUIvmoc, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3) {
            super(3);
            this.$drawerState = itX6BnZf;
            this.$gesturesEnabled = z10;
            this.$scope = qLaNltKD;
            this.$scrimColor = j10;
            this.$drawerShape = h2DWl;
            this.$drawerBackgroundColor = j11;
            this.$drawerContentColor = j12;
            this.$drawerElevation = f10;
            this.$content = function2;
            this.$drawerContent = function3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((androidx.compose.foundation.layout.SFMiYa) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.foundation.layout.SFMiYa sFMiYa, androidx.compose.runtime.SFMiYa sFMiYa2, int i10) {
            androidx.compose.foundation.layout.SFMiYa sFMiYa3;
            int i11;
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
                androidx.compose.runtime.Gyx10a.rrOpSI(816674999, i11, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:503)");
            }
            long jZDWsfFRp = sFMiYa3.zDWsfFRp();
            if (!fxz8mb.AAnYcst.oZ7qYn(jZDWsfFRp)) {
                throw new IllegalStateException("Drawer shouldn't have infinite width");
            }
            float f10 = -fxz8mb.AAnYcst.q1ORKN(jZDWsfFRp);
            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa2.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            boolean zMTWLV = sFMiYa2.mTWLV(this.$drawerState) | sFMiYa2.mTWLV(lNd998w) | sFMiYa2.oyaOvpOs(f10);
            ItX6BnZf itX6BnZf = this.$drawerState;
            Object objSgXstV = sFMiYa2.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new C0431MY3jR(itX6BnZf, lNd998w, f10, 0.0f);
                sFMiYa2.z3luKc(objSgXstV);
            }
            androidx.compose.runtime.CWlPQz9u.rjljd6i((Function0) objSgXstV, sFMiYa2, 0);
            boolean z10 = sFMiYa2.gA0EO(androidx.compose.ui.platform.CuakH3s9.q1ORKN()) == fxz8mb.AXWzg4r.Rtl;
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.material.RFQ3AA8.ivfTYNl(mY3jR, this.$drawerState.eLbhX59K(), androidx.compose.foundation.gestures.AliKj1I.Horizontal, this.$gesturesEnabled, z10, null, false, 48, null);
            ItX6BnZf itX6BnZf2 = this.$drawerState;
            boolean z11 = this.$gesturesEnabled;
            kotlinx.coroutines.QLaNltKD qLaNltKD = this.$scope;
            long j10 = this.$scrimColor;
            H2DWl h2DWl = this.$drawerShape;
            long j11 = this.$drawerBackgroundColor;
            long j12 = this.$drawerContentColor;
            float f11 = this.$drawerElevation;
            Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> function2 = this.$content;
            Function3<androidx.compose.foundation.layout.NUIvmoc, androidx.compose.runtime.SFMiYa, Integer, Unit> function3 = this.$drawerContent;
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhIvfTYNl);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa2.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa2);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, mY3jR);
            Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYa2.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn2, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            function2.invoke(sFMiYa2, 0);
            sFMiYa2.dUI84();
            boolean zIvfTYNl = itX6BnZf2.ivfTYNl();
            boolean zRtsRj = sFMiYa2.rtsRj(z11) | sFMiYa2.mTWLV(itX6BnZf2) | sFMiYa2.aNB31q(qLaNltKD);
            Object objSgXstV2 = sFMiYa2.sgXstV();
            if (zRtsRj || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new AAnYcst(z11, itX6BnZf2, qLaNltKD);
                sFMiYa2.z3luKc(objSgXstV2);
            }
            Function0 function0 = (Function0) objSgXstV2;
            boolean zOyaOvpOs = sFMiYa2.oyaOvpOs(f10) | sFMiYa2.mTWLV(itX6BnZf2);
            Object objSgXstV3 = sFMiYa2.sgXstV();
            if (zOyaOvpOs || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV3 = new RFQ3AA8(f10, 0.0f, itX6BnZf2);
                sFMiYa2.z3luKc(objSgXstV3);
            }
            AliKj1I.aXYSYCVY(zIvfTYNl, function0, (Function0) objSgXstV3, j10, sFMiYa2, 0);
            String strEszJ2B0a = IvVqPzQ.eszJ2B0a(CpUzy.eszJ2B0a.ivfTYNl(), sFMiYa2, 6);
            fxz8mb.LNd998w lNd998w2 = (fxz8mb.LNd998w) sFMiYa2.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            androidx.compose.ui.JQAVH jqavhN84TFkA9 = androidx.compose.foundation.layout.Wg91SLQ.n84TFkA9(mY3jR, lNd998w2.n84TFkA9(fxz8mb.AAnYcst.uYRSwDm(jZDWsfFRp)), lNd998w2.n84TFkA9(fxz8mb.AAnYcst.uTIfLNK0(jZDWsfFRp)), lNd998w2.n84TFkA9(fxz8mb.AAnYcst.q1ORKN(jZDWsfFRp)), lNd998w2.n84TFkA9(fxz8mb.AAnYcst.qLLw0g(jZDWsfFRp)));
            boolean zMTWLV2 = sFMiYa2.mTWLV(itX6BnZf2);
            Object objSgXstV4 = sFMiYa2.sgXstV();
            if (zMTWLV2 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV4 = new LNd998w(itX6BnZf2);
                sFMiYa2.z3luKc(objSgXstV4);
            }
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.VX4rr.eszJ2B0a(jqavhN84TFkA9, (Function1) objSgXstV4), 0.0f, 0.0f, AliKj1I.eszJ2B0a, 0.0f, 11, null);
            boolean zMTWLV3 = sFMiYa2.mTWLV(strEszJ2B0a) | sFMiYa2.mTWLV(itX6BnZf2) | sFMiYa2.aNB31q(qLaNltKD);
            Object objSgXstV5 = sFMiYa2.sgXstV();
            if (zMTWLV3 || objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV5 = new N1vNRFSd(strEszJ2B0a, itX6BnZf2, qLaNltKD);
                sFMiYa2.z3luKc(objSgXstV5);
            }
            IDClkQ0.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhUYRSwDm, false, (Function1) objSgXstV5, 1, null), h2DWl, j11, j12, null, f11, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1941234439, true, new XbU7b(function3), sFMiYa2, 54), sFMiYa2, 1572864, 16);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0<Unit> $onClose;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ Function0<Unit> $onClose;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Function0<Unit> function0) {
                super(1);
                this.$onClose = function0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m140invokek4lQ0M(((fu36n3.W7Cnq5) obj).bsO5Vo());
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
            public final void m140invokek4lQ0M(long j10) {
                this.$onClose.invoke();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Function0<Unit> function0, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$onClose = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd(this.$onClose, continuation);
            n1vNRFSd.L$0 = obj;
            return n1vNRFSd;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(rNKsLmd, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd = (androidx.compose.ui.input.pointer.RNKsLmd) this.L$0;
                MY3jR mY3jR = new MY3jR(this.$onClose);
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
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ long $color;
        final /* synthetic */ Function0<Float> $fraction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(long j10, Function0<Float> function0) {
            super(1);
            this.$color = j10;
            this.$fraction = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.graphics.drawscope.XbU7b) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
            androidx.compose.ui.graphics.drawscope.XbU7b.rE2D9ww(xbU7b, this.$color, 0L, 0L, this.$fraction.invoke().floatValue(), null, null, 0, 118, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function1 {
        public static final W7Cnq5 INSTANCE = new W7Cnq5();

        public W7Cnq5() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(GMtmhHQ gMtmhHQ) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function1 {
        final /* synthetic */ String $closeDrawer;
        final /* synthetic */ Function0<Unit> $onClose;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function0 {
            final /* synthetic */ Function0<Unit> $onClose;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Function0<Unit> function0) {
                super(0);
                this.$onClose = function0;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                this.$onClose.invoke();
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(String str, Function0<Unit> function0) {
            super(1);
            this.$closeDrawer = str;
            this.$onClose = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
            androidx.compose.ui.semantics.AXWzg4r.akPTh9t(xR9Xco, this.$closeDrawer);
            androidx.compose.ui.semantics.AXWzg4r.mK94T(xR9Xco, null, new MY3jR(this.$onClose), 1, null);
        }
    }

    static {
        float f10 = 56;
        eszJ2B0a = fxz8mb.GU39Hcg.qLLw0g(f10);
        aXYSYCVY = fxz8mb.GU39Hcg.qLLw0g(f10);
    }

    public static final void aXYSYCVY(boolean z10, Function0 function0, Function0 function1, long j10, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        androidx.compose.ui.JQAVH jqavhELbhX59K;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1983403750);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.rtsRj(z10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function0) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function1) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.bsO5Vo(j10) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1983403750, i11, -1, "androidx.compose.material.Scrim (Drawer.kt:829)");
            }
            String strEszJ2B0a = IvVqPzQ.eszJ2B0a(CpUzy.eszJ2B0a.eszJ2B0a(), sFMiYaMK94T, 6);
            if (z10) {
                sFMiYaMK94T.rJCQt16(487729414);
                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                int i12 = i11 & 112;
                boolean z11 = i12 == 32;
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                if (z11 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new N1vNRFSd(function0, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.input.pointer.BgOcqi.zDWsfFRp(mY3jR, function0, (Function2) objSgXstV);
                boolean zMTWLV = (i12 == 32) | sFMiYaMK94T.mTWLV(strEszJ2B0a);
                Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new XbU7b(strEszJ2B0a, function0);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                jqavhELbhX59K = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhZDWsfFRp, true, (Function1) objSgXstV2);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(487978282);
                sFMiYaMK94T.uYRSwDm();
                jqavhELbhX59K = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null).ivfTYNl(jqavhELbhX59K);
            boolean z12 = ((i11 & 7168) == 2048) | ((i11 & 896) == 256);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (z12 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV3 = new RFQ3AA8(j10, function1);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhIvfTYNl, (Function1) objSgXstV3, sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new LNd998w(z10, function0, function1, j10, i10));
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x010d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0111  */
    /* JADX WARN: Code duplicated, block: B:105:0x0115  */
    /* JADX WARN: Code duplicated, block: B:107:0x011d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0120  */
    /* JADX WARN: Code duplicated, block: B:112:0x012c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0143  */
    /* JADX WARN: Code duplicated, block: B:118:0x0156  */
    /* JADX WARN: Code duplicated, block: B:137:0x0190 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x0192  */
    /* JADX WARN: Code duplicated, block: B:139:0x0195  */
    /* JADX WARN: Code duplicated, block: B:142:0x019b  */
    /* JADX WARN: Code duplicated, block: B:143:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:145:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:148:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:149:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:151:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:152:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:155:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:156:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:159:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:160:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:163:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:167:0x0207  */
    /* JADX WARN: Code duplicated, block: B:170:0x021c  */
    /* JADX WARN: Code duplicated, block: B:173:0x0267  */
    /* JADX WARN: Code duplicated, block: B:177:0x027f  */
    /* JADX WARN: Code duplicated, block: B:179:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:66:0x00af  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:83:0x00de  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:88:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:96:0x0101  */
    /* JADX WARN: Code duplicated, block: B:98:0x0105  */
    public static final void eszJ2B0a(Function3 function3, androidx.compose.ui.JQAVH jqavh, ItX6BnZf itX6BnZf, boolean z10, H2DWl h2DWl, float f10, long j10, long j11, long j12, Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        ItX6BnZf itX6BnZf2;
        int i13;
        boolean z11;
        int i14;
        H2DWl h2DWl2;
        int i15;
        float f11;
        int i16;
        int i17;
        long jELbhX59K;
        int i18;
        androidx.compose.ui.JQAVH jqavh3;
        ItX6BnZf itX6BnZfZPJpxWz;
        H2DWl h2DWlZDWsfFRp;
        float fAXYSYCVY;
        long jEszJ2B0a;
        long jAXYSYCVY;
        H2DWl h2DWl3;
        ItX6BnZf itX6BnZf3;
        float f12;
        boolean z12;
        long j13;
        long j14;
        Object obj;
        long j15;
        Object objSgXstV;
        androidx.compose.ui.JQAVH jqavh4;
        ItX6BnZf itX6BnZf4;
        boolean z13;
        long j16;
        H2DWl h2DWl4;
        long j17;
        long j18;
        float f13;
        OTtpwH oTtpwHNyeBEo;
        int i19;
        int i20;
        int i21;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1305806945);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(function3) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i22 = i11 & 2;
        if (i22 == 0) {
            if ((i10 & 48) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            if ((i10 & 384) == 0) {
                if ((i11 & 4) == 0) {
                    itX6BnZf2 = itX6BnZf;
                    int i23 = sFMiYaMK94T.mTWLV(itX6BnZf2) ? 256 : 128;
                    i12 |= i23;
                } else {
                    itX6BnZf2 = itX6BnZf;
                }
                i12 |= i23;
            } else {
                itX6BnZf2 = itX6BnZf;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    z11 = z10;
                    if (sFMiYaMK94T.rtsRj(z11)) {
                        i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i14;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        h2DWl2 = h2DWl;
                        int i24 = sFMiYaMK94T.mTWLV(h2DWl2) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
                        i12 |= i24;
                    } else {
                        h2DWl2 = h2DWl;
                    }
                    i12 |= i24;
                } else {
                    h2DWl2 = h2DWl;
                }
                i15 = i11 & 32;
                if (i15 != 0) {
                    if ((196608 & i10) == 0) {
                        f11 = f10;
                        if (sFMiYaMK94T.oyaOvpOs(f11)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i12 |= i16;
                    }
                    if ((1572864 & i10) == 0) {
                        if ((i11 & 64) == 0) {
                            i21 = i12;
                            int i25 = sFMiYaMK94T.bsO5Vo(j10) ? 1048576 : 524288;
                            i17 = i21 | i25;
                        } else {
                            i21 = i12;
                        }
                        i17 = i21 | i25;
                    } else {
                        i17 = i12;
                    }
                    if ((i10 & 12582912) != 0) {
                        if ((i11 & 128) == 0 || !sFMiYaMK94T.bsO5Vo(j11)) {
                            i20 = 4194304;
                        } else {
                            i20 = 8388608;
                        }
                        i17 |= i20;
                    }
                    if ((100663296 & i10) == 0) {
                        jELbhX59K = j12;
                        if ((i11 & 256) == 0 || !sFMiYaMK94T.bsO5Vo(jELbhX59K)) {
                            i19 = 33554432;
                        } else {
                            i19 = 67108864;
                        }
                        i17 |= i19;
                    } else {
                        jELbhX59K = j12;
                    }
                    if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        if ((i10 & 805306368) == 0) {
                            if (sFMiYaMK94T.aNB31q(function2)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i17 |= i18;
                        }
                        if ((306783379 & i17) == 306783378 || !sFMiYaMK94T.aXYSYCVY()) {
                            sFMiYaMK94T.fIz14cTt();
                            if ((i10 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                                if (i22 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                } else {
                                    jqavh3 = jqavh2;
                                }
                                if ((i11 & 4) != 0) {
                                    itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                                    i17 &= -897;
                                } else {
                                    itX6BnZfZPJpxWz = itX6BnZf2;
                                }
                                if (i13 != 0) {
                                    z11 = true;
                                }
                                if ((i11 & 16) != 0) {
                                    h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                                    i17 &= -57345;
                                } else {
                                    h2DWlZDWsfFRp = h2DWl2;
                                }
                                if (i15 != 0) {
                                    fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                                } else {
                                    fAXYSYCVY = f11;
                                }
                                if ((i11 & 64) != 0) {
                                    jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                                    i17 &= -3670017;
                                } else {
                                    jEszJ2B0a = j10;
                                }
                                if ((i11 & 128) != 0) {
                                    jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                                    i17 &= -29360129;
                                } else {
                                    jAXYSYCVY = j11;
                                }
                                if ((i11 & 256) != 0) {
                                    jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                                    i17 &= -234881025;
                                }
                                h2DWl3 = h2DWlZDWsfFRp;
                                itX6BnZf3 = itX6BnZfZPJpxWz;
                                f12 = fAXYSYCVY;
                                z12 = z11;
                                j13 = jEszJ2B0a;
                                j14 = jAXYSYCVY;
                                obj = null;
                                j15 = jELbhX59K;
                            } else {
                                sFMiYaMK94T.qLLw0g();
                                if ((i11 & 4) != 0) {
                                    i17 &= -897;
                                }
                                if ((i11 & 16) != 0) {
                                    i17 &= -57345;
                                }
                                if ((i11 & 64) != 0) {
                                    i17 &= -3670017;
                                }
                                if ((i11 & 128) != 0) {
                                    i17 &= -29360129;
                                }
                                if ((i11 & 256) != 0) {
                                    i17 &= -234881025;
                                }
                                j13 = j10;
                                j14 = j11;
                                j15 = jELbhX59K;
                                jqavh3 = jqavh2;
                                itX6BnZf3 = itX6BnZf2;
                                z12 = z11;
                                h2DWl3 = h2DWl2;
                                f12 = f11;
                                obj = null;
                            }
                            sFMiYaMK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                            }
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                androidx.compose.runtime.AliKj1I aliKj1I = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                                sFMiYaMK94T.z3luKc(aliKj1I);
                                objSgXstV = aliKj1I;
                            }
                            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            jqavh4 = jqavh3;
                            itX6BnZf4 = itX6BnZf3;
                            z13 = z12;
                            j16 = j15;
                            h2DWl4 = h2DWl3;
                            j17 = j13;
                            j18 = j14;
                            f13 = f12;
                        } else {
                            sFMiYaMK94T.qLLw0g();
                            long j19 = jELbhX59K;
                            jqavh4 = jqavh2;
                            f13 = f11;
                            j16 = j19;
                            itX6BnZf4 = itX6BnZf2;
                            z13 = z11;
                            h2DWl4 = h2DWl2;
                            j17 = j10;
                            j18 = j11;
                        }
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(function3, jqavh4, itX6BnZf4, z13, h2DWl4, f13, j17, j18, j16, function2, i10, i11));
                        }
                    }
                    i17 |= 805306368;
                    if ((306783379 & i17) == 306783378) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i22 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if ((i11 & 4) != 0) {
                                itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                                i17 &= -897;
                            } else {
                                itX6BnZfZPJpxWz = itX6BnZf2;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if ((i11 & 16) != 0) {
                                h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                                i17 &= -57345;
                            } else {
                                h2DWlZDWsfFRp = h2DWl2;
                            }
                            if (i15 != 0) {
                                fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                            } else {
                                fAXYSYCVY = f11;
                            }
                            if ((i11 & 64) != 0) {
                                jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                                i17 &= -3670017;
                            } else {
                                jEszJ2B0a = j10;
                            }
                            if ((i11 & 128) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                                i17 &= -29360129;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if ((i11 & 256) != 0) {
                                jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                                i17 &= -234881025;
                            }
                            h2DWl3 = h2DWlZDWsfFRp;
                            itX6BnZf3 = itX6BnZfZPJpxWz;
                            f12 = fAXYSYCVY;
                            z12 = z11;
                            j13 = jEszJ2B0a;
                            j14 = jAXYSYCVY;
                            obj = null;
                            j15 = jELbhX59K;
                        } else {
                            if (i22 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if ((i11 & 4) != 0) {
                                itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                                i17 &= -897;
                            } else {
                                itX6BnZfZPJpxWz = itX6BnZf2;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if ((i11 & 16) != 0) {
                                h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                                i17 &= -57345;
                            } else {
                                h2DWlZDWsfFRp = h2DWl2;
                            }
                            if (i15 != 0) {
                                fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                            } else {
                                fAXYSYCVY = f11;
                            }
                            if ((i11 & 64) != 0) {
                                jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                                i17 &= -3670017;
                            } else {
                                jEszJ2B0a = j10;
                            }
                            if ((i11 & 128) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                                i17 &= -29360129;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if ((i11 & 256) != 0) {
                                jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                                i17 &= -234881025;
                            }
                            h2DWl3 = h2DWlZDWsfFRp;
                            itX6BnZf3 = itX6BnZfZPJpxWz;
                            f12 = fAXYSYCVY;
                            z12 = z11;
                            j13 = jEszJ2B0a;
                            j14 = jAXYSYCVY;
                            obj = null;
                            j15 = jELbhX59K;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                        }
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            androidx.compose.runtime.AliKj1I aliKj1I2 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                            sFMiYaMK94T.z3luKc(aliKj1I2);
                            objSgXstV = aliKj1I2;
                        }
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh3;
                        itX6BnZf4 = itX6BnZf3;
                        z13 = z12;
                        j16 = j15;
                        h2DWl4 = h2DWl3;
                        j17 = j13;
                        j18 = j14;
                        f13 = f12;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i22 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if ((i11 & 4) != 0) {
                                itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                                i17 &= -897;
                            } else {
                                itX6BnZfZPJpxWz = itX6BnZf2;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if ((i11 & 16) != 0) {
                                h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                                i17 &= -57345;
                            } else {
                                h2DWlZDWsfFRp = h2DWl2;
                            }
                            if (i15 != 0) {
                                fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                            } else {
                                fAXYSYCVY = f11;
                            }
                            if ((i11 & 64) != 0) {
                                jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                                i17 &= -3670017;
                            } else {
                                jEszJ2B0a = j10;
                            }
                            if ((i11 & 128) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                                i17 &= -29360129;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if ((i11 & 256) != 0) {
                                jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                                i17 &= -234881025;
                            }
                            h2DWl3 = h2DWlZDWsfFRp;
                            itX6BnZf3 = itX6BnZfZPJpxWz;
                            f12 = fAXYSYCVY;
                            z12 = z11;
                            j13 = jEszJ2B0a;
                            j14 = jAXYSYCVY;
                            obj = null;
                            j15 = jELbhX59K;
                        } else {
                            if (i22 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if ((i11 & 4) != 0) {
                                itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                                i17 &= -897;
                            } else {
                                itX6BnZfZPJpxWz = itX6BnZf2;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if ((i11 & 16) != 0) {
                                h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                                i17 &= -57345;
                            } else {
                                h2DWlZDWsfFRp = h2DWl2;
                            }
                            if (i15 != 0) {
                                fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                            } else {
                                fAXYSYCVY = f11;
                            }
                            if ((i11 & 64) != 0) {
                                jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                                i17 &= -3670017;
                            } else {
                                jEszJ2B0a = j10;
                            }
                            if ((i11 & 128) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                                i17 &= -29360129;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if ((i11 & 256) != 0) {
                                jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                                i17 &= -234881025;
                            }
                            h2DWl3 = h2DWlZDWsfFRp;
                            itX6BnZf3 = itX6BnZfZPJpxWz;
                            f12 = fAXYSYCVY;
                            z12 = z11;
                            j13 = jEszJ2B0a;
                            j14 = jAXYSYCVY;
                            obj = null;
                            j15 = jELbhX59K;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                        }
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            androidx.compose.runtime.AliKj1I aliKj1I3 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                            sFMiYaMK94T.z3luKc(aliKj1I3);
                            objSgXstV = aliKj1I3;
                        }
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh3;
                        itX6BnZf4 = itX6BnZf3;
                        z13 = z12;
                        j16 = j15;
                        h2DWl4 = h2DWl3;
                        j17 = j13;
                        j18 = j14;
                        f13 = f12;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(function3, jqavh4, itX6BnZf4, z13, h2DWl4, f13, j17, j18, j16, function2, i10, i11));
                    }
                }
                i12 |= 196608;
                f11 = f10;
                if ((1572864 & i10) == 0) {
                    if ((i11 & 64) == 0) {
                        i21 = i12;
                        if (sFMiYaMK94T.bsO5Vo(j10)) {
                        }
                        i17 = i21 | i25;
                    } else {
                        i21 = i12;
                    }
                    i17 = i21 | i25;
                } else {
                    i17 = i12;
                }
                if ((i10 & 12582912) != 0) {
                    if ((i11 & 128) == 0) {
                        i20 = 4194304;
                    } else {
                        i20 = 4194304;
                    }
                    i17 |= i20;
                }
                if ((100663296 & i10) == 0) {
                    jELbhX59K = j12;
                    if ((i11 & 256) == 0) {
                        i19 = 33554432;
                    } else {
                        i19 = 33554432;
                    }
                    i17 |= i19;
                } else {
                    jELbhX59K = j12;
                }
                if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        if (sFMiYaMK94T.aNB31q(function2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i17 |= i18;
                    }
                    if ((306783379 & i17) == 306783378) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i22 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if ((i11 & 4) != 0) {
                                itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                                i17 &= -897;
                            } else {
                                itX6BnZfZPJpxWz = itX6BnZf2;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if ((i11 & 16) != 0) {
                                h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                                i17 &= -57345;
                            } else {
                                h2DWlZDWsfFRp = h2DWl2;
                            }
                            if (i15 != 0) {
                                fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                            } else {
                                fAXYSYCVY = f11;
                            }
                            if ((i11 & 64) != 0) {
                                jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                                i17 &= -3670017;
                            } else {
                                jEszJ2B0a = j10;
                            }
                            if ((i11 & 128) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                                i17 &= -29360129;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if ((i11 & 256) != 0) {
                                jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                                i17 &= -234881025;
                            }
                            h2DWl3 = h2DWlZDWsfFRp;
                            itX6BnZf3 = itX6BnZfZPJpxWz;
                            f12 = fAXYSYCVY;
                            z12 = z11;
                            j13 = jEszJ2B0a;
                            j14 = jAXYSYCVY;
                            obj = null;
                            j15 = jELbhX59K;
                        } else {
                            if (i22 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if ((i11 & 4) != 0) {
                                itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                                i17 &= -897;
                            } else {
                                itX6BnZfZPJpxWz = itX6BnZf2;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if ((i11 & 16) != 0) {
                                h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                                i17 &= -57345;
                            } else {
                                h2DWlZDWsfFRp = h2DWl2;
                            }
                            if (i15 != 0) {
                                fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                            } else {
                                fAXYSYCVY = f11;
                            }
                            if ((i11 & 64) != 0) {
                                jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                                i17 &= -3670017;
                            } else {
                                jEszJ2B0a = j10;
                            }
                            if ((i11 & 128) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                                i17 &= -29360129;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if ((i11 & 256) != 0) {
                                jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                                i17 &= -234881025;
                            }
                            h2DWl3 = h2DWlZDWsfFRp;
                            itX6BnZf3 = itX6BnZfZPJpxWz;
                            f12 = fAXYSYCVY;
                            z12 = z11;
                            j13 = jEszJ2B0a;
                            j14 = jAXYSYCVY;
                            obj = null;
                            j15 = jELbhX59K;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                        }
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            androidx.compose.runtime.AliKj1I aliKj1I4 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                            sFMiYaMK94T.z3luKc(aliKj1I4);
                            objSgXstV = aliKj1I4;
                        }
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh3;
                        itX6BnZf4 = itX6BnZf3;
                        z13 = z12;
                        j16 = j15;
                        h2DWl4 = h2DWl3;
                        j17 = j13;
                        j18 = j14;
                        f13 = f12;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i22 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if ((i11 & 4) != 0) {
                                itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                                i17 &= -897;
                            } else {
                                itX6BnZfZPJpxWz = itX6BnZf2;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if ((i11 & 16) != 0) {
                                h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                                i17 &= -57345;
                            } else {
                                h2DWlZDWsfFRp = h2DWl2;
                            }
                            if (i15 != 0) {
                                fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                            } else {
                                fAXYSYCVY = f11;
                            }
                            if ((i11 & 64) != 0) {
                                jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                                i17 &= -3670017;
                            } else {
                                jEszJ2B0a = j10;
                            }
                            if ((i11 & 128) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                                i17 &= -29360129;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if ((i11 & 256) != 0) {
                                jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                                i17 &= -234881025;
                            }
                            h2DWl3 = h2DWlZDWsfFRp;
                            itX6BnZf3 = itX6BnZfZPJpxWz;
                            f12 = fAXYSYCVY;
                            z12 = z11;
                            j13 = jEszJ2B0a;
                            j14 = jAXYSYCVY;
                            obj = null;
                            j15 = jELbhX59K;
                        } else {
                            if (i22 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if ((i11 & 4) != 0) {
                                itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                                i17 &= -897;
                            } else {
                                itX6BnZfZPJpxWz = itX6BnZf2;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if ((i11 & 16) != 0) {
                                h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                                i17 &= -57345;
                            } else {
                                h2DWlZDWsfFRp = h2DWl2;
                            }
                            if (i15 != 0) {
                                fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                            } else {
                                fAXYSYCVY = f11;
                            }
                            if ((i11 & 64) != 0) {
                                jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                                i17 &= -3670017;
                            } else {
                                jEszJ2B0a = j10;
                            }
                            if ((i11 & 128) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                                i17 &= -29360129;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if ((i11 & 256) != 0) {
                                jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                                i17 &= -234881025;
                            }
                            h2DWl3 = h2DWlZDWsfFRp;
                            itX6BnZf3 = itX6BnZfZPJpxWz;
                            f12 = fAXYSYCVY;
                            z12 = z11;
                            j13 = jEszJ2B0a;
                            j14 = jAXYSYCVY;
                            obj = null;
                            j15 = jELbhX59K;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                        }
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            androidx.compose.runtime.AliKj1I aliKj1I5 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                            sFMiYaMK94T.z3luKc(aliKj1I5);
                            objSgXstV = aliKj1I5;
                        }
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh3;
                        itX6BnZf4 = itX6BnZf3;
                        z13 = z12;
                        j16 = j15;
                        h2DWl4 = h2DWl3;
                        j17 = j13;
                        j18 = j14;
                        f13 = f12;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(function3, jqavh4, itX6BnZf4, z13, h2DWl4, f13, j17, j18, j16, function2, i10, i11));
                    }
                }
                i17 |= 805306368;
                if ((306783379 & i17) == 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i22 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i11 & 4) != 0) {
                            itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                            i17 &= -897;
                        } else {
                            itX6BnZfZPJpxWz = itX6BnZf2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i17 &= -57345;
                        } else {
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if (i15 != 0) {
                            fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                            i17 &= -3670017;
                        } else {
                            jEszJ2B0a = j10;
                        }
                        if ((i11 & 128) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if ((i11 & 256) != 0) {
                            jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                            i17 &= -234881025;
                        }
                        h2DWl3 = h2DWlZDWsfFRp;
                        itX6BnZf3 = itX6BnZfZPJpxWz;
                        f12 = fAXYSYCVY;
                        z12 = z11;
                        j13 = jEszJ2B0a;
                        j14 = jAXYSYCVY;
                        obj = null;
                        j15 = jELbhX59K;
                    } else {
                        if (i22 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i11 & 4) != 0) {
                            itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                            i17 &= -897;
                        } else {
                            itX6BnZfZPJpxWz = itX6BnZf2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i17 &= -57345;
                        } else {
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if (i15 != 0) {
                            fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                            i17 &= -3670017;
                        } else {
                            jEszJ2B0a = j10;
                        }
                        if ((i11 & 128) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if ((i11 & 256) != 0) {
                            jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                            i17 &= -234881025;
                        }
                        h2DWl3 = h2DWlZDWsfFRp;
                        itX6BnZf3 = itX6BnZfZPJpxWz;
                        f12 = fAXYSYCVY;
                        z12 = z11;
                        j13 = jEszJ2B0a;
                        j14 = jAXYSYCVY;
                        obj = null;
                        j15 = jELbhX59K;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        androidx.compose.runtime.AliKj1I aliKj1I6 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I6);
                        objSgXstV = aliKj1I6;
                    }
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh3;
                    itX6BnZf4 = itX6BnZf3;
                    z13 = z12;
                    j16 = j15;
                    h2DWl4 = h2DWl3;
                    j17 = j13;
                    j18 = j14;
                    f13 = f12;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i22 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i11 & 4) != 0) {
                            itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                            i17 &= -897;
                        } else {
                            itX6BnZfZPJpxWz = itX6BnZf2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i17 &= -57345;
                        } else {
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if (i15 != 0) {
                            fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                            i17 &= -3670017;
                        } else {
                            jEszJ2B0a = j10;
                        }
                        if ((i11 & 128) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if ((i11 & 256) != 0) {
                            jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                            i17 &= -234881025;
                        }
                        h2DWl3 = h2DWlZDWsfFRp;
                        itX6BnZf3 = itX6BnZfZPJpxWz;
                        f12 = fAXYSYCVY;
                        z12 = z11;
                        j13 = jEszJ2B0a;
                        j14 = jAXYSYCVY;
                        obj = null;
                        j15 = jELbhX59K;
                    } else {
                        if (i22 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i11 & 4) != 0) {
                            itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                            i17 &= -897;
                        } else {
                            itX6BnZfZPJpxWz = itX6BnZf2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i17 &= -57345;
                        } else {
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if (i15 != 0) {
                            fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                            i17 &= -3670017;
                        } else {
                            jEszJ2B0a = j10;
                        }
                        if ((i11 & 128) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if ((i11 & 256) != 0) {
                            jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                            i17 &= -234881025;
                        }
                        h2DWl3 = h2DWlZDWsfFRp;
                        itX6BnZf3 = itX6BnZfZPJpxWz;
                        f12 = fAXYSYCVY;
                        z12 = z11;
                        j13 = jEszJ2B0a;
                        j14 = jAXYSYCVY;
                        obj = null;
                        j15 = jELbhX59K;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        androidx.compose.runtime.AliKj1I aliKj1I7 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I7);
                        objSgXstV = aliKj1I7;
                    }
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh3;
                    itX6BnZf4 = itX6BnZf3;
                    z13 = z12;
                    j16 = j15;
                    h2DWl4 = h2DWl3;
                    j17 = j13;
                    j18 = j14;
                    f13 = f12;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(function3, jqavh4, itX6BnZf4, z13, h2DWl4, f13, j17, j18, j16, function2, i10, i11));
                }
            }
            i12 |= 3072;
            z11 = z10;
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    h2DWl2 = h2DWl;
                    if (sFMiYaMK94T.mTWLV(h2DWl2)) {
                    }
                    i12 |= i24;
                } else {
                    h2DWl2 = h2DWl;
                }
                i12 |= i24;
            } else {
                h2DWl2 = h2DWl;
            }
            i15 = i11 & 32;
            if (i15 != 0) {
                if ((196608 & i10) == 0) {
                    f11 = f10;
                    if (sFMiYaMK94T.oyaOvpOs(f11)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i12 |= i16;
                }
                if ((1572864 & i10) == 0) {
                    if ((i11 & 64) == 0) {
                        i21 = i12;
                        if (sFMiYaMK94T.bsO5Vo(j10)) {
                        }
                        i17 = i21 | i25;
                    } else {
                        i21 = i12;
                    }
                    i17 = i21 | i25;
                } else {
                    i17 = i12;
                }
                if ((i10 & 12582912) != 0) {
                    if ((i11 & 128) == 0) {
                        i20 = 4194304;
                    } else {
                        i20 = 4194304;
                    }
                    i17 |= i20;
                }
                if ((100663296 & i10) == 0) {
                    jELbhX59K = j12;
                    if ((i11 & 256) == 0) {
                        i19 = 33554432;
                    } else {
                        i19 = 33554432;
                    }
                    i17 |= i19;
                } else {
                    jELbhX59K = j12;
                }
                if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        if (sFMiYaMK94T.aNB31q(function2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i17 |= i18;
                    }
                    if ((306783379 & i17) == 306783378) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i22 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if ((i11 & 4) != 0) {
                                itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                                i17 &= -897;
                            } else {
                                itX6BnZfZPJpxWz = itX6BnZf2;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if ((i11 & 16) != 0) {
                                h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                                i17 &= -57345;
                            } else {
                                h2DWlZDWsfFRp = h2DWl2;
                            }
                            if (i15 != 0) {
                                fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                            } else {
                                fAXYSYCVY = f11;
                            }
                            if ((i11 & 64) != 0) {
                                jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                                i17 &= -3670017;
                            } else {
                                jEszJ2B0a = j10;
                            }
                            if ((i11 & 128) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                                i17 &= -29360129;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if ((i11 & 256) != 0) {
                                jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                                i17 &= -234881025;
                            }
                            h2DWl3 = h2DWlZDWsfFRp;
                            itX6BnZf3 = itX6BnZfZPJpxWz;
                            f12 = fAXYSYCVY;
                            z12 = z11;
                            j13 = jEszJ2B0a;
                            j14 = jAXYSYCVY;
                            obj = null;
                            j15 = jELbhX59K;
                        } else {
                            if (i22 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if ((i11 & 4) != 0) {
                                itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                                i17 &= -897;
                            } else {
                                itX6BnZfZPJpxWz = itX6BnZf2;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if ((i11 & 16) != 0) {
                                h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                                i17 &= -57345;
                            } else {
                                h2DWlZDWsfFRp = h2DWl2;
                            }
                            if (i15 != 0) {
                                fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                            } else {
                                fAXYSYCVY = f11;
                            }
                            if ((i11 & 64) != 0) {
                                jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                                i17 &= -3670017;
                            } else {
                                jEszJ2B0a = j10;
                            }
                            if ((i11 & 128) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                                i17 &= -29360129;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if ((i11 & 256) != 0) {
                                jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                                i17 &= -234881025;
                            }
                            h2DWl3 = h2DWlZDWsfFRp;
                            itX6BnZf3 = itX6BnZfZPJpxWz;
                            f12 = fAXYSYCVY;
                            z12 = z11;
                            j13 = jEszJ2B0a;
                            j14 = jAXYSYCVY;
                            obj = null;
                            j15 = jELbhX59K;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                        }
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            androidx.compose.runtime.AliKj1I aliKj1I8 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                            sFMiYaMK94T.z3luKc(aliKj1I8);
                            objSgXstV = aliKj1I8;
                        }
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh3;
                        itX6BnZf4 = itX6BnZf3;
                        z13 = z12;
                        j16 = j15;
                        h2DWl4 = h2DWl3;
                        j17 = j13;
                        j18 = j14;
                        f13 = f12;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i22 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if ((i11 & 4) != 0) {
                                itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                                i17 &= -897;
                            } else {
                                itX6BnZfZPJpxWz = itX6BnZf2;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if ((i11 & 16) != 0) {
                                h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                                i17 &= -57345;
                            } else {
                                h2DWlZDWsfFRp = h2DWl2;
                            }
                            if (i15 != 0) {
                                fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                            } else {
                                fAXYSYCVY = f11;
                            }
                            if ((i11 & 64) != 0) {
                                jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                                i17 &= -3670017;
                            } else {
                                jEszJ2B0a = j10;
                            }
                            if ((i11 & 128) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                                i17 &= -29360129;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if ((i11 & 256) != 0) {
                                jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                                i17 &= -234881025;
                            }
                            h2DWl3 = h2DWlZDWsfFRp;
                            itX6BnZf3 = itX6BnZfZPJpxWz;
                            f12 = fAXYSYCVY;
                            z12 = z11;
                            j13 = jEszJ2B0a;
                            j14 = jAXYSYCVY;
                            obj = null;
                            j15 = jELbhX59K;
                        } else {
                            if (i22 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if ((i11 & 4) != 0) {
                                itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                                i17 &= -897;
                            } else {
                                itX6BnZfZPJpxWz = itX6BnZf2;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if ((i11 & 16) != 0) {
                                h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                                i17 &= -57345;
                            } else {
                                h2DWlZDWsfFRp = h2DWl2;
                            }
                            if (i15 != 0) {
                                fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                            } else {
                                fAXYSYCVY = f11;
                            }
                            if ((i11 & 64) != 0) {
                                jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                                i17 &= -3670017;
                            } else {
                                jEszJ2B0a = j10;
                            }
                            if ((i11 & 128) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                                i17 &= -29360129;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if ((i11 & 256) != 0) {
                                jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                                i17 &= -234881025;
                            }
                            h2DWl3 = h2DWlZDWsfFRp;
                            itX6BnZf3 = itX6BnZfZPJpxWz;
                            f12 = fAXYSYCVY;
                            z12 = z11;
                            j13 = jEszJ2B0a;
                            j14 = jAXYSYCVY;
                            obj = null;
                            j15 = jELbhX59K;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                        }
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            androidx.compose.runtime.AliKj1I aliKj1I9 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                            sFMiYaMK94T.z3luKc(aliKj1I9);
                            objSgXstV = aliKj1I9;
                        }
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh3;
                        itX6BnZf4 = itX6BnZf3;
                        z13 = z12;
                        j16 = j15;
                        h2DWl4 = h2DWl3;
                        j17 = j13;
                        j18 = j14;
                        f13 = f12;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(function3, jqavh4, itX6BnZf4, z13, h2DWl4, f13, j17, j18, j16, function2, i10, i11));
                    }
                }
                i17 |= 805306368;
                if ((306783379 & i17) == 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i22 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i11 & 4) != 0) {
                            itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                            i17 &= -897;
                        } else {
                            itX6BnZfZPJpxWz = itX6BnZf2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i17 &= -57345;
                        } else {
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if (i15 != 0) {
                            fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                            i17 &= -3670017;
                        } else {
                            jEszJ2B0a = j10;
                        }
                        if ((i11 & 128) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if ((i11 & 256) != 0) {
                            jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                            i17 &= -234881025;
                        }
                        h2DWl3 = h2DWlZDWsfFRp;
                        itX6BnZf3 = itX6BnZfZPJpxWz;
                        f12 = fAXYSYCVY;
                        z12 = z11;
                        j13 = jEszJ2B0a;
                        j14 = jAXYSYCVY;
                        obj = null;
                        j15 = jELbhX59K;
                    } else {
                        if (i22 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i11 & 4) != 0) {
                            itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                            i17 &= -897;
                        } else {
                            itX6BnZfZPJpxWz = itX6BnZf2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i17 &= -57345;
                        } else {
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if (i15 != 0) {
                            fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                            i17 &= -3670017;
                        } else {
                            jEszJ2B0a = j10;
                        }
                        if ((i11 & 128) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if ((i11 & 256) != 0) {
                            jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                            i17 &= -234881025;
                        }
                        h2DWl3 = h2DWlZDWsfFRp;
                        itX6BnZf3 = itX6BnZfZPJpxWz;
                        f12 = fAXYSYCVY;
                        z12 = z11;
                        j13 = jEszJ2B0a;
                        j14 = jAXYSYCVY;
                        obj = null;
                        j15 = jELbhX59K;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        androidx.compose.runtime.AliKj1I aliKj1I10 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I10);
                        objSgXstV = aliKj1I10;
                    }
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh3;
                    itX6BnZf4 = itX6BnZf3;
                    z13 = z12;
                    j16 = j15;
                    h2DWl4 = h2DWl3;
                    j17 = j13;
                    j18 = j14;
                    f13 = f12;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i22 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i11 & 4) != 0) {
                            itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                            i17 &= -897;
                        } else {
                            itX6BnZfZPJpxWz = itX6BnZf2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i17 &= -57345;
                        } else {
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if (i15 != 0) {
                            fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                            i17 &= -3670017;
                        } else {
                            jEszJ2B0a = j10;
                        }
                        if ((i11 & 128) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if ((i11 & 256) != 0) {
                            jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                            i17 &= -234881025;
                        }
                        h2DWl3 = h2DWlZDWsfFRp;
                        itX6BnZf3 = itX6BnZfZPJpxWz;
                        f12 = fAXYSYCVY;
                        z12 = z11;
                        j13 = jEszJ2B0a;
                        j14 = jAXYSYCVY;
                        obj = null;
                        j15 = jELbhX59K;
                    } else {
                        if (i22 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i11 & 4) != 0) {
                            itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                            i17 &= -897;
                        } else {
                            itX6BnZfZPJpxWz = itX6BnZf2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i17 &= -57345;
                        } else {
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if (i15 != 0) {
                            fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                            i17 &= -3670017;
                        } else {
                            jEszJ2B0a = j10;
                        }
                        if ((i11 & 128) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if ((i11 & 256) != 0) {
                            jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                            i17 &= -234881025;
                        }
                        h2DWl3 = h2DWlZDWsfFRp;
                        itX6BnZf3 = itX6BnZfZPJpxWz;
                        f12 = fAXYSYCVY;
                        z12 = z11;
                        j13 = jEszJ2B0a;
                        j14 = jAXYSYCVY;
                        obj = null;
                        j15 = jELbhX59K;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        androidx.compose.runtime.AliKj1I aliKj1I11 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I11);
                        objSgXstV = aliKj1I11;
                    }
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh3;
                    itX6BnZf4 = itX6BnZf3;
                    z13 = z12;
                    j16 = j15;
                    h2DWl4 = h2DWl3;
                    j17 = j13;
                    j18 = j14;
                    f13 = f12;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(function3, jqavh4, itX6BnZf4, z13, h2DWl4, f13, j17, j18, j16, function2, i10, i11));
                }
            }
            i12 |= 196608;
            f11 = f10;
            if ((1572864 & i10) == 0) {
                if ((i11 & 64) == 0) {
                    i21 = i12;
                    if (sFMiYaMK94T.bsO5Vo(j10)) {
                    }
                    i17 = i21 | i25;
                } else {
                    i21 = i12;
                }
                i17 = i21 | i25;
            } else {
                i17 = i12;
            }
            if ((i10 & 12582912) != 0) {
                if ((i11 & 128) == 0) {
                    i20 = 4194304;
                } else {
                    i20 = 4194304;
                }
                i17 |= i20;
            }
            if ((100663296 & i10) == 0) {
                jELbhX59K = j12;
                if ((i11 & 256) == 0) {
                    i19 = 33554432;
                } else {
                    i19 = 33554432;
                }
                i17 |= i19;
            } else {
                jELbhX59K = j12;
            }
            if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                if ((i10 & 805306368) == 0) {
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i17 |= i18;
                }
                if ((306783379 & i17) == 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i22 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i11 & 4) != 0) {
                            itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                            i17 &= -897;
                        } else {
                            itX6BnZfZPJpxWz = itX6BnZf2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i17 &= -57345;
                        } else {
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if (i15 != 0) {
                            fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                            i17 &= -3670017;
                        } else {
                            jEszJ2B0a = j10;
                        }
                        if ((i11 & 128) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if ((i11 & 256) != 0) {
                            jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                            i17 &= -234881025;
                        }
                        h2DWl3 = h2DWlZDWsfFRp;
                        itX6BnZf3 = itX6BnZfZPJpxWz;
                        f12 = fAXYSYCVY;
                        z12 = z11;
                        j13 = jEszJ2B0a;
                        j14 = jAXYSYCVY;
                        obj = null;
                        j15 = jELbhX59K;
                    } else {
                        if (i22 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i11 & 4) != 0) {
                            itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                            i17 &= -897;
                        } else {
                            itX6BnZfZPJpxWz = itX6BnZf2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i17 &= -57345;
                        } else {
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if (i15 != 0) {
                            fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                            i17 &= -3670017;
                        } else {
                            jEszJ2B0a = j10;
                        }
                        if ((i11 & 128) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if ((i11 & 256) != 0) {
                            jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                            i17 &= -234881025;
                        }
                        h2DWl3 = h2DWlZDWsfFRp;
                        itX6BnZf3 = itX6BnZfZPJpxWz;
                        f12 = fAXYSYCVY;
                        z12 = z11;
                        j13 = jEszJ2B0a;
                        j14 = jAXYSYCVY;
                        obj = null;
                        j15 = jELbhX59K;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        androidx.compose.runtime.AliKj1I aliKj1I12 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I12);
                        objSgXstV = aliKj1I12;
                    }
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh3;
                    itX6BnZf4 = itX6BnZf3;
                    z13 = z12;
                    j16 = j15;
                    h2DWl4 = h2DWl3;
                    j17 = j13;
                    j18 = j14;
                    f13 = f12;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i22 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i11 & 4) != 0) {
                            itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                            i17 &= -897;
                        } else {
                            itX6BnZfZPJpxWz = itX6BnZf2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i17 &= -57345;
                        } else {
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if (i15 != 0) {
                            fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                            i17 &= -3670017;
                        } else {
                            jEszJ2B0a = j10;
                        }
                        if ((i11 & 128) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if ((i11 & 256) != 0) {
                            jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                            i17 &= -234881025;
                        }
                        h2DWl3 = h2DWlZDWsfFRp;
                        itX6BnZf3 = itX6BnZfZPJpxWz;
                        f12 = fAXYSYCVY;
                        z12 = z11;
                        j13 = jEszJ2B0a;
                        j14 = jAXYSYCVY;
                        obj = null;
                        j15 = jELbhX59K;
                    } else {
                        if (i22 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i11 & 4) != 0) {
                            itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                            i17 &= -897;
                        } else {
                            itX6BnZfZPJpxWz = itX6BnZf2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i17 &= -57345;
                        } else {
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if (i15 != 0) {
                            fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                            i17 &= -3670017;
                        } else {
                            jEszJ2B0a = j10;
                        }
                        if ((i11 & 128) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if ((i11 & 256) != 0) {
                            jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                            i17 &= -234881025;
                        }
                        h2DWl3 = h2DWlZDWsfFRp;
                        itX6BnZf3 = itX6BnZfZPJpxWz;
                        f12 = fAXYSYCVY;
                        z12 = z11;
                        j13 = jEszJ2B0a;
                        j14 = jAXYSYCVY;
                        obj = null;
                        j15 = jELbhX59K;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        androidx.compose.runtime.AliKj1I aliKj1I13 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I13);
                        objSgXstV = aliKj1I13;
                    }
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh3;
                    itX6BnZf4 = itX6BnZf3;
                    z13 = z12;
                    j16 = j15;
                    h2DWl4 = h2DWl3;
                    j17 = j13;
                    j18 = j14;
                    f13 = f12;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(function3, jqavh4, itX6BnZf4, z13, h2DWl4, f13, j17, j18, j16, function2, i10, i11));
                }
            }
            i17 |= 805306368;
            if ((306783379 & i17) == 306783378) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i22 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 4) != 0) {
                        itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                        i17 &= -897;
                    } else {
                        itX6BnZfZPJpxWz = itX6BnZf2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i17 &= -57345;
                    } else {
                        h2DWlZDWsfFRp = h2DWl2;
                    }
                    if (i15 != 0) {
                        fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                    } else {
                        fAXYSYCVY = f11;
                    }
                    if ((i11 & 64) != 0) {
                        jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        i17 &= -3670017;
                    } else {
                        jEszJ2B0a = j10;
                    }
                    if ((i11 & 128) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if ((i11 & 256) != 0) {
                        jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                        i17 &= -234881025;
                    }
                    h2DWl3 = h2DWlZDWsfFRp;
                    itX6BnZf3 = itX6BnZfZPJpxWz;
                    f12 = fAXYSYCVY;
                    z12 = z11;
                    j13 = jEszJ2B0a;
                    j14 = jAXYSYCVY;
                    obj = null;
                    j15 = jELbhX59K;
                } else {
                    if (i22 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 4) != 0) {
                        itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                        i17 &= -897;
                    } else {
                        itX6BnZfZPJpxWz = itX6BnZf2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i17 &= -57345;
                    } else {
                        h2DWlZDWsfFRp = h2DWl2;
                    }
                    if (i15 != 0) {
                        fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                    } else {
                        fAXYSYCVY = f11;
                    }
                    if ((i11 & 64) != 0) {
                        jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        i17 &= -3670017;
                    } else {
                        jEszJ2B0a = j10;
                    }
                    if ((i11 & 128) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if ((i11 & 256) != 0) {
                        jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                        i17 &= -234881025;
                    }
                    h2DWl3 = h2DWlZDWsfFRp;
                    itX6BnZf3 = itX6BnZfZPJpxWz;
                    f12 = fAXYSYCVY;
                    z12 = z11;
                    j13 = jEszJ2B0a;
                    j14 = jAXYSYCVY;
                    obj = null;
                    j15 = jELbhX59K;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    androidx.compose.runtime.AliKj1I aliKj1I14 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                    sFMiYaMK94T.z3luKc(aliKj1I14);
                    objSgXstV = aliKj1I14;
                }
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
                itX6BnZf4 = itX6BnZf3;
                z13 = z12;
                j16 = j15;
                h2DWl4 = h2DWl3;
                j17 = j13;
                j18 = j14;
                f13 = f12;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i22 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 4) != 0) {
                        itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                        i17 &= -897;
                    } else {
                        itX6BnZfZPJpxWz = itX6BnZf2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i17 &= -57345;
                    } else {
                        h2DWlZDWsfFRp = h2DWl2;
                    }
                    if (i15 != 0) {
                        fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                    } else {
                        fAXYSYCVY = f11;
                    }
                    if ((i11 & 64) != 0) {
                        jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        i17 &= -3670017;
                    } else {
                        jEszJ2B0a = j10;
                    }
                    if ((i11 & 128) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if ((i11 & 256) != 0) {
                        jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                        i17 &= -234881025;
                    }
                    h2DWl3 = h2DWlZDWsfFRp;
                    itX6BnZf3 = itX6BnZfZPJpxWz;
                    f12 = fAXYSYCVY;
                    z12 = z11;
                    j13 = jEszJ2B0a;
                    j14 = jAXYSYCVY;
                    obj = null;
                    j15 = jELbhX59K;
                } else {
                    if (i22 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 4) != 0) {
                        itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                        i17 &= -897;
                    } else {
                        itX6BnZfZPJpxWz = itX6BnZf2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i17 &= -57345;
                    } else {
                        h2DWlZDWsfFRp = h2DWl2;
                    }
                    if (i15 != 0) {
                        fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                    } else {
                        fAXYSYCVY = f11;
                    }
                    if ((i11 & 64) != 0) {
                        jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        i17 &= -3670017;
                    } else {
                        jEszJ2B0a = j10;
                    }
                    if ((i11 & 128) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if ((i11 & 256) != 0) {
                        jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                        i17 &= -234881025;
                    }
                    h2DWl3 = h2DWlZDWsfFRp;
                    itX6BnZf3 = itX6BnZfZPJpxWz;
                    f12 = fAXYSYCVY;
                    z12 = z11;
                    j13 = jEszJ2B0a;
                    j14 = jAXYSYCVY;
                    obj = null;
                    j15 = jELbhX59K;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    androidx.compose.runtime.AliKj1I aliKj1I15 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                    sFMiYaMK94T.z3luKc(aliKj1I15);
                    objSgXstV = aliKj1I15;
                }
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
                itX6BnZf4 = itX6BnZf3;
                z13 = z12;
                j16 = j15;
                h2DWl4 = h2DWl3;
                j17 = j13;
                j18 = j14;
                f13 = f12;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(function3, jqavh4, itX6BnZf4, z13, h2DWl4, f13, j17, j18, j16, function2, i10, i11));
            }
        }
        i12 |= 48;
        jqavh2 = jqavh;
        if ((i10 & 384) == 0) {
            if ((i11 & 4) == 0) {
                itX6BnZf2 = itX6BnZf;
                if (sFMiYaMK94T.mTWLV(itX6BnZf2)) {
                }
                i12 |= i23;
            } else {
                itX6BnZf2 = itX6BnZf;
            }
            i12 |= i23;
        } else {
            itX6BnZf2 = itX6BnZf;
        }
        i13 = i11 & 8;
        if (i13 != 0) {
            if ((i10 & 3072) == 0) {
                z11 = z10;
                if (sFMiYaMK94T.rtsRj(z11)) {
                    i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i14;
            }
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    h2DWl2 = h2DWl;
                    if (sFMiYaMK94T.mTWLV(h2DWl2)) {
                    }
                    i12 |= i24;
                } else {
                    h2DWl2 = h2DWl;
                }
                i12 |= i24;
            } else {
                h2DWl2 = h2DWl;
            }
            i15 = i11 & 32;
            if (i15 != 0) {
                if ((196608 & i10) == 0) {
                    f11 = f10;
                    if (sFMiYaMK94T.oyaOvpOs(f11)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i12 |= i16;
                }
                if ((1572864 & i10) == 0) {
                    if ((i11 & 64) == 0) {
                        i21 = i12;
                        if (sFMiYaMK94T.bsO5Vo(j10)) {
                        }
                        i17 = i21 | i25;
                    } else {
                        i21 = i12;
                    }
                    i17 = i21 | i25;
                } else {
                    i17 = i12;
                }
                if ((i10 & 12582912) != 0) {
                    if ((i11 & 128) == 0) {
                        i20 = 4194304;
                    } else {
                        i20 = 4194304;
                    }
                    i17 |= i20;
                }
                if ((100663296 & i10) == 0) {
                    jELbhX59K = j12;
                    if ((i11 & 256) == 0) {
                        i19 = 33554432;
                    } else {
                        i19 = 33554432;
                    }
                    i17 |= i19;
                } else {
                    jELbhX59K = j12;
                }
                if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    if ((i10 & 805306368) == 0) {
                        if (sFMiYaMK94T.aNB31q(function2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i17 |= i18;
                    }
                    if ((306783379 & i17) == 306783378) {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i22 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if ((i11 & 4) != 0) {
                                itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                                i17 &= -897;
                            } else {
                                itX6BnZfZPJpxWz = itX6BnZf2;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if ((i11 & 16) != 0) {
                                h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                                i17 &= -57345;
                            } else {
                                h2DWlZDWsfFRp = h2DWl2;
                            }
                            if (i15 != 0) {
                                fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                            } else {
                                fAXYSYCVY = f11;
                            }
                            if ((i11 & 64) != 0) {
                                jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                                i17 &= -3670017;
                            } else {
                                jEszJ2B0a = j10;
                            }
                            if ((i11 & 128) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                                i17 &= -29360129;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if ((i11 & 256) != 0) {
                                jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                                i17 &= -234881025;
                            }
                            h2DWl3 = h2DWlZDWsfFRp;
                            itX6BnZf3 = itX6BnZfZPJpxWz;
                            f12 = fAXYSYCVY;
                            z12 = z11;
                            j13 = jEszJ2B0a;
                            j14 = jAXYSYCVY;
                            obj = null;
                            j15 = jELbhX59K;
                        } else {
                            if (i22 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if ((i11 & 4) != 0) {
                                itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                                i17 &= -897;
                            } else {
                                itX6BnZfZPJpxWz = itX6BnZf2;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if ((i11 & 16) != 0) {
                                h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                                i17 &= -57345;
                            } else {
                                h2DWlZDWsfFRp = h2DWl2;
                            }
                            if (i15 != 0) {
                                fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                            } else {
                                fAXYSYCVY = f11;
                            }
                            if ((i11 & 64) != 0) {
                                jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                                i17 &= -3670017;
                            } else {
                                jEszJ2B0a = j10;
                            }
                            if ((i11 & 128) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                                i17 &= -29360129;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if ((i11 & 256) != 0) {
                                jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                                i17 &= -234881025;
                            }
                            h2DWl3 = h2DWlZDWsfFRp;
                            itX6BnZf3 = itX6BnZfZPJpxWz;
                            f12 = fAXYSYCVY;
                            z12 = z11;
                            j13 = jEszJ2B0a;
                            j14 = jAXYSYCVY;
                            obj = null;
                            j15 = jELbhX59K;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                        }
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            androidx.compose.runtime.AliKj1I aliKj1I16 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                            sFMiYaMK94T.z3luKc(aliKj1I16);
                            objSgXstV = aliKj1I16;
                        }
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh3;
                        itX6BnZf4 = itX6BnZf3;
                        z13 = z12;
                        j16 = j15;
                        h2DWl4 = h2DWl3;
                        j17 = j13;
                        j18 = j14;
                        f13 = f12;
                    } else {
                        sFMiYaMK94T.fIz14cTt();
                        if ((i10 & 1) != 0) {
                            if (i22 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if ((i11 & 4) != 0) {
                                itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                                i17 &= -897;
                            } else {
                                itX6BnZfZPJpxWz = itX6BnZf2;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if ((i11 & 16) != 0) {
                                h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                                i17 &= -57345;
                            } else {
                                h2DWlZDWsfFRp = h2DWl2;
                            }
                            if (i15 != 0) {
                                fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                            } else {
                                fAXYSYCVY = f11;
                            }
                            if ((i11 & 64) != 0) {
                                jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                                i17 &= -3670017;
                            } else {
                                jEszJ2B0a = j10;
                            }
                            if ((i11 & 128) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                                i17 &= -29360129;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if ((i11 & 256) != 0) {
                                jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                                i17 &= -234881025;
                            }
                            h2DWl3 = h2DWlZDWsfFRp;
                            itX6BnZf3 = itX6BnZfZPJpxWz;
                            f12 = fAXYSYCVY;
                            z12 = z11;
                            j13 = jEszJ2B0a;
                            j14 = jAXYSYCVY;
                            obj = null;
                            j15 = jELbhX59K;
                        } else {
                            if (i22 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if ((i11 & 4) != 0) {
                                itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                                i17 &= -897;
                            } else {
                                itX6BnZfZPJpxWz = itX6BnZf2;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if ((i11 & 16) != 0) {
                                h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                                i17 &= -57345;
                            } else {
                                h2DWlZDWsfFRp = h2DWl2;
                            }
                            if (i15 != 0) {
                                fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                            } else {
                                fAXYSYCVY = f11;
                            }
                            if ((i11 & 64) != 0) {
                                jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                                i17 &= -3670017;
                            } else {
                                jEszJ2B0a = j10;
                            }
                            if ((i11 & 128) != 0) {
                                jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                                i17 &= -29360129;
                            } else {
                                jAXYSYCVY = j11;
                            }
                            if ((i11 & 256) != 0) {
                                jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                                i17 &= -234881025;
                            }
                            h2DWl3 = h2DWlZDWsfFRp;
                            itX6BnZf3 = itX6BnZfZPJpxWz;
                            f12 = fAXYSYCVY;
                            z12 = z11;
                            j13 = jEszJ2B0a;
                            j14 = jAXYSYCVY;
                            obj = null;
                            j15 = jELbhX59K;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                        }
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            androidx.compose.runtime.AliKj1I aliKj1I17 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                            sFMiYaMK94T.z3luKc(aliKj1I17);
                            objSgXstV = aliKj1I17;
                        }
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh3;
                        itX6BnZf4 = itX6BnZf3;
                        z13 = z12;
                        j16 = j15;
                        h2DWl4 = h2DWl3;
                        j17 = j13;
                        j18 = j14;
                        f13 = f12;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(function3, jqavh4, itX6BnZf4, z13, h2DWl4, f13, j17, j18, j16, function2, i10, i11));
                    }
                }
                i17 |= 805306368;
                if ((306783379 & i17) == 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i22 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i11 & 4) != 0) {
                            itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                            i17 &= -897;
                        } else {
                            itX6BnZfZPJpxWz = itX6BnZf2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i17 &= -57345;
                        } else {
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if (i15 != 0) {
                            fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                            i17 &= -3670017;
                        } else {
                            jEszJ2B0a = j10;
                        }
                        if ((i11 & 128) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if ((i11 & 256) != 0) {
                            jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                            i17 &= -234881025;
                        }
                        h2DWl3 = h2DWlZDWsfFRp;
                        itX6BnZf3 = itX6BnZfZPJpxWz;
                        f12 = fAXYSYCVY;
                        z12 = z11;
                        j13 = jEszJ2B0a;
                        j14 = jAXYSYCVY;
                        obj = null;
                        j15 = jELbhX59K;
                    } else {
                        if (i22 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i11 & 4) != 0) {
                            itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                            i17 &= -897;
                        } else {
                            itX6BnZfZPJpxWz = itX6BnZf2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i17 &= -57345;
                        } else {
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if (i15 != 0) {
                            fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                            i17 &= -3670017;
                        } else {
                            jEszJ2B0a = j10;
                        }
                        if ((i11 & 128) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if ((i11 & 256) != 0) {
                            jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                            i17 &= -234881025;
                        }
                        h2DWl3 = h2DWlZDWsfFRp;
                        itX6BnZf3 = itX6BnZfZPJpxWz;
                        f12 = fAXYSYCVY;
                        z12 = z11;
                        j13 = jEszJ2B0a;
                        j14 = jAXYSYCVY;
                        obj = null;
                        j15 = jELbhX59K;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        androidx.compose.runtime.AliKj1I aliKj1I18 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I18);
                        objSgXstV = aliKj1I18;
                    }
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh3;
                    itX6BnZf4 = itX6BnZf3;
                    z13 = z12;
                    j16 = j15;
                    h2DWl4 = h2DWl3;
                    j17 = j13;
                    j18 = j14;
                    f13 = f12;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i22 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i11 & 4) != 0) {
                            itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                            i17 &= -897;
                        } else {
                            itX6BnZfZPJpxWz = itX6BnZf2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i17 &= -57345;
                        } else {
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if (i15 != 0) {
                            fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                            i17 &= -3670017;
                        } else {
                            jEszJ2B0a = j10;
                        }
                        if ((i11 & 128) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if ((i11 & 256) != 0) {
                            jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                            i17 &= -234881025;
                        }
                        h2DWl3 = h2DWlZDWsfFRp;
                        itX6BnZf3 = itX6BnZfZPJpxWz;
                        f12 = fAXYSYCVY;
                        z12 = z11;
                        j13 = jEszJ2B0a;
                        j14 = jAXYSYCVY;
                        obj = null;
                        j15 = jELbhX59K;
                    } else {
                        if (i22 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i11 & 4) != 0) {
                            itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                            i17 &= -897;
                        } else {
                            itX6BnZfZPJpxWz = itX6BnZf2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i17 &= -57345;
                        } else {
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if (i15 != 0) {
                            fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                            i17 &= -3670017;
                        } else {
                            jEszJ2B0a = j10;
                        }
                        if ((i11 & 128) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if ((i11 & 256) != 0) {
                            jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                            i17 &= -234881025;
                        }
                        h2DWl3 = h2DWlZDWsfFRp;
                        itX6BnZf3 = itX6BnZfZPJpxWz;
                        f12 = fAXYSYCVY;
                        z12 = z11;
                        j13 = jEszJ2B0a;
                        j14 = jAXYSYCVY;
                        obj = null;
                        j15 = jELbhX59K;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        androidx.compose.runtime.AliKj1I aliKj1I19 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I19);
                        objSgXstV = aliKj1I19;
                    }
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh3;
                    itX6BnZf4 = itX6BnZf3;
                    z13 = z12;
                    j16 = j15;
                    h2DWl4 = h2DWl3;
                    j17 = j13;
                    j18 = j14;
                    f13 = f12;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(function3, jqavh4, itX6BnZf4, z13, h2DWl4, f13, j17, j18, j16, function2, i10, i11));
                }
            }
            i12 |= 196608;
            f11 = f10;
            if ((1572864 & i10) == 0) {
                if ((i11 & 64) == 0) {
                    i21 = i12;
                    if (sFMiYaMK94T.bsO5Vo(j10)) {
                    }
                    i17 = i21 | i25;
                } else {
                    i21 = i12;
                }
                i17 = i21 | i25;
            } else {
                i17 = i12;
            }
            if ((i10 & 12582912) != 0) {
                if ((i11 & 128) == 0) {
                    i20 = 4194304;
                } else {
                    i20 = 4194304;
                }
                i17 |= i20;
            }
            if ((100663296 & i10) == 0) {
                jELbhX59K = j12;
                if ((i11 & 256) == 0) {
                    i19 = 33554432;
                } else {
                    i19 = 33554432;
                }
                i17 |= i19;
            } else {
                jELbhX59K = j12;
            }
            if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                if ((i10 & 805306368) == 0) {
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i17 |= i18;
                }
                if ((306783379 & i17) == 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i22 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i11 & 4) != 0) {
                            itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                            i17 &= -897;
                        } else {
                            itX6BnZfZPJpxWz = itX6BnZf2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i17 &= -57345;
                        } else {
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if (i15 != 0) {
                            fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                            i17 &= -3670017;
                        } else {
                            jEszJ2B0a = j10;
                        }
                        if ((i11 & 128) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if ((i11 & 256) != 0) {
                            jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                            i17 &= -234881025;
                        }
                        h2DWl3 = h2DWlZDWsfFRp;
                        itX6BnZf3 = itX6BnZfZPJpxWz;
                        f12 = fAXYSYCVY;
                        z12 = z11;
                        j13 = jEszJ2B0a;
                        j14 = jAXYSYCVY;
                        obj = null;
                        j15 = jELbhX59K;
                    } else {
                        if (i22 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i11 & 4) != 0) {
                            itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                            i17 &= -897;
                        } else {
                            itX6BnZfZPJpxWz = itX6BnZf2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i17 &= -57345;
                        } else {
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if (i15 != 0) {
                            fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                            i17 &= -3670017;
                        } else {
                            jEszJ2B0a = j10;
                        }
                        if ((i11 & 128) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if ((i11 & 256) != 0) {
                            jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                            i17 &= -234881025;
                        }
                        h2DWl3 = h2DWlZDWsfFRp;
                        itX6BnZf3 = itX6BnZfZPJpxWz;
                        f12 = fAXYSYCVY;
                        z12 = z11;
                        j13 = jEszJ2B0a;
                        j14 = jAXYSYCVY;
                        obj = null;
                        j15 = jELbhX59K;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        androidx.compose.runtime.AliKj1I aliKj1I110 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I110);
                        objSgXstV = aliKj1I110;
                    }
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh3;
                    itX6BnZf4 = itX6BnZf3;
                    z13 = z12;
                    j16 = j15;
                    h2DWl4 = h2DWl3;
                    j17 = j13;
                    j18 = j14;
                    f13 = f12;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i22 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i11 & 4) != 0) {
                            itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                            i17 &= -897;
                        } else {
                            itX6BnZfZPJpxWz = itX6BnZf2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i17 &= -57345;
                        } else {
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if (i15 != 0) {
                            fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                            i17 &= -3670017;
                        } else {
                            jEszJ2B0a = j10;
                        }
                        if ((i11 & 128) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if ((i11 & 256) != 0) {
                            jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                            i17 &= -234881025;
                        }
                        h2DWl3 = h2DWlZDWsfFRp;
                        itX6BnZf3 = itX6BnZfZPJpxWz;
                        f12 = fAXYSYCVY;
                        z12 = z11;
                        j13 = jEszJ2B0a;
                        j14 = jAXYSYCVY;
                        obj = null;
                        j15 = jELbhX59K;
                    } else {
                        if (i22 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i11 & 4) != 0) {
                            itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                            i17 &= -897;
                        } else {
                            itX6BnZfZPJpxWz = itX6BnZf2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i17 &= -57345;
                        } else {
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if (i15 != 0) {
                            fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                            i17 &= -3670017;
                        } else {
                            jEszJ2B0a = j10;
                        }
                        if ((i11 & 128) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if ((i11 & 256) != 0) {
                            jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                            i17 &= -234881025;
                        }
                        h2DWl3 = h2DWlZDWsfFRp;
                        itX6BnZf3 = itX6BnZfZPJpxWz;
                        f12 = fAXYSYCVY;
                        z12 = z11;
                        j13 = jEszJ2B0a;
                        j14 = jAXYSYCVY;
                        obj = null;
                        j15 = jELbhX59K;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        androidx.compose.runtime.AliKj1I aliKj1I111 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I111);
                        objSgXstV = aliKj1I111;
                    }
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh3;
                    itX6BnZf4 = itX6BnZf3;
                    z13 = z12;
                    j16 = j15;
                    h2DWl4 = h2DWl3;
                    j17 = j13;
                    j18 = j14;
                    f13 = f12;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(function3, jqavh4, itX6BnZf4, z13, h2DWl4, f13, j17, j18, j16, function2, i10, i11));
                }
            }
            i17 |= 805306368;
            if ((306783379 & i17) == 306783378) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i22 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 4) != 0) {
                        itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                        i17 &= -897;
                    } else {
                        itX6BnZfZPJpxWz = itX6BnZf2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i17 &= -57345;
                    } else {
                        h2DWlZDWsfFRp = h2DWl2;
                    }
                    if (i15 != 0) {
                        fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                    } else {
                        fAXYSYCVY = f11;
                    }
                    if ((i11 & 64) != 0) {
                        jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        i17 &= -3670017;
                    } else {
                        jEszJ2B0a = j10;
                    }
                    if ((i11 & 128) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if ((i11 & 256) != 0) {
                        jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                        i17 &= -234881025;
                    }
                    h2DWl3 = h2DWlZDWsfFRp;
                    itX6BnZf3 = itX6BnZfZPJpxWz;
                    f12 = fAXYSYCVY;
                    z12 = z11;
                    j13 = jEszJ2B0a;
                    j14 = jAXYSYCVY;
                    obj = null;
                    j15 = jELbhX59K;
                } else {
                    if (i22 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 4) != 0) {
                        itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                        i17 &= -897;
                    } else {
                        itX6BnZfZPJpxWz = itX6BnZf2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i17 &= -57345;
                    } else {
                        h2DWlZDWsfFRp = h2DWl2;
                    }
                    if (i15 != 0) {
                        fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                    } else {
                        fAXYSYCVY = f11;
                    }
                    if ((i11 & 64) != 0) {
                        jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        i17 &= -3670017;
                    } else {
                        jEszJ2B0a = j10;
                    }
                    if ((i11 & 128) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if ((i11 & 256) != 0) {
                        jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                        i17 &= -234881025;
                    }
                    h2DWl3 = h2DWlZDWsfFRp;
                    itX6BnZf3 = itX6BnZfZPJpxWz;
                    f12 = fAXYSYCVY;
                    z12 = z11;
                    j13 = jEszJ2B0a;
                    j14 = jAXYSYCVY;
                    obj = null;
                    j15 = jELbhX59K;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    androidx.compose.runtime.AliKj1I aliKj1I112 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                    sFMiYaMK94T.z3luKc(aliKj1I112);
                    objSgXstV = aliKj1I112;
                }
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
                itX6BnZf4 = itX6BnZf3;
                z13 = z12;
                j16 = j15;
                h2DWl4 = h2DWl3;
                j17 = j13;
                j18 = j14;
                f13 = f12;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i22 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 4) != 0) {
                        itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                        i17 &= -897;
                    } else {
                        itX6BnZfZPJpxWz = itX6BnZf2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i17 &= -57345;
                    } else {
                        h2DWlZDWsfFRp = h2DWl2;
                    }
                    if (i15 != 0) {
                        fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                    } else {
                        fAXYSYCVY = f11;
                    }
                    if ((i11 & 64) != 0) {
                        jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        i17 &= -3670017;
                    } else {
                        jEszJ2B0a = j10;
                    }
                    if ((i11 & 128) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if ((i11 & 256) != 0) {
                        jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                        i17 &= -234881025;
                    }
                    h2DWl3 = h2DWlZDWsfFRp;
                    itX6BnZf3 = itX6BnZfZPJpxWz;
                    f12 = fAXYSYCVY;
                    z12 = z11;
                    j13 = jEszJ2B0a;
                    j14 = jAXYSYCVY;
                    obj = null;
                    j15 = jELbhX59K;
                } else {
                    if (i22 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 4) != 0) {
                        itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                        i17 &= -897;
                    } else {
                        itX6BnZfZPJpxWz = itX6BnZf2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i17 &= -57345;
                    } else {
                        h2DWlZDWsfFRp = h2DWl2;
                    }
                    if (i15 != 0) {
                        fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                    } else {
                        fAXYSYCVY = f11;
                    }
                    if ((i11 & 64) != 0) {
                        jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        i17 &= -3670017;
                    } else {
                        jEszJ2B0a = j10;
                    }
                    if ((i11 & 128) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if ((i11 & 256) != 0) {
                        jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                        i17 &= -234881025;
                    }
                    h2DWl3 = h2DWlZDWsfFRp;
                    itX6BnZf3 = itX6BnZfZPJpxWz;
                    f12 = fAXYSYCVY;
                    z12 = z11;
                    j13 = jEszJ2B0a;
                    j14 = jAXYSYCVY;
                    obj = null;
                    j15 = jELbhX59K;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    androidx.compose.runtime.AliKj1I aliKj1I113 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                    sFMiYaMK94T.z3luKc(aliKj1I113);
                    objSgXstV = aliKj1I113;
                }
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
                itX6BnZf4 = itX6BnZf3;
                z13 = z12;
                j16 = j15;
                h2DWl4 = h2DWl3;
                j17 = j13;
                j18 = j14;
                f13 = f12;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(function3, jqavh4, itX6BnZf4, z13, h2DWl4, f13, j17, j18, j16, function2, i10, i11));
            }
        }
        i12 |= 3072;
        z11 = z10;
        if ((i10 & 24576) == 0) {
            if ((i11 & 16) == 0) {
                h2DWl2 = h2DWl;
                if (sFMiYaMK94T.mTWLV(h2DWl2)) {
                }
                i12 |= i24;
            } else {
                h2DWl2 = h2DWl;
            }
            i12 |= i24;
        } else {
            h2DWl2 = h2DWl;
        }
        i15 = i11 & 32;
        if (i15 != 0) {
            if ((196608 & i10) == 0) {
                f11 = f10;
                if (sFMiYaMK94T.oyaOvpOs(f11)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i12 |= i16;
            }
            if ((1572864 & i10) == 0) {
                if ((i11 & 64) == 0) {
                    i21 = i12;
                    if (sFMiYaMK94T.bsO5Vo(j10)) {
                    }
                    i17 = i21 | i25;
                } else {
                    i21 = i12;
                }
                i17 = i21 | i25;
            } else {
                i17 = i12;
            }
            if ((i10 & 12582912) != 0) {
                if ((i11 & 128) == 0) {
                    i20 = 4194304;
                } else {
                    i20 = 4194304;
                }
                i17 |= i20;
            }
            if ((100663296 & i10) == 0) {
                jELbhX59K = j12;
                if ((i11 & 256) == 0) {
                    i19 = 33554432;
                } else {
                    i19 = 33554432;
                }
                i17 |= i19;
            } else {
                jELbhX59K = j12;
            }
            if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                if ((i10 & 805306368) == 0) {
                    if (sFMiYaMK94T.aNB31q(function2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i17 |= i18;
                }
                if ((306783379 & i17) == 306783378) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i22 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i11 & 4) != 0) {
                            itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                            i17 &= -897;
                        } else {
                            itX6BnZfZPJpxWz = itX6BnZf2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i17 &= -57345;
                        } else {
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if (i15 != 0) {
                            fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                            i17 &= -3670017;
                        } else {
                            jEszJ2B0a = j10;
                        }
                        if ((i11 & 128) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if ((i11 & 256) != 0) {
                            jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                            i17 &= -234881025;
                        }
                        h2DWl3 = h2DWlZDWsfFRp;
                        itX6BnZf3 = itX6BnZfZPJpxWz;
                        f12 = fAXYSYCVY;
                        z12 = z11;
                        j13 = jEszJ2B0a;
                        j14 = jAXYSYCVY;
                        obj = null;
                        j15 = jELbhX59K;
                    } else {
                        if (i22 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i11 & 4) != 0) {
                            itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                            i17 &= -897;
                        } else {
                            itX6BnZfZPJpxWz = itX6BnZf2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i17 &= -57345;
                        } else {
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if (i15 != 0) {
                            fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                            i17 &= -3670017;
                        } else {
                            jEszJ2B0a = j10;
                        }
                        if ((i11 & 128) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if ((i11 & 256) != 0) {
                            jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                            i17 &= -234881025;
                        }
                        h2DWl3 = h2DWlZDWsfFRp;
                        itX6BnZf3 = itX6BnZfZPJpxWz;
                        f12 = fAXYSYCVY;
                        z12 = z11;
                        j13 = jEszJ2B0a;
                        j14 = jAXYSYCVY;
                        obj = null;
                        j15 = jELbhX59K;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        androidx.compose.runtime.AliKj1I aliKj1I114 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I114);
                        objSgXstV = aliKj1I114;
                    }
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh3;
                    itX6BnZf4 = itX6BnZf3;
                    z13 = z12;
                    j16 = j15;
                    h2DWl4 = h2DWl3;
                    j17 = j13;
                    j18 = j14;
                    f13 = f12;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0) {
                        if (i22 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i11 & 4) != 0) {
                            itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                            i17 &= -897;
                        } else {
                            itX6BnZfZPJpxWz = itX6BnZf2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i17 &= -57345;
                        } else {
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if (i15 != 0) {
                            fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                            i17 &= -3670017;
                        } else {
                            jEszJ2B0a = j10;
                        }
                        if ((i11 & 128) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if ((i11 & 256) != 0) {
                            jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                            i17 &= -234881025;
                        }
                        h2DWl3 = h2DWlZDWsfFRp;
                        itX6BnZf3 = itX6BnZfZPJpxWz;
                        f12 = fAXYSYCVY;
                        z12 = z11;
                        j13 = jEszJ2B0a;
                        j14 = jAXYSYCVY;
                        obj = null;
                        j15 = jELbhX59K;
                    } else {
                        if (i22 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i11 & 4) != 0) {
                            itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                            i17 &= -897;
                        } else {
                            itX6BnZfZPJpxWz = itX6BnZf2;
                        }
                        if (i13 != 0) {
                            z11 = true;
                        }
                        if ((i11 & 16) != 0) {
                            h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                            i17 &= -57345;
                        } else {
                            h2DWlZDWsfFRp = h2DWl2;
                        }
                        if (i15 != 0) {
                            fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                        } else {
                            fAXYSYCVY = f11;
                        }
                        if ((i11 & 64) != 0) {
                            jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                            i17 &= -3670017;
                        } else {
                            jEszJ2B0a = j10;
                        }
                        if ((i11 & 128) != 0) {
                            jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                            i17 &= -29360129;
                        } else {
                            jAXYSYCVY = j11;
                        }
                        if ((i11 & 256) != 0) {
                            jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                            i17 &= -234881025;
                        }
                        h2DWl3 = h2DWlZDWsfFRp;
                        itX6BnZf3 = itX6BnZfZPJpxWz;
                        f12 = fAXYSYCVY;
                        z12 = z11;
                        j13 = jEszJ2B0a;
                        j14 = jAXYSYCVY;
                        obj = null;
                        j15 = jELbhX59K;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        androidx.compose.runtime.AliKj1I aliKj1I115 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I115);
                        objSgXstV = aliKj1I115;
                    }
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh3;
                    itX6BnZf4 = itX6BnZf3;
                    z13 = z12;
                    j16 = j15;
                    h2DWl4 = h2DWl3;
                    j17 = j13;
                    j18 = j14;
                    f13 = f12;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(function3, jqavh4, itX6BnZf4, z13, h2DWl4, f13, j17, j18, j16, function2, i10, i11));
                }
            }
            i17 |= 805306368;
            if ((306783379 & i17) == 306783378) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i22 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 4) != 0) {
                        itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                        i17 &= -897;
                    } else {
                        itX6BnZfZPJpxWz = itX6BnZf2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i17 &= -57345;
                    } else {
                        h2DWlZDWsfFRp = h2DWl2;
                    }
                    if (i15 != 0) {
                        fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                    } else {
                        fAXYSYCVY = f11;
                    }
                    if ((i11 & 64) != 0) {
                        jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        i17 &= -3670017;
                    } else {
                        jEszJ2B0a = j10;
                    }
                    if ((i11 & 128) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if ((i11 & 256) != 0) {
                        jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                        i17 &= -234881025;
                    }
                    h2DWl3 = h2DWlZDWsfFRp;
                    itX6BnZf3 = itX6BnZfZPJpxWz;
                    f12 = fAXYSYCVY;
                    z12 = z11;
                    j13 = jEszJ2B0a;
                    j14 = jAXYSYCVY;
                    obj = null;
                    j15 = jELbhX59K;
                } else {
                    if (i22 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 4) != 0) {
                        itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                        i17 &= -897;
                    } else {
                        itX6BnZfZPJpxWz = itX6BnZf2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i17 &= -57345;
                    } else {
                        h2DWlZDWsfFRp = h2DWl2;
                    }
                    if (i15 != 0) {
                        fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                    } else {
                        fAXYSYCVY = f11;
                    }
                    if ((i11 & 64) != 0) {
                        jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        i17 &= -3670017;
                    } else {
                        jEszJ2B0a = j10;
                    }
                    if ((i11 & 128) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if ((i11 & 256) != 0) {
                        jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                        i17 &= -234881025;
                    }
                    h2DWl3 = h2DWlZDWsfFRp;
                    itX6BnZf3 = itX6BnZfZPJpxWz;
                    f12 = fAXYSYCVY;
                    z12 = z11;
                    j13 = jEszJ2B0a;
                    j14 = jAXYSYCVY;
                    obj = null;
                    j15 = jELbhX59K;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    androidx.compose.runtime.AliKj1I aliKj1I116 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                    sFMiYaMK94T.z3luKc(aliKj1I116);
                    objSgXstV = aliKj1I116;
                }
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
                itX6BnZf4 = itX6BnZf3;
                z13 = z12;
                j16 = j15;
                h2DWl4 = h2DWl3;
                j17 = j13;
                j18 = j14;
                f13 = f12;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i22 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 4) != 0) {
                        itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                        i17 &= -897;
                    } else {
                        itX6BnZfZPJpxWz = itX6BnZf2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i17 &= -57345;
                    } else {
                        h2DWlZDWsfFRp = h2DWl2;
                    }
                    if (i15 != 0) {
                        fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                    } else {
                        fAXYSYCVY = f11;
                    }
                    if ((i11 & 64) != 0) {
                        jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        i17 &= -3670017;
                    } else {
                        jEszJ2B0a = j10;
                    }
                    if ((i11 & 128) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if ((i11 & 256) != 0) {
                        jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                        i17 &= -234881025;
                    }
                    h2DWl3 = h2DWlZDWsfFRp;
                    itX6BnZf3 = itX6BnZfZPJpxWz;
                    f12 = fAXYSYCVY;
                    z12 = z11;
                    j13 = jEszJ2B0a;
                    j14 = jAXYSYCVY;
                    obj = null;
                    j15 = jELbhX59K;
                } else {
                    if (i22 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 4) != 0) {
                        itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                        i17 &= -897;
                    } else {
                        itX6BnZfZPJpxWz = itX6BnZf2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i17 &= -57345;
                    } else {
                        h2DWlZDWsfFRp = h2DWl2;
                    }
                    if (i15 != 0) {
                        fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                    } else {
                        fAXYSYCVY = f11;
                    }
                    if ((i11 & 64) != 0) {
                        jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        i17 &= -3670017;
                    } else {
                        jEszJ2B0a = j10;
                    }
                    if ((i11 & 128) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if ((i11 & 256) != 0) {
                        jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                        i17 &= -234881025;
                    }
                    h2DWl3 = h2DWlZDWsfFRp;
                    itX6BnZf3 = itX6BnZfZPJpxWz;
                    f12 = fAXYSYCVY;
                    z12 = z11;
                    j13 = jEszJ2B0a;
                    j14 = jAXYSYCVY;
                    obj = null;
                    j15 = jELbhX59K;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    androidx.compose.runtime.AliKj1I aliKj1I117 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                    sFMiYaMK94T.z3luKc(aliKj1I117);
                    objSgXstV = aliKj1I117;
                }
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
                itX6BnZf4 = itX6BnZf3;
                z13 = z12;
                j16 = j15;
                h2DWl4 = h2DWl3;
                j17 = j13;
                j18 = j14;
                f13 = f12;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(function3, jqavh4, itX6BnZf4, z13, h2DWl4, f13, j17, j18, j16, function2, i10, i11));
            }
        }
        i12 |= 196608;
        f11 = f10;
        if ((1572864 & i10) == 0) {
            if ((i11 & 64) == 0) {
                i21 = i12;
                if (sFMiYaMK94T.bsO5Vo(j10)) {
                }
                i17 = i21 | i25;
            } else {
                i21 = i12;
            }
            i17 = i21 | i25;
        } else {
            i17 = i12;
        }
        if ((i10 & 12582912) != 0) {
            if ((i11 & 128) == 0) {
                i20 = 4194304;
            } else {
                i20 = 4194304;
            }
            i17 |= i20;
        }
        if ((100663296 & i10) == 0) {
            jELbhX59K = j12;
            if ((i11 & 256) == 0) {
                i19 = 33554432;
            } else {
                i19 = 33554432;
            }
            i17 |= i19;
        } else {
            jELbhX59K = j12;
        }
        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            if ((i10 & 805306368) == 0) {
                if (sFMiYaMK94T.aNB31q(function2)) {
                    i18 = 536870912;
                } else {
                    i18 = 268435456;
                }
                i17 |= i18;
            }
            if ((306783379 & i17) == 306783378) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i22 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 4) != 0) {
                        itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                        i17 &= -897;
                    } else {
                        itX6BnZfZPJpxWz = itX6BnZf2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i17 &= -57345;
                    } else {
                        h2DWlZDWsfFRp = h2DWl2;
                    }
                    if (i15 != 0) {
                        fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                    } else {
                        fAXYSYCVY = f11;
                    }
                    if ((i11 & 64) != 0) {
                        jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        i17 &= -3670017;
                    } else {
                        jEszJ2B0a = j10;
                    }
                    if ((i11 & 128) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if ((i11 & 256) != 0) {
                        jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                        i17 &= -234881025;
                    }
                    h2DWl3 = h2DWlZDWsfFRp;
                    itX6BnZf3 = itX6BnZfZPJpxWz;
                    f12 = fAXYSYCVY;
                    z12 = z11;
                    j13 = jEszJ2B0a;
                    j14 = jAXYSYCVY;
                    obj = null;
                    j15 = jELbhX59K;
                } else {
                    if (i22 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 4) != 0) {
                        itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                        i17 &= -897;
                    } else {
                        itX6BnZfZPJpxWz = itX6BnZf2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i17 &= -57345;
                    } else {
                        h2DWlZDWsfFRp = h2DWl2;
                    }
                    if (i15 != 0) {
                        fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                    } else {
                        fAXYSYCVY = f11;
                    }
                    if ((i11 & 64) != 0) {
                        jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        i17 &= -3670017;
                    } else {
                        jEszJ2B0a = j10;
                    }
                    if ((i11 & 128) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if ((i11 & 256) != 0) {
                        jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                        i17 &= -234881025;
                    }
                    h2DWl3 = h2DWlZDWsfFRp;
                    itX6BnZf3 = itX6BnZfZPJpxWz;
                    f12 = fAXYSYCVY;
                    z12 = z11;
                    j13 = jEszJ2B0a;
                    j14 = jAXYSYCVY;
                    obj = null;
                    j15 = jELbhX59K;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    androidx.compose.runtime.AliKj1I aliKj1I118 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                    sFMiYaMK94T.z3luKc(aliKj1I118);
                    objSgXstV = aliKj1I118;
                }
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
                itX6BnZf4 = itX6BnZf3;
                z13 = z12;
                j16 = j15;
                h2DWl4 = h2DWl3;
                j17 = j13;
                j18 = j14;
                f13 = f12;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i22 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 4) != 0) {
                        itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                        i17 &= -897;
                    } else {
                        itX6BnZfZPJpxWz = itX6BnZf2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i17 &= -57345;
                    } else {
                        h2DWlZDWsfFRp = h2DWl2;
                    }
                    if (i15 != 0) {
                        fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                    } else {
                        fAXYSYCVY = f11;
                    }
                    if ((i11 & 64) != 0) {
                        jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        i17 &= -3670017;
                    } else {
                        jEszJ2B0a = j10;
                    }
                    if ((i11 & 128) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if ((i11 & 256) != 0) {
                        jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                        i17 &= -234881025;
                    }
                    h2DWl3 = h2DWlZDWsfFRp;
                    itX6BnZf3 = itX6BnZfZPJpxWz;
                    f12 = fAXYSYCVY;
                    z12 = z11;
                    j13 = jEszJ2B0a;
                    j14 = jAXYSYCVY;
                    obj = null;
                    j15 = jELbhX59K;
                } else {
                    if (i22 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 4) != 0) {
                        itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                        i17 &= -897;
                    } else {
                        itX6BnZfZPJpxWz = itX6BnZf2;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                        i17 &= -57345;
                    } else {
                        h2DWlZDWsfFRp = h2DWl2;
                    }
                    if (i15 != 0) {
                        fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                    } else {
                        fAXYSYCVY = f11;
                    }
                    if ((i11 & 64) != 0) {
                        jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                        i17 &= -3670017;
                    } else {
                        jEszJ2B0a = j10;
                    }
                    if ((i11 & 128) != 0) {
                        jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jAXYSYCVY = j11;
                    }
                    if ((i11 & 256) != 0) {
                        jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                        i17 &= -234881025;
                    }
                    h2DWl3 = h2DWlZDWsfFRp;
                    itX6BnZf3 = itX6BnZfZPJpxWz;
                    f12 = fAXYSYCVY;
                    z12 = z11;
                    j13 = jEszJ2B0a;
                    j14 = jAXYSYCVY;
                    obj = null;
                    j15 = jELbhX59K;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    androidx.compose.runtime.AliKj1I aliKj1I119 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                    sFMiYaMK94T.z3luKc(aliKj1I119);
                    objSgXstV = aliKj1I119;
                }
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
                itX6BnZf4 = itX6BnZf3;
                z13 = z12;
                j16 = j15;
                h2DWl4 = h2DWl3;
                j17 = j13;
                j18 = j14;
                f13 = f12;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(function3, jqavh4, itX6BnZf4, z13, h2DWl4, f13, j17, j18, j16, function2, i10, i11));
            }
        }
        i17 |= 805306368;
        if ((306783379 & i17) == 306783378) {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i22 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i11 & 4) != 0) {
                    itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                    i17 &= -897;
                } else {
                    itX6BnZfZPJpxWz = itX6BnZf2;
                }
                if (i13 != 0) {
                    z11 = true;
                }
                if ((i11 & 16) != 0) {
                    h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                    i17 &= -57345;
                } else {
                    h2DWlZDWsfFRp = h2DWl2;
                }
                if (i15 != 0) {
                    fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                } else {
                    fAXYSYCVY = f11;
                }
                if ((i11 & 64) != 0) {
                    jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    i17 &= -3670017;
                } else {
                    jEszJ2B0a = j10;
                }
                if ((i11 & 128) != 0) {
                    jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                    i17 &= -29360129;
                } else {
                    jAXYSYCVY = j11;
                }
                if ((i11 & 256) != 0) {
                    jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                    i17 &= -234881025;
                }
                h2DWl3 = h2DWlZDWsfFRp;
                itX6BnZf3 = itX6BnZfZPJpxWz;
                f12 = fAXYSYCVY;
                z12 = z11;
                j13 = jEszJ2B0a;
                j14 = jAXYSYCVY;
                obj = null;
                j15 = jELbhX59K;
            } else {
                if (i22 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i11 & 4) != 0) {
                    itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                    i17 &= -897;
                } else {
                    itX6BnZfZPJpxWz = itX6BnZf2;
                }
                if (i13 != 0) {
                    z11 = true;
                }
                if ((i11 & 16) != 0) {
                    h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                    i17 &= -57345;
                } else {
                    h2DWlZDWsfFRp = h2DWl2;
                }
                if (i15 != 0) {
                    fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                } else {
                    fAXYSYCVY = f11;
                }
                if ((i11 & 64) != 0) {
                    jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    i17 &= -3670017;
                } else {
                    jEszJ2B0a = j10;
                }
                if ((i11 & 128) != 0) {
                    jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                    i17 &= -29360129;
                } else {
                    jAXYSYCVY = j11;
                }
                if ((i11 & 256) != 0) {
                    jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                    i17 &= -234881025;
                }
                h2DWl3 = h2DWlZDWsfFRp;
                itX6BnZf3 = itX6BnZfZPJpxWz;
                f12 = fAXYSYCVY;
                z12 = z11;
                j13 = jEszJ2B0a;
                j14 = jAXYSYCVY;
                obj = null;
                j15 = jELbhX59K;
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
            }
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                androidx.compose.runtime.AliKj1I aliKj1I1110 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                sFMiYaMK94T.z3luKc(aliKj1I1110);
                objSgXstV = aliKj1I1110;
            }
            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
            itX6BnZf4 = itX6BnZf3;
            z13 = z12;
            j16 = j15;
            h2DWl4 = h2DWl3;
            j17 = j13;
            j18 = j14;
            f13 = f12;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i22 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i11 & 4) != 0) {
                    itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                    i17 &= -897;
                } else {
                    itX6BnZfZPJpxWz = itX6BnZf2;
                }
                if (i13 != 0) {
                    z11 = true;
                }
                if ((i11 & 16) != 0) {
                    h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                    i17 &= -57345;
                } else {
                    h2DWlZDWsfFRp = h2DWl2;
                }
                if (i15 != 0) {
                    fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                } else {
                    fAXYSYCVY = f11;
                }
                if ((i11 & 64) != 0) {
                    jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    i17 &= -3670017;
                } else {
                    jEszJ2B0a = j10;
                }
                if ((i11 & 128) != 0) {
                    jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                    i17 &= -29360129;
                } else {
                    jAXYSYCVY = j11;
                }
                if ((i11 & 256) != 0) {
                    jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                    i17 &= -234881025;
                }
                h2DWl3 = h2DWlZDWsfFRp;
                itX6BnZf3 = itX6BnZfZPJpxWz;
                f12 = fAXYSYCVY;
                z12 = z11;
                j13 = jEszJ2B0a;
                j14 = jAXYSYCVY;
                obj = null;
                j15 = jELbhX59K;
            } else {
                if (i22 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i11 & 4) != 0) {
                    itX6BnZfZPJpxWz = zPJpxWz(GMtmhHQ.Closed, null, sFMiYaMK94T, 6, 2);
                    i17 &= -897;
                } else {
                    itX6BnZfZPJpxWz = itX6BnZf2;
                }
                if (i13 != 0) {
                    z11 = true;
                }
                if ((i11 & 16) != 0) {
                    h2DWlZDWsfFRp = PGzD6265.eszJ2B0a.zDWsfFRp(sFMiYaMK94T, 6);
                    i17 &= -57345;
                } else {
                    h2DWlZDWsfFRp = h2DWl2;
                }
                if (i15 != 0) {
                    fAXYSYCVY = PGzD6265.eszJ2B0a.aXYSYCVY();
                } else {
                    fAXYSYCVY = f11;
                }
                if ((i11 & 64) != 0) {
                    jEszJ2B0a = PGzD6265.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                    i17 &= -3670017;
                } else {
                    jEszJ2B0a = j10;
                }
                if ((i11 & 128) != 0) {
                    jAXYSYCVY = Lx1jI.aXYSYCVY(jEszJ2B0a, sFMiYaMK94T, (i17 >> 18) & 14);
                    i17 &= -29360129;
                } else {
                    jAXYSYCVY = j11;
                }
                if ((i11 & 256) != 0) {
                    jELbhX59K = PGzD6265.eszJ2B0a.eLbhX59K(sFMiYaMK94T, 6);
                    i17 &= -234881025;
                }
                h2DWl3 = h2DWlZDWsfFRp;
                itX6BnZf3 = itX6BnZfZPJpxWz;
                f12 = fAXYSYCVY;
                z12 = z11;
                j13 = jEszJ2B0a;
                j14 = jAXYSYCVY;
                obj = null;
                j15 = jELbhX59K;
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1305806945, i17, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:500)");
            }
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                androidx.compose.runtime.AliKj1I aliKj1I1111 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                sFMiYaMK94T.z3luKc(aliKj1I1111);
                objSgXstV = aliKj1I1111;
            }
            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, obj), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(816674999, true, new MY3jR(itX6BnZf3, z12, ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a(), j15, h2DWl3, j13, j14, f12, function2, function3), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
            itX6BnZf4 = itX6BnZf3;
            z13 = z12;
            j16 = j15;
            h2DWl4 = h2DWl3;
            j17 = j13;
            j18 = j14;
            f13 = f12;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(function3, jqavh4, itX6BnZf4, z13, h2DWl4, f13, j17, j18, j16, function2, i10, i11));
        }
    }

    public static final float rjljd6i(float f10, float f11, float f12) {
        float f13 = (f12 - f10) / (f11 - f10);
        if (f13 < 0.0f) {
            f13 = 0.0f;
        }
        if (f13 > 1.0f) {
            return 1.0f;
        }
        return f13;
    }

    public static final ItX6BnZf zPJpxWz(GMtmhHQ gMtmhHQ, Function1 function1, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        if ((i11 & 2) != 0) {
            function1 = W7Cnq5.INSTANCE;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1435874229, i10, -1, "androidx.compose.material.rememberDrawerState (Drawer.kt:429)");
        }
        Object[] objArr = new Object[0];
        androidx.compose.runtime.saveable.JQAVH jqavhEszJ2B0a = ItX6BnZf.eLbhX59K.eszJ2B0a(function1);
        boolean z10 = ((((i10 & 14) ^ 6) > 4 && sFMiYa.mTWLV(gMtmhHQ)) || (i10 & 6) == 4) | ((((i10 & 112) ^ 48) > 32 && sFMiYa.mTWLV(function1)) || (i10 & 48) == 32);
        Object objSgXstV = sFMiYa.sgXstV();
        if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new GU39Hcg(gMtmhHQ, function1);
            sFMiYa.z3luKc(objSgXstV);
        }
        ItX6BnZf itX6BnZf = (ItX6BnZf) androidx.compose.runtime.saveable.AAnYcst.eLbhX59K(objArr, jqavhEszJ2B0a, null, (Function0) objSgXstV, sFMiYa, 0, 4);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return itX6BnZf;
    }
}
