package net.one97.paytm.oauth.sprint.login.layout;

import com.paytm.sprint.sdk.ResponseResult;
import com.paytm.sprint.sdk.sdui.dependencies.HttpClient;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class IGWlX implements HttpClient {
    public final String aXYSYCVY;
    public final Function1 eLbhX59K;
    public final HttpClient eszJ2B0a;
    public final VVpVRy zDWsfFRp;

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
            return IGWlX.this.get(null, null, this);
        }
    }

    public IGWlX(HttpClient delegate, String gatedUrl, Function1 gate, VVpVRy reporter) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(gatedUrl, "gatedUrl");
        Intrinsics.checkNotNullParameter(gate, "gate");
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        this.eszJ2B0a = delegate;
        this.aXYSYCVY = gatedUrl;
        this.eLbhX59K = gate;
        this.zDWsfFRp = reporter;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.sprint.sdk.sdui.dependencies.HttpClient
    public Object get(String str, Map map, Continuation continuation) {
        MY3jR mY3jR;
        IGWlX iGWlX;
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
            HttpClient httpClient = this.eszJ2B0a;
            mY3jR.L$0 = this;
            mY3jR.L$1 = str;
            mY3jR.label = 1;
            obj = httpClient.get(str, map, mY3jR);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            iGWlX = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) mY3jR.L$1;
            iGWlX = (IGWlX) mY3jR.L$0;
            ResultKt.throwOnFailure(obj);
        }
        ResponseResult responseResult = (ResponseResult) obj;
        String str2 = (String) responseResult.getOrNull();
        Gyx10a gyx10a = (!Intrinsics.areEqual(str, iGWlX.aXYSYCVY) || str2 == null) ? null : (Gyx10a) iGWlX.eLbhX59K.invoke(str2);
        if (gyx10a == null || (gyx10a instanceof Gyx10a.MY3jR)) {
            return responseResult;
        }
        iGWlX.zDWsfFRp.eszJ2B0a(SFMiYa.NETWORK, str, gyx10a);
        return ResponseResult.INSTANCE.failure(new VI3TfJlk(gyx10a));
    }

    @Override // com.paytm.sprint.sdk.sdui.dependencies.HttpClient
    public Object post(String str, String str2, Map map, Continuation continuation) {
        return this.eszJ2B0a.post(str, str2, map, continuation);
    }
}
