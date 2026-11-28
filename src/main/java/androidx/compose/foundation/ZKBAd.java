package androidx.compose.foundation;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZKBAd extends androidx.compose.ui.JQAVH.RFQ3AA8 {
    public androidx.compose.foundation.interaction.N1vNRFSd cOkM2;
    public final boolean sRtu3PUY;
    public androidx.compose.foundation.interaction.VVpVRy xnFvJEz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.foundation.interaction.JQAVH $interaction;
        final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $this_emitWithFallback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(androidx.compose.foundation.interaction.VVpVRy vVpVRy, androidx.compose.foundation.interaction.JQAVH jqavh) {
            super(1);
            this.$this_emitWithFallback = vVpVRy;
            this.$interaction = jqavh;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th2) {
            this.$this_emitWithFallback.eszJ2B0a(this.$interaction);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ kotlinx.coroutines.IJQvNt $handler;
        final /* synthetic */ androidx.compose.foundation.interaction.JQAVH $interaction;
        final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $this_emitWithFallback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.foundation.interaction.VVpVRy vVpVRy, androidx.compose.foundation.interaction.JQAVH jqavh, kotlinx.coroutines.IJQvNt iJQvNt, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$this_emitWithFallback = vVpVRy;
            this.$interaction = jqavh;
            this.$handler = iJQvNt;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$this_emitWithFallback, this.$interaction, this.$handler, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.foundation.interaction.VVpVRy vVpVRy = this.$this_emitWithFallback;
                androidx.compose.foundation.interaction.JQAVH jqavh = this.$interaction;
                this.label = 1;
                if (vVpVRy.aXYSYCVY(jqavh, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            kotlinx.coroutines.IJQvNt iJQvNt = this.$handler;
            if (iJQvNt != null) {
                iJQvNt.dispose();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public ZKBAd(androidx.compose.foundation.interaction.VVpVRy vVpVRy) {
        this.xnFvJEz = vVpVRy;
    }

    private final void mbqfW() {
        androidx.compose.foundation.interaction.N1vNRFSd n1vNRFSd;
        androidx.compose.foundation.interaction.VVpVRy vVpVRy = this.xnFvJEz;
        if (vVpVRy != null && (n1vNRFSd = this.cOkM2) != null) {
            vVpVRy.eszJ2B0a(new androidx.compose.foundation.interaction.XbU7b(n1vNRFSd));
        }
        this.cOkM2 = null;
    }

    public final void aJzbOa5L(androidx.compose.foundation.interaction.VVpVRy vVpVRy, androidx.compose.foundation.interaction.JQAVH jqavh) {
        if (!aaT6EaG()) {
            vVpVRy.eszJ2B0a(jqavh);
        } else {
            IDClkQ0 iDClkQ0 = (IDClkQ0) lAA5v0F().getCoroutineContext().get(IDClkQ0.eTQUrp);
            kotlinx.coroutines.Lx1jI.zDWsfFRp(lAA5v0F(), null, null, new MY3jR(vVpVRy, jqavh, iDClkQ0 != null ? iDClkQ0.q1ORKN(new AAnYcst(vVpVRy, jqavh)) : null, null), 3, null);
        }
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public boolean dQccS3() {
        return this.sRtu3PUY;
    }

    public final void mpAwBV(androidx.compose.foundation.interaction.VVpVRy vVpVRy) {
        if (Intrinsics.areEqual(this.xnFvJEz, vVpVRy)) {
            return;
        }
        mbqfW();
        this.xnFvJEz = vVpVRy;
    }

    public final void ygu2r(boolean z10) {
        androidx.compose.foundation.interaction.VVpVRy vVpVRy = this.xnFvJEz;
        if (vVpVRy != null) {
            if (!z10) {
                androidx.compose.foundation.interaction.N1vNRFSd n1vNRFSd = this.cOkM2;
                if (n1vNRFSd != null) {
                    aJzbOa5L(vVpVRy, new androidx.compose.foundation.interaction.XbU7b(n1vNRFSd));
                    this.cOkM2 = null;
                    return;
                }
                return;
            }
            androidx.compose.foundation.interaction.N1vNRFSd n1vNRFSd2 = this.cOkM2;
            if (n1vNRFSd2 != null) {
                aJzbOa5L(vVpVRy, new androidx.compose.foundation.interaction.XbU7b(n1vNRFSd2));
                this.cOkM2 = null;
            }
            androidx.compose.foundation.interaction.N1vNRFSd n1vNRFSd3 = new androidx.compose.foundation.interaction.N1vNRFSd();
            aJzbOa5L(vVpVRy, n1vNRFSd3);
            this.cOkM2 = n1vNRFSd3;
        }
    }
}
