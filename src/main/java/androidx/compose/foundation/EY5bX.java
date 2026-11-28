package androidx.compose.foundation;

import androidx.compose.ui.node.MCUSO;
import androidx.compose.ui.node.OhhnIqrf;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class EY5bX extends androidx.compose.ui.node.VVpVRy implements androidx.compose.ui.focus.W7Cnq5, OhhnIqrf, androidx.compose.ui.node.AXWzg4r, androidx.compose.ui.focus.IMpOqqn {
    public final ZKBAd lw3QOa;
    public final boolean sRtu3PUY;
    public androidx.compose.ui.focus.ItX6BnZf ytgMq;
    public final Qq2TyU2J qLTwSRg = (Qq2TyU2J) mbqfW(new Qq2TyU2J());
    public final RNKsLmd kEFka3 = (RNKsLmd) mbqfW(new RNKsLmd());

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EY5bX.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                EY5bX eY5bX = EY5bX.this;
                this.label = 1;
                if (androidx.compose.foundation.relocation.Bv3FS.aXYSYCVY(eY5bX, null, this, 1, null) == coroutine_suspended) {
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
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(androidx.compose.ui.focus.PGzD6265.aXYSYCVY(EY5bX.this));
        }
    }

    public EY5bX(androidx.compose.foundation.interaction.VVpVRy vVpVRy) {
        this.lw3QOa = (ZKBAd) mbqfW(new ZKBAd(vVpVRy));
        mbqfW(androidx.compose.ui.focus.EY5bX.eszJ2B0a());
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public boolean dQccS3() {
        return this.sRtu3PUY;
    }

    @Override // androidx.compose.ui.node.AXWzg4r
    public void egsKh(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9) {
        this.kEFka3.egsKh(jg4Z0Io9);
    }

    @Override // androidx.compose.ui.focus.W7Cnq5
    public void o2Yc6s8(androidx.compose.ui.focus.ItX6BnZf itX6BnZf) {
        if (Intrinsics.areEqual(this.ytgMq, itX6BnZf)) {
            return;
        }
        boolean zIsFocused = itX6BnZf.isFocused();
        if (zIsFocused) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(lAA5v0F(), null, null, new AAnYcst(null), 3, null);
        }
        if (aaT6EaG()) {
            MCUSO.aXYSYCVY(this);
        }
        this.lw3QOa.ygu2r(zIsFocused);
        this.kEFka3.ygu2r(zIsFocused);
        this.qLTwSRg.aJzbOa5L(zIsFocused);
        this.ytgMq = itX6BnZf;
    }

    @Override // androidx.compose.ui.node.OhhnIqrf
    public void pYrsb(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
        androidx.compose.ui.focus.ItX6BnZf itX6BnZf = this.ytgMq;
        boolean z10 = false;
        if (itX6BnZf != null && itX6BnZf.isFocused()) {
            z10 = true;
        }
        androidx.compose.ui.semantics.AXWzg4r.dhljW(xR9Xco, z10);
        androidx.compose.ui.semantics.AXWzg4r.m7KrVcu(xR9Xco, null, new MY3jR(), 1, null);
    }

    public final void xtQACAHT(androidx.compose.foundation.interaction.VVpVRy vVpVRy) {
        this.lw3QOa.mpAwBV(vVpVRy);
    }
}
