package net.one97.paytm.scanner.models.networkmodels;

import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b6\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0017\u0010<\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u0019\u0010=\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0007HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010@\u001a\u00020\rHÆ\u0003J\t\u0010A\u001a\u00020\u000fHÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0012HÆ\u0003J\t\u0010D\u001a\u00020\u0012HÆ\u0003J\u009d\u0001\u0010E\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0012HÆ\u0001J\u0013\u0010F\u001a\u00020\u00122\b\u0010G\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010H\u001a\u00020IHÖ\u0001J\t\u0010J\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R*\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010!R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0017\"\u0004\b%\u0010\u0019R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0017\"\u0004\b3\u0010\u0019R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001a\u0010\u0013\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00105\"\u0004\b9\u00107¨\u0006K"}, d2 = {"Lnet/one97/paytm/scanner/models/networkmodels/WalletNetworkRequestData;", "", "url", "", "model", "Lcom/paytm/network/model/IJRPaytmDataModel;", "queryParams", "", "headers", "requestBody", "methodType", "Lcom/paytm/network/CJRCommonNetworkCall$MethodType;", "vertical", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "userFacing", "Lcom/paytm/network/CJRCommonNetworkCall$UserFacing;", "screenName", "appendSimSubscriptionId", "", "appendDefaultParams", "<init>", "(Ljava/lang/String;Lcom/paytm/network/model/IJRPaytmDataModel;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Lcom/paytm/network/CJRCommonNetworkCall$MethodType;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Lcom/paytm/network/CJRCommonNetworkCall$UserFacing;Ljava/lang/String;ZZ)V", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "getModel", "()Lcom/paytm/network/model/IJRPaytmDataModel;", "setModel", "(Lcom/paytm/network/model/IJRPaytmDataModel;)V", "getQueryParams", "()Ljava/util/Map;", "setQueryParams", "(Ljava/util/Map;)V", "getHeaders", "setHeaders", "getRequestBody", "setRequestBody", "getMethodType", "()Lcom/paytm/network/CJRCommonNetworkCall$MethodType;", "setMethodType", "(Lcom/paytm/network/CJRCommonNetworkCall$MethodType;)V", "getVertical", "()Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "setVertical", "(Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;)V", "getUserFacing", "()Lcom/paytm/network/CJRCommonNetworkCall$UserFacing;", "setUserFacing", "(Lcom/paytm/network/CJRCommonNetworkCall$UserFacing;)V", "getScreenName", "setScreenName", "getAppendSimSubscriptionId", "()Z", "setAppendSimSubscriptionId", "(Z)V", "getAppendDefaultParams", "setAppendDefaultParams", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WalletNetworkRequestData {
    private boolean appendDefaultParams;
    private boolean appendSimSubscriptionId;
    private Map<String, String> headers;
    private CJRCommonNetworkCall.MethodType methodType;
    private IJRPaytmDataModel model;
    private Map<String, String> queryParams;
    private String requestBody;
    private String screenName;
    private String url;
    private CJRCommonNetworkCall.UserFacing userFacing;
    private CJRCommonNetworkCall.VerticalId vertical;

    public WalletNetworkRequestData() {
        this(null, null, null, null, null, null, null, null, null, false, false, 2047, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WalletNetworkRequestData copy$default(WalletNetworkRequestData walletNetworkRequestData, String str, IJRPaytmDataModel iJRPaytmDataModel, Map map, Map map2, String str2, CJRCommonNetworkCall.MethodType methodType, CJRCommonNetworkCall.VerticalId verticalId, CJRCommonNetworkCall.UserFacing userFacing, String str3, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = walletNetworkRequestData.url;
        }
        if ((i10 & 2) != 0) {
            iJRPaytmDataModel = walletNetworkRequestData.model;
        }
        if ((i10 & 4) != 0) {
            map = walletNetworkRequestData.queryParams;
        }
        if ((i10 & 8) != 0) {
            map2 = walletNetworkRequestData.headers;
        }
        if ((i10 & 16) != 0) {
            str2 = walletNetworkRequestData.requestBody;
        }
        if ((i10 & 32) != 0) {
            methodType = walletNetworkRequestData.methodType;
        }
        if ((i10 & 64) != 0) {
            verticalId = walletNetworkRequestData.vertical;
        }
        if ((i10 & 128) != 0) {
            userFacing = walletNetworkRequestData.userFacing;
        }
        if ((i10 & 256) != 0) {
            str3 = walletNetworkRequestData.screenName;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            z10 = walletNetworkRequestData.appendSimSubscriptionId;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            z11 = walletNetworkRequestData.appendDefaultParams;
        }
        boolean z12 = z10;
        boolean z13 = z11;
        CJRCommonNetworkCall.UserFacing userFacing2 = userFacing;
        String str4 = str3;
        CJRCommonNetworkCall.MethodType methodType2 = methodType;
        CJRCommonNetworkCall.VerticalId verticalId2 = verticalId;
        String str5 = str2;
        Map map3 = map;
        return walletNetworkRequestData.copy(str, iJRPaytmDataModel, map3, map2, str5, methodType2, verticalId2, userFacing2, str4, z12, z13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getAppendSimSubscriptionId() {
        return this.appendSimSubscriptionId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getAppendDefaultParams() {
        return this.appendDefaultParams;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final IJRPaytmDataModel getModel() {
        return this.model;
    }

    public final Map<String, String> component3() {
        return this.queryParams;
    }

    public final Map<String, String> component4() {
        return this.headers;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRequestBody() {
        return this.requestBody;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CJRCommonNetworkCall.MethodType getMethodType() {
        return this.methodType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CJRCommonNetworkCall.VerticalId getVertical() {
        return this.vertical;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CJRCommonNetworkCall.UserFacing getUserFacing() {
        return this.userFacing;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getScreenName() {
        return this.screenName;
    }

    public final WalletNetworkRequestData copy(String url, IJRPaytmDataModel model, Map<String, String> queryParams, Map<String, String> headers, String requestBody, CJRCommonNetworkCall.MethodType methodType, CJRCommonNetworkCall.VerticalId vertical, CJRCommonNetworkCall.UserFacing userFacing, String screenName, boolean appendSimSubscriptionId, boolean appendDefaultParams) {
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        Intrinsics.checkNotNullParameter(userFacing, "userFacing");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        return new WalletNetworkRequestData(url, model, queryParams, headers, requestBody, methodType, vertical, userFacing, screenName, appendSimSubscriptionId, appendDefaultParams);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WalletNetworkRequestData)) {
            return false;
        }
        WalletNetworkRequestData walletNetworkRequestData = (WalletNetworkRequestData) other;
        return Intrinsics.areEqual(this.url, walletNetworkRequestData.url) && Intrinsics.areEqual(this.model, walletNetworkRequestData.model) && Intrinsics.areEqual(this.queryParams, walletNetworkRequestData.queryParams) && Intrinsics.areEqual(this.headers, walletNetworkRequestData.headers) && Intrinsics.areEqual(this.requestBody, walletNetworkRequestData.requestBody) && this.methodType == walletNetworkRequestData.methodType && this.vertical == walletNetworkRequestData.vertical && this.userFacing == walletNetworkRequestData.userFacing && Intrinsics.areEqual(this.screenName, walletNetworkRequestData.screenName) && this.appendSimSubscriptionId == walletNetworkRequestData.appendSimSubscriptionId && this.appendDefaultParams == walletNetworkRequestData.appendDefaultParams;
    }

    public final boolean getAppendDefaultParams() {
        return this.appendDefaultParams;
    }

    public final boolean getAppendSimSubscriptionId() {
        return this.appendSimSubscriptionId;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final CJRCommonNetworkCall.MethodType getMethodType() {
        return this.methodType;
    }

    public final IJRPaytmDataModel getModel() {
        return this.model;
    }

    public final Map<String, String> getQueryParams() {
        return this.queryParams;
    }

    public final String getRequestBody() {
        return this.requestBody;
    }

    public final String getScreenName() {
        return this.screenName;
    }

    public final String getUrl() {
        return this.url;
    }

    public final CJRCommonNetworkCall.UserFacing getUserFacing() {
        return this.userFacing;
    }

    public final CJRCommonNetworkCall.VerticalId getVertical() {
        return this.vertical;
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        IJRPaytmDataModel iJRPaytmDataModel = this.model;
        int iHashCode2 = (iHashCode + (iJRPaytmDataModel == null ? 0 : iJRPaytmDataModel.hashCode())) * 31;
        Map<String, String> map = this.queryParams;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.headers;
        int iHashCode4 = (iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str2 = this.requestBody;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        CJRCommonNetworkCall.MethodType methodType = this.methodType;
        return ((((((((((iHashCode5 + (methodType != null ? methodType.hashCode() : 0)) * 31) + this.vertical.hashCode()) * 31) + this.userFacing.hashCode()) * 31) + this.screenName.hashCode()) * 31) + Boolean.hashCode(this.appendSimSubscriptionId)) * 31) + Boolean.hashCode(this.appendDefaultParams);
    }

    public final void setAppendDefaultParams(boolean z10) {
        this.appendDefaultParams = z10;
    }

    public final void setAppendSimSubscriptionId(boolean z10) {
        this.appendSimSubscriptionId = z10;
    }

    public final void setHeaders(Map<String, String> map) {
        this.headers = map;
    }

    public final void setMethodType(CJRCommonNetworkCall.MethodType methodType) {
        this.methodType = methodType;
    }

    public final void setModel(IJRPaytmDataModel iJRPaytmDataModel) {
        this.model = iJRPaytmDataModel;
    }

    public final void setQueryParams(Map<String, String> map) {
        this.queryParams = map;
    }

    public final void setRequestBody(String str) {
        this.requestBody = str;
    }

    public final void setScreenName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.screenName = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setUserFacing(CJRCommonNetworkCall.UserFacing userFacing) {
        Intrinsics.checkNotNullParameter(userFacing, "<set-?>");
        this.userFacing = userFacing;
    }

    public final void setVertical(CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(verticalId, "<set-?>");
        this.vertical = verticalId;
    }

    public String toString() {
        return "WalletNetworkRequestData(url=" + this.url + ", model=" + this.model + ", queryParams=" + this.queryParams + ", headers=" + this.headers + ", requestBody=" + this.requestBody + ", methodType=" + this.methodType + ", vertical=" + this.vertical + ", userFacing=" + this.userFacing + ", screenName=" + this.screenName + ", appendSimSubscriptionId=" + this.appendSimSubscriptionId + ", appendDefaultParams=" + this.appendDefaultParams + ")";
    }

    public WalletNetworkRequestData(String str, IJRPaytmDataModel iJRPaytmDataModel, Map<String, String> map, Map<String, String> map2, String str2, CJRCommonNetworkCall.MethodType methodType, CJRCommonNetworkCall.VerticalId vertical, CJRCommonNetworkCall.UserFacing userFacing, String screenName, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        Intrinsics.checkNotNullParameter(userFacing, "userFacing");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.url = str;
        this.model = iJRPaytmDataModel;
        this.queryParams = map;
        this.headers = map2;
        this.requestBody = str2;
        this.methodType = methodType;
        this.vertical = vertical;
        this.userFacing = userFacing;
        this.screenName = screenName;
        this.appendSimSubscriptionId = z10;
        this.appendDefaultParams = z11;
    }

    public /* synthetic */ WalletNetworkRequestData(String str, IJRPaytmDataModel iJRPaytmDataModel, Map map, Map map2, String str2, CJRCommonNetworkCall.MethodType methodType, CJRCommonNetworkCall.VerticalId verticalId, CJRCommonNetworkCall.UserFacing userFacing, String str3, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : iJRPaytmDataModel, (i10 & 4) != 0 ? null : map, (i10 & 8) != 0 ? null : map2, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? null : methodType, (i10 & 64) != 0 ? CJRCommonNetworkCall.VerticalId.OFFLINE_PAYMENTS : verticalId, (i10 & 128) != 0 ? CJRCommonNetworkCall.UserFacing.USER_FACING : userFacing, (i10 & 256) != 0 ? NetworkRequestBuilder.class.getSimpleName() : str3, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? true : z11);
    }
}
