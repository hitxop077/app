package net.one97.paytm.scanner.models.networkmodels;

import Ec.MY3jR;
import android.content.Context;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.RNKsLmd;
import com.android.volley.RetryPolicy;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import net.one97.paytm.nativesdk.transcation.viewmodel.DirectFormItemType;
import net.one97.paytm.scanner.utils.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0016\u0018\u0000 72\u00020\u0001:\u00017B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u001d\u0010\tJ\r\u0010\u001e\u001a\u00020\n¢\u0006\u0004\b\u001e\u0010\fJ\u001b\u0010!\u001a\u00020\n2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070\u001f¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b$\u0010%J\u001d\u0010'\u001a\u0012\u0012\u0004\u0012\u00020#\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010&¢\u0006\u0004\b'\u0010(J\u001b\u0010)\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#\u0018\u00010&¢\u0006\u0004\b)\u0010(J\u000f\u0010*\u001a\u0004\u0018\u00010#¢\u0006\u0004\b*\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u001c\u00105\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u00068"}, d2 = {"Lnet/one97/paytm/scanner/models/networkmodels/WalletNetworkRequest;", "Lcom/paytm/network/listener/PaytmCommonApiListener;", "Lnet/one97/paytm/scanner/models/networkmodels/WalletNetworkRequestData;", "requestData", "<init>", "(Lnet/one97/paytm/scanner/models/networkmodels/WalletNetworkRequestData;)V", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/paytm/scanner/models/networkmodels/NetworkResource;", "performNetworkRequest", "()Landroidx/lifecycle/AfGFIA;", "", "cancelNetworkRequest", "()V", "buildRequest", "Landroid/content/Context;", "context", "createNetworkCallBuilder", "(Landroid/content/Context;)V", "Lcom/paytm/network/model/IJRPaytmDataModel;", "response", "onApiSuccess", "(Lcom/paytm/network/model/IJRPaytmDataModel;)V", "", "statusCode", "data", "Lcom/paytm/network/model/NetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "handleErrorCode", "(ILcom/paytm/network/model/IJRPaytmDataModel;Lcom/paytm/network/model/NetworkCustomError;)V", "perform", DirectFormItemType.CANCEL, "Landroidx/lifecycle/RNKsLmd;", "observer", "addObserver", "(Landroidx/lifecycle/RNKsLmd;)V", "", "getURL", "()Ljava/lang/String;", "", "getHeaders", "()Ljava/util/Map;", "getQueryParam", "getRequestBody", "Lnet/one97/paytm/scanner/models/networkmodels/WalletNetworkRequestData;", "Lcom/paytm/network/CJRCommonNetworkCallBuilder;", "mNetworkCallBuilder", "Lcom/paytm/network/CJRCommonNetworkCallBuilder;", "Lcom/paytm/network/CJRCommonNetworkCall;", "mNetworkCall", "Lcom/paytm/network/CJRCommonNetworkCall;", "", "startNs", "J", "responseMutableLiveData", "Landroidx/lifecycle/AfGFIA;", "Companion", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class WalletNetworkRequest implements PaytmCommonApiListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private CJRCommonNetworkCall mNetworkCall;
    private CJRCommonNetworkCallBuilder mNetworkCallBuilder;
    private final WalletNetworkRequestData requestData;
    private AfGFIA responseMutableLiveData;
    private long startNs;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/scanner/models/networkmodels/WalletNetworkRequest$Companion;", "", "<init>", "()V", "createRequest", "Lnet/one97/paytm/scanner/models/networkmodels/WalletNetworkRequest;", "data", "Lnet/one97/paytm/scanner/models/networkmodels/WalletNetworkRequestData;", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final WalletNetworkRequest createRequest(WalletNetworkRequestData data) {
            Intrinsics.checkNotNullParameter(data, "data");
            String url = data.getUrl();
            DefaultConstructorMarker defaultConstructorMarker = null;
            if ((url == null || url.length() == 0) && data.getMethodType() == null) {
                return null;
            }
            WalletNetworkRequest walletNetworkRequest = new WalletNetworkRequest(data, defaultConstructorMarker);
            Context context = MY3jR.eszJ2B0a().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            walletNetworkRequest.createNetworkCallBuilder(context);
            if (walletNetworkRequest.mNetworkCallBuilder == null) {
                return null;
            }
            return walletNetworkRequest;
        }

        private Companion() {
        }
    }

    public /* synthetic */ WalletNetworkRequest(WalletNetworkRequestData walletNetworkRequestData, DefaultConstructorMarker defaultConstructorMarker) {
        this(walletNetworkRequestData);
    }

    private final void buildRequest() {
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder = this.mNetworkCallBuilder;
        this.mNetworkCall = cJRCommonNetworkCallBuilder != null ? cJRCommonNetworkCallBuilder.build() : null;
    }

    private final void cancelNetworkRequest() {
        CJRCommonNetworkCall cJRCommonNetworkCall = this.mNetworkCall;
        if (cJRCommonNetworkCall == null || cJRCommonNetworkCall == null) {
            return;
        }
        cJRCommonNetworkCall.cancelRequest();
    }

    private final AfGFIA performNetworkRequest() {
        if (this.mNetworkCall == null) {
            buildRequest();
        }
        this.startNs = System.nanoTime();
        this.responseMutableLiveData.postValue(NetworkResource.INSTANCE.progress());
        CJRCommonNetworkCall cJRCommonNetworkCall = this.mNetworkCall;
        if (cJRCommonNetworkCall != null) {
            cJRCommonNetworkCall.performNetworkRequest();
        }
        return this.responseMutableLiveData;
    }

    public final void addObserver(RNKsLmd observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.responseMutableLiveData.observeForever(observer);
    }

    public final void cancel() {
        cancelNetworkRequest();
    }

    public final void createNetworkCallBuilder(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        WalletNetworkRequestData walletNetworkRequestData = this.requestData;
        String url = walletNetworkRequestData.getUrl();
        if (url == null || url.length() == 0 || walletNetworkRequestData.getMethodType() == null) {
            return;
        }
        RetryPolicy retryPolicyEszJ2B0a = new RkdvoZ(walletNetworkRequestData.getUrl()).eszJ2B0a();
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder = new CJRCommonNetworkCallBuilder();
        cJRCommonNetworkCallBuilder.setContext(context);
        cJRCommonNetworkCallBuilder.setmEnableHeaderCaching(false);
        cJRCommonNetworkCallBuilder.setRequestQueryParamsMap(walletNetworkRequestData.getQueryParams());
        cJRCommonNetworkCallBuilder.setUrl(walletNetworkRequestData.getUrl());
        cJRCommonNetworkCallBuilder.setType(walletNetworkRequestData.getMethodType());
        cJRCommonNetworkCallBuilder.setRequestBody(walletNetworkRequestData.getRequestBody());
        cJRCommonNetworkCallBuilder.setDefaultParamsNeeded(walletNetworkRequestData.getAppendDefaultParams());
        cJRCommonNetworkCallBuilder.setRequestHeaders(walletNetworkRequestData.getHeaders());
        cJRCommonNetworkCallBuilder.setVerticalId(walletNetworkRequestData.getVertical());
        cJRCommonNetworkCallBuilder.setUserFacing(walletNetworkRequestData.getUserFacing());
        cJRCommonNetworkCallBuilder.setModel(walletNetworkRequestData.getModel());
        cJRCommonNetworkCallBuilder.setScreenName(walletNetworkRequestData.getScreenName());
        cJRCommonNetworkCallBuilder.appendSimSubscriptionId(walletNetworkRequestData.getAppendSimSubscriptionId());
        cJRCommonNetworkCallBuilder.setPaytmCommonApiListener(this);
        this.mNetworkCallBuilder = cJRCommonNetworkCallBuilder;
        if (retryPolicyEszJ2B0a != null) {
            cJRCommonNetworkCallBuilder.setRetryPolicy(retryPolicyEszJ2B0a);
        } else {
            cJRCommonNetworkCallBuilder.setRetryCount(0);
        }
    }

    public final Map<String, String> getHeaders() {
        return this.requestData.getHeaders();
    }

    public final Map<String, String> getQueryParam() {
        return this.requestData.getQueryParams();
    }

    public final String getRequestBody() {
        return this.requestData.getRequestBody();
    }

    public final String getURL() {
        return this.requestData.getUrl();
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int statusCode, IJRPaytmDataModel data, NetworkCustomError error) {
        IJRPaytmDataModel model;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(error, "error");
        NetworkResponse networkResponse = error.networkResponse;
        Class<?> cls = null;
        if ((networkResponse != null ? networkResponse.data : null) != null) {
            CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder = this.mNetworkCallBuilder;
            if ((cJRCommonNetworkCallBuilder != null ? cJRCommonNetworkCallBuilder.getModel() : null) != null) {
                try {
                    CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder2 = this.mNetworkCallBuilder;
                    if (cJRCommonNetworkCallBuilder2 != null && (model = cJRCommonNetworkCallBuilder2.getModel()) != null) {
                        cls = model.getClass();
                    }
                    if (cls != null) {
                        Gson gson = new Gson();
                        byte[] data2 = error.networkResponse.data;
                        Intrinsics.checkNotNullExpressionValue(data2, "data");
                        data = (IJRPaytmDataModel) gson.fromJson(new String(data2, Charsets.UTF_8), (Class) cls);
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
        }
        this.responseMutableLiveData.postValue(NetworkResource.INSTANCE.error(statusCode, data, error));
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.responseMutableLiveData.postValue(NetworkResource.INSTANCE.success(response));
    }

    public final AfGFIA perform() {
        return performNetworkRequest();
    }

    private WalletNetworkRequest(WalletNetworkRequestData walletNetworkRequestData) {
        this.requestData = walletNetworkRequestData;
        this.responseMutableLiveData = new AfGFIA();
    }
}
