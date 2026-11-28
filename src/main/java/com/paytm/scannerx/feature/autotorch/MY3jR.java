package com.paytm.scannerx.feature.autotorch;

import D6.AAnYcst;
import M6.LNd998w;
import com.paytm.scannerx.camera.RFQ3AA8;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR extends com.paytm.scannerx.feature.MY3jR {
    public final com.paytm.scannerx.usecase.MY3jR eLbhX59K;
    public final p134eb.MY3jR ivfTYNl;
    public final RFQ3AA8 zDWsfFRp;

    /* JADX INFO: renamed from: com.paytm.scannerx.feature.autotorch.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C1200MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C1200MY3jR(Continuation<? super C1200MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.eszJ2B0a(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(LNd998w.MY3jR autoTorchFeatureConfig, com.paytm.scannerx.usecase.MY3jR awaitDarknessInImage, RFQ3AA8 cameraManager, p134eb.MY3jR currentEventListenerProvider) {
        super(autoTorchFeatureConfig.eszJ2B0a());
        Intrinsics.checkNotNullParameter(autoTorchFeatureConfig, "autoTorchFeatureConfig");
        Intrinsics.checkNotNullParameter(awaitDarknessInImage, "awaitDarknessInImage");
        Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
        Intrinsics.checkNotNullParameter(currentEventListenerProvider, "currentEventListenerProvider");
        this.eLbhX59K = awaitDarknessInImage;
        this.zDWsfFRp = cameraManager;
        this.ivfTYNl = currentEventListenerProvider;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.scannerx.feature.MY3jR
    public Object eszJ2B0a(Continuation continuation) {
        C1200MY3jR c1200MY3jR;
        MY3jR mY3jR;
        RFQ3AA8 rfq3aa8;
        MY3jR mY3jR2;
        AAnYcst aAnYcst;
        if (continuation instanceof C1200MY3jR) {
            c1200MY3jR = (C1200MY3jR) continuation;
            int i10 = c1200MY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1200MY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                c1200MY3jR = new C1200MY3jR(continuation);
            }
        } else {
            c1200MY3jR = new C1200MY3jR(continuation);
        }
        Object obj = c1200MY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c1200MY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            com.paytm.scannerx.usecase.MY3jR mY3jR3 = this.eLbhX59K;
            c1200MY3jR.L$0 = this;
            c1200MY3jR.label = 1;
            if (mY3jR3.eszJ2B0a(c1200MY3jR) != coroutine_suspended) {
                mY3jR = this;
            }
            return coroutine_suspended;
        }
        if (i11 == 1) {
            mY3jR = (MY3jR) c1200MY3jR.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rfq3aa8 = (RFQ3AA8) c1200MY3jR.L$1;
            mY3jR2 = (MY3jR) c1200MY3jR.L$0;
            ResultKt.throwOnFailure(obj);
        }
        rfq3aa8.qLLw0g(true);
        rfq3aa8.sMxPLer(new M6.MY3jR.AAnYcst.C0118MY3jR(0));
        aAnYcst = (AAnYcst) mY3jR2.ivfTYNl.get();
        if (aAnYcst != null) {
            aAnYcst.zDWsfFRp();
        }
        return Unit.INSTANCE;
        RFQ3AA8 rfq3aa9 = mY3jR.zDWsfFRp;
        c1200MY3jR.L$0 = mY3jR;
        c1200MY3jR.L$1 = rfq3aa9;
        c1200MY3jR.label = 2;
        if (rfq3aa9.oZ7qYn(c1200MY3jR) != coroutine_suspended) {
            rfq3aa8 = rfq3aa9;
            mY3jR2 = mY3jR;
            rfq3aa8.qLLw0g(true);
            rfq3aa8.sMxPLer(new M6.MY3jR.AAnYcst.C0118MY3jR(0));
            aAnYcst = (AAnYcst) mY3jR2.ivfTYNl.get();
            if (aAnYcst != null) {
                aAnYcst.zDWsfFRp();
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
