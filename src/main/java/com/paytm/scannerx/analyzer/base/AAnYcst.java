package com.paytm.scannerx.analyzer.base;

import androidx.camera.core.LNd998w;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HUx1xD;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import nuw20tz.CWlPQz9u;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst implements CWlPQz9u.MY3jR {
    public final QLaNltKD eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ RFQ3AA8 $oneTimeClosableProxy;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(RFQ3AA8 rfq3aa8, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$oneTimeClosableProxy = rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new MY3jR(this.$oneTimeClosableProxy, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AAnYcst aAnYcst = AAnYcst.this;
                RFQ3AA8 rfq3aa8 = this.$oneTimeClosableProxy;
                this.label = 1;
                if (aAnYcst.dUI84(rfq3aa8, this) == coroutine_suspended) {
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

    public AAnYcst(UjGBKKw dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.eszJ2B0a = YcaGN.eszJ2B0a(dispatcher.plus(S104V.aXYSYCVY(null, 1, null)).plus(Q6.MY3jR.eszJ2B0a()));
    }

    public static final Unit osx7Pl0E(RFQ3AA8 rfq3aa8, Throwable th2) {
        rfq3aa8.close();
        return Unit.INSTANCE;
    }

    public abstract Object dUI84(LNd998w lNd998w, Continuation continuation);

    public final void oZ7qYn() {
        HUx1xD.zPJpxWz(this.eszJ2B0a.getCoroutineContext(), null, 1, null);
    }

    @Override // nuw20tz.CWlPQz9u.MY3jR
    public final void zDWsfFRp(LNd998w image) {
        Intrinsics.checkNotNullParameter(image, "image");
        final RFQ3AA8 rfq3aa8 = new RFQ3AA8(image);
        Lx1jI.zDWsfFRp(this.eszJ2B0a, null, null, new MY3jR(rfq3aa8, null), 3, null).q1ORKN(new Function1() { // from class: com.paytm.scannerx.analyzer.base.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AAnYcst.osx7Pl0E(rfq3aa8, (Throwable) obj);
            }
        });
    }
}
