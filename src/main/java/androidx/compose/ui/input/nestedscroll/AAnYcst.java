package androidx.compose.ui.input.nestedscroll;

import fu36n3.W7Cnq5;
import fxz8mb.LksRT6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public Function0 aXYSYCVY = new MY3jR();
    public QLaNltKD eLbhX59K;
    public LNd998w eszJ2B0a;

    /* JADX INFO: renamed from: androidx.compose.ui.input.nestedscroll.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0513AAnYcst extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C0513AAnYcst(Continuation<? super C0513AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.eszJ2B0a(0L, 0L, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final QLaNltKD invoke() {
            return AAnYcst.this.oZ7qYn();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.eLbhX59K(0L, this);
        }
    }

    public final long aXYSYCVY(long j10, long j11, int i10) {
        androidx.compose.ui.input.nestedscroll.MY3jR mY3jRDUI84 = dUI84();
        return mY3jRDUI84 != null ? mY3jRDUI84.mo77onPostScrollDzOQY0M(j10, j11, i10) : W7Cnq5.aXYSYCVY.eLbhX59K();
    }

    public final androidx.compose.ui.input.nestedscroll.MY3jR dUI84() {
        LNd998w lNd998w = this.eszJ2B0a;
        if (lNd998w != null) {
            return lNd998w.mpAwBV();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eLbhX59K(long j10, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        long jEszJ2B0a;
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
        Object objMo164onPreFlingQWom1Mo = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objMo164onPreFlingQWom1Mo);
            androidx.compose.ui.input.nestedscroll.MY3jR mY3jRDUI84 = dUI84();
            if (mY3jRDUI84 != null) {
                rfq3aa8.label = 1;
                objMo164onPreFlingQWom1Mo = mY3jRDUI84.mo164onPreFlingQWom1Mo(j10, rfq3aa8);
                if (objMo164onPreFlingQWom1Mo == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                jEszJ2B0a = LksRT6.aXYSYCVY.eszJ2B0a();
            }
            return LksRT6.aXYSYCVY(jEszJ2B0a);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objMo164onPreFlingQWom1Mo);
        jEszJ2B0a = ((LksRT6) objMo164onPreFlingQWom1Mo).yxejkub();
        return LksRT6.aXYSYCVY(jEszJ2B0a);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object eszJ2B0a(long j10, long j11, Continuation continuation) {
        C0513AAnYcst c0513AAnYcst;
        long jEszJ2B0a;
        if (continuation instanceof C0513AAnYcst) {
            c0513AAnYcst = (C0513AAnYcst) continuation;
            int i10 = c0513AAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0513AAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                c0513AAnYcst = new C0513AAnYcst(continuation);
            }
        } else {
            c0513AAnYcst = new C0513AAnYcst(continuation);
        }
        C0513AAnYcst c0513AAnYcst2 = c0513AAnYcst;
        Object objMo76onPostFlingRZ2iAVY = c0513AAnYcst2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c0513AAnYcst2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objMo76onPostFlingRZ2iAVY);
            androidx.compose.ui.input.nestedscroll.MY3jR mY3jRDUI84 = dUI84();
            if (mY3jRDUI84 != null) {
                c0513AAnYcst2.label = 1;
                objMo76onPostFlingRZ2iAVY = mY3jRDUI84.mo76onPostFlingRZ2iAVY(j10, j11, c0513AAnYcst2);
                if (objMo76onPostFlingRZ2iAVY == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                jEszJ2B0a = LksRT6.aXYSYCVY.eszJ2B0a();
            }
            return LksRT6.aXYSYCVY(jEszJ2B0a);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objMo76onPostFlingRZ2iAVY);
        jEszJ2B0a = ((LksRT6) objMo76onPostFlingRZ2iAVY).yxejkub();
        return LksRT6.aXYSYCVY(jEszJ2B0a);
    }

    public final QLaNltKD ivfTYNl() {
        QLaNltKD qLaNltKD = (QLaNltKD) this.aXYSYCVY.invoke();
        if (qLaNltKD != null) {
            return qLaNltKD;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    public final QLaNltKD oZ7qYn() {
        return this.eLbhX59K;
    }

    public final LNd998w osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public final void qLLw0g(QLaNltKD qLaNltKD) {
        this.eLbhX59K = qLaNltKD;
    }

    public final void rjljd6i(Function0 function0) {
        this.aXYSYCVY = function0;
    }

    public final long zDWsfFRp(long j10, int i10) {
        androidx.compose.ui.input.nestedscroll.MY3jR mY3jRDUI84 = dUI84();
        return mY3jRDUI84 != null ? mY3jRDUI84.mo96onPreScrollOzD1aCk(j10, i10) : W7Cnq5.aXYSYCVY.eLbhX59K();
    }

    public final void zPJpxWz(LNd998w lNd998w) {
        this.eszJ2B0a = lNd998w;
    }
}
