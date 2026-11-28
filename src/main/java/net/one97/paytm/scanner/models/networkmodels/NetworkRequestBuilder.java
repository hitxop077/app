package net.one97.paytm.scanner.models.networkmodels;

import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 $2\u00020\u0001:\u0001$B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0012¢\u0006\u0004\b\u0006\u0010\bJ\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0010J\u001a\u0010\u0011\u001a\u00020\u00002\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u0013J\u001c\u0010\u0014\u001a\u00020\u00002\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0013J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\rJ\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\rJ\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010!\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 J\b\u0010\"\u001a\u0004\u0018\u00010#R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lnet/one97/paytm/scanner/models/networkmodels/NetworkRequestBuilder;", "", "method", "Lcom/paytm/network/CJRCommonNetworkCall$MethodType;", "vertical", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "<init>", "(Lcom/paytm/network/CJRCommonNetworkCall$MethodType;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;)V", "()V", "data", "Lnet/one97/paytm/scanner/models/networkmodels/WalletNetworkRequestData;", "setURL", "url", "", "setResultModel", "model", "Lcom/paytm/network/model/IJRPaytmDataModel;", "setQueryParam", "queryParams", "", "setHeaders", "headers", "setRequestBody", "requestBody", "setVertical", "setUserFacing", "userFacing", "Lcom/paytm/network/CJRCommonNetworkCall$UserFacing;", "setScreenName", "screenName", "appendSimSubscriptionId", "value", "", "appendDefaultParams", "build", "Lnet/one97/paytm/scanner/models/networkmodels/WalletNetworkRequest;", "Companion", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkRequestBuilder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final WalletNetworkRequestData data;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jb\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u000b2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0007¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/scanner/models/networkmodels/NetworkRequestBuilder$Companion;", "", "<init>", "()V", "create", "Lnet/one97/paytm/scanner/models/networkmodels/NetworkRequestBuilder;", "method", "Lcom/paytm/network/CJRCommonNetworkCall$MethodType;", "url", "", "headers", "", "queryParams", "requestBody", "model", "Lcom/paytm/network/model/IJRPaytmDataModel;", "vertical", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final NetworkRequestBuilder create(CJRCommonNetworkCall.MethodType method, String url, Map<String, String> headers, Map<String, String> queryParams, String requestBody, IJRPaytmDataModel model, CJRCommonNetworkCall.VerticalId vertical) {
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(vertical, "vertical");
            NetworkRequestBuilder networkRequestBuilder = new NetworkRequestBuilder(method, vertical);
            networkRequestBuilder.setURL(url);
            networkRequestBuilder.setResultModel(model);
            if (requestBody != null) {
                networkRequestBuilder.setRequestBody(requestBody);
            }
            if (queryParams != null) {
                networkRequestBuilder.setQueryParam(queryParams);
            }
            if (headers != null) {
                networkRequestBuilder.setHeaders(headers);
            }
            return networkRequestBuilder;
        }

        private Companion() {
        }
    }

    public NetworkRequestBuilder(CJRCommonNetworkCall.MethodType method, CJRCommonNetworkCall.VerticalId vertical) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        WalletNetworkRequestData walletNetworkRequestData = new WalletNetworkRequestData(null, null, null, null, null, null, null, null, null, false, false, 2047, null);
        this.data = walletNetworkRequestData;
        walletNetworkRequestData.setMethodType(method);
        walletNetworkRequestData.setVertical(vertical);
    }

    @JvmStatic
    public static final NetworkRequestBuilder create(CJRCommonNetworkCall.MethodType methodType, String str, Map<String, String> map, Map<String, String> map2, String str2, IJRPaytmDataModel iJRPaytmDataModel, CJRCommonNetworkCall.VerticalId verticalId) {
        return INSTANCE.create(methodType, str, map, map2, str2, iJRPaytmDataModel, verticalId);
    }

    public final NetworkRequestBuilder appendDefaultParams(boolean value) {
        this.data.setAppendDefaultParams(value);
        return this;
    }

    public final NetworkRequestBuilder appendSimSubscriptionId(boolean value) {
        this.data.setAppendSimSubscriptionId(value);
        return this;
    }

    public final WalletNetworkRequest build() {
        return WalletNetworkRequest.INSTANCE.createRequest(this.data);
    }

    public final NetworkRequestBuilder setHeaders(Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.data.setHeaders(headers);
        return this;
    }

    public final NetworkRequestBuilder setQueryParam(Map<String, String> queryParams) {
        Intrinsics.checkNotNullParameter(queryParams, "queryParams");
        this.data.setQueryParams(queryParams);
        return this;
    }

    public final NetworkRequestBuilder setRequestBody(String requestBody) {
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        this.data.setRequestBody(requestBody);
        return this;
    }

    public final NetworkRequestBuilder setResultModel(IJRPaytmDataModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.data.setModel(model);
        return this;
    }

    public final NetworkRequestBuilder setScreenName(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.data.setScreenName(screenName);
        return this;
    }

    public final NetworkRequestBuilder setURL(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.data.setUrl(url);
        return this;
    }

    public final NetworkRequestBuilder setUserFacing(CJRCommonNetworkCall.UserFacing userFacing) {
        Intrinsics.checkNotNullParameter(userFacing, "userFacing");
        this.data.setUserFacing(userFacing);
        return this;
    }

    public final NetworkRequestBuilder setVertical(CJRCommonNetworkCall.VerticalId vertical) {
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        this.data.setVertical(vertical);
        return this;
    }

    private NetworkRequestBuilder() {
        this(CJRCommonNetworkCall.MethodType.POST, CJRCommonNetworkCall.VerticalId.OFFLINE_PAYMENTS);
    }
}
