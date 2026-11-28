package com.paytm.network;

import android.content.Context;
import com.google.gson.JsonParseException;
import com.paytm.network.api.dispatcher.NetworkDispatcher;
import com.paytm.network.listener.MatricesListener;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.listener.ResponseListener;
import com.paytm.network.model.CacheMatrices;
import com.paytm.network.model.ConnectionMatrices;
import com.paytm.network.model.DecompressionData;
import com.paytm.network.model.Header;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytm.network.model.NetworkResponseData;
import com.paytm.network.model.PaytmCommonApiSuccessModel;
import com.paytm.network.speed.InternetSpeed11;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytm.network.utils.CommonUtils;
import com.paytm.network.utils.CronetUtils;
import com.paytm.network.utils.ErrorUtils;
import com.paytm.network.utils.NetworkModule;
import com.paytm.network.utils.PaytmNetworkConstants;
import com.paytm.network.utils.RedirectTelemetry;
import com.paytm.network.utils.ResponseDecodingUtils;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.VX4rr;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 z2\u00020\u0001:\u0001zBá\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0013\u001a\u00020\r\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u001b\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010 \u001a\u00020\r\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$J\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020'2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b*\u0010)J\u0017\u0010-\u001a\u00020'2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0019\u0010/\u001a\u0004\u0018\u00010\b2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b/\u00100JK\u00109\u001a\u00020%2\b\u00101\u001a\u0004\u0018\u00010\u00022\u0006\u00103\u001a\u0002022\n\b\u0002\u00105\u001a\u0004\u0018\u0001042\b\u00106\u001a\u0004\u0018\u00010+2\b\b\u0002\u00107\u001a\u00020\r2\b\u00108\u001a\u0004\u0018\u000104H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020'2\u0006\u0010;\u001a\u00020\bH\u0002¢\u0006\u0004\b<\u0010=J)\u0010?\u001a\u00020'2\u0006\u00108\u001a\u0002042\b\u0010;\u001a\u0004\u0018\u00010\b2\u0006\u0010>\u001a\u00020%H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020'H\u0002¢\u0006\u0004\bA\u0010BJ3\u0010F\u001a\u00020'2\"\u0010E\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020Cj\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002`DH\u0002¢\u0006\u0004\bF\u0010GJ\r\u0010H\u001a\u00020'¢\u0006\u0004\bH\u0010BJ\r\u0010I\u001a\u00020'¢\u0006\u0004\bI\u0010BR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010JR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010KR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010LR\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010MR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010NR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010J\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010SR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010JR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010JR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010JR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010JR\u0014\u0010\u0013\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010SR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010TR\"\u0010\u0016\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010J\u001a\u0004\bU\u0010P\"\u0004\bV\u0010RR$\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010J\u001a\u0004\bW\u0010P\"\u0004\bX\u0010RR\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010JR\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010YR.\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010JR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010_R\u0014\u0010 \u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010SR\u0016\u0010\"\u001a\u0004\u0018\u00010!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010`R\u0018\u0010a\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010d\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010f\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010h\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010SR\u0016\u0010i\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010SR\u0018\u0010j\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010m\u001a\u00020l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010o\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010SR\u0017\u0010q\u001a\u00020p8\u0006¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010tR\u0017\u0010v\u001a\u00020u8\u0006¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y¨\u0006{"}, d2 = {"Lcom/paytm/network/ResponseAndMatricesFactory;", "", "", "libraryUsed", "Lcom/paytm/network/listener/PaytmCommonApiListener;", "apiListener", "Lcom/paytm/network/NetworkModuleErrorInterface;", "errorListener", "Lcom/paytm/network/model/IJRPaytmDataModel;", "responseModel", "Landroid/content/Context;", "mContext", "mUrl", "", "mForceReceiveUiThread", "mScreenName", "mSubVertical", "sourceVerticalName", "mid", "isHomeSettled", "Lcom/paytm/network/CJRCommonNetworkCall$MethodType;", "mMethodType", "xAppRID", "mRequestBody", "mVerticalId", "Lcom/paytm/network/CJRCommonNetworkCall$UserFacing;", "mUserFacing", "", "mRequestHeaders", "flowName", "Lcom/paytm/network/NetworkRetryPolicy;", "mRetryPolicy", "extraLoggingEnabled", "Lcom/paytm/network/CJRCommonNetworkCall;", "networkCall", "<init>", "(Ljava/lang/String;Lcom/paytm/network/listener/PaytmCommonApiListener;Lcom/paytm/network/NetworkModuleErrorInterface;Lcom/paytm/network/model/IJRPaytmDataModel;Landroid/content/Context;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/paytm/network/CJRCommonNetworkCall$MethodType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/network/CJRCommonNetworkCall$UserFacing;Ljava/util/Map;Ljava/lang/String;Lcom/paytm/network/NetworkRetryPolicy;ZLcom/paytm/network/CJRCommonNetworkCall;)V", "Lcom/paytm/network/model/NetworkCustomError;", "e", "", "attemptRetry", "(Lcom/paytm/network/model/NetworkCustomError;)V", "parseError", "Lcom/paytm/network/model/NetworkResponseData;", "response", "parseResponseData", "(Lcom/paytm/network/model/NetworkResponseData;)V", "getResponseModel", "(Lcom/paytm/network/model/NetworkResponseData;)Lcom/paytm/network/model/IJRPaytmDataModel;", "msg", "Lcom/paytm/network/model/NetworkCustomError$ErrorType;", "mErrorType", "", "httpStatusCode", "mResponse", "isErrorRecoverable", "statusCode", "createError", "(Ljava/lang/String;Lcom/paytm/network/model/NetworkCustomError$ErrorType;Ljava/lang/Integer;Lcom/paytm/network/model/NetworkResponseData;ZLjava/lang/Integer;)Lcom/paytm/network/model/NetworkCustomError;", "dataModel", "dispatchSuccessResponse", "(Lcom/paytm/network/model/IJRPaytmDataModel;)V", "customError", "dispatchErrorResponse", "(ILcom/paytm/network/model/IJRPaytmDataModel;Lcom/paytm/network/model/NetworkCustomError;)V", "checkCallbacks", "()V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "additionalParam", "handleSSLPinningErrors", "(Ljava/util/HashMap;)V", "cleanup", "cancelPendingRetries", "Ljava/lang/String;", "Lcom/paytm/network/listener/PaytmCommonApiListener;", "Lcom/paytm/network/NetworkModuleErrorInterface;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Landroid/content/Context;", "getMUrl", "()Ljava/lang/String;", "setMUrl", "(Ljava/lang/String;)V", "Z", "Lcom/paytm/network/CJRCommonNetworkCall$MethodType;", "getXAppRID", "setXAppRID", "getMRequestBody", "setMRequestBody", "Lcom/paytm/network/CJRCommonNetworkCall$UserFacing;", "Ljava/util/Map;", "getMRequestHeaders", "()Ljava/util/Map;", "setMRequestHeaders", "(Ljava/util/Map;)V", "Lcom/paytm/network/NetworkRetryPolicy;", "Lcom/paytm/network/CJRCommonNetworkCall;", "receivedResponse", "Lcom/paytm/network/model/NetworkResponseData;", "Lcom/paytm/network/model/ConnectionMatrices;", "connectionMatrices", "Lcom/paytm/network/model/ConnectionMatrices;", "matricesReceived", "I", "responseReceived", "isSuccessResponse", AddMoneyConstants.THIRD_PARTY_ERROR, "Lcom/paytm/network/model/NetworkCustomError;", "Lkotlinx/coroutines/QLaNltKD;", "retryScope", "Lkotlinx/coroutines/QLaNltKD;", "isRetryInProgress", "Lcom/paytm/network/listener/ResponseListener;", "responseListener", "Lcom/paytm/network/listener/ResponseListener;", "getResponseListener", "()Lcom/paytm/network/listener/ResponseListener;", "Lcom/paytm/network/listener/MatricesListener;", "matricesListener", "Lcom/paytm/network/listener/MatricesListener;", "getMatricesListener", "()Lcom/paytm/network/listener/MatricesListener;", "Companion", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ResponseAndMatricesFactory {
    private static final String TAG = "ResponseAndMatricesFactory";
    private final PaytmCommonApiListener apiListener;
    private ConnectionMatrices connectionMatrices;
    private NetworkCustomError error;
    private final NetworkModuleErrorInterface errorListener;
    private final boolean extraLoggingEnabled;
    private String flowName;
    private final boolean isHomeSettled;
    private volatile boolean isRetryInProgress;
    private boolean isSuccessResponse;
    private final String libraryUsed;
    private final Context mContext;
    private final boolean mForceReceiveUiThread;
    private CJRCommonNetworkCall.MethodType mMethodType;
    private String mRequestBody;
    private Map<String, String> mRequestHeaders;
    private NetworkRetryPolicy mRetryPolicy;
    private final String mScreenName;
    private final String mSubVertical;
    private String mUrl;
    private final CJRCommonNetworkCall.UserFacing mUserFacing;
    private final String mVerticalId;
    private final MatricesListener matricesListener;
    private int matricesReceived;
    private final String mid;
    private final CJRCommonNetworkCall networkCall;
    private NetworkResponseData receivedResponse;
    private final ResponseListener responseListener;
    private IJRPaytmDataModel responseModel;
    private boolean responseReceived;
    private QLaNltKD retryScope;
    private final String sourceVerticalName;
    private String xAppRID;

    /* JADX INFO: renamed from: com.paytm.network.ResponseAndMatricesFactory$attemptRetry$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.network.ResponseAndMatricesFactory$attemptRetry$1", f = "ResponseAndMatricesFactory.kt", i = {0}, l = {243}, m = "invokeSuspend", n = {"delayStartTime"}, s = {"J$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $connectTimeout;
        final /* synthetic */ long $readTimeout;
        final /* synthetic */ String $requestUrl;
        final /* synthetic */ long $retryInterval;
        final /* synthetic */ int $retryLogNumber;
        final /* synthetic */ long $writeTimeout;
        long J$0;
        int label;
        final /* synthetic */ ResponseAndMatricesFactory this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i10, long j10, String str, ResponseAndMatricesFactory responseAndMatricesFactory, long j11, long j12, long j13, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$retryLogNumber = i10;
            this.$retryInterval = j10;
            this.$requestUrl = str;
            this.this$0 = responseAndMatricesFactory;
            this.$connectTimeout = j11;
            this.$writeTimeout = j12;
            this.$readTimeout = j13;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$retryLogNumber, this.$retryInterval, this.$requestUrl, this.this$0, this.$connectTimeout, this.$writeTimeout, this.$readTimeout, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                try {
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long j10 = this.$retryInterval;
                        this.J$0 = jCurrentTimeMillis;
                        this.label = 1;
                        if (VX4rr.aXYSYCVY(j10, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    System.currentTimeMillis();
                    this.this$0.mRetryPolicy.updateEnhancedTimeoutsForRetry(this.$connectTimeout, this.$writeTimeout, this.$readTimeout);
                    this.this$0.mRetryPolicy.getConnectTimeout();
                    this.this$0.mRetryPolicy.getWriteTimeout();
                    this.this$0.mRetryPolicy.getReadTimeout();
                    this.this$0.networkCall.startNetworkCall();
                } catch (CancellationException unused) {
                } catch (Exception e10) {
                    e10.getMessage();
                }
                this.this$0.isRetryInProgress = false;
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                this.this$0.isRetryInProgress = false;
                throw th2;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.network.ResponseAndMatricesFactory$attemptRetry$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.network.ResponseAndMatricesFactory$attemptRetry$2", f = "ResponseAndMatricesFactory.kt", i = {0}, l = {285}, m = "invokeSuspend", n = {"delayStartTime"}, s = {"J$0"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $requestUrl;
        final /* synthetic */ int $retryLogNumber;
        long J$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i10, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$retryLogNumber = i10;
            this.$requestUrl = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ResponseAndMatricesFactory.this.new AnonymousClass2(this.$retryLogNumber, this.$requestUrl, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                try {
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.J$0 = System.currentTimeMillis();
                        this.label = 1;
                        if (VX4rr.aXYSYCVY(200L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    System.currentTimeMillis();
                    ResponseAndMatricesFactory.this.mRetryPolicy.updateTimeoutsForRetry();
                    ResponseAndMatricesFactory.this.mRetryPolicy.getConnectTimeout();
                    ResponseAndMatricesFactory.this.mRetryPolicy.getWriteTimeout();
                    ResponseAndMatricesFactory.this.mRetryPolicy.getReadTimeout();
                    ResponseAndMatricesFactory.this.networkCall.startNetworkCall();
                } catch (CancellationException unused) {
                } catch (Exception e10) {
                    e10.getMessage();
                }
                ResponseAndMatricesFactory.this.isRetryInProgress = false;
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                ResponseAndMatricesFactory.this.isRetryInProgress = false;
                throw th2;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public ResponseAndMatricesFactory(String libraryUsed, PaytmCommonApiListener apiListener, NetworkModuleErrorInterface networkModuleErrorInterface, IJRPaytmDataModel iJRPaytmDataModel, Context context, String str, boolean z10, String str2, String str3, String str4, String str5, boolean z11, CJRCommonNetworkCall.MethodType methodType, String xAppRID, String str6, String str7, CJRCommonNetworkCall.UserFacing userFacing, Map<String, String> mRequestHeaders, String str8, NetworkRetryPolicy mRetryPolicy, boolean z12, CJRCommonNetworkCall cJRCommonNetworkCall) {
        Intrinsics.checkNotNullParameter(libraryUsed, "libraryUsed");
        Intrinsics.checkNotNullParameter(apiListener, "apiListener");
        Intrinsics.checkNotNullParameter(xAppRID, "xAppRID");
        Intrinsics.checkNotNullParameter(mRequestHeaders, "mRequestHeaders");
        Intrinsics.checkNotNullParameter(mRetryPolicy, "mRetryPolicy");
        this.libraryUsed = libraryUsed;
        this.apiListener = apiListener;
        this.errorListener = networkModuleErrorInterface;
        this.responseModel = iJRPaytmDataModel;
        this.mContext = context;
        this.mUrl = str;
        this.mForceReceiveUiThread = z10;
        this.mScreenName = str2;
        this.mSubVertical = str3;
        this.sourceVerticalName = str4;
        this.mid = str5;
        this.isHomeSettled = z11;
        this.mMethodType = methodType;
        this.xAppRID = xAppRID;
        this.mRequestBody = str6;
        this.mVerticalId = str7;
        this.mUserFacing = userFacing;
        this.mRequestHeaders = mRequestHeaders;
        this.flowName = str8;
        this.mRetryPolicy = mRetryPolicy;
        this.extraLoggingEnabled = z12;
        this.networkCall = cJRCommonNetworkCall;
        this.matricesReceived = -1;
        this.retryScope = YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY().plus(S104V.aXYSYCVY(null, 1, null)));
        this.responseListener = new ResponseListener() { // from class: com.paytm.network.ResponseAndMatricesFactory$responseListener$1
            @Override // com.paytm.network.listener.ResponseListener
            public void parseInvalidArgumentError(String message) {
                this.this$0.matricesReceived++;
                this.this$0.parseError(this.this$0.createError(message, NetworkCustomError.ErrorType.InvalidArgumentError, -1, null, false, -1));
                this.this$0.checkCallbacks();
            }

            @Override // com.paytm.network.listener.ResponseListener
            public void parseResponse(NetworkResponseData response) {
                NetworkResponseData networkResponseData;
                CJRCommonNetworkCall cJRCommonNetworkCall2;
                String message;
                String strSubstringAfter$default;
                String strSubstringBefore$default;
                String string;
                Intrinsics.checkNotNullParameter(response, "response");
                this.this$0.getMUrl();
                response.getStatusCode();
                response.getFinishedReason();
                this.this$0.receivedResponse = response;
                int finishedReason = response.getFinishedReason();
                if (finishedReason != 0) {
                    boolean z13 = true;
                    if (finishedReason == 1) {
                        Exception exception = response.getException();
                        if (exception != null) {
                            exception.getMessage();
                        }
                        if (response.getException() == null || !(response.getException() instanceof NetworkCustomError)) {
                            Exception exception2 = response.getException();
                            if (exception2 != null && (message = exception2.getMessage()) != null && (strSubstringAfter$default = StringsKt.substringAfter$default(message, "Retryable=", (String) null, 2, (Object) null)) != null && (strSubstringBefore$default = StringsKt.substringBefore$default(strSubstringAfter$default, ",", (String) null, 2, (Object) null)) != null && (string = StringsKt.trim((CharSequence) strSubstringBefore$default).toString()) != null) {
                                Boolean.parseBoolean(string);
                            }
                            CommonUtils commonUtils = CommonUtils.INSTANCE;
                            CJRCommonNetworkCall.MethodType methodType2 = this.this$0.mMethodType;
                            if (!commonUtils.isIdempotentMethod(methodType2 != null ? methodType2.name() : null) && ((cJRCommonNetworkCall2 = this.this$0.networkCall) == null || !cJRCommonNetworkCall2.isRetryOnTimeoutForIdempotentRequest())) {
                                z13 = false;
                            }
                            boolean z14 = z13;
                            ResponseAndMatricesFactory responseAndMatricesFactory = this.this$0;
                            Exception exception3 = response.getException();
                            networkResponseData = response;
                            responseAndMatricesFactory.parseError(responseAndMatricesFactory.createError(exception3 != null ? exception3.getMessage() : null, NetworkCustomError.ErrorType.NoConnectionError, null, response, z14, response.getStatusCode()));
                        } else {
                            ResponseAndMatricesFactory responseAndMatricesFactory2 = this.this$0;
                            Exception exception4 = response.getException();
                            Intrinsics.checkNotNull(exception4, "null cannot be cast to non-null type com.paytm.network.model.NetworkCustomError");
                            String message2 = ((NetworkCustomError) exception4).getMessage();
                            Exception exception5 = response.getException();
                            Intrinsics.checkNotNull(exception5, "null cannot be cast to non-null type com.paytm.network.model.NetworkCustomError");
                            NetworkCustomError.ErrorType mErrorType = ((NetworkCustomError) exception5).mErrorType;
                            Intrinsics.checkNotNullExpressionValue(mErrorType, "mErrorType");
                            Exception exception6 = response.getException();
                            Intrinsics.checkNotNull(exception6, "null cannot be cast to non-null type com.paytm.network.model.NetworkCustomError");
                            networkResponseData = response;
                            responseAndMatricesFactory2.parseError(responseAndMatricesFactory2.createError(message2, mErrorType, null, networkResponseData, ((NetworkCustomError) exception6).isRecoverable(), response.getStatusCode()));
                        }
                        CJRCommonNetworkCall cJRCommonNetworkCall3 = this.this$0.networkCall;
                        if (cJRCommonNetworkCall3 != null) {
                            Integer statusCode = networkResponseData.getStatusCode();
                            cJRCommonNetworkCall3.setPreviousErrorCode(statusCode != null ? statusCode.intValue() : -10000);
                        }
                    }
                } else {
                    this.this$0.parseResponseData(response);
                }
                this.this$0.checkCallbacks();
            }
        };
        this.matricesListener = new MatricesListener() { // from class: com.paytm.network.ResponseAndMatricesFactory$matricesListener$1
            @Override // com.paytm.network.listener.MatricesListener
            public void onMatricesReceived(ConnectionMatrices matricesObject) {
                Intrinsics.checkNotNullParameter(matricesObject, "matricesObject");
                this.this$0.matricesReceived++;
                this.this$0.connectionMatrices = matricesObject;
                if (this.this$0.isRetryInProgress) {
                    return;
                }
                this.this$0.checkCallbacks();
            }
        };
    }

    private final synchronized void attemptRetry(NetworkCustomError e10) {
        CJRCommonNetworkCall cJRCommonNetworkCall;
        try {
            Objects.toString(e10.mErrorType);
            if (this.isRetryInProgress) {
                return;
            }
            if (!e10.isRecoverable() || (cJRCommonNetworkCall = this.networkCall) == null || !cJRCommonNetworkCall.isRetryAvailable()) {
                e10.isRecoverable();
                CJRCommonNetworkCall cJRCommonNetworkCall2 = this.networkCall;
                if (cJRCommonNetworkCall2 == null) {
                    throw e10;
                }
                cJRCommonNetworkCall2.isRetryAvailable();
                throw e10;
            }
            int noOfRetriesDone = this.networkCall.getNoOfRetriesDone();
            this.mRetryPolicy.getMaximumRetryCount();
            String str = this.mUrl;
            if (str == null) {
                str = "Unknown URL";
            }
            String str2 = str;
            int i10 = noOfRetriesDone + 1;
            NetworkCustomError.ErrorType errorType = e10.mErrorType;
            e10.isRecoverable();
            Objects.toString(errorType);
            if (!this.mRetryPolicy.hasEnhancedPolicies()) {
                this.mRetryPolicy.getBackoffMultiplier();
                this.isRetryInProgress = true;
                kotlinx.coroutines.Lx1jI.zDWsfFRp(this.retryScope, null, null, new AnonymousClass2(i10, str2, null), 3, null);
                return;
            }
            long retryInterval = this.mRetryPolicy.getRetryInterval(noOfRetriesDone);
            long retryConnectTimeout = this.mRetryPolicy.getRetryConnectTimeout(noOfRetriesDone);
            long retryWriteTimeout = this.mRetryPolicy.getRetryWriteTimeout(noOfRetriesDone);
            long retryReadTimeout = this.mRetryPolicy.getRetryReadTimeout(noOfRetriesDone);
            RetryStrategy strategy = this.mRetryPolicy.getRetryIntervalPolicy().getStrategy();
            this.mRetryPolicy.getRetryIntervalPolicy().getBaseIntervalTime();
            this.mRetryPolicy.getRetryIntervalPolicy().getMultiplier();
            Objects.toString(strategy);
            RetryStrategy strategy2 = this.mRetryPolicy.getRetryTimeoutPolicy().getStrategy();
            this.mRetryPolicy.getRetryTimeoutPolicy().getMultiplier();
            Objects.toString(strategy2);
            this.isRetryInProgress = true;
            kotlinx.coroutines.Lx1jI.zDWsfFRp(this.retryScope, null, null, new AnonymousClass1(i10, retryInterval, str2, this, retryConnectTimeout, retryWriteTimeout, retryReadTimeout, null), 3, null);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:136:0x023f A[Catch: all -> 0x0013, TryCatch #0 {all -> 0x0013, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000e, B:13:0x0019, B:15:0x001d, B:18:0x002d, B:20:0x0040, B:22:0x0046, B:24:0x0065, B:26:0x006f, B:28:0x007c, B:30:0x0086, B:32:0x0091, B:35:0x0098, B:36:0x00a3, B:38:0x00a7, B:41:0x00ae, B:42:0x00b9, B:44:0x00bd, B:47:0x00c4, B:48:0x00cf, B:50:0x00d3, B:51:0x00da, B:53:0x0101, B:55:0x0105, B:58:0x010d, B:61:0x0114, B:63:0x011c, B:65:0x0120, B:67:0x0126, B:68:0x0134, B:70:0x0138, B:71:0x013b, B:73:0x013f, B:75:0x0143, B:77:0x0149, B:80:0x0155, B:102:0x01b5, B:104:0x01b9, B:108:0x01c6, B:81:0x016e, B:83:0x0174, B:85:0x017a, B:87:0x0185, B:89:0x018b, B:92:0x0197, B:95:0x019e, B:97:0x01a2, B:99:0x01a8, B:101:0x01b2, B:109:0x01d0, B:111:0x01d6, B:113:0x01dc, B:114:0x01e0, B:116:0x01eb, B:117:0x01f2, B:119:0x01f6, B:122:0x01fd, B:123:0x0208, B:125:0x020e, B:127:0x0212, B:128:0x021a, B:130:0x021e, B:132:0x0224, B:134:0x022c, B:136:0x023f, B:138:0x024b, B:141:0x0263, B:142:0x0266, B:144:0x026e, B:146:0x0274, B:148:0x0283, B:149:0x0288, B:151:0x0290, B:153:0x0296, B:155:0x029b, B:157:0x029f, B:159:0x02a6, B:161:0x02bb, B:163:0x02c1, B:165:0x02c5, B:167:0x02c9, B:169:0x02cf, B:171:0x02d4, B:175:0x02da, B:177:0x02e1, B:179:0x02e7, B:181:0x02ed, B:183:0x02f3, B:185:0x02f9, B:187:0x0306, B:188:0x030a, B:190:0x0315, B:192:0x031d, B:195:0x032d, B:197:0x0333, B:198:0x0346, B:200:0x034e, B:201:0x0356, B:203:0x0367, B:204:0x036f, B:206:0x0374, B:207:0x0378), top: B:214:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x024b A[Catch: all -> 0x0013, TryCatch #0 {all -> 0x0013, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000e, B:13:0x0019, B:15:0x001d, B:18:0x002d, B:20:0x0040, B:22:0x0046, B:24:0x0065, B:26:0x006f, B:28:0x007c, B:30:0x0086, B:32:0x0091, B:35:0x0098, B:36:0x00a3, B:38:0x00a7, B:41:0x00ae, B:42:0x00b9, B:44:0x00bd, B:47:0x00c4, B:48:0x00cf, B:50:0x00d3, B:51:0x00da, B:53:0x0101, B:55:0x0105, B:58:0x010d, B:61:0x0114, B:63:0x011c, B:65:0x0120, B:67:0x0126, B:68:0x0134, B:70:0x0138, B:71:0x013b, B:73:0x013f, B:75:0x0143, B:77:0x0149, B:80:0x0155, B:102:0x01b5, B:104:0x01b9, B:108:0x01c6, B:81:0x016e, B:83:0x0174, B:85:0x017a, B:87:0x0185, B:89:0x018b, B:92:0x0197, B:95:0x019e, B:97:0x01a2, B:99:0x01a8, B:101:0x01b2, B:109:0x01d0, B:111:0x01d6, B:113:0x01dc, B:114:0x01e0, B:116:0x01eb, B:117:0x01f2, B:119:0x01f6, B:122:0x01fd, B:123:0x0208, B:125:0x020e, B:127:0x0212, B:128:0x021a, B:130:0x021e, B:132:0x0224, B:134:0x022c, B:136:0x023f, B:138:0x024b, B:141:0x0263, B:142:0x0266, B:144:0x026e, B:146:0x0274, B:148:0x0283, B:149:0x0288, B:151:0x0290, B:153:0x0296, B:155:0x029b, B:157:0x029f, B:159:0x02a6, B:161:0x02bb, B:163:0x02c1, B:165:0x02c5, B:167:0x02c9, B:169:0x02cf, B:171:0x02d4, B:175:0x02da, B:177:0x02e1, B:179:0x02e7, B:181:0x02ed, B:183:0x02f3, B:185:0x02f9, B:187:0x0306, B:188:0x030a, B:190:0x0315, B:192:0x031d, B:195:0x032d, B:197:0x0333, B:198:0x0346, B:200:0x034e, B:201:0x0356, B:203:0x0367, B:204:0x036f, B:206:0x0374, B:207:0x0378), top: B:214:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x0261  */
    public final synchronized void checkCallbacks() {
        Integer statusCode;
        NetworkResponse networkResponse;
        NetworkResponse networkResponse2;
        NetworkResponse networkResponse3;
        String str;
        ConnectionMatrices connectionMatrices;
        Map<String, String> headers;
        Map<String, String> headers2;
        Map<String, String> headers3;
        try {
            if (this.responseReceived) {
                int i10 = this.matricesReceived;
                CJRCommonNetworkCall cJRCommonNetworkCall = this.networkCall;
                if (i10 == (cJRCommonNetworkCall != null ? cJRCommonNetworkCall.getNoOfRetriesDone() : 0) && this.errorListener != null && !Intrinsics.areEqual(this.mVerticalId, CJRCommonNetworkCall.VerticalId.ERROR_SDK.toString())) {
                    HashMap<String, String> map = new HashMap<>();
                    map.put("network_library_name", this.libraryUsed);
                    NetworkResponseData networkResponseData = this.receivedResponse;
                    map.put("protocol", String.valueOf(networkResponseData != null ? networkResponseData.getProtocol() : null));
                    map.put("screen_name", String.valueOf(this.mScreenName));
                    map.put("x-app-rid", this.xAppRID);
                    CJRCommonNetworkCall cJRCommonNetworkCall2 = this.networkCall;
                    map.put("retryCount", String.valueOf(cJRCommonNetworkCall2 != null ? Integer.valueOf(cJRCommonNetworkCall2.getNoOfRetriesDone()) : null));
                    CJRCommonNetworkCall cJRCommonNetworkCall3 = this.networkCall;
                    map.put(PaytmNetworkConstants.PREVIOUS_ERROR_CODE, String.valueOf(cJRCommonNetworkCall3 != null ? Integer.valueOf(cJRCommonNetworkCall3.getPreviousErrorCode()) : null));
                    String str2 = this.sourceVerticalName;
                    if (str2 != null && !StringsKt.isBlank(str2)) {
                        map.put("source_vertical_name", this.sourceVerticalName.toString());
                    }
                    String str3 = this.mid;
                    if (str3 != null && !StringsKt.isBlank(str3)) {
                        map.put(p497q7.Lx1jI.aXYSYCVY, this.mid.toString());
                    }
                    String str4 = this.mSubVertical;
                    if (str4 != null && !StringsKt.isBlank(str4)) {
                        map.put("subVerticalName", this.mSubVertical.toString());
                    }
                    if (this.extraLoggingEnabled) {
                        map.put(PaytmNetworkConstants.EXTRA_LOGGING_ENABLED, "true");
                    }
                    InternetSpeed11 internetSpeed11 = InternetSpeed11.INSTANCE;
                    map.put("currentBandwidth", String.valueOf(internetSpeed11.getCurrentBandwidth()));
                    map.put("currentNetworkState", String.valueOf(internetSpeed11.getNETWORK_STATE().getValue()));
                    if (NetworkModule.isCustomResolver()) {
                        ConnectionMatrices connectionMatrices2 = this.connectionMatrices;
                        String customDnsResolver = connectionMatrices2 != null ? connectionMatrices2.getCustomDnsResolver() : null;
                        if (customDnsResolver != null && !StringsKt.isBlank(customDnsResolver) && !Intrinsics.areEqual(customDnsResolver, "system")) {
                            ConnectionMatrices connectionMatrices3 = this.connectionMatrices;
                            int customDnsAttemptIndex = connectionMatrices3 != null ? connectionMatrices3.getCustomDnsAttemptIndex() : -1;
                            map.put(PaytmNetworkConstants.CUSTOM_DNS_RESOLVER, customDnsResolver);
                            map.put(PaytmNetworkConstants.CUSTOM_DNS_ATTEMPT_INDEX, String.valueOf(customDnsAttemptIndex));
                        }
                    }
                    CJRCommonNetworkCall cJRCommonNetworkCall4 = this.networkCall;
                    if (cJRCommonNetworkCall4 != null) {
                        cJRCommonNetworkCall4.putE2eCryptoTimings(map);
                    }
                    ConnectionMatrices connectionMatrices4 = this.connectionMatrices;
                    if (connectionMatrices4 != null) {
                        NetworkResponseData networkResponseData2 = this.receivedResponse;
                        String str5 = (networkResponseData2 == null || (headers3 = networkResponseData2.getHeaders()) == null) ? null : headers3.get(CJRNetworkConstants.HEADER_AKAMAI_DATA);
                        if (str5 != null) {
                            CommonUtils commonUtils = CommonUtils.INSTANCE;
                            Map<String, String> akamaiData = commonUtils.parseAkamaiData(str5);
                            connectionMatrices4.setGrn(akamaiData.get(CJRNetworkConstants.HEADER_AKAMAI_DATA_GRN));
                            commonUtils.addServerAndEdgeLatenciesData(connectionMatrices4, akamaiData);
                            connectionMatrices4.setXAkaDataReceived(true);
                        } else {
                            CommonUtils commonUtils2 = CommonUtils.INSTANCE;
                            NetworkResponseData networkResponseData3 = this.receivedResponse;
                            connectionMatrices4.setServerResponseTime(commonUtils2.getServerResponseTime(networkResponseData3 != null ? networkResponseData3.getHeaders() : null));
                            NetworkResponseData networkResponseData4 = this.receivedResponse;
                            String str6 = (networkResponseData4 == null || (headers2 = networkResponseData4.getHeaders()) == null) ? null : headers2.get("paytm-grn");
                            if (str6 != null && str6.length() != 0) {
                                NetworkResponseData networkResponseData5 = this.receivedResponse;
                                str6 = (networkResponseData5 == null || (headers = networkResponseData5.getHeaders()) == null) ? null : headers.get("akamai-grn");
                            }
                            connectionMatrices4.setGrn(str6);
                        }
                        NetworkResponseData networkResponseData6 = this.receivedResponse;
                        if (networkResponseData6 != null) {
                            connectionMatrices4.setCacheMatrices(new CacheMatrices(networkResponseData6.getWasCached() ? "cache-hit" : "cache-miss", networkResponseData6.getNetworkTimeMs()));
                        }
                    }
                    if (this.isSuccessResponse) {
                        NetworkResponseData networkResponseData7 = this.receivedResponse;
                        map.put(PaytmNetworkConstants.IS_REQUEST_SENT, String.valueOf(networkResponseData7 != null ? networkResponseData7.isRequestSent() : false));
                        if (!this.isHomeSettled) {
                            map.put("homeSettled", SDKConstants.FALSE);
                        }
                        String str7 = this.flowName;
                        if (str7 != null && !StringsKt.isBlank(str7)) {
                            map.put("flowName", String.valueOf(this.flowName));
                        }
                        if (!NetworkModule.isBackgroundLaunch() && (connectionMatrices = this.connectionMatrices) != null) {
                            connectionMatrices.setElapsedTimeFromAppStart(CJRVolley.getTimeDiffFromStart());
                        }
                        NetworkResponseData networkResponseData8 = this.receivedResponse;
                        if (networkResponseData8 != null) {
                            Map<String, String> headers4 = networkResponseData8.getHeaders();
                            if (headers4 != null) {
                                if (headers4.containsKey("Content-Encoding")) {
                                    str = headers4.get("Content-Encoding");
                                    if (str == null) {
                                        String lowerCase = "Content-Encoding".toLowerCase(Locale.ROOT);
                                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                        str = headers4.get(lowerCase);
                                        if (str == null) {
                                            str = "";
                                        }
                                    }
                                    map.put("Content-Encoding", str);
                                } else {
                                    String lowerCase2 = "Content-Encoding".toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                    if (headers4.containsKey(lowerCase2)) {
                                        str = headers4.get("Content-Encoding");
                                        if (str == null) {
                                            String lowerCase3 = "Content-Encoding".toLowerCase(Locale.ROOT);
                                            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                                            str = headers4.get(lowerCase3);
                                            if (str == null) {
                                                str = "";
                                            }
                                        }
                                        map.put("Content-Encoding", str);
                                    }
                                }
                            }
                            ConnectionMatrices connectionMatrices5 = this.connectionMatrices;
                            Integer statusCode2 = networkResponseData8.getStatusCode();
                            RedirectTelemetry.maybeAdd(map, connectionMatrices5, statusCode2 != null ? statusCode2.intValue() : -1, null);
                            NetworkModuleErrorInterface networkModuleErrorInterface = this.errorListener;
                            int iIntValue = -1;
                            Context context = this.mContext;
                            Integer statusCode3 = networkResponseData8.getStatusCode();
                            if (statusCode3 != null) {
                                iIntValue = statusCode3.intValue();
                            }
                            String str8 = this.mUrl;
                            String str9 = this.mRequestBody;
                            IJRPaytmDataModel iJRPaytmDataModel = this.responseModel;
                            long j10 = (iJRPaytmDataModel == null || (networkResponse3 = iJRPaytmDataModel.getNetworkResponse()) == null) ? -1L : networkResponse3.networkTimeMs;
                            IJRPaytmDataModel iJRPaytmDataModel2 = this.responseModel;
                            networkModuleErrorInterface.onApiSuccess(context, iIntValue, str8, str9, j10, iJRPaytmDataModel2 != null ? iJRPaytmDataModel2.getNetworkResponse() : null, this.mUserFacing, map, this.mVerticalId, this.connectionMatrices, NetworkModule.getNetworkSpeed(), this.mRequestHeaders);
                            IJRPaytmDataModel iJRPaytmDataModel3 = this.responseModel;
                            Map<String, String> map2 = (iJRPaytmDataModel3 == null || (networkResponse2 = iJRPaytmDataModel3.getNetworkResponse()) == null) ? null : networkResponse2.headers;
                            IJRPaytmDataModel iJRPaytmDataModel4 = this.responseModel;
                            internetSpeed11.addSample(map2, (iJRPaytmDataModel4 == null || (networkResponse = iJRPaytmDataModel4.getNetworkResponse()) == null) ? -1L : networkResponse.networkTimeMs);
                        }
                    } else {
                        handleSSLPinningErrors(map);
                        NetworkResponseData networkResponseData9 = this.receivedResponse;
                        int iIntValue2 = (networkResponseData9 == null || (statusCode = networkResponseData9.getStatusCode()) == null) ? -1 : statusCode.intValue();
                        NetworkCustomError networkCustomError = this.error;
                        map.put(PaytmNetworkConstants.IS_REQUEST_SENT, String.valueOf(networkCustomError != null ? networkCustomError.isRequestSent() : false));
                        NetworkResponseData networkResponseData10 = this.receivedResponse;
                        map.put(PaytmNetworkConstants.WAS_REQUEST_SENT_EVER_TRUE, String.valueOf(networkResponseData10 != null ? networkResponseData10.isRequestSent() : false));
                        NetworkCustomError networkCustomError2 = this.error;
                        if (networkCustomError2 != null) {
                            if (networkCustomError2.getStatusCode() == -777) {
                                iIntValue2 = networkCustomError2.getStatusCode();
                                map.put("e2eFailClosed", "decrypt");
                            }
                            int i11 = iIntValue2;
                            if (i11 == 403 && p497q7.VVpVRy.ivfTYNl(networkCustomError2)) {
                                map.put("akamai-corelationId", p497q7.VVpVRy.aXYSYCVY(networkCustomError2));
                                map.put("akamai-custom_error_code", "699");
                                p497q7.VVpVRy.aXYSYCVY(networkCustomError2);
                            }
                            ConnectionMatrices connectionMatrices6 = this.connectionMatrices;
                            String message = networkCustomError2.getMessage();
                            if (message == null) {
                                message = networkCustomError2.getErrorType().name();
                            }
                            RedirectTelemetry.maybeAdd(map, connectionMatrices6, i11, message);
                            NetworkModuleErrorInterface networkModuleErrorInterface2 = this.errorListener;
                            Context context2 = this.mContext;
                            String str10 = this.mUrl;
                            String str11 = this.mRequestBody;
                            String message2 = networkCustomError2.getMessage();
                            if (message2 == null) {
                                message2 = networkCustomError2.getErrorType().name();
                            }
                            String str12 = message2;
                            NetworkResponseData networkResponseData11 = this.receivedResponse;
                            networkModuleErrorInterface2.onApiError(context2, i11, str10, str11, str12, networkResponseData11 != null ? networkResponseData11.getNetworkTimeMs() : -1L, this.mUserFacing, map, this.mVerticalId, this.connectionMatrices, this.mRequestHeaders);
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:12:0x0017  */
    /* JADX WARN: Code duplicated, block: B:15:0x001e  */
    /* JADX WARN: Code duplicated, block: B:17:0x002d  */
    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    public final NetworkCustomError createError(String msg, NetworkCustomError.ErrorType mErrorType, Integer httpStatusCode, NetworkResponseData mResponse, boolean isErrorRecoverable, Integer statusCode) {
        boolean z10;
        boolean zIsRequestSent;
        int noOfRetriesDone;
        NetworkResponseData networkResponseData;
        NetworkCustomError networkCustomErrorCreateError$networkmodule_release;
        if (mResponse == null) {
            NetworkResponseData networkResponseData2 = this.receivedResponse;
            if (networkResponseData2 != null) {
                zIsRequestSent = networkResponseData2.isRequestSent();
            } else {
                z10 = false;
            }
            CJRCommonNetworkCall cJRCommonNetworkCall = this.networkCall;
            noOfRetriesDone = cJRCommonNetworkCall != null ? cJRCommonNetworkCall.getNoOfRetriesDone() : 0;
            if (noOfRetriesDone != 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("RETRY_");
                sb2.append(noOfRetriesDone);
            }
            if (mResponse != null) {
                mResponse.isRequestSent();
            }
            networkResponseData = this.receivedResponse;
            if (networkResponseData != null) {
                networkResponseData.isRequestSent();
            }
            Objects.toString(mErrorType);
            networkCustomErrorCreateError$networkmodule_release = ErrorUtils.INSTANCE.createError$networkmodule_release(this.mContext, this.mUrl, msg, mErrorType, httpStatusCode, mResponse, isErrorRecoverable, z10);
            if (statusCode != null) {
                networkCustomErrorCreateError$networkmodule_release.setErrorCode(statusCode.intValue());
            }
            this.error = networkCustomErrorCreateError$networkmodule_release;
            return networkCustomErrorCreateError$networkmodule_release;
        }
        zIsRequestSent = mResponse.isRequestSent();
        z10 = zIsRequestSent;
        CJRCommonNetworkCall cJRCommonNetworkCall2 = this.networkCall;
        if (cJRCommonNetworkCall2 != null) {
        }
        if (noOfRetriesDone != 0) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("RETRY_");
            sb3.append(noOfRetriesDone);
        }
        if (mResponse != null) {
            mResponse.isRequestSent();
        }
        networkResponseData = this.receivedResponse;
        if (networkResponseData != null) {
            networkResponseData.isRequestSent();
        }
        Objects.toString(mErrorType);
        networkCustomErrorCreateError$networkmodule_release = ErrorUtils.INSTANCE.createError$networkmodule_release(this.mContext, this.mUrl, msg, mErrorType, httpStatusCode, mResponse, isErrorRecoverable, z10);
        if (statusCode != null) {
            networkCustomErrorCreateError$networkmodule_release.setErrorCode(statusCode.intValue());
        }
        this.error = networkCustomErrorCreateError$networkmodule_release;
        return networkCustomErrorCreateError$networkmodule_release;
    }

    public static /* synthetic */ NetworkCustomError createError$default(ResponseAndMatricesFactory responseAndMatricesFactory, String str, NetworkCustomError.ErrorType errorType, Integer num, NetworkResponseData networkResponseData, boolean z10, Integer num2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            num = null;
        }
        Integer num3 = num;
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        return responseAndMatricesFactory.createError(str, errorType, num3, networkResponseData, z10, num2);
    }

    private final void dispatchErrorResponse(final int statusCode, final IJRPaytmDataModel dataModel, final NetworkCustomError customError) {
        this.responseReceived = true;
        NetworkDispatcher.dispatchSuccessResponse(new Runnable() { // from class: com.paytm.network.H8UuVVi
            @Override // java.lang.Runnable
            public final void run() {
                ResponseAndMatricesFactory.dispatchErrorResponse$lambda$5(dataModel, this, statusCode, customError);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchErrorResponse$lambda$5(IJRPaytmDataModel iJRPaytmDataModel, ResponseAndMatricesFactory responseAndMatricesFactory, int i10, NetworkCustomError networkCustomError) {
        if (iJRPaytmDataModel != null) {
            iJRPaytmDataModel.setUniqueRequestId(responseAndMatricesFactory.xAppRID);
        }
        responseAndMatricesFactory.apiListener.handleErrorCode(i10, iJRPaytmDataModel, networkCustomError);
    }

    private final void dispatchSuccessResponse(IJRPaytmDataModel dataModel) {
        this.responseReceived = true;
        if (dataModel != null) {
            dataModel.setUniqueRequestId(this.xAppRID);
        }
        if (this.mForceReceiveUiThread) {
            NetworkDispatcher.dispatchSuccessResponse(new PaytmCommonSuccessRunnable(new PaytmCommonApiSuccessModel(this.apiListener, dataModel)));
        } else {
            this.apiListener.onApiSuccess(dataModel);
        }
    }

    private final IJRPaytmDataModel getResponseModel(NetworkResponseData response) throws NetworkCustomError {
        String responseBody;
        NetworkResponse networkResponse;
        try {
            Integer statusCode = response.getStatusCode();
            if (statusCode == null) {
                throw new IllegalArgumentException("Status Code Not Received");
            }
            int iIntValue = statusCode.intValue();
            byte[] data = response.getData();
            if (data == null) {
                throw new IllegalArgumentException("Response Data is Null");
            }
            if (iIntValue < 200 || iIntValue > 299) {
                throw new IOException();
            }
            Map<String, String> mapGenerateHeadersListAsKeyValueMap = CronetUtils.INSTANCE.generateHeadersListAsKeyValueMap(response.getAllHeaders());
            DecompressionData decompressionDataDecodeResponse = ResponseDecodingUtils.INSTANCE.decodeResponse(data, mapGenerateHeadersListAsKeyValueMap.get("Content-Encoding"), response.isEncoded());
            if (!response.isEncoded()) {
                mapGenerateHeadersListAsKeyValueMap.remove("Content-Encoding");
                mapGenerateHeadersListAsKeyValueMap.remove("content-encoding");
            }
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, String> entry : mapGenerateHeadersListAsKeyValueMap.entrySet()) {
                arrayList.add(new Header(entry.getKey(), entry.getValue()));
            }
            Integer statusCode2 = response.getStatusCode();
            NetworkResponse networkResponse2 = new NetworkResponse(statusCode2 != null ? statusCode2.intValue() : -1, response.getData(), response.getNotModified(), response.getNetworkTimeMs(), mapGenerateHeadersListAsKeyValueMap, arrayList);
            networkResponse2.cacheHit = response.getWasCached();
            CJRCommonNetworkCall cJRCommonNetworkCall = this.networkCall;
            networkResponse2.previousErrorCode = cJRCommonNetworkCall != null ? cJRCommonNetworkCall.getPreviousErrorCode() : -20000;
            IJRPaytmDataModel iJRPaytmDataModel = this.responseModel;
            if (iJRPaytmDataModel != null && (networkResponse = iJRPaytmDataModel.getNetworkResponse()) != null) {
                CJRCommonNetworkCall cJRCommonNetworkCall2 = this.networkCall;
                networkResponse.previousErrorCode = cJRCommonNetworkCall2 != null ? cJRCommonNetworkCall2.getPreviousErrorCode() : -20000;
            }
            IJRPaytmDataModel iJRPaytmDataModel2 = this.responseModel;
            if (iJRPaytmDataModel2 != null) {
                iJRPaytmDataModel2.setNetworkResponse(networkResponse2);
            }
            CJRCommonNetworkCall cJRCommonNetworkCall3 = this.networkCall;
            if (cJRCommonNetworkCall3 == null || (responseBody = cJRCommonNetworkCall3.decryptE2EResponseIfNeeded(decompressionDataDecodeResponse.getResponseBody())) == null) {
                responseBody = decompressionDataDecodeResponse.getResponseBody();
            }
            IJRPaytmDataModel iJRPaytmDataModel3 = this.responseModel;
            IJRPaytmDataModel response2 = iJRPaytmDataModel3 != null ? iJRPaytmDataModel3.parseResponse(responseBody, CronetUtils.INSTANCE.getMGson()) : null;
            this.responseModel = response2;
            if (response2 != null) {
                response2.setNetworkResponse(networkResponse2);
            }
            IJRPaytmDataModel iJRPaytmDataModel4 = this.responseModel;
            if (iJRPaytmDataModel4 != null) {
                return iJRPaytmDataModel4;
            }
            throw new IllegalArgumentException("Response Model Parsing made model null");
        } catch (JsonParseException e10) {
            String message = e10.getMessage();
            NetworkCustomError.ErrorType errorType = NetworkCustomError.ErrorType.ParsingError;
            Integer statusCode3 = response.getStatusCode();
            attemptRetry(createError$default(this, message, errorType, Integer.valueOf(statusCode3 != null ? statusCode3.intValue() : -1), response, false, response.getStatusCode(), 16, null));
            return null;
        } catch (E2EResponseDecryptionException unused) {
            NetworkCustomError networkCustomError = new NetworkCustomError(E2EEnvelopeEncryptor.E2E_DECRYPTION_FAILED_MESSAGE);
            networkCustomError.setStatusCode(E2EEnvelopeEncryptor.E2E_DECRYPTION_FAILED_CODE);
            networkCustomError.setErrorCode(E2EEnvelopeEncryptor.E2E_DECRYPTION_FAILED_CODE);
            this.error = networkCustomError;
            throw networkCustomError;
        } catch (IOException e11) {
            Integer statusCode4 = response.getStatusCode();
            if (statusCode4 != null) {
                int iIntValue2 = statusCode4.intValue();
                if (response.getData() == null) {
                    attemptRetry(createError$default(this, e11.getMessage(), NetworkCustomError.ErrorType.NetworkError, Integer.valueOf(iIntValue2), response, false, response.getStatusCode(), 16, null));
                } else if (iIntValue2 == 401 || iIntValue2 == 403) {
                    NetworkCustomError.ErrorType errorType2 = NetworkCustomError.ErrorType.AuthFailureError;
                    Integer numValueOf = Integer.valueOf(iIntValue2);
                    CommonUtils commonUtils = CommonUtils.INSTANCE;
                    CJRCommonNetworkCall.MethodType methodType = this.mMethodType;
                    attemptRetry(createError("auth", errorType2, numValueOf, response, commonUtils.isIdempotentMethod(methodType != null ? methodType.name() : null), response.getStatusCode()));
                } else if (400 <= iIntValue2 && iIntValue2 < 500) {
                    attemptRetry(createError$default(this, null, NetworkCustomError.ErrorType.ServerError, Integer.valueOf(iIntValue2), response, false, response.getStatusCode(), 16, null));
                } else if (500 <= iIntValue2 && iIntValue2 < 600) {
                    attemptRetry(createError$default(this, null, NetworkCustomError.ErrorType.ServerError, Integer.valueOf(iIntValue2), response, false, response.getStatusCode(), 16, null));
                } else if (300 > iIntValue2 || iIntValue2 >= 400) {
                    attemptRetry(createError$default(this, "not known", NetworkCustomError.ErrorType.NetworkError, Integer.valueOf(iIntValue2), response, false, response.getStatusCode(), 16, null));
                } else {
                    attemptRetry(createError$default(this, null, NetworkCustomError.ErrorType.ServerError, Integer.valueOf(iIntValue2), response, false, response.getStatusCode(), 16, null));
                }
            } else {
                NetworkCustomError.ErrorType errorType3 = NetworkCustomError.ErrorType.NoConnectionError;
                CommonUtils commonUtils2 = CommonUtils.INSTANCE;
                CJRCommonNetworkCall.MethodType methodType2 = this.mMethodType;
                attemptRetry(createError("network", errorType3, -1, response, commonUtils2.isIdempotentMethod(methodType2 != null ? methodType2.name() : null), response.getStatusCode()));
            }
            return null;
        } catch (Exception e12) {
            String message2 = e12.getMessage();
            NetworkCustomError.ErrorType errorType4 = NetworkCustomError.ErrorType.NetworkError;
            Integer statusCode5 = response.getStatusCode();
            attemptRetry(createError$default(this, message2, errorType4, Integer.valueOf(statusCode5 != null ? statusCode5.intValue() : -1), response, false, response.getStatusCode(), 16, null));
            return null;
        } catch (OutOfMemoryError unused2) {
            NetworkCustomError.ErrorType errorType5 = NetworkCustomError.ErrorType.ParsingError;
            Integer statusCode6 = response.getStatusCode();
            attemptRetry(createError$default(this, "Out of Memory", errorType5, Integer.valueOf(statusCode6 != null ? statusCode6.intValue() : -1), response, false, response.getStatusCode(), 16, null));
            return null;
        }
    }

    private final void handleSSLPinningErrors(HashMap<String, String> additionalParam) {
        Integer statusCode;
        NetworkResponseData networkResponseData = this.receivedResponse;
        if (networkResponseData == null || (statusCode = networkResponseData.getStatusCode()) == null || statusCode.intValue() != -150) {
            return;
        }
        additionalParam.put("sslPins", NetworkModule.getSSLPinningConfig());
        if (NetworkModule.getProvider() != null) {
            NetworkModule.getProvider().updateSSLPins();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void parseError(NetworkCustomError e10) {
        NetworkCustomError.ErrorType errorType = e10.mErrorType;
        e10.isRecoverable();
        Objects.toString(errorType);
        try {
            attemptRetry(e10);
        } catch (NetworkCustomError e11) {
            Objects.toString(e11.mErrorType);
            this.isSuccessResponse = false;
            e11.toString();
            e11.toString();
            dispatchErrorResponse(-1, this.responseModel, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void parseResponseData(NetworkResponseData response) {
        try {
            IJRPaytmDataModel responseModel = getResponseModel(response);
            Objects.toString(this.responseModel);
            Objects.toString(this.responseModel);
            if (responseModel != null) {
                this.isSuccessResponse = true;
                CJRVolley.getTimeDiffFromStart();
                CJRVolley.getTimeDiffFromStart();
                dispatchSuccessResponse(responseModel);
            }
        } catch (NetworkCustomError e10) {
            this.isSuccessResponse = false;
            e10.toString();
            e10.toString();
            dispatchErrorResponse(e10.getStatusCode(), this.responseModel, e10);
        }
    }

    public final void cancelPendingRetries() {
        try {
            if (!YcaGN.rjljd6i(this.retryScope) && !this.isRetryInProgress) {
                return;
            }
            YcaGN.ivfTYNl(this.retryScope, "Network call cancelled or completed", null, 2, null);
            this.isRetryInProgress = false;
        } catch (Exception e10) {
            e10.getMessage();
            this.isRetryInProgress = false;
        }
    }

    public final void cleanup() {
        try {
            cancelPendingRetries();
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final String getMRequestBody() {
        return this.mRequestBody;
    }

    public final Map<String, String> getMRequestHeaders() {
        return this.mRequestHeaders;
    }

    public final String getMUrl() {
        return this.mUrl;
    }

    public final MatricesListener getMatricesListener() {
        return this.matricesListener;
    }

    public final ResponseListener getResponseListener() {
        return this.responseListener;
    }

    public final String getXAppRID() {
        return this.xAppRID;
    }

    public final void setMRequestBody(String str) {
        this.mRequestBody = str;
    }

    public final void setMRequestHeaders(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.mRequestHeaders = map;
    }

    public final void setMUrl(String str) {
        this.mUrl = str;
    }

    public final void setXAppRID(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.xAppRID = str;
    }

    public /* synthetic */ ResponseAndMatricesFactory(String str, PaytmCommonApiListener paytmCommonApiListener, NetworkModuleErrorInterface networkModuleErrorInterface, IJRPaytmDataModel iJRPaytmDataModel, Context context, String str2, boolean z10, String str3, String str4, String str5, String str6, boolean z11, CJRCommonNetworkCall.MethodType methodType, String str7, String str8, String str9, CJRCommonNetworkCall.UserFacing userFacing, Map map, String str10, NetworkRetryPolicy networkRetryPolicy, boolean z12, CJRCommonNetworkCall cJRCommonNetworkCall, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, paytmCommonApiListener, networkModuleErrorInterface, iJRPaytmDataModel, context, str2, z10, str3, str4, str5, str6, z11, methodType, str7, str8, str9, userFacing, map, str10, networkRetryPolicy, z12, (i10 & 2097152) != 0 ? null : cJRCommonNetworkCall);
    }
}
