package androidx.compose.material.ripple;

import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.LzHtV;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class O5Z56VT6 {
    public final Function0 aXYSYCVY;
    public final boolean eszJ2B0a;
    public androidx.compose.foundation.interaction.JQAVH ivfTYNl;
    public final androidx.compose.animation.core.MY3jR eLbhX59K = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
    public final List zDWsfFRp = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.animation.core.HicDZW $outgoingAnimationSpec;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(androidx.compose.animation.core.HicDZW hicDZW, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$outgoingAnimationSpec = hicDZW;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return O5Z56VT6.this.new AAnYcst(this.$outgoingAnimationSpec, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.animation.core.MY3jR mY3jR = O5Z56VT6.this.eLbhX59K;
                Float fBoxFloat = Boxing.boxFloat(0.0f);
                androidx.compose.animation.core.HicDZW hicDZW = this.$outgoingAnimationSpec;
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.animation.core.HicDZW $incomingAnimationSpec;
        final /* synthetic */ float $targetAlpha;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(float f10, androidx.compose.animation.core.HicDZW hicDZW, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$targetAlpha = f10;
            this.$incomingAnimationSpec = hicDZW;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return O5Z56VT6.this.new MY3jR(this.$targetAlpha, this.$incomingAnimationSpec, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.animation.core.MY3jR mY3jR = O5Z56VT6.this.eLbhX59K;
                Float fBoxFloat = Boxing.boxFloat(this.$targetAlpha);
                androidx.compose.animation.core.HicDZW hicDZW = this.$incomingAnimationSpec;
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public O5Z56VT6(boolean z10, Function0 function0) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = function0;
    }

    public final void aXYSYCVY(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b, float f10, long j10) {
        long j11;
        float fFloatValue = ((Number) this.eLbhX59K.uYRSwDm()).floatValue();
        if (fFloatValue <= 0.0f) {
            return;
        }
        long jUTIfLNK0 = ANa7XE.uTIfLNK0(j10, fFloatValue, 0.0f, 0.0f, 0.0f, 14, null);
        if (!this.eszJ2B0a) {
            androidx.compose.ui.graphics.drawscope.XbU7b.oZuW0(xbU7b, jUTIfLNK0, f10, 0L, 0.0f, null, null, 0, 124, null);
            return;
        }
        float fRjljd6i = fu36n3.VVpVRy.rjljd6i(xbU7b.eszJ2B0a());
        float fDUI84 = fu36n3.VVpVRy.dUI84(xbU7b.eszJ2B0a());
        int iAXYSYCVY = LzHtV.eszJ2B0a.aXYSYCVY();
        androidx.compose.ui.graphics.drawscope.LNd998w lNd998wOG3PNj = xbU7b.oG3PNj();
        long jEszJ2B0a = lNd998wOG3PNj.eszJ2B0a();
        lNd998wOG3PNj.zDWsfFRp().c1pvtY();
        try {
            lNd998wOG3PNj.dUI84().aXYSYCVY(0.0f, 0.0f, fRjljd6i, fDUI84, iAXYSYCVY);
            j11 = jEszJ2B0a;
            try {
                androidx.compose.ui.graphics.drawscope.XbU7b.oZuW0(xbU7b, jUTIfLNK0, f10, 0L, 0.0f, null, null, 0, 124, null);
                lNd998wOG3PNj.zDWsfFRp().rJCQt16();
                lNd998wOG3PNj.ivfTYNl(j11);
            } catch (Throwable th2) {
                th = th2;
                lNd998wOG3PNj.zDWsfFRp().rJCQt16();
                lNd998wOG3PNj.ivfTYNl(j11);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            j11 = jEszJ2B0a;
        }
    }

    public final void eLbhX59K(androidx.compose.foundation.interaction.JQAVH jqavh, QLaNltKD qLaNltKD) {
        float fEszJ2B0a;
        boolean z10 = jqavh instanceof androidx.compose.foundation.interaction.GU39Hcg;
        if (z10) {
            this.zDWsfFRp.add(jqavh);
        } else if (jqavh instanceof androidx.compose.foundation.interaction.HicDZW) {
            this.zDWsfFRp.remove(((androidx.compose.foundation.interaction.HicDZW) jqavh).eszJ2B0a());
        } else if (jqavh instanceof androidx.compose.foundation.interaction.N1vNRFSd) {
            this.zDWsfFRp.add(jqavh);
        } else if (jqavh instanceof androidx.compose.foundation.interaction.XbU7b) {
            this.zDWsfFRp.remove(((androidx.compose.foundation.interaction.XbU7b) jqavh).eszJ2B0a());
        } else if (jqavh instanceof androidx.compose.foundation.interaction.AAnYcst) {
            this.zDWsfFRp.add(jqavh);
        } else if (jqavh instanceof androidx.compose.foundation.interaction.RFQ3AA8) {
            this.zDWsfFRp.remove(((androidx.compose.foundation.interaction.RFQ3AA8) jqavh).eszJ2B0a());
        } else if (!(jqavh instanceof androidx.compose.foundation.interaction.MY3jR)) {
            return;
        } else {
            this.zDWsfFRp.remove(((androidx.compose.foundation.interaction.MY3jR) jqavh).eszJ2B0a());
        }
        androidx.compose.foundation.interaction.JQAVH jqavh2 = (androidx.compose.foundation.interaction.JQAVH) CollectionsKt.lastOrNull(this.zDWsfFRp);
        if (Intrinsics.areEqual(this.ivfTYNl, jqavh2)) {
            return;
        }
        if (jqavh2 != null) {
            W7Cnq5 w7Cnq5 = (W7Cnq5) this.aXYSYCVY.invoke();
            if (z10) {
                fEszJ2B0a = w7Cnq5.eLbhX59K();
            } else if (jqavh instanceof androidx.compose.foundation.interaction.N1vNRFSd) {
                fEszJ2B0a = w7Cnq5.aXYSYCVY();
            } else {
                fEszJ2B0a = jqavh instanceof androidx.compose.foundation.interaction.AAnYcst ? w7Cnq5.eszJ2B0a() : 0.0f;
            }
            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new MY3jR(fEszJ2B0a, SFMiYa.zDWsfFRp(jqavh2), null), 3, null);
        } else {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new AAnYcst(SFMiYa.ivfTYNl(this.ivfTYNl), null), 3, null);
        }
        this.ivfTYNl = jqavh2;
    }
}
