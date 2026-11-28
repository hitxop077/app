package net.one97.paytm.moneytransfer.eas_revamp.components;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class C7hy1o {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function3 {
        public final /* synthetic */ Function0 gmzPK;
        public final /* synthetic */ boolean njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ long zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.runtime.FjjWA4N $clickEnabled$delegate;
            final /* synthetic */ long $throttleDelay;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(long j10, androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$throttleDelay = j10;
                this.$clickEnabled$delegate = fjjWA4N;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$throttleDelay, this.$clickEnabled$delegate, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    long j10 = this.$throttleDelay;
                    this.label = 1;
                    if (kotlinx.coroutines.VX4rr.aXYSYCVY(j10, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                AAnYcst.ivfTYNl(this.$clickEnabled$delegate, true);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AAnYcst(boolean z10, String str, Function0 function0, long j10) {
            this.njNibPNp = z10;
            this.vo5p9AUA = str;
            this.gmzPK = function0;
            this.zYD7SXW6 = j10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void ivfTYNl(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
            fjjWA4N.setValue(Boolean.valueOf(z10));
        }

        public static final Unit osx7Pl0E(Function0 function0, kotlinx.coroutines.QLaNltKD qLaNltKD, androidx.compose.runtime.FjjWA4N fjjWA4N, long j10) {
            if (zDWsfFRp(fjjWA4N)) {
                ivfTYNl(fjjWA4N, false);
                function0.invoke();
                kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new MY3jR(j10, fjjWA4N, null), 3, null);
            }
            return Unit.INSTANCE;
        }

        private static final boolean zDWsfFRp(androidx.compose.runtime.FjjWA4N fjjWA4N) {
            return ((Boolean) fjjWA4N.getValue()).booleanValue();
        }

        public final androidx.compose.ui.JQAVH eLbhX59K(androidx.compose.ui.JQAVH composed, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            sFMiYa.rJCQt16(-1282798474);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1282798474, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.throttledClickable.<anonymous> (ComposeUtils.kt:95)");
            }
            sFMiYa.rJCQt16(1957140998);
            Object objSgXstV = sFMiYa.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                sFMiYa.z3luKc(objSgXstV);
            }
            final androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYa.uYRSwDm();
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                Object aliKj1I = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYa));
                sFMiYa.z3luKc(aliKj1I);
                objSgXstV2 = aliKj1I;
            }
            final kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV2).eszJ2B0a();
            boolean z10 = zDWsfFRp(fjjWA4N) && this.njNibPNp;
            String str = this.vo5p9AUA;
            sFMiYa.rJCQt16(1957146207);
            boolean zMTWLV = sFMiYa.mTWLV(this.gmzPK) | sFMiYa.aNB31q(qLaNltKDEszJ2B0a) | sFMiYa.bsO5Vo(this.zYD7SXW6);
            final Function0 function0 = this.gmzPK;
            final long j10 = this.zYD7SXW6;
            Object objSgXstV3 = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV3 == mY3jR.eszJ2B0a()) {
                Object obj = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.MNBnd
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C7hy1o.AAnYcst.osx7Pl0E(function0, qLaNltKDEszJ2B0a, fjjWA4N, j10);
                    }
                };
                sFMiYa.z3luKc(obj);
                objSgXstV3 = obj;
            }
            sFMiYa.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(composed, z10, str, null, (Function0) objSgXstV3, 4, null);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return jqavhZDWsfFRp;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return eLbhX59K((androidx.compose.ui.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function3 {
        public final /* synthetic */ androidx.compose.ui.graphics.ANa7XE njNibPNp;

        public MY3jR(androidx.compose.ui.graphics.ANa7XE aNa7XE) {
            this.njNibPNp = aNa7XE;
        }

        public final androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH composed, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            sFMiYa.rJCQt16(2105302690);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2105302690, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.shimmerEffect.<anonymous> (ComposeUtils.kt:52)");
            }
            androidx.compose.runtime.QwG7ExJ qwG7ExJEszJ2B0a = androidx.compose.animation.core.O0DWnU.eszJ2B0a(androidx.compose.animation.core.O0DWnU.eLbhX59K("shimmerTransition", sFMiYa, 6, 0), 0.0f, 1000.0f, androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.uYRSwDm(1000, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), androidx.compose.animation.core.VX4rr.Reverse, 0L, 4, null), "shimmerTranslate", sFMiYa, androidx.compose.animation.core.UvR31Td.osx7Pl0E | 25008 | (androidx.compose.animation.core.QChIE25g.zDWsfFRp << 9), 0);
            androidx.compose.ui.graphics.BcXKTU.MY3jR mY3jR = androidx.compose.ui.graphics.BcXKTU.Companion;
            androidx.compose.ui.graphics.ANa7XE aNa7XE = this.njNibPNp;
            sFMiYa.rJCQt16(-745538378);
            long jUYRSwDm = aNa7XE == null ? C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundOffset2Medium, sFMiYa, 0) : aNa7XE.sMxPLer();
            sFMiYa.uYRSwDm();
            androidx.compose.ui.graphics.ANa7XE aNa7XERjljd6i = androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(jUYRSwDm, 1.0f, 0.0f, 0.0f, 0.0f, 14, null));
            androidx.compose.ui.graphics.ANa7XE aNa7XE2 = this.njNibPNp;
            sFMiYa.rJCQt16(-745535050);
            long jUYRSwDm2 = aNa7XE2 == null ? C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundOffset2Medium, sFMiYa, 0) : aNa7XE2.sMxPLer();
            sFMiYa.uYRSwDm();
            androidx.compose.ui.graphics.ANa7XE aNa7XERjljd6i2 = androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(jUYRSwDm2, 0.2f, 0.0f, 0.0f, 0.0f, 14, null));
            androidx.compose.ui.graphics.ANa7XE aNa7XE3 = this.njNibPNp;
            List listListOf = CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{aNa7XERjljd6i, aNa7XERjljd6i2, androidx.compose.ui.graphics.ANa7XE.rjljd6i(androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(aNa7XE3 == null ? C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundOffset2Medium, sFMiYa, 0) : aNa7XE3.sMxPLer(), 1.0f, 0.0f, 0.0f, 0.0f, 14, null))});
            float f10 = 200;
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.N1vNRFSd.aXYSYCVY(composed, androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(mY3jR, listListOf, fu36n3.GU39Hcg.eszJ2B0a(((Number) qwG7ExJEszJ2B0a.getValue()).floatValue() - f10, ((Number) qwG7ExJEszJ2B0a.getValue()).floatValue() - f10), fu36n3.GU39Hcg.eszJ2B0a(((Number) qwG7ExJEszJ2B0a.getValue()).floatValue() + f10, ((Number) qwG7ExJEszJ2B0a.getValue()).floatValue() + f10), 0, 8, null), null, 0.0f, 6, null);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return jqavhAXYSYCVY;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return eszJ2B0a((androidx.compose.ui.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }
    }

    public static final Unit dUI84(float f10, long j10, androidx.compose.ui.graphics.drawscope.XbU7b drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        float fWsnPLH = drawBehind.wsnPLH(f10);
        androidx.compose.ui.graphics.FjpcyPCD fjpcyPCDEszJ2B0a = androidx.compose.ui.graphics.VX4rr.eszJ2B0a();
        fjpcyPCDEszJ2B0a.eszJ2B0a(fWsnPLH, 0.0f);
        fjpcyPCDEszJ2B0a.aXYSYCVY(fu36n3.VVpVRy.rjljd6i(drawBehind.eszJ2B0a()) - fWsnPLH, 0.0f);
        float f11 = 2 * fWsnPLH;
        fjpcyPCDEszJ2B0a.uYRSwDm(new fu36n3.HicDZW(fu36n3.VVpVRy.rjljd6i(drawBehind.eszJ2B0a()) - f11, 0.0f, fu36n3.VVpVRy.rjljd6i(drawBehind.eszJ2B0a()), f11), -90.0f, 90.0f, false);
        fjpcyPCDEszJ2B0a.aXYSYCVY(fu36n3.VVpVRy.rjljd6i(drawBehind.eszJ2B0a()), fu36n3.VVpVRy.dUI84(drawBehind.eszJ2B0a()) - fWsnPLH);
        fjpcyPCDEszJ2B0a.aXYSYCVY(fu36n3.VVpVRy.rjljd6i(drawBehind.eszJ2B0a()), fu36n3.VVpVRy.dUI84(drawBehind.eszJ2B0a()));
        fjpcyPCDEszJ2B0a.aXYSYCVY(fWsnPLH, fu36n3.VVpVRy.dUI84(drawBehind.eszJ2B0a()));
        fjpcyPCDEszJ2B0a.uYRSwDm(new fu36n3.HicDZW(0.0f, fu36n3.VVpVRy.dUI84(drawBehind.eszJ2B0a()) - f11, f11, fu36n3.VVpVRy.dUI84(drawBehind.eszJ2B0a())), 90.0f, 90.0f, false);
        fjpcyPCDEszJ2B0a.aXYSYCVY(0.0f, fWsnPLH);
        fjpcyPCDEszJ2B0a.uYRSwDm(new fu36n3.HicDZW(0.0f, 0.0f, f11, f11), 180.0f, 90.0f, false);
        fjpcyPCDEszJ2B0a.close();
        androidx.compose.ui.graphics.drawscope.XbU7b.kOOHmYh(drawBehind, fjpcyPCDEszJ2B0a, j10, 0.0f, null, null, 0, 60, null);
        return Unit.INSTANCE;
    }

    public static final ComposeList ivfTYNl(Object... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return ComposeList.INSTANCE.eszJ2B0a(ArraysKt.toList(elements));
    }

    public static final androidx.compose.ui.JQAVH jAM6dcNA(androidx.compose.ui.JQAVH jqavh, boolean z10, String onClickLabel, long j10, Function0 onClick) {
        Intrinsics.checkNotNullParameter(jqavh, "<this>");
        Intrinsics.checkNotNullParameter(onClickLabel, "onClickLabel");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        return androidx.compose.ui.GU39Hcg.eLbhX59K(jqavh, null, new AAnYcst(z10, onClickLabel, onClick, j10), 1, null);
    }

    public static final androidx.compose.ui.JQAVH mTWLV(androidx.compose.ui.JQAVH shimmerEffect, androidx.compose.ui.graphics.ANa7XE aNa7XE) {
        Intrinsics.checkNotNullParameter(shimmerEffect, "$this$shimmerEffect");
        return androidx.compose.ui.GU39Hcg.eLbhX59K(shimmerEffect, null, new MY3jR(aNa7XE), 1, null);
    }

    public static final Unit oZ7qYn(float f10, float[] fArr, float f11, long j10, androidx.compose.ui.graphics.drawscope.XbU7b drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        float fWsnPLH = drawBehind.wsnPLH(f10);
        androidx.compose.ui.graphics.C0PPI c0ppiAXYSYCVY = fArr != null ? androidx.compose.ui.graphics.C0PPI.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.C0PPI.eszJ2B0a, fArr, 0.0f, 2, null) : null;
        float fWsnPLH2 = drawBehind.wsnPLH(f11);
        androidx.compose.ui.graphics.FjpcyPCD fjpcyPCDEszJ2B0a = androidx.compose.ui.graphics.VX4rr.eszJ2B0a();
        fjpcyPCDEszJ2B0a.eszJ2B0a(fWsnPLH2, 0.0f);
        fjpcyPCDEszJ2B0a.aXYSYCVY(fu36n3.VVpVRy.rjljd6i(drawBehind.eszJ2B0a()) - fWsnPLH2, 0.0f);
        float f12 = 2 * fWsnPLH2;
        fjpcyPCDEszJ2B0a.uYRSwDm(new fu36n3.HicDZW(fu36n3.VVpVRy.rjljd6i(drawBehind.eszJ2B0a()) - f12, 0.0f, fu36n3.VVpVRy.rjljd6i(drawBehind.eszJ2B0a()), f12), -90.0f, 90.0f, false);
        fjpcyPCDEszJ2B0a.aXYSYCVY(fu36n3.VVpVRy.rjljd6i(drawBehind.eszJ2B0a()), fu36n3.VVpVRy.dUI84(drawBehind.eszJ2B0a()) - fWsnPLH2);
        fjpcyPCDEszJ2B0a.aXYSYCVY(fu36n3.VVpVRy.rjljd6i(drawBehind.eszJ2B0a()), fu36n3.VVpVRy.dUI84(drawBehind.eszJ2B0a()));
        fjpcyPCDEszJ2B0a.aXYSYCVY(fWsnPLH2, fu36n3.VVpVRy.dUI84(drawBehind.eszJ2B0a()));
        fjpcyPCDEszJ2B0a.uYRSwDm(new fu36n3.HicDZW(0.0f, fu36n3.VVpVRy.dUI84(drawBehind.eszJ2B0a()) - f12, f12, fu36n3.VVpVRy.dUI84(drawBehind.eszJ2B0a())), 90.0f, 90.0f, false);
        fjpcyPCDEszJ2B0a.aXYSYCVY(0.0f, fWsnPLH2);
        fjpcyPCDEszJ2B0a.uYRSwDm(new fu36n3.HicDZW(0.0f, 0.0f, f12, f12), 180.0f, 90.0f, false);
        fjpcyPCDEszJ2B0a.close();
        androidx.compose.ui.graphics.drawscope.XbU7b.kOOHmYh(drawBehind, fjpcyPCDEszJ2B0a, j10, 0.0f, new androidx.compose.ui.graphics.drawscope.Lx1jI(fWsnPLH, 0.0f, 0, 0, c0ppiAXYSYCVY, 14, null), null, 0, 52, null);
        return Unit.INSTANCE;
    }

    public static final androidx.compose.ui.JQAVH osx7Pl0E(androidx.compose.ui.JQAVH drawDashedChatBubbleBorder, final long j10, final long j11, final float f10, final float[] fArr, final float f11) {
        Intrinsics.checkNotNullParameter(drawDashedChatBubbleBorder, "$this$drawDashedChatBubbleBorder");
        return androidx.compose.ui.draw.Lx1jI.aXYSYCVY(androidx.compose.ui.draw.Lx1jI.aXYSYCVY(drawDashedChatBubbleBorder, new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.GJpNs6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C7hy1o.dUI84(f11, j11, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
            }
        }), new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.EfnyevO
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C7hy1o.oZ7qYn(f10, fArr, f11, j10, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
            }
        });
    }

    public static final ComposeList oyaOvpOs(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return ComposeList.INSTANCE.eszJ2B0a(list);
    }

    public static final Unit q1ORKN(androidx.compose.ui.layout.CuakH3s9 cuakH3s9, androidx.compose.ui.layout.QLaNltKD qLaNltKD, float f10, float f11, androidx.compose.ui.layout.CuakH3s9.MY3jR layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        androidx.compose.ui.layout.CuakH3s9.MY3jR.uTIfLNK0(layout, cuakH3s9, qLaNltKD.e0iijGfH(f10), qLaNltKD.e0iijGfH(f11), 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    public static final androidx.compose.ui.layout.O0DWnU qLLw0g(final float f10, final float f11, final androidx.compose.ui.layout.QLaNltKD layout, androidx.compose.ui.layout.QChIE25g measurable, fxz8mb.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        final androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO0 = measurable.pIeOLUO0(aAnYcst.jAM6dcNA());
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(layout, cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1(), null, new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.HTDmd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C7hy1o.q1ORKN(cuakH3s9PIeOLUO0, layout, f10, f11, (androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
            }
        }, 4, null);
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH rJCQt16(androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.graphics.ANa7XE aNa7XE, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aNa7XE = null;
        }
        return mTWLV(jqavh, aNa7XE);
    }

    public static final androidx.compose.ui.JQAVH rjljd6i(androidx.compose.ui.JQAVH drawOutsideParent, final float f10, final float f11) {
        Intrinsics.checkNotNullParameter(drawOutsideParent, "$this$drawOutsideParent");
        return androidx.compose.ui.layout.GMtmhHQ.eszJ2B0a(drawOutsideParent, new Function3() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.FOuNY
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C7hy1o.qLLw0g(f10, f11, (androidx.compose.ui.layout.QLaNltKD) obj, (androidx.compose.ui.layout.QChIE25g) obj2, (fxz8mb.AAnYcst) obj3);
            }
        });
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH rtsRj(androidx.compose.ui.JQAVH jqavh, boolean z10, String str, long j10, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            str = "";
        }
        if ((i10 & 4) != 0) {
            j10 = 800;
        }
        return jAM6dcNA(jqavh, z10, str, j10, function0);
    }

    public static final int uTIfLNK0(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        sFMiYa.rJCQt16(1851562734);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1851562734, i11, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.getColor (ComposeUtils.kt:79)");
        }
        int iJG8vLKI = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.jG8vLKI((Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), i10);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return iJG8vLKI;
    }

    public static final long uYRSwDm(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        sFMiYa.rJCQt16(-1975266329);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1975266329, i11, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.getColorResourceFromId (ComposeUtils.kt:84)");
        }
        long jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(uTIfLNK0(i10, sFMiYa, i11 & 14), sFMiYa, 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return jEszJ2B0a;
    }

    public static final void yxejkub(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH zPJpxWz(androidx.compose.ui.JQAVH jqavh, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = fxz8mb.GU39Hcg.qLLw0g(0);
        }
        if ((i10 & 2) != 0) {
            f11 = fxz8mb.GU39Hcg.qLLw0g(0);
        }
        return rjljd6i(jqavh, f10, f11);
    }
}
