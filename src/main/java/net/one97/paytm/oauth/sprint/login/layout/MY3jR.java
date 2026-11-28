package net.one97.paytm.oauth.sprint.login.layout;

import com.paytm.sprint.sdk.ResponseResult;
import com.paytm.sprint.sdk.cache.CacheDataResponse;
import com.paytm.sprint.sdk.cache.CacheRequest;
import com.paytm.sprint.sdk.cache.CacheType;
import com.paytm.sprint.sdk.sdui.dependencies.CacheService;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR implements CacheService {
    public final String aXYSYCVY;
    public final Function1 eLbhX59K;
    public final CacheService eszJ2B0a;
    public final Function1 ivfTYNl;
    public final VVpVRy zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.fetch(null, this);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.oauth.sprint.login.layout.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1711MY3jR extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C1711MY3jR(Continuation<? super C1711MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.eLbhX59K(this);
        }
    }

    public MY3jR(CacheService delegate, String gatedUrl, Function1 gate, VVpVRy reporter, Function1 readBundledFallback) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(gatedUrl, "gatedUrl");
        Intrinsics.checkNotNullParameter(gate, "gate");
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        Intrinsics.checkNotNullParameter(readBundledFallback, "readBundledFallback");
        this.eszJ2B0a = delegate;
        this.aXYSYCVY = gatedUrl;
        this.eLbhX59K = gate;
        this.zDWsfFRp = reporter;
        this.ivfTYNl = readBundledFallback;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eLbhX59K(Continuation continuation) {
        C1711MY3jR c1711MY3jR;
        ResponseResult.Companion companion;
        if (continuation instanceof C1711MY3jR) {
            c1711MY3jR = (C1711MY3jR) continuation;
            int i10 = c1711MY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1711MY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                c1711MY3jR = new C1711MY3jR(continuation);
            }
        } else {
            c1711MY3jR = new C1711MY3jR(continuation);
        }
        Object obj = c1711MY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c1711MY3jR.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                ResponseResult.Companion companion2 = ResponseResult.INSTANCE;
                Function1 function1 = this.ivfTYNl;
                c1711MY3jR.L$0 = companion2;
                c1711MY3jR.label = 1;
                Object objInvoke = function1.invoke(c1711MY3jR);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                companion = companion2;
                obj = objInvoke;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion = (ResponseResult.Companion) c1711MY3jR.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return companion.success(new CacheDataResponse((String) obj, CacheType.BUNDLE));
        } catch (CancellationException e10) {
            throw e10;
        } catch (Exception e11) {
            return ResponseResult.INSTANCE.failure(e11);
        }
    }

    public final boolean eszJ2B0a(ResponseResult responseResult) {
        String jsonBody;
        CacheDataResponse cacheDataResponse = (CacheDataResponse) responseResult.getOrNull();
        if (cacheDataResponse == null || (jsonBody = cacheDataResponse.getJsonBody()) == null) {
            return false;
        }
        Gyx10a gyx10a = (Gyx10a) this.eLbhX59K.invoke(jsonBody);
        boolean z10 = gyx10a instanceof Gyx10a.MY3jR;
        if (!z10) {
            this.zDWsfFRp.eszJ2B0a(SFMiYa.CACHE, this.aXYSYCVY, gyx10a);
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.sprint.sdk.sdui.dependencies.CacheService
    public Object fetch(CacheRequest cacheRequest, Continuation continuation) {
        AAnYcst aAnYcst;
        MY3jR mY3jR;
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
        Object objFetch = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objFetch);
            CacheService cacheService = this.eszJ2B0a;
            aAnYcst.L$0 = this;
            aAnYcst.L$1 = cacheRequest;
            aAnYcst.label = 1;
            objFetch = cacheService.fetch(cacheRequest, aAnYcst);
            if (objFetch != coroutine_suspended) {
                mY3jR = this;
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objFetch);
            return objFetch;
        }
        cacheRequest = (CacheRequest) aAnYcst.L$1;
        mY3jR = (MY3jR) aAnYcst.L$0;
        ResultKt.throwOnFailure(objFetch);
        ResponseResult responseResult = (ResponseResult) objFetch;
        if (!Intrinsics.areEqual(cacheRequest.getUrl(), mY3jR.aXYSYCVY) || mY3jR.eszJ2B0a(responseResult)) {
            return responseResult;
        }
        aAnYcst.L$0 = null;
        aAnYcst.L$1 = null;
        aAnYcst.label = 2;
        Object objELbhX59K = mY3jR.eLbhX59K(aAnYcst);
        return objELbhX59K == coroutine_suspended ? coroutine_suspended : objELbhX59K;
    }

    @Override // com.paytm.sprint.sdk.sdui.dependencies.CacheService
    public Object updateCache(CacheRequest cacheRequest, String str, Continuation continuation) {
        return this.eszJ2B0a.updateCache(cacheRequest, str, continuation);
    }
}
