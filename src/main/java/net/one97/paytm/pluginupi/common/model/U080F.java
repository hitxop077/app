package net.one97.paytm.pluginupi.common.model;

import com.android.volley.Response;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001B¿\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00120\b\u0002\u0010\n\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\bj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u0001`\t\u00120\b\u0002\u0010\u000b\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\bj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u0001`\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ8\u0010\u001b\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\bj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u0001`\tHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ8\u0010\u001d\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\bj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u0001`\tHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0018J\u0018\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b#\u0010$JÊ\u0001\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u000620\b\u0002\u0010\n\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\bj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u0001`\t20\b\u0002\u0010\u000b\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\bj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u0001`\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b'\u0010\u0018J\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b-\u0010.R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u0010\u0016\"\u0004\b1\u00102R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u00103\u001a\u0004\b4\u0010\u0018\"\u0004\b5\u00106R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u00107\u001a\u0004\b8\u0010\u001a\"\u0004\b9\u0010:RJ\u0010\n\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\bj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u0001`\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010;\u001a\u0004\b<\u0010\u001c\"\u0004\b=\u0010>RJ\u0010\u000b\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\bj\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u0001`\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010;\u001a\u0004\b?\u0010\u001c\"\u0004\b@\u0010>R$\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u00103\u001a\u0004\bA\u0010\u0018\"\u0004\bB\u00106R*\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010C\u001a\u0004\bD\u0010 \"\u0004\bE\u0010FR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010G\u001a\u0004\bH\u0010\"\"\u0004\bI\u0010JR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010K\u001a\u0004\bL\u0010$\"\u0004\bM\u0010N¨\u0006O"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/U080F;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "Lcom/paytm/network/CJRCommonNetworkCall$MethodType;", "type", "", "url", "Lcom/paytm/network/model/IJRPaytmDataModel;", "model", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "params", "headers", "requestBody", "Lcom/android/volley/Response$Listener;", "successListener", "Lcom/android/volley/Response$ErrorListener;", "errorListener", "", Item.KEY_TAG, "<init>", "(Lcom/paytm/network/CJRCommonNetworkCall$MethodType;Ljava/lang/String;Lcom/paytm/network/model/IJRPaytmDataModel;Ljava/util/HashMap;Ljava/util/HashMap;Ljava/lang/String;Lcom/android/volley/Response$Listener;Lcom/android/volley/Response$ErrorListener;Ljava/lang/Object;)V", "component1", "()Lcom/paytm/network/CJRCommonNetworkCall$MethodType;", "component2", "()Ljava/lang/String;", "component3", "()Lcom/paytm/network/model/IJRPaytmDataModel;", "component4", "()Ljava/util/HashMap;", "component5", "component6", "component7", "()Lcom/android/volley/Response$Listener;", "component8", "()Lcom/android/volley/Response$ErrorListener;", "component9", "()Ljava/lang/Object;", "copy", "(Lcom/paytm/network/CJRCommonNetworkCall$MethodType;Ljava/lang/String;Lcom/paytm/network/model/IJRPaytmDataModel;Ljava/util/HashMap;Ljava/util/HashMap;Ljava/lang/String;Lcom/android/volley/Response$Listener;Lcom/android/volley/Response$ErrorListener;Ljava/lang/Object;)Lnet/one97/paytm/pluginupi/common/model/U080F;", "toString", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lcom/paytm/network/CJRCommonNetworkCall$MethodType;", "getType", "setType", "(Lcom/paytm/network/CJRCommonNetworkCall$MethodType;)V", "Ljava/lang/String;", "getUrl", "setUrl", "(Ljava/lang/String;)V", "Lcom/paytm/network/model/IJRPaytmDataModel;", "getModel", "setModel", "(Lcom/paytm/network/model/IJRPaytmDataModel;)V", "Ljava/util/HashMap;", "getParams", "setParams", "(Ljava/util/HashMap;)V", "getHeaders", "setHeaders", "getRequestBody", "setRequestBody", "Lcom/android/volley/Response$Listener;", "getSuccessListener", "setSuccessListener", "(Lcom/android/volley/Response$Listener;)V", "Lcom/android/volley/Response$ErrorListener;", "getErrorListener", "setErrorListener", "(Lcom/android/volley/Response$ErrorListener;)V", "Ljava/lang/Object;", "getTag", "setTag", "(Ljava/lang/Object;)V", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class U080F extends SFMiYa {
    public static final int $stable = 8;

    @SerializedName("errorListener")
    private Response.ErrorListener errorListener;

    @SerializedName("headers")
    private HashMap<String, String> headers;

    @SerializedName("model")
    private IJRPaytmDataModel model;

    @SerializedName("params")
    private HashMap<String, String> params;

    @SerializedName("requestBody")
    private String requestBody;

    @SerializedName("successListener")
    private Response.Listener<IJRPaytmDataModel> successListener;

    @SerializedName(Item.KEY_TAG)
    private Object tag;

    @SerializedName("type")
    private CJRCommonNetworkCall.MethodType type;

    @SerializedName("url")
    private String url;

    public /* synthetic */ U080F(CJRCommonNetworkCall.MethodType methodType, String str, IJRPaytmDataModel iJRPaytmDataModel, HashMap map, HashMap map2, String str2, Response.Listener listener, Response.ErrorListener errorListener, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(methodType, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? null : iJRPaytmDataModel, (i10 & 8) != 0 ? new HashMap() : map, (i10 & 16) != 0 ? new HashMap() : map2, (i10 & 32) != 0 ? null : str2, (i10 & 64) != 0 ? null : listener, (i10 & 128) != 0 ? null : errorListener, (i10 & 256) != 0 ? null : obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ U080F copy$default(U080F u080f, CJRCommonNetworkCall.MethodType methodType, String str, IJRPaytmDataModel iJRPaytmDataModel, HashMap map, HashMap map2, String str2, Response.Listener listener, Response.ErrorListener errorListener, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            methodType = u080f.type;
        }
        if ((i10 & 2) != 0) {
            str = u080f.url;
        }
        if ((i10 & 4) != 0) {
            iJRPaytmDataModel = u080f.model;
        }
        if ((i10 & 8) != 0) {
            map = u080f.params;
        }
        if ((i10 & 16) != 0) {
            map2 = u080f.headers;
        }
        if ((i10 & 32) != 0) {
            str2 = u080f.requestBody;
        }
        if ((i10 & 64) != 0) {
            listener = u080f.successListener;
        }
        if ((i10 & 128) != 0) {
            errorListener = u080f.errorListener;
        }
        if ((i10 & 256) != 0) {
            obj = u080f.tag;
        }
        Response.ErrorListener errorListener2 = errorListener;
        Object obj3 = obj;
        String str3 = str2;
        Response.Listener listener2 = listener;
        HashMap map3 = map2;
        IJRPaytmDataModel iJRPaytmDataModel2 = iJRPaytmDataModel;
        return u080f.copy(methodType, str, iJRPaytmDataModel2, map, map3, str3, listener2, errorListener2, obj3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CJRCommonNetworkCall.MethodType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final IJRPaytmDataModel getModel() {
        return this.model;
    }

    public final HashMap<String, String> component4() {
        return this.params;
    }

    public final HashMap<String, String> component5() {
        return this.headers;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRequestBody() {
        return this.requestBody;
    }

    public final Response.Listener<IJRPaytmDataModel> component7() {
        return this.successListener;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Response.ErrorListener getErrorListener() {
        return this.errorListener;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Object getTag() {
        return this.tag;
    }

    public final U080F copy(CJRCommonNetworkCall.MethodType type, String url, IJRPaytmDataModel model, HashMap<String, String> params, HashMap<String, String> headers, String requestBody, Response.Listener<IJRPaytmDataModel> successListener, Response.ErrorListener errorListener, Object tag) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(url, "url");
        return new U080F(type, url, model, params, headers, requestBody, successListener, errorListener, tag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof U080F)) {
            return false;
        }
        U080F u080f = (U080F) other;
        return this.type == u080f.type && Intrinsics.areEqual(this.url, u080f.url) && Intrinsics.areEqual(this.model, u080f.model) && Intrinsics.areEqual(this.params, u080f.params) && Intrinsics.areEqual(this.headers, u080f.headers) && Intrinsics.areEqual(this.requestBody, u080f.requestBody) && Intrinsics.areEqual(this.successListener, u080f.successListener) && Intrinsics.areEqual(this.errorListener, u080f.errorListener) && Intrinsics.areEqual(this.tag, u080f.tag);
    }

    public final Response.ErrorListener getErrorListener() {
        return this.errorListener;
    }

    public final HashMap<String, String> getHeaders() {
        return this.headers;
    }

    public final IJRPaytmDataModel getModel() {
        return this.model;
    }

    public final HashMap<String, String> getParams() {
        return this.params;
    }

    public final String getRequestBody() {
        return this.requestBody;
    }

    public final Response.Listener<IJRPaytmDataModel> getSuccessListener() {
        return this.successListener;
    }

    public final Object getTag() {
        return this.tag;
    }

    public final CJRCommonNetworkCall.MethodType getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iHashCode = ((this.type.hashCode() * 31) + this.url.hashCode()) * 31;
        IJRPaytmDataModel iJRPaytmDataModel = this.model;
        int iHashCode2 = (iHashCode + (iJRPaytmDataModel == null ? 0 : iJRPaytmDataModel.hashCode())) * 31;
        HashMap<String, String> map = this.params;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        HashMap<String, String> map2 = this.headers;
        int iHashCode4 = (iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str = this.requestBody;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Response.Listener<IJRPaytmDataModel> listener = this.successListener;
        int iHashCode6 = (iHashCode5 + (listener == null ? 0 : listener.hashCode())) * 31;
        Response.ErrorListener errorListener = this.errorListener;
        int iHashCode7 = (iHashCode6 + (errorListener == null ? 0 : errorListener.hashCode())) * 31;
        Object obj = this.tag;
        return iHashCode7 + (obj != null ? obj.hashCode() : 0);
    }

    public final void setErrorListener(Response.ErrorListener errorListener) {
        this.errorListener = errorListener;
    }

    public final void setHeaders(HashMap<String, String> map) {
        this.headers = map;
    }

    public final void setModel(IJRPaytmDataModel iJRPaytmDataModel) {
        this.model = iJRPaytmDataModel;
    }

    public final void setParams(HashMap<String, String> map) {
        this.params = map;
    }

    public final void setRequestBody(String str) {
        this.requestBody = str;
    }

    public final void setSuccessListener(Response.Listener<IJRPaytmDataModel> listener) {
        this.successListener = listener;
    }

    public final void setTag(Object obj) {
        this.tag = obj;
    }

    public final void setType(CJRCommonNetworkCall.MethodType methodType) {
        Intrinsics.checkNotNullParameter(methodType, "<set-?>");
        this.type = methodType;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    public String toString() {
        return "UpiPluginCommonNetworkRequestModel(type=" + this.type + ", url=" + this.url + ", model=" + this.model + ", params=" + this.params + ", headers=" + this.headers + ", requestBody=" + this.requestBody + ", successListener=" + this.successListener + ", errorListener=" + this.errorListener + YiyAhAFssd.rRPszZJyQX + this.tag + ")";
    }

    public U080F(CJRCommonNetworkCall.MethodType type, String url, IJRPaytmDataModel iJRPaytmDataModel, HashMap<String, String> map, HashMap<String, String> map2, String str, Response.Listener<IJRPaytmDataModel> listener, Response.ErrorListener errorListener, Object obj) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(url, "url");
        this.type = type;
        this.url = url;
        this.model = iJRPaytmDataModel;
        this.params = map;
        this.headers = map2;
        this.requestBody = str;
        this.successListener = listener;
        this.errorListener = errorListener;
        this.tag = obj;
    }
}
