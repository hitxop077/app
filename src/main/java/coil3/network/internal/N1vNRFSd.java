package coil3.network.internal;

import coil3.network.Gyx10a;
import coil3.network.VI3TfJlk;
import coil3.network.VVpVRy;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n0wir8t.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class N1vNRFSd {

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
            return N1vNRFSd.ivfTYNl(null, this);
        }
    }

    public static final VVpVRy.MY3jR aXYSYCVY(VVpVRy.MY3jR mY3jR, String str) {
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, ':', 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            throw new IllegalArgumentException(("Unexpected header: " + str).toString());
        }
        String strSubstring = str.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String string = StringsKt.trim((CharSequence) strSubstring).toString();
        String strSubstring2 = str.substring(iIndexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        mY3jR.eszJ2B0a(string, strSubstring2);
        return mY3jR;
    }

    public static final void eLbhX59K(AutoCloseable autoCloseable) {
        try {
            U080F.eszJ2B0a(autoCloseable);
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final void eszJ2B0a(coil3.disk.MY3jR.AAnYcst aAnYcst) {
        try {
            aAnYcst.abort();
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object ivfTYNl(Gyx10a gyx10a, Continuation continuation) {
        MY3jR mY3jR;
        AutoCloseable autoCloseable;
        Throwable th2;
        AutoCloseable autoCloseable2;
        p090cr.XbU7b xbU7b;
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
            xbU7b = (p090cr.N1vNRFSd) mY3jR.L$1;
            autoCloseable = (AutoCloseable) mY3jR.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                autoCloseable2 = autoCloseable;
                AutoCloseableKt.closeFinally(autoCloseable2, null);
                return xbU7b;
            } catch (Throwable th3) {
                th2 = th3;
                try {
                    throw th2;
                } catch (Throwable th4) {
                    AutoCloseableKt.closeFinally(autoCloseable, th2);
                    throw th4;
                }
            }
        }
        ResultKt.throwOnFailure(obj);
        try {
            p090cr.XbU7b n1vNRFSd = new p090cr.N1vNRFSd();
            mY3jR.L$0 = gyx10a;
            mY3jR.L$1 = n1vNRFSd;
            mY3jR.label = 1;
            if (gyx10a.pOWyalWZ(n1vNRFSd, mY3jR) == coroutine_suspended) {
                return coroutine_suspended;
            }
            autoCloseable2 = gyx10a;
            xbU7b = n1vNRFSd;
            AutoCloseableKt.closeFinally(autoCloseable2, null);
            return xbU7b;
        } catch (Throwable th5) {
            autoCloseable = gyx10a;
            th2 = th5;
            throw th2;
        }
    }

    public static final Gyx10a osx7Pl0E(VI3TfJlk vI3TfJlk) {
        Gyx10a gyx10aELbhX59K = vI3TfJlk.eLbhX59K();
        if (gyx10aELbhX59K != null) {
            return gyx10aELbhX59K;
        }
        throw new IllegalStateException("body == null");
    }

    public static final VVpVRy zDWsfFRp(VVpVRy vVpVRy, VVpVRy vVpVRy2) {
        VVpVRy.MY3jR mY3jRZDWsfFRp = vVpVRy.zDWsfFRp();
        for (Map.Entry entry : vVpVRy2.aXYSYCVY().entrySet()) {
            mY3jRZDWsfFRp.zDWsfFRp((String) entry.getKey(), (List) entry.getValue());
        }
        return mY3jRZDWsfFRp.aXYSYCVY();
    }
}
