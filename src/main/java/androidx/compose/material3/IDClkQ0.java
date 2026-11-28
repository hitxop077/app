package androidx.compose.material3;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IDClkQ0 extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.ui.node.PGzD6265 {
    public boolean cOkM2;
    public androidx.compose.animation.core.MY3jR lw3QOa;
    public boolean sRtu3PUY;
    public androidx.compose.foundation.interaction.Lx1jI xnFvJEz;
    public androidx.compose.animation.core.MY3jR ytgMq;
    public float qLTwSRg = Float.NaN;
    public float kEFka3 = Float.NaN;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ float $offset;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(float f10, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$offset = f10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IDClkQ0.this.new AAnYcst(this.$offset, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.animation.core.MY3jR mY3jR = IDClkQ0.this.ytgMq;
                if (mY3jR != null) {
                    Float fBoxFloat = Boxing.boxFloat(this.$offset);
                    androidx.compose.animation.core.HicDZW hicDZW = IDClkQ0.this.sRtu3PUY ? Wg91SLQ.osx7Pl0E : Wg91SLQ.dUI84;
                    this.label = 1;
                    obj = androidx.compose.animation.core.MY3jR.osx7Pl0E(mY3jR, fBoxFloat, hicDZW, null, null, this, 12, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ Ref.IntRef njNibPNp;
            public final /* synthetic */ IDClkQ0 vo5p9AUA;

            public MY3jR(Ref.IntRef intRef, IDClkQ0 iDClkQ0) {
                this.njNibPNp = intRef;
                this.vo5p9AUA = iDClkQ0;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.compose.foundation.interaction.JQAVH jqavh, Continuation continuation) {
                if (jqavh instanceof androidx.compose.foundation.interaction.U080F.AAnYcst) {
                    this.njNibPNp.element++;
                } else if (jqavh instanceof androidx.compose.foundation.interaction.U080F.RFQ3AA8) {
                    this.njNibPNp.element--;
                } else if (jqavh instanceof androidx.compose.foundation.interaction.U080F.MY3jR) {
                    this.njNibPNp.element--;
                }
                boolean z10 = this.njNibPNp.element > 0;
                if (this.vo5p9AUA.sRtu3PUY != z10) {
                    this.vo5p9AUA.sRtu3PUY = z10;
                    androidx.compose.ui.node.GMtmhHQ.aXYSYCVY(this.vo5p9AUA);
                }
                return Unit.INSTANCE;
            }
        }

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IDClkQ0.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.IntRef intRef = new Ref.IntRef();
                kotlinx.coroutines.flow.HicDZW hicDZWELbhX59K = IDClkQ0.this.mtvoSHYx().eLbhX59K();
                MY3jR mY3jR = new MY3jR(intRef, IDClkQ0.this);
                this.label = 1;
                if (hicDZWELbhX59K.collect(mY3jR, this) == coroutine_suspended) {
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
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ float $size;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(float f10, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$size = f10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return IDClkQ0.this.new MY3jR(this.$size, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.animation.core.MY3jR mY3jR = IDClkQ0.this.lw3QOa;
                if (mY3jR != null) {
                    Float fBoxFloat = Boxing.boxFloat(this.$size);
                    androidx.compose.animation.core.HicDZW hicDZW = IDClkQ0.this.sRtu3PUY ? Wg91SLQ.osx7Pl0E : Wg91SLQ.dUI84;
                    this.label = 1;
                    obj = androidx.compose.animation.core.MY3jR.osx7Pl0E(mY3jR, fBoxFloat, hicDZW, null, null, this, 12, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ float $offset;
        final /* synthetic */ androidx.compose.ui.layout.CuakH3s9 $placeable;
        final /* synthetic */ IDClkQ0 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(androidx.compose.ui.layout.CuakH3s9 cuakH3s9, IDClkQ0 iDClkQ0, float f10) {
            super(1);
            this.$placeable = cuakH3s9;
            this.this$0 = iDClkQ0;
            this.$offset = f10;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
            androidx.compose.ui.layout.CuakH3s9 cuakH3s9 = this.$placeable;
            androidx.compose.animation.core.MY3jR mY3jR2 = this.this$0.ytgMq;
            androidx.compose.ui.layout.CuakH3s9.MY3jR.uTIfLNK0(mY3jR, cuakH3s9, (int) (mY3jR2 != null ? ((Number) mY3jR2.uYRSwDm()).floatValue() : this.$offset), 0, 0.0f, 4, null);
        }
    }

    public IDClkQ0(androidx.compose.foundation.interaction.Lx1jI lx1jI, boolean z10) {
        this.xnFvJEz = lx1jI;
        this.cOkM2 = z10;
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public boolean dQccS3() {
        return false;
    }

    public final void j7Fl83(androidx.compose.foundation.interaction.Lx1jI lx1jI) {
        this.xnFvJEz = lx1jI;
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void m8rcW6() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(lAA5v0F(), null, null, new LNd998w(null), 3, null);
    }

    public final androidx.compose.foundation.interaction.Lx1jI mtvoSHYx() {
        return this.xnFvJEz;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public androidx.compose.ui.layout.O0DWnU osx7Pl0E(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
        float fRjljd6i;
        boolean z10 = (qChIE25g.gOqrBax(fxz8mb.AAnYcst.q1ORKN(j10)) == 0 || qChIE25g.ax4dV(fxz8mb.AAnYcst.qLLw0g(j10)) == 0) ? false : true;
        if (this.sRtu3PUY) {
            fRjljd6i = hxbkw.JmXmcSi.eszJ2B0a.uYRSwDm();
        } else {
            fRjljd6i = (z10 || this.cOkM2) ? Wg91SLQ.rjljd6i() : Wg91SLQ.zPJpxWz();
        }
        float fWsnPLH = qLaNltKD.wsnPLH(fRjljd6i);
        androidx.compose.animation.core.MY3jR mY3jR = this.lw3QOa;
        int iFloatValue = (int) (mY3jR != null ? ((Number) mY3jR.uYRSwDm()).floatValue() : fWsnPLH);
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(fxz8mb.AAnYcst.aXYSYCVY.eLbhX59K(iFloatValue, iFloatValue));
        float fWsnPLH2 = qLaNltKD.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(Wg91SLQ.zDWsfFRp - qLaNltKD.u4hrVG5i(fWsnPLH)) / 2.0f));
        float fWsnPLH3 = qLaNltKD.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(Wg91SLQ.eLbhX59K - Wg91SLQ.rjljd6i()) - Wg91SLQ.ivfTYNl));
        boolean z11 = this.sRtu3PUY;
        if (z11 && this.cOkM2) {
            fWsnPLH2 = fWsnPLH3 - qLaNltKD.wsnPLH(hxbkw.JmXmcSi.eszJ2B0a.n84TFkA9());
        } else if (z11 && !this.cOkM2) {
            fWsnPLH2 = qLaNltKD.wsnPLH(hxbkw.JmXmcSi.eszJ2B0a.n84TFkA9());
        } else if (this.cOkM2) {
            fWsnPLH2 = fWsnPLH3;
        }
        androidx.compose.animation.core.MY3jR mY3jR2 = this.lw3QOa;
        if (!Intrinsics.areEqual(mY3jR2 != null ? (Float) mY3jR2.q1ORKN() : null, fWsnPLH)) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(lAA5v0F(), null, null, new MY3jR(fWsnPLH, null), 3, null);
        }
        androidx.compose.animation.core.MY3jR mY3jR3 = this.ytgMq;
        if (!Intrinsics.areEqual(mY3jR3 != null ? (Float) mY3jR3.q1ORKN() : null, fWsnPLH2)) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(lAA5v0F(), null, null, new AAnYcst(fWsnPLH2, null), 3, null);
        }
        if (Float.isNaN(this.kEFka3) && Float.isNaN(this.qLTwSRg)) {
            this.kEFka3 = fWsnPLH;
            this.qLTwSRg = fWsnPLH2;
        }
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, iFloatValue, iFloatValue, null, new RFQ3AA8(cuakH3s9PIeOLUO0, this, fWsnPLH2), 4, null);
    }

    public final void xtQACAHT(boolean z10) {
        this.cOkM2 = z10;
    }

    public final boolean ytuWpJ() {
        return this.cOkM2;
    }

    public final void ywA25jds() {
        if (this.lw3QOa == null && !Float.isNaN(this.kEFka3)) {
            this.lw3QOa = androidx.compose.animation.core.AAnYcst.aXYSYCVY(this.kEFka3, 0.0f, 2, null);
        }
        if (this.ytgMq != null || Float.isNaN(this.qLTwSRg)) {
            return;
        }
        this.ytgMq = androidx.compose.animation.core.AAnYcst.aXYSYCVY(this.qLTwSRg, 0.0f, 2, null);
    }
}
