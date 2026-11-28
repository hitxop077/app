package com.paytm.sprint.sdk.delegates;

import com.paytm.sprint.sdk.ResponseResult;
import com.paytm.sprint.sdk.platform.PlatformContext;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function5;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R£\u0001\u0010\u0006\u001a\u0092\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0087\u0001\u0012\u0084\u0001\b\u0001\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0010\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/paytm/sprint/sdk/delegates/SprintDataProvider;", "", "providerKey", "", "getProviderKey", "()Ljava/lang/String;", "methodHandlers", "", "Lkotlin/Function5;", "Lcom/paytm/sprint/sdk/platform/PlatformContext;", "Lkotlin/ParameterName;", "name", "context", "args", "Lkotlinx/serialization/json/JsonElement;", "input", "source", "Lkotlin/coroutines/Continuation;", "Lcom/paytm/sprint/sdk/ResponseResult;", "Lcom/paytm/sprint/sdk/delegates/DataProviderPayload;", "getMethodHandlers", "()Ljava/util/Map;", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SprintDataProvider {
    Map<String, Function5<PlatformContext, Map<String, String>, JsonElement, JsonElement, Continuation<? super ResponseResult<DataProviderPayload>>, Object>> getMethodHandlers();

    String getProviderKey();
}
