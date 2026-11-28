package com.paytm.scannerx.feature.barcode;

import J6.AAnYcst;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR extends com.paytm.scannerx.feature.MY3jR {
    public final com.paytm.scannerx.analyzer.camera.image.MY3jR eLbhX59K;
    public final p134eb.MY3jR ivfTYNl;
    public final UjGBKKw zDWsfFRp;

    /* JADX INFO: renamed from: com.paytm.scannerx.feature.barcode.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C1204MY3jR extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.paytm.scannerx.feature.barcode.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1205MY3jR implements JQAVH {
            public final /* synthetic */ MY3jR njNibPNp;

            public C1205MY3jR(MY3jR mY3jR) {
                this.njNibPNp = mY3jR;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AAnYcst aAnYcst, Continuation continuation) {
                this.njNibPNp.dUI84(aAnYcst);
                return Unit.INSTANCE;
            }
        }

        public C1204MY3jR(Continuation<? super C1204MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new C1204MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                HicDZW hicDZWRjljd6i = MY3jR.this.eLbhX59K.rjljd6i();
                C1205MY3jR c1205MY3jR = new C1205MY3jR(MY3jR.this);
                this.label = 1;
                if (hicDZWRjljd6i.collect(c1205MY3jR, this) == coroutine_suspended) {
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
            return ((C1204MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(com.paytm.scannerx.analyzer.camera.image.MY3jR imageBarcodeAnalyzer, UjGBKKw scannerDispatcher, p134eb.MY3jR currentEventListenerProvider) {
        super(FsJiNjAN.eszJ2B0a(Boolean.TRUE));
        Intrinsics.checkNotNullParameter(imageBarcodeAnalyzer, "imageBarcodeAnalyzer");
        Intrinsics.checkNotNullParameter(scannerDispatcher, "scannerDispatcher");
        Intrinsics.checkNotNullParameter(currentEventListenerProvider, "currentEventListenerProvider");
        this.eLbhX59K = imageBarcodeAnalyzer;
        this.zDWsfFRp = scannerDispatcher;
        this.ivfTYNl = currentEventListenerProvider;
    }

    public final void dUI84(AAnYcst aAnYcst) {
        D6.AAnYcst aAnYcst2 = (D6.AAnYcst) this.ivfTYNl.get();
        if (aAnYcst2 != null) {
            aAnYcst2.osx7Pl0E(aAnYcst);
        }
    }

    @Override // com.paytm.scannerx.feature.MY3jR
    public Object eszJ2B0a(Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(this.zDWsfFRp, new C1204MY3jR(null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }
}
