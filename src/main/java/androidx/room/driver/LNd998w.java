package androidx.room.driver;

import androidx.room.B7egvu;
import androidx.room.DrXCNOo9;
import androidx.room.coroutines.VVpVRy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w implements B7egvu, VVpVRy {
    public B7egvu.MY3jR aXYSYCVY;
    public final androidx.room.driver.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[B7egvu.MY3jR.values().length];
            try {
                iArr[B7egvu.MY3jR.DEFERRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[B7egvu.MY3jR.IMMEDIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[B7egvu.MY3jR.EXCLUSIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR implements DrXCNOo9, VVpVRy {
        public MY3jR() {
        }

        @Override // androidx.room.XR9Xco
        public Object aXYSYCVY(String str, Function1 function1, Continuation continuation) {
            return LNd998w.this.aXYSYCVY(str, function1, continuation);
        }

        @Override // androidx.room.coroutines.VVpVRy
        public subv8.AAnYcst eszJ2B0a() {
            return LNd998w.this.eszJ2B0a();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.this.osx7Pl0E(null, null, this);
        }
    }

    public LNd998w(androidx.room.driver.MY3jR delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.eszJ2B0a = delegate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:50:0x00af  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object osx7Pl0E(B7egvu.MY3jR mY3jR, Function2 function2, Continuation continuation) throws Throwable {
        RFQ3AA8 rfq3aa8;
        Throwable th2;
        pg42gf77.RFQ3AA8 rfq3aa9;
        LNd998w lNd998w;
        androidx.room.coroutines.AAnYcst.MY3jR e10;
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
            pg42gf77.RFQ3AA8 rfq3aa8EszJ2B0a = this.eszJ2B0a.eszJ2B0a();
            if (!rfq3aa8EszJ2B0a.jG8vLKI()) {
                this.aXYSYCVY = mY3jR;
            }
            int i12 = AAnYcst.eszJ2B0a[mY3jR.ordinal()];
            if (i12 == 1) {
                rfq3aa8EszJ2B0a.cSo0B();
            } else if (i12 == 2) {
                rfq3aa8EszJ2B0a.dhljW();
            } else {
                if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                rfq3aa8EszJ2B0a.ydGaB1bU();
            }
            try {
                MY3jR mY3jR2 = new MY3jR();
                rfq3aa8.L$0 = this;
                rfq3aa8.L$1 = rfq3aa8EszJ2B0a;
                rfq3aa8.label = 1;
                Object objInvoke = function2.invoke(mY3jR2, rfq3aa8);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objInvoke;
                rfq3aa9 = rfq3aa8EszJ2B0a;
                lNd998w = this;
            } catch (androidx.room.coroutines.AAnYcst.MY3jR e11) {
                e10 = e11;
                rfq3aa9 = rfq3aa8EszJ2B0a;
                lNd998w = this;
                Object result = e10.getResult();
                rfq3aa9.pYrsb();
                if (!rfq3aa9.jG8vLKI()) {
                    lNd998w.aXYSYCVY = null;
                }
                return result;
            } catch (Throwable th3) {
                th2 = th3;
                rfq3aa9 = rfq3aa8EszJ2B0a;
                lNd998w = this;
                rfq3aa9.pYrsb();
                if (!rfq3aa9.jG8vLKI()) {
                    lNd998w.aXYSYCVY = null;
                }
                throw th2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rfq3aa9 = (pg42gf77.RFQ3AA8) rfq3aa8.L$1;
            lNd998w = (LNd998w) rfq3aa8.L$0;
            try {
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th4) {
                    th2 = th4;
                    rfq3aa9.pYrsb();
                    if (!rfq3aa9.jG8vLKI()) {
                        lNd998w.aXYSYCVY = null;
                    }
                    throw th2;
                }
            } catch (androidx.room.coroutines.AAnYcst.MY3jR e12) {
                e10 = e12;
                Object result2 = e10.getResult();
                rfq3aa9.pYrsb();
                if (!rfq3aa9.jG8vLKI()) {
                    lNd998w.aXYSYCVY = null;
                }
                return result2;
            }
        }
        rfq3aa9.i8UtiT();
        rfq3aa9.pYrsb();
        if (!rfq3aa9.jG8vLKI()) {
            lNd998w.aXYSYCVY = null;
        }
        return obj;
    }

    @Override // androidx.room.XR9Xco
    public Object aXYSYCVY(String str, Function1 function1, Continuation continuation) {
        N1vNRFSd n1vNRFSdIqeJCB = this.eszJ2B0a.iqeJCB(str);
        try {
            Object objInvoke = function1.invoke(n1vNRFSdIqeJCB);
            AutoCloseableKt.closeFinally(n1vNRFSdIqeJCB, null);
            return objInvoke;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                AutoCloseableKt.closeFinally(n1vNRFSdIqeJCB, th2);
                throw th3;
            }
        }
    }

    @Override // androidx.room.B7egvu
    public Object eLbhX59K(B7egvu.MY3jR mY3jR, Function2 function2, Continuation continuation) {
        return osx7Pl0E(mY3jR, function2, continuation);
    }

    @Override // androidx.room.coroutines.VVpVRy
    public subv8.AAnYcst eszJ2B0a() {
        return this.eszJ2B0a;
    }

    @Override // androidx.room.B7egvu
    public Object zDWsfFRp(Continuation continuation) {
        return Boxing.boxBoolean(this.eszJ2B0a.eszJ2B0a().jG8vLKI());
    }
}
