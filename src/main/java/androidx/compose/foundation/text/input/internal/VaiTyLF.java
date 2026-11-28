package androidx.compose.foundation.text.input.internal;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.ui.platform.C7hy1o;
import androidx.compose.ui.platform.EfnyevO;
import androidx.compose.ui.platform.FOuNY;
import androidx.compose.ui.platform.KPH7ZX6;
import androidx.compose.ui.platform.TEyEX;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VaiTyLF extends androidx.compose.ui.JQAVH.RFQ3AA8 implements EfnyevO, androidx.compose.ui.node.GU39Hcg, androidx.compose.ui.node.AXWzg4r, AjKBk.MY3jR {
    public androidx.compose.foundation.text.PGzD6265 cOkM2;
    public androidx.compose.foundation.text.selection.ZKBAd sRtu3PUY;
    public AjKBk xnFvJEz;
    public final androidx.compose.runtime.FjjWA4N ytgMq = AWBQ0Hz.ivfTYNl(null, null, 2, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<C7hy1o, Continuation<?>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Function2<? super C7hy1o, ? super Continuation<?>, ? extends Object> function2, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VaiTyLF.this.new MY3jR(this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VaiTyLF vaiTyLF = VaiTyLF.this;
                Function2<C7hy1o, Continuation<?>, Object> function2 = this.$block;
                this.label = 1;
                if (FOuNY.eLbhX59K(vaiTyLF, function2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public VaiTyLF(AjKBk ajKBk, androidx.compose.foundation.text.PGzD6265 pGzD6265, androidx.compose.foundation.text.selection.ZKBAd zKBAd) {
        this.xnFvJEz = ajKBk;
        this.cOkM2 = pGzD6265;
        this.sRtu3PUY = zKBAd;
    }

    private void mbqfW(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9) {
        this.ytgMq.setValue(jg4Z0Io9);
    }

    public void aJzbOa5L(androidx.compose.foundation.text.PGzD6265 pGzD6265) {
        this.cOkM2 = pGzD6265;
    }

    @Override // androidx.compose.foundation.text.input.internal.AjKBk.MY3jR
    public androidx.compose.ui.layout.Jg4Z0Io9 akPTh9t() {
        return (androidx.compose.ui.layout.Jg4Z0Io9) this.ytgMq.getValue();
    }

    @Override // androidx.compose.foundation.text.input.internal.AjKBk.MY3jR
    public androidx.compose.foundation.text.PGzD6265 cSo0B() {
        return this.cOkM2;
    }

    @Override // androidx.compose.foundation.text.input.internal.AjKBk.MY3jR
    public IDClkQ0 eS7gMnr(Function2 function2) {
        if (aaT6EaG()) {
            return kotlinx.coroutines.Lx1jI.zDWsfFRp(lAA5v0F(), null, kotlinx.coroutines.CWlPQz9u.UNDISPATCHED, new MY3jR(function2, null), 1, null);
        }
        return null;
    }

    @Override // androidx.compose.ui.node.AXWzg4r
    public void egsKh(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9) {
        mbqfW(jg4Z0Io9);
    }

    @Override // androidx.compose.foundation.text.input.internal.AjKBk.MY3jR
    public KPH7ZX6 getSoftwareKeyboardController() {
        return (KPH7ZX6) androidx.compose.ui.node.HicDZW.eszJ2B0a(this, androidx.compose.ui.platform.CuakH3s9.mTWLV());
    }

    @Override // androidx.compose.foundation.text.input.internal.AjKBk.MY3jR
    public TEyEX getViewConfiguration() {
        return (TEyEX) androidx.compose.ui.node.HicDZW.eszJ2B0a(this, androidx.compose.ui.platform.CuakH3s9.rtsRj());
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void lJEvO() {
        this.xnFvJEz.q1ORKN(this);
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void m8rcW6() {
        this.xnFvJEz.zPJpxWz(this);
    }

    public void mpAwBV(androidx.compose.foundation.text.selection.ZKBAd zKBAd) {
        this.sRtu3PUY = zKBAd;
    }

    public final void ygu2r(AjKBk ajKBk) {
        if (aaT6EaG()) {
            this.xnFvJEz.eszJ2B0a();
            this.xnFvJEz.q1ORKN(this);
        }
        this.xnFvJEz = ajKBk;
        if (aaT6EaG()) {
            this.xnFvJEz.zPJpxWz(this);
        }
    }

    @Override // androidx.compose.foundation.text.input.internal.AjKBk.MY3jR
    public androidx.compose.foundation.text.selection.ZKBAd zgyCN88q() {
        return this.sRtu3PUY;
    }
}
