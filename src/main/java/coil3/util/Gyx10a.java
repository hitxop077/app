package coil3.util;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Gyx10a {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements androidx.lifecycle.N1vNRFSd {
        public final /* synthetic */ kotlinx.coroutines.SFMiYa njNibPNp;

        public AAnYcst(kotlinx.coroutines.SFMiYa sFMiYa) {
            this.njNibPNp = sFMiYa;
        }

        @Override // androidx.lifecycle.N1vNRFSd
        public void onStart(androidx.lifecycle.RkdvoZ rkdvoZ) {
            kotlinx.coroutines.SFMiYa sFMiYa = this.njNibPNp;
            Result.Companion companion = Result.INSTANCE;
            sFMiYa.resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Gyx10a.eszJ2B0a(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0092  */
    /* JADX WARN: Code duplicated, block: B:39:0x009e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, coil3.util.Gyx10a$AAnYcst, java.lang.Object] */
    public static final Object eszJ2B0a(androidx.lifecycle.VI3TfJlk vI3TfJlk, Continuation continuation) throws Throwable {
        MY3jR mY3jR;
        androidx.lifecycle.VI3TfJlk vI3TfJlk2;
        Ref.ObjectRef objectRef;
        Throwable th2;
        androidx.lifecycle.LksRT6 lksRT6;
        androidx.lifecycle.LksRT6 lksRT7;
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
        Object obj = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) mY3jR.L$1;
            vI3TfJlk2 = (androidx.lifecycle.VI3TfJlk) mY3jR.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                lksRT7 = (androidx.lifecycle.LksRT6) objectRef.element;
                if (lksRT7 != null) {
                    vI3TfJlk2.zDWsfFRp(lksRT7);
                }
                return Unit.INSTANCE;
            } catch (Throwable th3) {
                th2 = th3;
                lksRT6 = (androidx.lifecycle.LksRT6) objectRef.element;
                if (lksRT6 != null) {
                    vI3TfJlk2.zDWsfFRp(lksRT6);
                }
                throw th2;
            }
        }
        ResultKt.throwOnFailure(obj);
        if (vI3TfJlk.aXYSYCVY().isAtLeast(androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED)) {
            return Unit.INSTANCE;
        }
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        try {
            mY3jR.L$0 = vI3TfJlk;
            mY3jR.L$1 = objectRef2;
            mY3jR.label = 1;
            kotlinx.coroutines.VI3TfJlk vI3TfJlk3 = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(mY3jR), 1);
            vI3TfJlk3.z3luKc();
            ?? aAnYcst = new AAnYcst(vI3TfJlk3);
            objectRef2.element = aAnYcst;
            Intrinsics.checkNotNull(aAnYcst);
            vI3TfJlk.eszJ2B0a((androidx.lifecycle.LksRT6) aAnYcst);
            Object objSMxPLer = vI3TfJlk3.sMxPLer();
            if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(mY3jR);
            }
            if (objSMxPLer == coroutine_suspended) {
                return coroutine_suspended;
            }
            vI3TfJlk2 = vI3TfJlk;
            objectRef = objectRef2;
            lksRT7 = (androidx.lifecycle.LksRT6) objectRef.element;
            if (lksRT7 != null) {
                vI3TfJlk2.zDWsfFRp(lksRT7);
            }
            return Unit.INSTANCE;
        } catch (Throwable th4) {
            vI3TfJlk2 = vI3TfJlk;
            objectRef = objectRef2;
            th2 = th4;
            lksRT6 = (androidx.lifecycle.LksRT6) objectRef.element;
            if (lksRT6 != null) {
                vI3TfJlk2.zDWsfFRp(lksRT6);
            }
            throw th2;
        }
    }
}
