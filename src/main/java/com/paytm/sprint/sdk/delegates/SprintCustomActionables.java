package com.paytm.sprint.sdk.delegates;

import com.paytm.sprint.sdk.ResponseResult;
import com.paytm.sprint.sdk.platform.PlatformContext;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005RV\u0010\u0006\u001aF\u0012\u0004\u0012\u00020\u0003\u0012<\u0012:\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/paytm/sprint/sdk/delegates/SprintCustomActionables;", "", "delegateKey", "", "getDelegateKey", "()Ljava/lang/String;", "methodHandlers", "", "Lkotlin/Function3;", "Lcom/paytm/sprint/sdk/platform/PlatformContext;", "Lkotlin/coroutines/Continuation;", "Lcom/paytm/sprint/sdk/ResponseResult;", "getMethodHandlers", "()Ljava/util/Map;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SprintCustomActionables {
    String getDelegateKey();

    Map<String, Function3<PlatformContext, Map<String, String>, Continuation<? super ResponseResult<? extends Object>>, Object>> getMethodHandlers();
}
