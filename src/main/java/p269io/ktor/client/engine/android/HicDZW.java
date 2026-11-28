package p269io.ktor.client.engine.android;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DfHk7;
import p269io.ktor.client.plugins.EY5bX;
import p269io.ktor.client.plugins.RNKsLmd;
import p269io.ktor.client.plugins.ZKBAd;
import p269io.ktor.utils.io.LNd998w;
import p269io.ktor.utils.io.jvm.javaio.RFQ3AA8;
import p317ka.N1vNRFSd;
import p409na.PGzD6265;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class HicDZW {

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
            return HicDZW.ivfTYNl(null, null, null, this);
        }
    }

    public static final boolean aXYSYCVY(Throwable th2) {
        if (th2 instanceof SocketTimeoutException) {
            return true;
        }
        if (th2 instanceof ConnectException) {
            String message = th2.getMessage();
            if (message != null ? StringsKt.contains$default((CharSequence) message, (CharSequence) "timed out", false, 2, (Object) null) : false) {
                return true;
            }
        }
        return false;
    }

    public static final void eLbhX59K(HttpURLConnection httpURLConnection, EY5bX eY5bX) {
        Long lELbhX59K = eY5bX.eLbhX59K();
        if (lELbhX59K != null) {
            long jLongValue = lELbhX59K.longValue();
            if (jLongValue != LongCompanionObject.MAX_VALUE) {
                if (httpURLConnection.getConnectTimeout() == 0 || httpURLConnection.getConnectTimeout() > jLongValue) {
                    httpURLConnection.setConnectTimeout(RNKsLmd.q1ORKN(jLongValue));
                }
            }
        }
    }

    public static final LNd998w eszJ2B0a(HttpURLConnection httpURLConnection, int i10, CoroutineContext callContext) {
        LNd998w lNd998wEszJ2B0a;
        Intrinsics.checkNotNullParameter(httpURLConnection, "<this>");
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        PGzD6265.MY3jR mY3jR = PGzD6265.gmzPK;
        if (CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(mY3jR.eTQUrp().cn2fu()), Integer.valueOf(mY3jR.bsO5Vo().cn2fu())}).contains(Integer.valueOf(i10))) {
            return LNd998w.eszJ2B0a.eszJ2B0a();
        }
        BufferedInputStream bufferedInputStream = null;
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (inputStream != null) {
                bufferedInputStream = inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream, 8192);
            }
        } catch (IOException unused) {
            InputStream errorStream = httpURLConnection.getErrorStream();
            if (errorStream != null) {
                bufferedInputStream = errorStream instanceof BufferedInputStream ? (BufferedInputStream) errorStream : new BufferedInputStream(errorStream, 8192);
            }
        }
        return (bufferedInputStream == null || (lNd998wEszJ2B0a = RFQ3AA8.eszJ2B0a(bufferedInputStream, callContext, p529ra.MY3jR.eszJ2B0a())) == null) ? LNd998w.eszJ2B0a.eszJ2B0a() : lNd998wEszJ2B0a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object ivfTYNl(HttpURLConnection httpURLConnection, N1vNRFSd n1vNRFSd, Function1 function1, Continuation continuation) {
        MY3jR mY3jR;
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
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                return function1.invoke(httpURLConnection);
            } catch (Throwable th2) {
                th = th2;
                mY3jR.L$0 = n1vNRFSd;
                mY3jR.L$1 = th;
                mY3jR.label = 1;
                if (DfHk7.eszJ2B0a(mY3jR) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            th = (Throwable) mY3jR.L$1;
            n1vNRFSd = (N1vNRFSd) mY3jR.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (aXYSYCVY(th)) {
            throw RNKsLmd.eLbhX59K(n1vNRFSd, th);
        }
        throw th;
    }

    public static final void zDWsfFRp(HttpURLConnection httpURLConnection, N1vNRFSd requestData) {
        Intrinsics.checkNotNullParameter(httpURLConnection, "<this>");
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        EY5bX eY5bX = (EY5bX) requestData.eLbhX59K(ZKBAd.eszJ2B0a);
        if (eY5bX != null) {
            Long lAXYSYCVY = eY5bX.aXYSYCVY();
            if (lAXYSYCVY != null) {
                httpURLConnection.setConnectTimeout(RNKsLmd.q1ORKN(lAXYSYCVY.longValue()));
            }
            Long lZDWsfFRp = eY5bX.zDWsfFRp();
            if (lZDWsfFRp != null) {
                httpURLConnection.setReadTimeout(RNKsLmd.q1ORKN(lZDWsfFRp.longValue()));
            }
            eLbhX59K(httpURLConnection, eY5bX);
        }
    }
}
