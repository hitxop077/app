package androidx.compose.ui;

import androidx.camera.view.H8UuVVi;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.FtzTzIH2;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Gyx10a {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ AtomicReference<MY3jR> $arg0;
        final /* synthetic */ Function2<Object, Continuation<Object>, Object> $session;
        final /* synthetic */ Function1<QLaNltKD, Object> $sessionInitializer;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function1<? super QLaNltKD, Object> function1, AtomicReference<MY3jR> atomicReference, Function2<Object, ? super Continuation<Object>, ? extends Object> function2, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$sessionInitializer = function1;
            this.$arg0 = atomicReference;
            this.$session = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$sessionInitializer, this.$arg0, this.$session, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            MY3jR mY3jR;
            IDClkQ0 iDClkQ0EszJ2B0a;
            MY3jR mY3jR2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
                    mY3jR = new MY3jR(FtzTzIH2.yxejkub(qLaNltKD.getCoroutineContext()), this.$sessionInitializer.invoke(qLaNltKD));
                    MY3jR andSet = this.$arg0.getAndSet(mY3jR);
                    if (andSet != null && (iDClkQ0EszJ2B0a = andSet.eszJ2B0a()) != null) {
                        this.L$0 = mY3jR;
                        this.label = 1;
                        if (FtzTzIH2.dUI84(iDClkQ0EszJ2B0a, this) != coroutine_suspended) {
                        }
                    }
                    return coroutine_suspended;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mY3jR2 = (MY3jR) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        H8UuVVi.eszJ2B0a(this.$arg0, mY3jR2, null);
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        H8UuVVi.eszJ2B0a(this.$arg0, mY3jR2, null);
                        throw th;
                    }
                }
                mY3jR = (MY3jR) this.L$0;
                ResultKt.throwOnFailure(obj);
                Function2<Object, Continuation<Object>, Object> function2 = this.$session;
                Object objAXYSYCVY = mY3jR.aXYSYCVY();
                this.L$0 = mY3jR;
                this.label = 2;
                obj = function2.invoke(objAXYSYCVY, this);
                if (obj != coroutine_suspended) {
                    mY3jR2 = mY3jR;
                    H8UuVVi.eszJ2B0a(this.$arg0, mY3jR2, null);
                    return obj;
                }
                return coroutine_suspended;
            } catch (Throwable th3) {
                th = th3;
                mY3jR2 = mY3jR;
                H8UuVVi.eszJ2B0a(this.$arg0, mY3jR2, null);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<Object> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final Object aXYSYCVY;
        public final IDClkQ0 eszJ2B0a;

        public MY3jR(IDClkQ0 iDClkQ0, Object obj) {
            this.eszJ2B0a = iDClkQ0;
            this.aXYSYCVY = obj;
        }

        public final Object aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final IDClkQ0 eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    public static final Object eLbhX59K(AtomicReference atomicReference) {
        MY3jR mY3jR = (MY3jR) atomicReference.get();
        if (mY3jR != null) {
            return mY3jR.aXYSYCVY();
        }
        return null;
    }

    public static AtomicReference eszJ2B0a() {
        return aXYSYCVY(new AtomicReference(null));
    }

    public static final Object zDWsfFRp(AtomicReference atomicReference, Function1 function1, Function2 function2, Continuation continuation) {
        return YcaGN.dUI84(new AAnYcst(function1, atomicReference, function2, null), continuation);
    }

    public static AtomicReference aXYSYCVY(AtomicReference atomicReference) {
        return atomicReference;
    }
}
