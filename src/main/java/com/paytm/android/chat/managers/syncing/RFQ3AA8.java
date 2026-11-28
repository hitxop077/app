package com.paytm.android.chat.managers.syncing;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.eLbhX59K(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends MY3jR {
            public AAnYcst() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.paytm.android.chat.managers.syncing.RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1001MY3jR extends MY3jR {
            public final Throwable eszJ2B0a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1001MY3jR(Throwable reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.eszJ2B0a = reason;
            }

            public final Throwable eszJ2B0a() {
                return this.eszJ2B0a;
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public abstract Object aXYSYCVY(Continuation continuation);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final /* synthetic */ Object eLbhX59K(Continuation continuation) {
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
        Object objAXYSYCVY = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objAXYSYCVY);
                aAnYcst.label = 1;
                objAXYSYCVY = aXYSYCVY(aAnYcst);
                if (objAXYSYCVY == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objAXYSYCVY);
            }
            return (MY3jR) objAXYSYCVY;
        } catch (Exception e10) {
            return new MY3jR.C1001MY3jR(e10);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof RFQ3AA8) {
            return Intrinsics.areEqual(ivfTYNl(), ((RFQ3AA8) obj).ivfTYNl());
        }
        return false;
    }

    public abstract boolean eszJ2B0a();

    public int hashCode() {
        return (zDWsfFRp().hashCode() * 31) + ivfTYNl().hashCode();
    }

    public abstract String ivfTYNl();

    public abstract String zDWsfFRp();
}
