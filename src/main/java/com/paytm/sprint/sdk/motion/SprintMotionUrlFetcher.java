package com.paytm.sprint.sdk.motion;

import com.paytm.sprint.sdk.ResponseResult;
import com.paytm.sprint.sdk.SprintConfig;
import com.paytm.sprint.sdk.SprintSDK;
import com.paytm.sprint.sdk.network.NetworkRequest;
import com.paytm.sprint.sdk.network.SprintNetworkBinaryUnsupportedException;
import com.paytm.sprint.sdk.network.SprintNetworkDelegate;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/paytm/sprint/sdk/motion/SprintMotionUrlFetcher;", "", "<init>", "()V", "fetchUrlBytes", "", "url", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SprintMotionUrlFetcher {
    public static final int $stable = 0;
    public static final SprintMotionUrlFetcher INSTANCE = new SprintMotionUrlFetcher();

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.motion.SprintMotionUrlFetcher$fetchUrlBytes$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.paytm.sprint.sdk.motion.SprintMotionUrlFetcher", f = "SprintMotionUrlFetcher.kt", i = {0}, l = {19, 30}, m = "fetchUrlBytes", n = {"url"}, s = {"L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SprintMotionUrlFetcher.this.fetchUrlBytes(null, this);
        }
    }

    private SprintMotionUrlFetcher() {
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00cc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchUrlBytes(String str, Continuation<? super byte[]> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Object objM429constructorimpl;
        Object objPlatformRawMotionUrlFetch;
        Object objM429constructorimpl2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objExecuteBinary = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = anonymousClass1.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objExecuteBinary);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    SprintConfig config = SprintSDK.INSTANCE.getConfig();
                    objM429constructorimpl2 = Result.m429constructorimpl(config != null ? config.getNetworkDelegate() : null);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m435isFailureimpl(objM429constructorimpl2)) {
                    objM429constructorimpl2 = null;
                }
                SprintNetworkDelegate sprintNetworkDelegate = (SprintNetworkDelegate) objM429constructorimpl2;
                if (sprintNetworkDelegate != null) {
                    NetworkRequest networkRequest = NetworkRequest.Companion.get$default(NetworkRequest.INSTANCE, str, null, 2, null);
                    anonymousClass1.L$0 = str;
                    anonymousClass1.label = 1;
                    objExecuteBinary = sprintNetworkDelegate.executeBinary(networkRequest, anonymousClass1);
                    if (objExecuteBinary == coroutine_suspended) {
                    }
                } else {
                    anonymousClass1.L$0 = null;
                    anonymousClass1.label = 2;
                    objPlatformRawMotionUrlFetch = SprintMotionUrlFetcher_androidKt.platformRawMotionUrlFetch(str, anonymousClass1);
                    if (objPlatformRawMotionUrlFetch != coroutine_suspended) {
                        return objPlatformRawMotionUrlFetch;
                    }
                }
                return coroutine_suspended;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objExecuteBinary);
                return objExecuteBinary;
            }
            str = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objExecuteBinary);
            objM429constructorimpl = Result.m429constructorimpl((ResponseResult) objExecuteBinary);
        } catch (Throwable th3) {
            Result.Companion companion3 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        ResponseResult responseResult = (ResponseResult) objM429constructorimpl;
        if (responseResult instanceof ResponseResult.Success) {
            return ((ResponseResult.Success) responseResult).getData();
        }
        if (responseResult instanceof ResponseResult.Failure) {
            ResponseResult.Failure failure = (ResponseResult.Failure) responseResult;
            if (!(failure.getError() instanceof SprintNetworkBinaryUnsupportedException)) {
                throw failure.getError();
            }
        } else if (responseResult != null) {
            throw new NoWhenBranchMatchedException();
        }
        anonymousClass1.L$0 = null;
        anonymousClass1.label = 2;
        objPlatformRawMotionUrlFetch = SprintMotionUrlFetcher_androidKt.platformRawMotionUrlFetch(str, anonymousClass1);
        if (objPlatformRawMotionUrlFetch != coroutine_suspended) {
            return coroutine_suspended;
        }
        return objPlatformRawMotionUrlFetch;
    }
}
