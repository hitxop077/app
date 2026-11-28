package androidx.compose.material.ripple;

import androidx.collection.AfGFIA;
import androidx.compose.ui.graphics.IDClkQ0;
import androidx.compose.ui.node.IMpOqqn;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class U080F extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.ui.node.GU39Hcg, androidx.compose.ui.node.NUIvmoc, IMpOqqn {
    public boolean aunfN;
    public final boolean cOkM2;
    public long gzG2nSGx;
    public O5Z56VT6 kEFka3;
    public final Function0 lw3QOa;
    public final AfGFIA lxTJQA;
    public float nhkrxQ;
    public final boolean qLTwSRg;
    public final float sRtu3PUY;
    public final androidx.compose.foundation.interaction.Lx1jI xnFvJEz;
    public final IDClkQ0 ytgMq;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.material.ripple.U080F$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0459MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ U080F njNibPNp;
            public final /* synthetic */ QLaNltKD vo5p9AUA;

            public C0459MY3jR(U080F u080f, QLaNltKD qLaNltKD) {
                this.njNibPNp = u080f;
                this.vo5p9AUA = qLaNltKD;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.compose.foundation.interaction.JQAVH jqavh, Continuation continuation) {
                if (!(jqavh instanceof androidx.compose.foundation.interaction.U080F)) {
                    this.njNibPNp.jG8vLKI(jqavh, this.vo5p9AUA);
                } else if (this.njNibPNp.aunfN) {
                    this.njNibPNp.nuVNgEgU((androidx.compose.foundation.interaction.U080F) jqavh);
                } else {
                    this.njNibPNp.lxTJQA.ivfTYNl(jqavh);
                }
                return Unit.INSTANCE;
            }
        }

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = U080F.this.new MY3jR(continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
                kotlinx.coroutines.flow.HicDZW hicDZWELbhX59K = U080F.this.xnFvJEz.eLbhX59K();
                C0459MY3jR c0459MY3jR = new C0459MY3jR(U080F.this, qLaNltKD);
                this.label = 1;
                if (hicDZWELbhX59K.collect(c0459MY3jR, this) == coroutine_suspended) {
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

    public /* synthetic */ U080F(androidx.compose.foundation.interaction.Lx1jI lx1jI, boolean z10, float f10, IDClkQ0 iDClkQ0, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(lx1jI, z10, f10, iDClkQ0, function0);
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public final boolean dQccS3() {
        return this.qLTwSRg;
    }

    @Override // androidx.compose.ui.node.IMpOqqn
    public void hFmLjv(long j10) {
        this.aunfN = true;
        fxz8mb.LNd998w lNd998wRjljd6i = androidx.compose.ui.node.Lx1jI.rjljd6i(this);
        this.gzG2nSGx = fxz8mb.O5Z56VT6.ivfTYNl(j10);
        this.nhkrxQ = Float.isNaN(this.sRtu3PUY) ? HicDZW.eszJ2B0a(lNd998wRjljd6i, this.cOkM2, this.gzG2nSGx) : lNd998wRjljd6i.wsnPLH(this.sRtu3PUY);
        AfGFIA afGFIA = this.lxTJQA;
        Object[] objArr = afGFIA.eszJ2B0a;
        int i10 = afGFIA.aXYSYCVY;
        for (int i11 = 0; i11 < i10; i11++) {
            nuVNgEgU((androidx.compose.foundation.interaction.U080F) objArr[i11]);
        }
        this.lxTJQA.osx7Pl0E();
    }

    public final boolean j7Fl83() {
        return this.cOkM2;
    }

    @Override // androidx.compose.ui.node.NUIvmoc
    public void jAM6dcNA(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
        rfq3aa8.rD35B();
        O5Z56VT6 o5z56vt6 = this.kEFka3;
        if (o5z56vt6 != null) {
            o5z56vt6.aXYSYCVY(rfq3aa8, this.nhkrxQ, rFPiQv6());
        }
        xtQACAHT(rfq3aa8);
    }

    public final void jG8vLKI(androidx.compose.foundation.interaction.JQAVH jqavh, QLaNltKD qLaNltKD) {
        O5Z56VT6 o5z56vt6 = this.kEFka3;
        if (o5z56vt6 == null) {
            o5z56vt6 = new O5Z56VT6(this.cOkM2, this.lw3QOa);
            androidx.compose.ui.node.O5Z56VT6.eszJ2B0a(this);
            this.kEFka3 = o5z56vt6;
        }
        o5z56vt6.eLbhX59K(jqavh, qLaNltKD);
    }

    public final long lfkSI() {
        return this.gzG2nSGx;
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void m8rcW6() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(lAA5v0F(), null, null, new MY3jR(null), 3, null);
    }

    public abstract void mtvoSHYx(androidx.compose.foundation.interaction.U080F.AAnYcst aAnYcst, long j10, float f10);

    public final void nuVNgEgU(androidx.compose.foundation.interaction.U080F u080f) {
        if (u080f instanceof androidx.compose.foundation.interaction.U080F.AAnYcst) {
            mtvoSHYx((androidx.compose.foundation.interaction.U080F.AAnYcst) u080f, this.gzG2nSGx, this.nhkrxQ);
        } else if (u080f instanceof androidx.compose.foundation.interaction.U080F.RFQ3AA8) {
            xh7Miikf(((androidx.compose.foundation.interaction.U080F.RFQ3AA8) u080f).eszJ2B0a());
        } else if (u080f instanceof androidx.compose.foundation.interaction.U080F.MY3jR) {
            xh7Miikf(((androidx.compose.foundation.interaction.U080F.MY3jR) u080f).eszJ2B0a());
        }
    }

    public final long rFPiQv6() {
        return this.ytgMq.mo143invoke0d7_KjU();
    }

    public abstract void xh7Miikf(androidx.compose.foundation.interaction.U080F.AAnYcst aAnYcst);

    public abstract void xtQACAHT(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b);

    public final Function0 ywA25jds() {
        return this.lw3QOa;
    }

    public U080F(androidx.compose.foundation.interaction.Lx1jI lx1jI, boolean z10, float f10, IDClkQ0 iDClkQ0, Function0 function0) {
        this.xnFvJEz = lx1jI;
        this.cOkM2 = z10;
        this.sRtu3PUY = f10;
        this.ytgMq = iDClkQ0;
        this.lw3QOa = function0;
        this.gzG2nSGx = fu36n3.VVpVRy.aXYSYCVY.aXYSYCVY();
        this.lxTJQA = new AfGFIA(0, 1, null);
    }
}
