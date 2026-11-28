package androidx.compose.foundation.text;

import androidx.compose.ui.graphics.BB13E1gA;
import androidx.compose.ui.platform.JyjRhy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class O0DWnU {
    public static final androidx.compose.animation.core.HicDZW eszJ2B0a = androidx.compose.animation.core.JQAVH.ivfTYNl(androidx.compose.animation.core.JQAVH.osx7Pl0E(AAnYcst.INSTANCE), null, 0, 6, null);
    public static final float aXYSYCVY = fxz8mb.GU39Hcg.qLLw0g(2);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.animation.core.CWlPQz9u.AAnYcst) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.animation.core.CWlPQz9u.AAnYcst aAnYcst) {
            aAnYcst.zDWsfFRp(1000);
            Float fValueOf = Float.valueOf(1.0f);
            aAnYcst.osx7Pl0E(fValueOf, 0);
            aAnYcst.osx7Pl0E(fValueOf, 499);
            Float fValueOf2 = Float.valueOf(0.0f);
            aAnYcst.osx7Pl0E(fValueOf2, 500);
            aAnYcst.osx7Pl0E(fValueOf2, 999);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function3 {
        final /* synthetic */ androidx.compose.ui.graphics.BcXKTU $cursorBrush;
        final /* synthetic */ androidx.compose.ui.text.input.AfGFIA $offsetMapping;
        final /* synthetic */ PGzD6265 $state;
        final /* synthetic */ androidx.compose.ui.text.input.CWlPQz9u $value;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function1 {
            final /* synthetic */ androidx.compose.foundation.text.input.internal.U080F $cursorAnimation;
            final /* synthetic */ androidx.compose.ui.graphics.BcXKTU $cursorBrush;
            final /* synthetic */ androidx.compose.ui.text.input.AfGFIA $offsetMapping;
            final /* synthetic */ PGzD6265 $state;
            final /* synthetic */ androidx.compose.ui.text.input.CWlPQz9u $value;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(androidx.compose.foundation.text.input.internal.U080F u080f, androidx.compose.ui.text.input.AfGFIA afGFIA, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, PGzD6265 pGzD6265, androidx.compose.ui.graphics.BcXKTU bcXKTU) {
                super(1);
                this.$cursorAnimation = u080f;
                this.$offsetMapping = afGFIA;
                this.$value = cWlPQz9u;
                this.$state = pGzD6265;
                this.$cursorBrush = bcXKTU;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.graphics.drawscope.RFQ3AA8) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
                fu36n3.HicDZW hicDZW;
                androidx.compose.ui.text.QLaNltKD qLaNltKDOsx7Pl0E;
                rfq3aa8.rD35B();
                float fELbhX59K = this.$cursorAnimation.eLbhX59K();
                if (fELbhX59K == 0.0f) {
                    return;
                }
                int iAXYSYCVY = this.$offsetMapping.aXYSYCVY(androidx.compose.ui.text.Kuh1mAB7.uYRSwDm(this.$value.dUI84()));
                B7egvu b7egvuZPJpxWz = this.$state.zPJpxWz();
                if (b7egvuZPJpxWz == null || (qLaNltKDOsx7Pl0E = b7egvuZPJpxWz.osx7Pl0E()) == null || (hicDZW = qLaNltKDOsx7Pl0E.ivfTYNl(iAXYSYCVY)) == null) {
                    hicDZW = new fu36n3.HicDZW(0.0f, 0.0f, 0.0f, 0.0f);
                }
                float fWsnPLH = rfq3aa8.wsnPLH(O0DWnU.aXYSYCVY());
                float f10 = fWsnPLH / 2;
                float fCoerceAtLeast = RangesKt.coerceAtLeast(RangesKt.coerceAtMost(hicDZW.rjljd6i() + f10, fu36n3.VVpVRy.rjljd6i(rfq3aa8.eszJ2B0a()) - f10), f10);
                androidx.compose.ui.graphics.drawscope.XbU7b.mO2eijT(rfq3aa8, this.$cursorBrush, fu36n3.GU39Hcg.eszJ2B0a(fCoerceAtLeast, hicDZW.q1ORKN()), fu36n3.GU39Hcg.eszJ2B0a(fCoerceAtLeast, hicDZW.ivfTYNl()), fWsnPLH, 0, null, fELbhX59K, null, 0, 432, null);
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text.O0DWnU$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0398MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.foundation.text.input.internal.U080F $cursorAnimation;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0398MY3jR(androidx.compose.foundation.text.input.internal.U080F u080f, Continuation<? super C0398MY3jR> continuation) {
                super(2, continuation);
                this.$cursorAnimation = u080f;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0398MY3jR(this.$cursorAnimation, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.compose.foundation.text.input.internal.U080F u080f = this.$cursorAnimation;
                    this.label = 1;
                    if (u080f.ivfTYNl(this) == coroutine_suspended) {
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
                return ((C0398MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.ui.graphics.BcXKTU bcXKTU, PGzD6265 pGzD6265, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, androidx.compose.ui.text.input.AfGFIA afGFIA) {
            super(3);
            this.$cursorBrush = bcXKTU;
            this.$state = pGzD6265;
            this.$value = cWlPQz9u;
            this.$offsetMapping = afGFIA;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((androidx.compose.ui.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final androidx.compose.ui.JQAVH invoke(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            androidx.compose.ui.JQAVH jqavhZDWsfFRp;
            sFMiYa.rJCQt16(-84507373);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-84507373, i10, -1, "androidx.compose.foundation.text.cursor.<anonymous> (TextFieldCursor.kt:45)");
            }
            Object objSgXstV = sFMiYa.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new androidx.compose.foundation.text.input.internal.U080F();
                sFMiYa.z3luKc(objSgXstV);
            }
            androidx.compose.foundation.text.input.internal.U080F u080f = (androidx.compose.foundation.text.input.internal.U080F) objSgXstV;
            androidx.compose.ui.graphics.BcXKTU bcXKTU = this.$cursorBrush;
            boolean z10 = ((bcXKTU instanceof BB13E1gA) && ((BB13E1gA) bcXKTU).eszJ2B0a() == 16) ? false : true;
            if (((JyjRhy) sFMiYa.gA0EO(androidx.compose.ui.platform.CuakH3s9.oyaOvpOs())).eszJ2B0a() && this.$state.ivfTYNl() && androidx.compose.ui.text.Kuh1mAB7.oZ7qYn(this.$value.dUI84()) && z10) {
                sFMiYa.rJCQt16(808320157);
                androidx.compose.ui.text.LNd998w lNd998wIvfTYNl = this.$value.ivfTYNl();
                androidx.compose.ui.text.Kuh1mAB7 kuh1mAB7AXYSYCVY = androidx.compose.ui.text.Kuh1mAB7.aXYSYCVY(this.$value.dUI84());
                boolean zANB31q = sFMiYa.aNB31q(u080f);
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new C0398MY3jR(u080f, null);
                    sFMiYa.z3luKc(objSgXstV2);
                }
                androidx.compose.runtime.CWlPQz9u.osx7Pl0E(lNd998wIvfTYNl, kuh1mAB7AXYSYCVY, (Function2) objSgXstV2, sFMiYa, 0);
                boolean zANB31q2 = sFMiYa.aNB31q(u080f) | sFMiYa.aNB31q(this.$offsetMapping) | sFMiYa.mTWLV(this.$value) | sFMiYa.aNB31q(this.$state) | sFMiYa.mTWLV(this.$cursorBrush);
                androidx.compose.ui.text.input.AfGFIA afGFIA = this.$offsetMapping;
                androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u = this.$value;
                PGzD6265 pGzD6265 = this.$state;
                androidx.compose.ui.graphics.BcXKTU bcXKTU2 = this.$cursorBrush;
                Object objSgXstV3 = sFMiYa.sgXstV();
                if (zANB31q2 || objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new AAnYcst(u080f, afGFIA, cWlPQz9u, pGzD6265, bcXKTU2);
                    sFMiYa.z3luKc(objSgXstV3);
                }
                jqavhZDWsfFRp = androidx.compose.ui.draw.Lx1jI.zDWsfFRp(jqavh, (Function1) objSgXstV3);
                sFMiYa.uYRSwDm();
            } else {
                sFMiYa.rJCQt16(809534830);
                sFMiYa.uYRSwDm();
                jqavhZDWsfFRp = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return jqavhZDWsfFRp;
        }
    }

    public static final float aXYSYCVY() {
        return aXYSYCVY;
    }

    public static final androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, PGzD6265 pGzD6265, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, androidx.compose.ui.text.input.AfGFIA afGFIA, androidx.compose.ui.graphics.BcXKTU bcXKTU, boolean z10) {
        return z10 ? androidx.compose.ui.GU39Hcg.eLbhX59K(jqavh, null, new MY3jR(bcXKTU, pGzD6265, cWlPQz9u, afGFIA), 1, null) : jqavh;
    }
}
