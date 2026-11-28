package androidx.compose.foundation;

import androidx.compose.ui.node.Wg91SLQ;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UvR31Td extends androidx.compose.ui.JQAVH.RFQ3AA8 implements Wg91SLQ {
    public androidx.compose.foundation.interaction.GU39Hcg cOkM2;
    public androidx.compose.foundation.interaction.VVpVRy xnFvJEz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UvR31Td.this.mpAwBV(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UvR31Td.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                UvR31Td uvR31Td = UvR31Td.this;
                this.label = 1;
                if (uvR31Td.mpAwBV(this) == coroutine_suspended) {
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
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UvR31Td.this.ygu2r(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UvR31Td.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                UvR31Td uvR31Td = UvR31Td.this;
                this.label = 1;
                if (uvR31Td.ygu2r(this) == coroutine_suspended) {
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
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public UvR31Td(androidx.compose.foundation.interaction.VVpVRy vVpVRy) {
        this.xnFvJEz = vVpVRy;
    }

    @Override // androidx.compose.ui.node.Wg91SLQ
    public void ax4dV() {
        ytuWpJ();
    }

    @Override // androidx.compose.ui.node.Wg91SLQ
    public void k85yoboL(androidx.compose.ui.input.pointer.U080F u080f, androidx.compose.ui.input.pointer.Gyx10a gyx10a, long j10) {
        if (gyx10a == androidx.compose.ui.input.pointer.Gyx10a.Main) {
            int iOsx7Pl0E = u080f.osx7Pl0E();
            androidx.compose.ui.input.pointer.O5Z56VT6.MY3jR mY3jR = androidx.compose.ui.input.pointer.O5Z56VT6.eszJ2B0a;
            if (androidx.compose.ui.input.pointer.O5Z56VT6.rjljd6i(iOsx7Pl0E, mY3jR.eszJ2B0a())) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(lAA5v0F(), null, null, new RFQ3AA8(null), 3, null);
            } else if (androidx.compose.ui.input.pointer.O5Z56VT6.rjljd6i(iOsx7Pl0E, mY3jR.aXYSYCVY())) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(lAA5v0F(), null, null, new LNd998w(null), 3, null);
            }
        }
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void lJEvO() {
        ytuWpJ();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object mpAwBV(Continuation continuation) {
        AAnYcst aAnYcst;
        UvR31Td uvR31Td;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object obj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            androidx.compose.foundation.interaction.GU39Hcg gU39Hcg = this.cOkM2;
            if (gU39Hcg != null) {
                androidx.compose.foundation.interaction.HicDZW hicDZW = new androidx.compose.foundation.interaction.HicDZW(gU39Hcg);
                androidx.compose.foundation.interaction.VVpVRy vVpVRy = this.xnFvJEz;
                aAnYcst.L$0 = this;
                aAnYcst.label = 1;
                if (vVpVRy.aXYSYCVY(hicDZW, aAnYcst) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                uvR31Td = this;
            }
            return Unit.INSTANCE;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        uvR31Td = (UvR31Td) aAnYcst.L$0;
        ResultKt.throwOnFailure(obj);
        uvR31Td.cOkM2 = null;
        return Unit.INSTANCE;
    }

    public final void mtvoSHYx(androidx.compose.foundation.interaction.VVpVRy vVpVRy) {
        if (Intrinsics.areEqual(this.xnFvJEz, vVpVRy)) {
            return;
        }
        ytuWpJ();
        this.xnFvJEz = vVpVRy;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ygu2r(Continuation continuation) {
        MY3jR mY3jR;
        UvR31Td uvR31Td;
        androidx.compose.foundation.interaction.GU39Hcg gU39Hcg;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object obj = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.cOkM2 == null) {
                androidx.compose.foundation.interaction.GU39Hcg gU39Hcg2 = new androidx.compose.foundation.interaction.GU39Hcg();
                androidx.compose.foundation.interaction.VVpVRy vVpVRy = this.xnFvJEz;
                mY3jR.L$0 = this;
                mY3jR.L$1 = gU39Hcg2;
                mY3jR.label = 1;
                if (vVpVRy.aXYSYCVY(gU39Hcg2, mY3jR) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                uvR31Td = this;
                gU39Hcg = gU39Hcg2;
            }
            return Unit.INSTANCE;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        gU39Hcg = (androidx.compose.foundation.interaction.GU39Hcg) mY3jR.L$1;
        uvR31Td = (UvR31Td) mY3jR.L$0;
        ResultKt.throwOnFailure(obj);
        uvR31Td.cOkM2 = gU39Hcg;
        return Unit.INSTANCE;
    }

    public final void ytuWpJ() {
        androidx.compose.foundation.interaction.GU39Hcg gU39Hcg = this.cOkM2;
        if (gU39Hcg != null) {
            this.xnFvJEz.eszJ2B0a(new androidx.compose.foundation.interaction.HicDZW(gU39Hcg));
            this.cOkM2 = null;
        }
    }
}
