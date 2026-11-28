package androidx.compose.material.ripple;

import androidx.compose.foundation.QLaNltKD;
import androidx.compose.foundation.YcaGN;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.ui.graphics.ANa7XE;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XbU7b implements QLaNltKD {
    public final float aXYSYCVY;
    public final QwG7ExJ eLbhX59K;
    public final boolean eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ VVpVRy $instance;
        final /* synthetic */ androidx.compose.foundation.interaction.Lx1jI $interactionSource;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.material.ripple.XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0460MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ VVpVRy njNibPNp;
            public final /* synthetic */ kotlinx.coroutines.QLaNltKD vo5p9AUA;

            public C0460MY3jR(VVpVRy vVpVRy, kotlinx.coroutines.QLaNltKD qLaNltKD) {
                this.njNibPNp = vVpVRy;
                this.vo5p9AUA = qLaNltKD;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.compose.foundation.interaction.JQAVH jqavh, Continuation continuation) {
                if (jqavh instanceof androidx.compose.foundation.interaction.U080F.AAnYcst) {
                    this.njNibPNp.aXYSYCVY((androidx.compose.foundation.interaction.U080F.AAnYcst) jqavh, this.vo5p9AUA);
                } else if (jqavh instanceof androidx.compose.foundation.interaction.U080F.RFQ3AA8) {
                    this.njNibPNp.zDWsfFRp(((androidx.compose.foundation.interaction.U080F.RFQ3AA8) jqavh).eszJ2B0a());
                } else if (jqavh instanceof androidx.compose.foundation.interaction.U080F.MY3jR) {
                    this.njNibPNp.zDWsfFRp(((androidx.compose.foundation.interaction.U080F.MY3jR) jqavh).eszJ2B0a());
                } else {
                    this.njNibPNp.ivfTYNl(jqavh, this.vo5p9AUA);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.foundation.interaction.Lx1jI lx1jI, VVpVRy vVpVRy, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$interactionSource = lx1jI;
            this.$instance = vVpVRy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$interactionSource, this.$instance, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                kotlinx.coroutines.flow.HicDZW hicDZWELbhX59K = this.$interactionSource.eLbhX59K();
                C0460MY3jR c0460MY3jR = new C0460MY3jR(this.$instance, qLaNltKD);
                this.label = 1;
                if (hicDZWELbhX59K.collect(c0460MY3jR, this) == coroutine_suspended) {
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

    public /* synthetic */ XbU7b(boolean z10, float f10, QwG7ExJ qwG7ExJ, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, f10, qwG7ExJ);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return this.eszJ2B0a == xbU7b.eszJ2B0a && fxz8mb.GU39Hcg.uTIfLNK0(this.aXYSYCVY, xbU7b.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, xbU7b.eLbhX59K);
    }

    public abstract VVpVRy eszJ2B0a(androidx.compose.foundation.interaction.Lx1jI lx1jI, boolean z10, float f10, QwG7ExJ qwG7ExJ, QwG7ExJ qwG7ExJ2, androidx.compose.runtime.SFMiYa sFMiYa, int i10);

    public int hashCode() {
        return (((Boolean.hashCode(this.eszJ2B0a) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode();
    }

    @Override // androidx.compose.foundation.QLaNltKD
    public final YcaGN rememberUpdatedInstance(androidx.compose.foundation.interaction.Lx1jI lx1jI, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        long jEszJ2B0a;
        sFMiYa.rJCQt16(988743187);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(988743187, i10, -1, "androidx.compose.material.ripple.Ripple.rememberUpdatedInstance (Ripple.kt:196)");
        }
        VI3TfJlk vI3TfJlk = (VI3TfJlk) sFMiYa.gA0EO(Gyx10a.zDWsfFRp());
        if (((ANa7XE) this.eLbhX59K.getValue()).sMxPLer() != 16) {
            sFMiYa.rJCQt16(-303571590);
            sFMiYa.uYRSwDm();
            jEszJ2B0a = ((ANa7XE) this.eLbhX59K.getValue()).sMxPLer();
        } else {
            sFMiYa.rJCQt16(-303521246);
            jEszJ2B0a = vI3TfJlk.eszJ2B0a(sFMiYa, 0);
            sFMiYa.uYRSwDm();
        }
        QwG7ExJ qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(ANa7XE.rjljd6i(jEszJ2B0a), sFMiYa, 0);
        QwG7ExJ qwG7ExJJAM6dcNA2 = SvaBAkIt.jAM6dcNA(vI3TfJlk.aXYSYCVY(sFMiYa, 0), sFMiYa, 0);
        int i11 = i10 & 14;
        VVpVRy vVpVRyEszJ2B0a = eszJ2B0a(lx1jI, this.eszJ2B0a, this.aXYSYCVY, qwG7ExJJAM6dcNA, qwG7ExJJAM6dcNA2, sFMiYa, i11 | ((i10 << 12) & 458752));
        boolean zANB31q = sFMiYa.aNB31q(vVpVRyEszJ2B0a) | (((i11 ^ 6) > 4 && sFMiYa.mTWLV(lx1jI)) || (i10 & 6) == 4);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new MY3jR(lx1jI, vVpVRyEszJ2B0a, null);
            sFMiYa.z3luKc(objSgXstV);
        }
        CWlPQz9u.osx7Pl0E(vVpVRyEszJ2B0a, lx1jI, (Function2) objSgXstV, sFMiYa, (i10 << 3) & 112);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return vVpVRyEszJ2B0a;
    }

    public XbU7b(boolean z10, float f10, QwG7ExJ qwG7ExJ) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = f10;
        this.eLbhX59K = qwG7ExJ;
    }
}
