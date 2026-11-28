package androidx.compose.foundation.gestures;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GMtmhHQ implements ItX6BnZf, fxz8mb.LNd998w {
    public boolean gmzPK;
    public final /* synthetic */ fxz8mb.LNd998w njNibPNp;
    public boolean vo5p9AUA;
    public final p349lb.MY3jR zYD7SXW6 = p349lb.W7Cnq5.eszJ2B0a(false);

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
            return GMtmhHQ.this.jAM6dcNA(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GMtmhHQ.this.dSqtT(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GMtmhHQ.this.xtDvlagA(this);
        }
    }

    public GMtmhHQ(fxz8mb.LNd998w lNd998w) {
        this.njNibPNp = lNd998w;
    }

    @Override // fxz8mb.Bv3FS
    public float aNB31q(long j10) {
        return this.njNibPNp.aNB31q(j10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.foundation.gestures.ItX6BnZf
    public Object dSqtT(Continuation continuation) {
        MY3jR mY3jR;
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
        Object objXtDvlagA = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objXtDvlagA);
            mY3jR.label = 1;
            objXtDvlagA = xtDvlagA(mY3jR);
            if (objXtDvlagA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objXtDvlagA);
        }
        if (((Boolean) objXtDvlagA).booleanValue()) {
            return Unit.INSTANCE;
        }
        throw new RkdvoZ("The press gesture was canceled.");
    }

    @Override // fxz8mb.LNd998w
    public int e0iijGfH(float f10) {
        return this.njNibPNp.e0iijGfH(f10);
    }

    @Override // fxz8mb.Bv3FS
    public long elpzZmY(float f10) {
        return this.njNibPNp.elpzZmY(f10);
    }

    @Override // fxz8mb.LNd998w
    public float getDensity() {
        return this.njNibPNp.getDensity();
    }

    @Override // fxz8mb.Bv3FS
    public float hdY4U1I() {
        return this.njNibPNp.hdY4U1I();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object jAM6dcNA(Continuation continuation) {
        AAnYcst aAnYcst;
        GMtmhHQ gMtmhHQ;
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
            p349lb.MY3jR mY3jR = this.zYD7SXW6;
            aAnYcst.L$0 = this;
            aAnYcst.label = 1;
            if (p349lb.MY3jR.C1543MY3jR.eszJ2B0a(mY3jR, null, aAnYcst, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            gMtmhHQ = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            gMtmhHQ = (GMtmhHQ) aAnYcst.L$0;
            ResultKt.throwOnFailure(obj);
        }
        gMtmhHQ.vo5p9AUA = false;
        gMtmhHQ.gmzPK = false;
        return Unit.INSTANCE;
    }

    @Override // fxz8mb.LNd998w
    public float n84TFkA9(int i10) {
        return this.njNibPNp.n84TFkA9(i10);
    }

    public final void osx7Pl0E() {
        this.gmzPK = true;
        p349lb.MY3jR.C1543MY3jR.eLbhX59K(this.zYD7SXW6, null, 1, null);
    }

    @Override // fxz8mb.LNd998w
    public float r1Qlf(long j10) {
        return this.njNibPNp.r1Qlf(j10);
    }

    @Override // fxz8mb.LNd998w
    public long r5PETn(long j10) {
        return this.njNibPNp.r5PETn(j10);
    }

    @Override // fxz8mb.LNd998w
    public long rrOpSI(float f10) {
        return this.njNibPNp.rrOpSI(f10);
    }

    @Override // fxz8mb.LNd998w
    public long sgXstV(long j10) {
        return this.njNibPNp.sgXstV(j10);
    }

    @Override // fxz8mb.LNd998w
    public float u4hrVG5i(float f10) {
        return this.njNibPNp.u4hrVG5i(f10);
    }

    @Override // fxz8mb.LNd998w
    public int vY04b(long j10) {
        return this.njNibPNp.vY04b(j10);
    }

    @Override // fxz8mb.LNd998w
    public float wsnPLH(float f10) {
        return this.njNibPNp.wsnPLH(f10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.foundation.gestures.ItX6BnZf
    public Object xtDvlagA(Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        GMtmhHQ gMtmhHQ;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object obj = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.vo5p9AUA || this.gmzPK) {
                gMtmhHQ = this;
            } else {
                p349lb.MY3jR mY3jR = this.zYD7SXW6;
                rfq3aa8.L$0 = this;
                rfq3aa8.label = 1;
                if (p349lb.MY3jR.C1543MY3jR.eszJ2B0a(mY3jR, null, rfq3aa8, 1, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                gMtmhHQ = this;
            }
            return Boxing.boxBoolean(gMtmhHQ.vo5p9AUA);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        gMtmhHQ = (GMtmhHQ) rfq3aa8.L$0;
        ResultKt.throwOnFailure(obj);
        p349lb.MY3jR.C1543MY3jR.eLbhX59K(gMtmhHQ.zYD7SXW6, null, 1, null);
        return Boxing.boxBoolean(gMtmhHQ.vo5p9AUA);
    }

    public final void yxejkub() {
        this.vo5p9AUA = true;
        p349lb.MY3jR.C1543MY3jR.eLbhX59K(this.zYD7SXW6, null, 1, null);
    }
}
