package com.paytm.scannerx.analyzer.camera;

import android.graphics.Matrix;
import androidx.camera.core.LNd998w;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.H8UuVVi;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.RkdvoZ;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR extends com.paytm.scannerx.analyzer.base.AAnYcst {
    public static final C1190MY3jR osx7Pl0E = new C1190MY3jR(null);
    public final List aXYSYCVY;
    public final E6.MY3jR eLbhX59K;
    public Matrix ivfTYNl;
    public H8UuVVi zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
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
            return MY3jR.this.dUI84(null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.scannerx.analyzer.camera.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1190MY3jR {
        public /* synthetic */ C1190MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C1190MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ E6.AAnYcst.MY3jR $imageFrame;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.paytm.scannerx.analyzer.camera.MY3jR$RFQ3AA8$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1191MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ E6.AAnYcst $analyzer;
            final /* synthetic */ E6.AAnYcst.MY3jR $imageFrame;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1191MY3jR(E6.AAnYcst aAnYcst, E6.AAnYcst.MY3jR mY3jR, Continuation<? super C1191MY3jR> continuation) {
                super(2, continuation);
                this.$analyzer = aAnYcst;
                this.$imageFrame = mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1191MY3jR(this.$analyzer, this.$imageFrame, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    E6.AAnYcst aAnYcst = this.$analyzer;
                    E6.AAnYcst.MY3jR mY3jR = this.$imageFrame;
                    this.label = 1;
                    if (aAnYcst.eszJ2B0a(mY3jR, this) == coroutine_suspended) {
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
                return ((C1191MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(E6.AAnYcst.MY3jR mY3jR, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$imageFrame = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = MY3jR.this.new RFQ3AA8(this.$imageFrame, continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
            List<E6.AAnYcst> listQ1ORKN = MY3jR.this.q1ORKN();
            E6.AAnYcst.MY3jR mY3jR = this.$imageFrame;
            for (E6.AAnYcst aAnYcst : listQ1ORKN) {
                if (aAnYcst.osx7Pl0E()) {
                    Lx1jI.zDWsfFRp(qLaNltKD, null, null, new C1191MY3jR(aAnYcst, mY3jR, null), 3, null);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(List analyzers, E6.MY3jR imageFrameFactory, UjGBKKw dispatcher) {
        super(dispatcher);
        Intrinsics.checkNotNullParameter(analyzers, "analyzers");
        Intrinsics.checkNotNullParameter(imageFrameFactory, "imageFrameFactory");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.aXYSYCVY = analyzers;
        this.eLbhX59K = imageFrameFactory;
        this.zDWsfFRp = RkdvoZ.aXYSYCVY(null, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.scannerx.analyzer.base.AAnYcst
    public Object dUI84(LNd998w lNd998w, Continuation continuation) {
        AAnYcst aAnYcst;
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
            I6.RFQ3AA8.eszJ2B0a().oZ7qYn();
            zPJpxWz();
            E6.AAnYcst.MY3jR mY3jRUYRSwDm = uYRSwDm(lNd998w);
            if (mY3jRUYRSwDm == null || !mY3jRUYRSwDm.osx7Pl0E()) {
                Boxing.boxInt(I6.RFQ3AA8.eszJ2B0a().dUI84());
            } else {
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(mY3jRUYRSwDm, null);
                aAnYcst.L$0 = lNd998w;
                aAnYcst.label = 1;
                if (S104V.eLbhX59K(rfq3aa8, aAnYcst) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lNd998w = (LNd998w) aAnYcst.L$0;
            ResultKt.throwOnFailure(obj);
        }
        lNd998w.close();
        return Unit.INSTANCE;
    }

    @Override // nuw20tz.CWlPQz9u.MY3jR
    public int eLbhX59K() {
        return 1;
    }

    @Override // nuw20tz.CWlPQz9u.MY3jR
    public void eszJ2B0a(Matrix matrix) {
        this.ivfTYNl = matrix != null ? new Matrix(matrix) : null;
    }

    public final List q1ORKN() {
        return this.aXYSYCVY;
    }

    public final void qLLw0g() {
        oZ7qYn();
        I6.RFQ3AA8.eszJ2B0a().rjljd6i();
        this.zDWsfFRp = RkdvoZ.aXYSYCVY(null, 1, null);
        Iterator it2 = this.aXYSYCVY.iterator();
        while (it2.hasNext()) {
            ((E6.AAnYcst) it2.next()).eLbhX59K();
        }
    }

    public final Object rjljd6i(Continuation continuation) {
        Object objRjljd6i = this.zDWsfFRp.rjljd6i(continuation);
        return objRjljd6i == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRjljd6i : Unit.INSTANCE;
    }

    public final E6.AAnYcst uTIfLNK0() {
        Object next;
        Iterator it2 = this.aXYSYCVY.iterator();
        while (it2.hasNext()) {
            next = it2.next();
            if (((E6.AAnYcst) next) instanceof com.paytm.scannerx.analyzer.camera.image.MY3jR) {
                return (E6.AAnYcst) next;
            }
        }
        next = null;
        return (E6.AAnYcst) next;
    }

    public final E6.AAnYcst.MY3jR uYRSwDm(LNd998w lNd998w) {
        return this.eLbhX59K.eszJ2B0a(lNd998w, this.ivfTYNl);
    }

    public final void zPJpxWz() {
        if (this.zDWsfFRp.yxejkub()) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Result.m429constructorimpl(Boolean.valueOf(this.zDWsfFRp.uYRSwDm(Unit.INSTANCE)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }
}
