package androidx.paging;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AliKj1I {
    public final CWlPQz9u aXYSYCVY;
    public final N1vNRFSd eLbhX59K;
    public final kotlinx.coroutines.QLaNltKD eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function3 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AliKj1I.this.zDWsfFRp();
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
            return AliKj1I.this.new AAnYcst(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AliKj1I.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AliKj1I.this.zDWsfFRp();
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        public RFQ3AA8() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final RNKsLmd.AAnYcst invoke() {
            return AliKj1I.this.eLbhX59K.osx7Pl0E();
        }
    }

    public AliKj1I(kotlinx.coroutines.QLaNltKD scope, CWlPQz9u parent, androidx.paging.RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.eszJ2B0a = scope;
        this.aXYSYCVY = parent;
        this.eLbhX59K = new N1vNRFSd(parent.zDWsfFRp(), scope);
    }

    public final CWlPQz9u aXYSYCVY() {
        return new CWlPQz9u(kotlinx.coroutines.flow.Lx1jI.m7KrVcu(kotlinx.coroutines.flow.Lx1jI.hOK23P5(this.eLbhX59K.dUI84(), new MY3jR(null)), new AAnYcst(null)), this.aXYSYCVY.osx7Pl0E(), this.aXYSYCVY.ivfTYNl(), new RFQ3AA8());
    }

    public final Object eLbhX59K(Continuation continuation) {
        this.eLbhX59K.ivfTYNl();
        return Unit.INSTANCE;
    }

    public final androidx.paging.RFQ3AA8 zDWsfFRp() {
        return null;
    }
}
