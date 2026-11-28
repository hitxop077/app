package net.one97.paytm.nativesdk.paymethods.datasource;

import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.network.GenericApiContinuationHandlingCallback;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0094\u0001\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00152(\b\u0002\u0010\u0016\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0017j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\u0018J\u0080\u0001\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152&\u0010\u0016\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0017j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\u0018¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/datasource/GenericApiCall;", "", "<init>", "()V", "genericApiCall", "", "baseUrl", "", "requestBodyJson", "model", "Lnet/one97/paytm/common/entity/IJRDataModel;", "callback", "Lnet/one97/paytm/nativesdk/network/GenericApiContinuationHandlingCallback;", "headers", "", "isAuthQueryParam", "", "timeout", "", "retry", "methodType", "Lcom/paytm/network/CJRCommonNetworkCall$MethodType;", "requestQueryParams", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getCJRCommonNetworkCall", "Lcom/paytm/network/CJRCommonNetworkCall;", "url", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GenericApiCall {
    public static final int $stable = 0;
    public static final GenericApiCall INSTANCE = new GenericApiCall();

    private GenericApiCall() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void genericApiCall$default(GenericApiCall genericApiCall, String str, String str2, IJRDataModel iJRDataModel, GenericApiContinuationHandlingCallback genericApiContinuationHandlingCallback, Map map, boolean z10, int i10, int i11, CJRCommonNetworkCall.MethodType methodType, HashMap map2, int i12, Object obj) {
        if ((i12 & 16) != 0) {
            map = null;
        }
        if ((i12 & 32) != 0) {
            z10 = false;
        }
        if ((i12 & 64) != 0) {
            i10 = 2500;
        }
        if ((i12 & 128) != 0) {
            i11 = 2;
        }
        if ((i12 & 256) != 0) {
            methodType = CJRCommonNetworkCall.MethodType.POST;
        }
        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            map2 = null;
        }
        genericApiCall.genericApiCall(str, str2, iJRDataModel, genericApiContinuationHandlingCallback, map, z10, i10, i11, methodType, map2);
    }

    public final void genericApiCall(String baseUrl, String requestBodyJson, IJRDataModel model, GenericApiContinuationHandlingCallback callback, Map<String, String> headers, boolean isAuthQueryParam, int timeout, int retry, CJRCommonNetworkCall.MethodType methodType, HashMap<String, String> requestQueryParams) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(methodType, "methodType");
        callback.performRequest(getCJRCommonNetworkCall(isAuthQueryParam ? NetworkUrlUtils.addAuthDefaultParams(PaytmSDK.getAppContext(), baseUrl) : baseUrl, requestBodyJson, headers, callback, model, timeout, retry, methodType, requestQueryParams));
    }

    public final CJRCommonNetworkCall getCJRCommonNetworkCall(String url, String requestBodyJson, Map<String, String> headers, GenericApiContinuationHandlingCallback callback, IJRDataModel model, int timeout, int retry, CJRCommonNetworkCall.MethodType methodType, HashMap<String, String> requestQueryParams) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(methodType, "methodType");
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder = new CJRCommonNetworkCallBuilder();
        cJRCommonNetworkCallBuilder.setVerticalId(CJRCommonNetworkCall.VerticalId.PAYMENTS);
        cJRCommonNetworkCallBuilder.setType(methodType);
        cJRCommonNetworkCallBuilder.setRequestBody(requestBodyJson);
        cJRCommonNetworkCallBuilder.setScreenName("payment_gateway");
        cJRCommonNetworkCallBuilder.setPaytmCommonApiListener(callback);
        cJRCommonNetworkCallBuilder.setUrl(url);
        cJRCommonNetworkCallBuilder.setModel((IJRPaytmDataModel) model);
        cJRCommonNetworkCallBuilder.setContext(PaytmSDK.getAppContext());
        cJRCommonNetworkCallBuilder.setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING);
        cJRCommonNetworkCallBuilder.setRequestHeaders(headers);
        cJRCommonNetworkCallBuilder.setRequestQueryParamsMap(requestQueryParams);
        cJRCommonNetworkCallBuilder.setTimeOut(timeout);
        cJRCommonNetworkCallBuilder.setRetryCount(retry);
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = cJRCommonNetworkCallBuilder.build();
        Intrinsics.checkNotNullExpressionValue(cJRCommonNetworkCallBuild, "build(...)");
        return cJRCommonNetworkCallBuild;
    }
}
