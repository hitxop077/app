package com.paytm.network.cronet;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.android.volley.toolbox.HttpClientStack;
import com.google.android.exoplayer2.WRf.SMGb;
import com.paytm.network.ApiRequestPriority;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CustomDnsResolver;
import com.paytm.network.NetworkRetryPolicy;
import com.paytm.network.ResponseAndMatricesFactory;
import com.paytm.network.dns.DNSPrefetch;
import com.paytm.network.listener.CronetMatricesListener;
import com.paytm.network.listener.CronetResponseListener;
import com.paytm.network.model.ConnectionMatrices;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkResponseData;
import com.paytm.network.utils.CommonRequestUtils;
import com.paytm.network.utils.CommonUtils;
import com.paytm.network.utils.NetworkModule;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.chromium.net.CronetEngine;
import org.chromium.net.NetworkException;
import org.chromium.net.RequestFinishedInfo;
import org.chromium.net.UrlRequest;
import org.json.JSONObject;
import p497q7.FtRxP0tp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0006*\u0002ps\u0018\u0000 w2\u00020\u0001:\u0001wB\u0081\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0016\u0010\t\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u0011\u0012\u0006\u0010\u001b\u001a\u00020\u0011\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010 \u001a\u00020\u0005\u0012\b\b\u0002\u0010!\u001a\u00020\u0011\u0012\b\b\u0002\u0010\"\u001a\u00020\u0011\u0012\u0006\u0010#\u001a\u00020$\u0012\u0006\u0010%\u001a\u00020&\u0012\b\b\u0002\u0010'\u001a\u00020\u0011¢\u0006\u0004\b(\u0010)J\b\u0010\\\u001a\u00020\u0011H\u0002J\n\u0010]\u001a\u0004\u0018\u00010^H\u0002J\u0010\u0010_\u001a\u00020`2\u0006\u0010a\u001a\u00020LH\u0002J\u0010\u0010b\u001a\u00020`2\u0006\u0010a\u001a\u00020LH\u0016J\u0010\u0010c\u001a\u00020`2\u0006\u0010a\u001a\u00020LH\u0016J\u0010\u0010f\u001a\u00020`2\b\u0010g\u001a\u0004\u0018\u00010eJ\u0015\u0010h\u001a\u00020`2\u0006\u0010i\u001a\u00020jH\u0000¢\u0006\u0002\bkJ\u0006\u0010l\u001a\u00020`J\u0006\u0010m\u001a\u00020`J\u0006\u0010n\u001a\u00020`J\u0006\u0010u\u001a\u00020\u0011J\u0006\u0010v\u001a\u00020BR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001a\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b6\u00103R\u0011\u0010\u001b\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b7\u00103R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b8\u0010-R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010-R\u0011\u0010 \u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b<\u0010-R\u0011\u0010!\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b=\u00103R\u0011\u0010\"\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u00103R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010%\u001a\u00020&¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u000e\u0010'\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020BX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010C\u001a\u0004\u0018\u00010DX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010E\u001a\u0004\u0018\u00010FX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010G\u001a\u0004\u0018\u00010HX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020JX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010K\u001a\u0004\u0018\u00010LX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010M\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010-R\u0014\u0010O\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u00103R\u001a\u0010P\u001a\u00020\u0011X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u00103\"\u0004\bR\u0010SR\u0016\u0010T\u001a\u0004\u0018\u00010\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010-R\u0014\u0010V\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u00103R\u001c\u0010X\u001a\u0004\u0018\u00010\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010-\"\u0004\bZ\u0010[R\u0010\u0010d\u001a\u0004\u0018\u00010eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010o\u001a\u00020pX\u0082\u0004¢\u0006\u0004\n\u0002\u0010qR\u0010\u0010r\u001a\u00020sX\u0082\u0004¢\u0006\u0004\n\u0002\u0010t¨\u0006x"}, d2 = {"Lcom/paytm/network/cronet/CronetRequest;", "Lcom/paytm/network/cronet/CustomDnsRetryController;", "mContext", "Landroid/content/Context;", "mVerticalId", "", "mType", "Lcom/paytm/network/CJRCommonNetworkCall$MethodType;", "finalUrl", "mRequestHeaders", "", "mResponseModel", "Lcom/paytm/network/model/IJRPaytmDataModel;", "mRequestBodyByte", "", "formDataMap", "mForceReceiveUiThread", "", "mEnableHeaderCaching", "isGzipRequestBody", "mDisplayJsonObject", "Lorg/json/JSONObject;", "mRetryPolicy", "Lcom/paytm/network/NetworkRetryPolicy;", "mPriority", "Lcom/paytm/network/ApiRequestPriority;", "retryAfterRequestSent", "mshouldDisplayErrorAfterParsing", "mRequestBodyContentType", "mTag", "", "mid", "mxappridValue", "enableRetryCount", "isRetryOnTimeoutForIdempotentRequest", "cronetMatrices", "Lcom/paytm/network/cronet/CronetMatrices;", "responseAndMatricesFactory", "Lcom/paytm/network/ResponseAndMatricesFactory;", "enableIpv6", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/paytm/network/CJRCommonNetworkCall$MethodType;Ljava/lang/String;Ljava/util/Map;Lcom/paytm/network/model/IJRPaytmDataModel;[BLjava/util/Map;ZZZLorg/json/JSONObject;Lcom/paytm/network/NetworkRetryPolicy;Lcom/paytm/network/ApiRequestPriority;ZZLjava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;ZZLcom/paytm/network/cronet/CronetMatrices;Lcom/paytm/network/ResponseAndMatricesFactory;Z)V", "getMContext", "()Landroid/content/Context;", "getMVerticalId", "()Ljava/lang/String;", "getMResponseModel", "()Lcom/paytm/network/model/IJRPaytmDataModel;", "getFormDataMap", "()Ljava/util/Map;", "getMForceReceiveUiThread", "()Z", "getMDisplayJsonObject", "()Lorg/json/JSONObject;", "getRetryAfterRequestSent", "getMshouldDisplayErrorAfterParsing", "getMRequestBodyContentType", "getMTag", "()Ljava/lang/Object;", "getMid", "getMxappridValue", "getEnableRetryCount", "getResponseAndMatricesFactory", "()Lcom/paytm/network/ResponseAndMatricesFactory;", "dnsPrefetch", "retriesDone", "", "request", "Lorg/chromium/net/UrlRequest;", "requestBuilder", "Lorg/chromium/net/UrlRequest$Builder;", "cronetRequestCallbacks", "Lcom/paytm/network/cronet/CronetRequestCallbacks;", "retryPolicy", "Lcom/paytm/network/cronet/CronetRetryPolicy;", "customDnsResolved", "Lcom/paytm/network/cronet/CustomDnsRetryInfo;", "customDnsHost", "getCustomDnsHost", "isCustomDnsEligible", "customDnsRetryDone", "getCustomDnsRetryDone", "setCustomDnsRetryDone", "(Z)V", "activeCustomDnsResolver", "getActiveCustomDnsResolver", "activeCustomDnsWasSticky", "getActiveCustomDnsWasSticky", "demotedStickyResolver", "getDemotedStickyResolver", "setDemotedStickyResolver", "(Ljava/lang/String;)V", "customDnsFeatureEnabled", "selectCustomDnsEngine", "Lorg/chromium/net/CronetEngine;", "stampCustomDnsMatrices", "", p497q7.SFMiYa.KEY_SEATS_INFO, "markCustomDnsRetry", "retryThroughCustomDns", "cronetSetupFailureListener", "Lcom/paytm/network/cronet/CronetSetupFailureListener;", "setCronetSetupFailureListener", "listener", "deliverCronetSetupFailure", "t", "", "deliverCronetSetupFailure$networkmodule_release", "createRequest", "startRequest", "cancelRequest", "cronetResponseListener", "com/paytm/network/cronet/CronetRequest$cronetResponseListener$1", "Lcom/paytm/network/cronet/CronetRequest$cronetResponseListener$1;", "cronetMatricesListener", "com/paytm/network/cronet/CronetRequest$cronetMatricesListener$1", "Lcom/paytm/network/cronet/CronetRequest$cronetMatricesListener$1;", "isRetryAvailable", "getRetriesDone", "Companion", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CronetRequest implements CustomDnsRetryController {
    private static final String TAG = "CronetRequest";
    private final CronetMatrices cronetMatrices;
    private final CronetRequest$cronetMatricesListener$1 cronetMatricesListener;
    private CronetRequestCallbacks cronetRequestCallbacks;
    private final CronetRequest$cronetResponseListener$1 cronetResponseListener;
    private volatile CronetSetupFailureListener cronetSetupFailureListener;
    private CustomDnsRetryInfo customDnsResolved;
    private boolean customDnsRetryDone;
    private String demotedStickyResolver;
    private String dnsPrefetch;
    private final boolean enableIpv6;
    private final boolean enableRetryCount;
    private String finalUrl;
    private final Map<String, String> formDataMap;
    private final boolean isGzipRequestBody;
    private final boolean isRetryOnTimeoutForIdempotentRequest;
    private final Context mContext;
    private final JSONObject mDisplayJsonObject;
    private final boolean mEnableHeaderCaching;
    private final boolean mForceReceiveUiThread;
    private final ApiRequestPriority mPriority;
    private final byte[] mRequestBodyByte;
    private final String mRequestBodyContentType;
    private final Map<String, String> mRequestHeaders;
    private final IJRPaytmDataModel mResponseModel;
    private final NetworkRetryPolicy mRetryPolicy;
    private final Object mTag;
    private final CJRCommonNetworkCall.MethodType mType;
    private final String mVerticalId;
    private final String mid;
    private final boolean mshouldDisplayErrorAfterParsing;
    private final String mxappridValue;
    private UrlRequest request;
    private UrlRequest.Builder requestBuilder;
    private final ResponseAndMatricesFactory responseAndMatricesFactory;
    private int retriesDone;
    private final boolean retryAfterRequestSent;
    private CronetRetryPolicy retryPolicy;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ApiRequestPriority.values().length];
            try {
                iArr[ApiRequestPriority.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ApiRequestPriority.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ApiRequestPriority.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ApiRequestPriority.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Type inference failed for: r6v14, types: [com.paytm.network.cronet.CronetRequest$cronetResponseListener$1] */
    /* JADX WARN: Type inference failed for: r6v15, types: [com.paytm.network.cronet.CronetRequest$cronetMatricesListener$1] */
    public CronetRequest(Context mContext, String str, CJRCommonNetworkCall.MethodType mType, String finalUrl, Map<String, String> mRequestHeaders, IJRPaytmDataModel mResponseModel, byte[] bArr, Map<String, String> map, boolean z10, boolean z11, boolean z12, JSONObject jSONObject, NetworkRetryPolicy networkRetryPolicy, ApiRequestPriority apiRequestPriority, boolean z13, boolean z14, String str2, Object obj, String str3, String mxappridValue, boolean z15, boolean z16, CronetMatrices cronetMatrices, ResponseAndMatricesFactory responseAndMatricesFactory, boolean z17) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(str, SMGb.IADMTvUzxMurV);
        Intrinsics.checkNotNullParameter(mType, "mType");
        Intrinsics.checkNotNullParameter(finalUrl, "finalUrl");
        Intrinsics.checkNotNullParameter(mRequestHeaders, "mRequestHeaders");
        Intrinsics.checkNotNullParameter(mResponseModel, "mResponseModel");
        Intrinsics.checkNotNullParameter(mxappridValue, "mxappridValue");
        Intrinsics.checkNotNullParameter(cronetMatrices, "cronetMatrices");
        Intrinsics.checkNotNullParameter(responseAndMatricesFactory, "responseAndMatricesFactory");
        this.mContext = mContext;
        this.mVerticalId = str;
        this.mType = mType;
        this.finalUrl = finalUrl;
        this.mRequestHeaders = mRequestHeaders;
        this.mResponseModel = mResponseModel;
        this.mRequestBodyByte = bArr;
        this.formDataMap = map;
        this.mForceReceiveUiThread = z10;
        this.mEnableHeaderCaching = z11;
        this.isGzipRequestBody = z12;
        this.mDisplayJsonObject = jSONObject;
        this.mRetryPolicy = networkRetryPolicy;
        this.mPriority = apiRequestPriority;
        this.retryAfterRequestSent = z13;
        this.mshouldDisplayErrorAfterParsing = z14;
        this.mRequestBodyContentType = str2;
        this.mTag = obj;
        this.mid = str3;
        this.mxappridValue = mxappridValue;
        this.enableRetryCount = z15;
        this.isRetryOnTimeoutForIdempotentRequest = z16;
        this.cronetMatrices = cronetMatrices;
        this.responseAndMatricesFactory = responseAndMatricesFactory;
        this.enableIpv6 = z17;
        this.dnsPrefetch = "-1";
        this.retriesDone = -1;
        if (networkRetryPolicy != null) {
            this.retryPolicy = new CronetRetryPolicy(networkRetryPolicy);
        }
        this.cronetResponseListener = new CronetResponseListener() { // from class: com.paytm.network.cronet.CronetRequest$cronetResponseListener$1
            @Override // com.paytm.network.listener.CronetResponseListener
            public void parseResponse(NetworkResponseData response) {
                Intrinsics.checkNotNullParameter(response, "response");
                if (response.getFinishedReason() == 1 && (response.getException() instanceof NetworkException)) {
                    Exception exception = response.getException();
                    Intrinsics.checkNotNull(exception, "null cannot be cast to non-null type org.chromium.net.NetworkException");
                    NetworkException networkException = (NetworkException) exception;
                    response.setStatusCode(Integer.valueOf(networkException.getCronetInternalErrorCode()));
                    networkException.getMessage();
                    networkException.getErrorCode();
                    networkException.getCronetInternalErrorCode();
                    networkException.immediatelyRetryable();
                }
                this.this$0.getResponseAndMatricesFactory().getResponseListener().parseResponse(response);
            }
        };
        this.cronetMatricesListener = new CronetMatricesListener() { // from class: com.paytm.network.cronet.CronetRequest$cronetMatricesListener$1
            @Override // com.paytm.network.listener.CronetMatricesListener
            public void onReceiveApiInfo(RequestFinishedInfo uriInfo) {
                Intrinsics.checkNotNullParameter(uriInfo, "uriInfo");
                ConnectionMatrices connectionMatrices = new ConnectionMatrices();
                RequestFinishedInfo.Metrics metrics = uriInfo.getMetrics();
                if (metrics != null) {
                    CronetRequest cronetRequest = this.this$0;
                    CommonUtils commonUtils = CommonUtils.INSTANCE;
                    Date dnsStart = metrics.getDnsStart();
                    Long lValueOf = dnsStart != null ? Long.valueOf(dnsStart.getTime()) : null;
                    Date dnsEnd = metrics.getDnsEnd();
                    connectionMatrices.setMetricDomainLookupTime(commonUtils.getDelta(lValueOf, dnsEnd != null ? Long.valueOf(dnsEnd.getTime()) : null));
                    Date sslStart = metrics.getSslStart();
                    Long lValueOf2 = sslStart != null ? Long.valueOf(sslStart.getTime()) : null;
                    Date sslEnd = metrics.getSslEnd();
                    connectionMatrices.setMetricSecureConnectionTime(commonUtils.getDelta(lValueOf2, sslEnd != null ? Long.valueOf(sslEnd.getTime()) : null));
                    Date connectStart = metrics.getConnectStart();
                    Long lValueOf3 = connectStart != null ? Long.valueOf(connectStart.getTime()) : null;
                    Date connectEnd = metrics.getConnectEnd();
                    connectionMatrices.setMetricConnectionTime(commonUtils.getDelta(lValueOf3, connectEnd != null ? Long.valueOf(connectEnd.getTime()) : null));
                    Date sendingStart = metrics.getSendingStart();
                    Long lValueOf4 = sendingStart != null ? Long.valueOf(sendingStart.getTime()) : null;
                    Date sendingEnd = metrics.getSendingEnd();
                    connectionMatrices.setMetricRequestTime(commonUtils.getDelta(lValueOf4, sendingEnd != null ? Long.valueOf(sendingEnd.getTime()) : null));
                    Date responseStart = metrics.getResponseStart();
                    Long lValueOf5 = responseStart != null ? Long.valueOf(responseStart.getTime()) : null;
                    Date requestEnd = metrics.getRequestEnd();
                    connectionMatrices.setMetricResponseTime(commonUtils.getDelta(lValueOf5, requestEnd != null ? Long.valueOf(requestEnd.getTime()) : null));
                    Date requestStart = metrics.getRequestStart();
                    Long lValueOf6 = requestStart != null ? Long.valueOf(requestStart.getTime()) : null;
                    Date requestEnd2 = metrics.getRequestEnd();
                    connectionMatrices.setMetricTotalTime(commonUtils.getDelta(lValueOf6, requestEnd2 != null ? Long.valueOf(requestEnd2.getTime()) : null));
                    connectionMatrices.setDnsPrefetchStatus(cronetRequest.dnsPrefetch);
                }
                CronetRequestKt.copyCustomDnsMatrices(connectionMatrices, this.this$0.cronetMatrices);
                this.this$0.getResponseAndMatricesFactory().getMatricesListener().onMatricesReceived(connectionMatrices);
            }
        };
    }

    private final boolean customDnsFeatureEnabled() {
        return NetworkModule.isCustomResolver();
    }

    private final CronetEngine selectCustomDnsEngine() {
        List listEmptyList;
        if (!customDnsFeatureEnabled()) {
            return null;
        }
        String host = Uri.parse(this.finalUrl).getHost();
        if (host == null) {
            host = "";
        }
        String str = host;
        if (StringsKt.isBlank(str)) {
            return null;
        }
        CustomDnsRetryInfo customDnsRetryInfo = this.customDnsResolved;
        if (customDnsRetryInfo != null) {
            return PaytmCronet.getCustomDnsCronetEngine(str, customDnsRetryInfo.getDnsServer(), customDnsRetryInfo.getResolvedIps());
        }
        String stickyResolver = CustomDnsResolver.getStickyResolver(str);
        if (stickyResolver == null) {
            return null;
        }
        try {
            List<InetAddress> listLookup = CustomDnsResolver.getNettyDnsFor(stickyResolver).lookup(str);
            listEmptyList = new ArrayList();
            Iterator<T> it2 = listLookup.iterator();
            while (it2.hasNext()) {
                String hostAddress = ((InetAddress) it2.next()).getHostAddress();
                if (hostAddress != null) {
                    listEmptyList.add(hostAddress);
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
            listEmptyList = CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            CustomDnsResolver.removeStickyResolver(str);
            setDemotedStickyResolver(stickyResolver);
            return null;
        }
        CronetEngine customDnsCronetEngine = PaytmCronet.getCustomDnsCronetEngine(str, stickyResolver, listEmptyList);
        if (customDnsCronetEngine == null) {
            return null;
        }
        List list = listEmptyList;
        markCustomDnsRetry(new CustomDnsRetryInfo(stickyResolver, list, -1, true, 0L));
        list.toString();
        return customDnsCronetEngine;
    }

    private final void stampCustomDnsMatrices(CustomDnsRetryInfo info) {
        this.cronetMatrices.setCustomDnsUsed(true);
        this.cronetMatrices.setCustomDnsResolver(info.getDnsServer());
        this.cronetMatrices.setCustomDnsAttemptIndex(info.getAttemptIndex());
        this.cronetMatrices.setCustomDnsLatencyMs(info.getLatencyMs());
    }

    public final void cancelRequest() {
        CronetRetryPolicy cronetRetryPolicy = this.retryPolicy;
        if (cronetRetryPolicy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryPolicy");
            cronetRetryPolicy = null;
        }
        cronetRetryPolicy.cancelTimer();
        UrlRequest urlRequest = this.request;
        if (urlRequest != null) {
            urlRequest.cancel();
        }
    }

    public final void createRequest() throws UnknownHostException {
        CronetEngine cronetEngineSelectCustomDnsEngine;
        byte[] bArr;
        String str = "";
        if (this.enableIpv6) {
            String host = Uri.parse(this.finalUrl).getHost();
            if (host == null) {
                host = "";
            }
            cronetEngineSelectCustomDnsEngine = PaytmCronet.getIpv6CronetEngine(host);
            if (cronetEngineSelectCustomDnsEngine == null) {
                throw new UnknownHostException("No IPv6 address available for " + host);
            }
            System.identityHashCode(cronetEngineSelectCustomDnsEngine);
        } else {
            cronetEngineSelectCustomDnsEngine = selectCustomDnsEngine();
            if (cronetEngineSelectCustomDnsEngine == null && (cronetEngineSelectCustomDnsEngine = PaytmCronet.INSTANCE.getCronetEngine()) == null) {
                throw new IllegalArgumentException("CronetEngine Not Initialised");
            }
        }
        CronetEngine cronetEngine = cronetEngineSelectCustomDnsEngine;
        this.cronetMatrices.setUrl(this.finalUrl);
        CronetRequest$cronetResponseListener$1 cronetRequest$cronetResponseListener$1 = this.cronetResponseListener;
        CronetRetryPolicy cronetRetryPolicy = this.retryPolicy;
        CronetRetryPolicy cronetRetryPolicy2 = null;
        if (cronetRetryPolicy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryPolicy");
            cronetRetryPolicy = null;
        }
        this.cronetRequestCallbacks = new CronetRequestCallbacks(cronetRequest$cronetResponseListener$1, cronetRetryPolicy, this.mType, this.isRetryOnTimeoutForIdempotentRequest, this.cronetMatrices, this, null, null, 192, null);
        if (CommonRequestUtils.INSTANCE.shouldInterceptRequest()) {
            this.finalUrl = NetworkModule.mockedResponseInterceptor.modifyRequest(this.finalUrl, this.mRequestHeaders);
        }
        String str2 = this.finalUrl;
        CronetRequestCallbacks cronetRequestCallbacks = this.cronetRequestCallbacks;
        PaytmCronet paytmCronet = PaytmCronet.INSTANCE;
        UrlRequest.Builder builderNewUrlRequestBuilder = cronetEngine.newUrlRequestBuilder(str2, cronetRequestCallbacks, paytmCronet.getRequestCallbackExecutor().getValue());
        this.mType.name();
        builderNewUrlRequestBuilder.setHttpMethod(this.mType.name()).setRequestFinishedListener(new RequestFinishedInfoListener(paytmCronet.getRequestCallbackExecutor().getValue(), this.cronetMatricesListener));
        ApiRequestPriority apiRequestPriority = this.mPriority;
        if (apiRequestPriority != null) {
            apiRequestPriority.name();
        }
        ApiRequestPriority apiRequestPriority2 = this.mPriority;
        int i10 = apiRequestPriority2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[apiRequestPriority2.ordinal()];
        if (i10 == 1) {
            builderNewUrlRequestBuilder.setPriority(2);
        } else if (i10 == 2) {
            builderNewUrlRequestBuilder.setPriority(3);
        } else if (i10 == 3 || i10 == 4) {
            builderNewUrlRequestBuilder.setPriority(4);
        } else {
            builderNewUrlRequestBuilder.setPriority(3);
        }
        if (!this.mEnableHeaderCaching) {
            builderNewUrlRequestBuilder.disableCache();
        }
        for (Map.Entry<String, String> entry : this.mRequestHeaders.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key != null && !StringsKt.isBlank(key) && value != null && !StringsKt.isBlank(value)) {
                builderNewUrlRequestBuilder.addHeader(key, value.toString());
            }
            if (FtRxP0tp.rjljd6i()) {
                str = ((Object) str) + key + " : " + value + ", ";
            }
        }
        if ((Intrinsics.areEqual(this.mType.name(), "POST") || Intrinsics.areEqual(this.mType.name(), "PUT") || Intrinsics.areEqual(this.mType.name(), "DELETE") || Intrinsics.areEqual(this.mType.name(), HttpClientStack.HttpPatch.METHOD_NAME)) && (bArr = this.mRequestBodyByte) != null) {
            CronetMatrices cronetMatrices = this.cronetMatrices;
            CronetRetryPolicy cronetRetryPolicy3 = this.retryPolicy;
            if (cronetRetryPolicy3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("retryPolicy");
            } else {
                cronetRetryPolicy2 = cronetRetryPolicy3;
            }
            builderNewUrlRequestBuilder.setUploadDataProvider(new CronetUploadProvider(bArr, cronetMatrices, cronetRetryPolicy2), PaytmCronet.INSTANCE.getRequestDataUploadExecutor().getValue());
        }
        this.requestBuilder = builderNewUrlRequestBuilder;
    }

    public final void deliverCronetSetupFailure$networkmodule_release(final Throwable t10) {
        Intrinsics.checkNotNullParameter(t10, "t");
        final CronetSetupFailureListener cronetSetupFailureListener = this.cronetSetupFailureListener;
        if (cronetSetupFailureListener != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.paytm.network.cronet.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    cronetSetupFailureListener.onCronetSetupFailed(t10);
                }
            });
        }
    }

    @Override // com.paytm.network.cronet.CustomDnsRetryController
    public String getActiveCustomDnsResolver() {
        CustomDnsRetryInfo customDnsRetryInfo = this.customDnsResolved;
        if (customDnsRetryInfo != null) {
            return customDnsRetryInfo.getDnsServer();
        }
        return null;
    }

    @Override // com.paytm.network.cronet.CustomDnsRetryController
    public boolean getActiveCustomDnsWasSticky() {
        CustomDnsRetryInfo customDnsRetryInfo = this.customDnsResolved;
        return customDnsRetryInfo != null && customDnsRetryInfo.getWasSticky();
    }

    @Override // com.paytm.network.cronet.CustomDnsRetryController
    public String getCustomDnsHost() {
        String host = Uri.parse(this.finalUrl).getHost();
        return host == null ? "" : host;
    }

    @Override // com.paytm.network.cronet.CustomDnsRetryController
    public boolean getCustomDnsRetryDone() {
        return this.customDnsRetryDone;
    }

    @Override // com.paytm.network.cronet.CustomDnsRetryController
    public String getDemotedStickyResolver() {
        return this.demotedStickyResolver;
    }

    public final boolean getEnableRetryCount() {
        return this.enableRetryCount;
    }

    public final Map<String, String> getFormDataMap() {
        return this.formDataMap;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final JSONObject getMDisplayJsonObject() {
        return this.mDisplayJsonObject;
    }

    public final boolean getMForceReceiveUiThread() {
        return this.mForceReceiveUiThread;
    }

    public final String getMRequestBodyContentType() {
        return this.mRequestBodyContentType;
    }

    public final IJRPaytmDataModel getMResponseModel() {
        return this.mResponseModel;
    }

    public final Object getMTag() {
        return this.mTag;
    }

    public final String getMVerticalId() {
        return this.mVerticalId;
    }

    public final String getMid() {
        return this.mid;
    }

    public final boolean getMshouldDisplayErrorAfterParsing() {
        return this.mshouldDisplayErrorAfterParsing;
    }

    public final String getMxappridValue() {
        return this.mxappridValue;
    }

    public final ResponseAndMatricesFactory getResponseAndMatricesFactory() {
        return this.responseAndMatricesFactory;
    }

    public final int getRetriesDone() {
        return this.retriesDone;
    }

    public final boolean getRetryAfterRequestSent() {
        return this.retryAfterRequestSent;
    }

    @Override // com.paytm.network.cronet.CustomDnsRetryController
    public boolean isCustomDnsEligible() {
        return !this.enableIpv6;
    }

    public final boolean isRetryAvailable() {
        int i10 = this.retriesDone;
        NetworkRetryPolicy networkRetryPolicy = this.mRetryPolicy;
        return i10 < (networkRetryPolicy != null ? networkRetryPolicy.getMaximumRetryCount() : 1);
    }

    /* JADX INFO: renamed from: isRetryOnTimeoutForIdempotentRequest, reason: from getter */
    public final boolean getIsRetryOnTimeoutForIdempotentRequest() {
        return this.isRetryOnTimeoutForIdempotentRequest;
    }

    @Override // com.paytm.network.cronet.CustomDnsRetryController
    public void markCustomDnsRetry(CustomDnsRetryInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.customDnsResolved = info;
        stampCustomDnsMatrices(info);
    }

    @Override // com.paytm.network.cronet.CustomDnsRetryController
    public void retryThroughCustomDns(CustomDnsRetryInfo info) throws UnknownHostException {
        Intrinsics.checkNotNullParameter(info, "info");
        markCustomDnsRetry(info);
        createRequest();
        startRequest();
    }

    public final void setCronetSetupFailureListener(CronetSetupFailureListener listener) {
        this.cronetSetupFailureListener = listener;
    }

    @Override // com.paytm.network.cronet.CustomDnsRetryController
    public void setCustomDnsRetryDone(boolean z10) {
        this.customDnsRetryDone = z10;
    }

    @Override // com.paytm.network.cronet.CustomDnsRetryController
    public void setDemotedStickyResolver(String str) {
        this.demotedStickyResolver = str;
    }

    public final void startRequest() {
        int i10;
        UrlRequest.Builder builder;
        int i11 = this.retriesDone + 1;
        this.retriesDone = i11;
        this.cronetMatrices.setRetryNumber(i11);
        int i12 = this.retriesDone;
        if (i12 != 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("RETRY_");
            sb2.append(i12);
        }
        this.mType.name();
        this.cronetMatrices.isRequestSent();
        this.cronetMatrices.getWasRequestSentEverTrue();
        if (this.enableRetryCount && (i10 = this.retriesDone) != 0 && (builder = this.requestBuilder) != null) {
            builder.addHeader("x-retry-count", String.valueOf(i10));
        }
        UrlRequest.Builder builder2 = this.requestBuilder;
        CronetRetryPolicy cronetRetryPolicy = null;
        UrlRequest urlRequestBuild = builder2 != null ? builder2.build() : null;
        this.request = urlRequestBuild;
        if (urlRequestBuild == null) {
            throw new IllegalArgumentException("Request is Null");
        }
        CronetRequestCallbacks cronetRequestCallbacks = this.cronetRequestCallbacks;
        if (cronetRequestCallbacks != null) {
            cronetRequestCallbacks.setupReceiverChannel$networkmodule_release();
        }
        this.dnsPrefetch = DNSPrefetch.INSTANCE.getDnsPrefetchStatus();
        CronetRetryPolicy cronetRetryPolicy2 = this.retryPolicy;
        if (cronetRetryPolicy2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("retryPolicy");
        } else {
            cronetRetryPolicy = cronetRetryPolicy2;
        }
        cronetRetryPolicy.startConnectionTimer(urlRequestBuild);
        urlRequestBuild.start();
    }

    public /* synthetic */ CronetRequest(Context context, String str, CJRCommonNetworkCall.MethodType methodType, String str2, Map map, IJRPaytmDataModel iJRPaytmDataModel, byte[] bArr, Map map2, boolean z10, boolean z11, boolean z12, JSONObject jSONObject, NetworkRetryPolicy networkRetryPolicy, ApiRequestPriority apiRequestPriority, boolean z13, boolean z14, String str3, Object obj, String str4, String str5, boolean z15, boolean z16, CronetMatrices cronetMatrices, ResponseAndMatricesFactory responseAndMatricesFactory, boolean z17, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, methodType, str2, map, iJRPaytmDataModel, bArr, map2, z10, z11, z12, jSONObject, networkRetryPolicy, apiRequestPriority, z13, z14, str3, obj, str4, str5, (i10 & 1048576) != 0 ? false : z15, (i10 & 2097152) != 0 ? false : z16, cronetMatrices, responseAndMatricesFactory, (i10 & 16777216) != 0 ? false : z17);
    }
}
