package net.one97.paytm.sprintSdk;

import android.content.Context;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.sprint.sdk.network.HttpMethod;
import com.paytm.sprint.sdk.network.NetworkCallback;
import com.paytm.sprint.sdk.network.NetworkError;
import com.paytm.sprint.sdk.network.NetworkRequest;
import com.paytm.sprint.sdk.network.NetworkResponse;
import com.paytm.sprint.sdk.network.SprintNetworkDelegateCallback;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.CJRDataModelItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class VI3TfJlk extends SprintNetworkDelegateCallback {
    public final CJRCommonNetworkCall.VerticalId aXYSYCVY;
    public final CJRCommonNetworkCall.UserFacing eLbhX59K;
    public final Context eszJ2B0a;
    public final String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[HttpMethod.values().length];
            try {
                iArr[HttpMethod.GET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HttpMethod.POST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HttpMethod.PUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HttpMethod.DELETE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[HttpMethod.PATCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class MY3jR extends CJRDataModelItem {
        public static final int $stable = 8;
        private String rawResponse;

        @Override // net.one97.paytm.common.entity.CJRDataModelItem
        public String getName() {
            String name = MY3jR.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return name;
        }

        public final String getRawResponse() {
            return this.rawResponse;
        }

        @Override // com.paytm.network.model.IJRPaytmDataModel
        public IJRPaytmDataModel parseResponse(String str, Gson gson) {
            this.rawResponse = str;
            return this;
        }

        public final void setRawResponse(String str) {
            this.rawResponse = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class RFQ3AA8 implements PaytmCommonApiListener {
        public final /* synthetic */ NetworkCallback njNibPNp;

        public RFQ3AA8(NetworkCallback networkCallback) {
            this.njNibPNp = networkCallback;
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0030 A[PHI: r0
  0x0030: PHI (r0v6 int) = (r0v2 int), (r0v2 int), (r0v1 int), (r0v1 int) binds: [B:26:0x0051, B:22:0x0046, B:17:0x003a, B:13:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            String message;
            if (networkCustomError == null || (message = networkCustomError.getLocalizedMessage()) == null) {
                message = networkCustomError != null ? networkCustomError.getMessage() : null;
                if (message == null) {
                    message = "Network request failed with code " + i10;
                }
            }
            int i11 = -2;
            if ((i10 == -1 && StringsKt.contains((CharSequence) message, (CharSequence) "timeout", true)) || (i10 == -1 && StringsKt.contains((CharSequence) message, (CharSequence) "timed out", true))) {
                i10 = i11;
            } else {
                i11 = -3;
                if ((i10 == -1 && StringsKt.contains((CharSequence) message, (CharSequence) "connection", true)) || (i10 == -1 && StringsKt.contains((CharSequence) message, (CharSequence) "network", true))) {
                    i10 = i11;
                } else if (400 > i10 || i10 >= 600) {
                    i10 = -1;
                }
            }
            this.njNibPNp.onError(new NetworkError(i10, message, networkCustomError));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (!(iJRPaytmDataModel instanceof MY3jR)) {
                this.njNibPNp.onError(new NetworkError(-1, "Invalid response model type", null));
                return;
            }
            String rawResponse = ((MY3jR) iJRPaytmDataModel).getRawResponse();
            if (rawResponse == null) {
                rawResponse = "";
            }
            this.njNibPNp.onSuccess(new NetworkResponse(200, rawResponse, MapsKt.emptyMap(), true));
        }
    }

    public /* synthetic */ VI3TfJlk(Context context, CJRCommonNetworkCall.VerticalId verticalId, CJRCommonNetworkCall.UserFacing userFacing, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? CJRCommonNetworkCall.VerticalId.HOME : verticalId, (i10 & 4) != 0 ? CJRCommonNetworkCall.UserFacing.USER_FACING : userFacing, (i10 & 8) != 0 ? "/" : str);
    }

    public static final CharSequence eLbhX59K(VI3TfJlk vI3TfJlk, Map.Entry entry) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(entry, "<destruct>");
        String str = (String) entry.getKey();
        String str2 = (String) entry.getValue();
        return vI3TfJlk.ivfTYNl(str) + p497q7.SFMiYa.EQUAL_TO + vI3TfJlk.ivfTYNl(str2);
    }

    public final String aXYSYCVY(String str, Map map) {
        if (map.isEmpty()) {
            return str;
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(map.entrySet(), "&", null, null, 0, null, new Function1() { // from class: net.one97.paytm.sprintSdk.U080F
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VI3TfJlk.eLbhX59K(this.njNibPNp, (Map.Entry) obj);
            }
        }, 30, null);
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) "?", false, 2, (Object) null)) {
            return str + "&" + strJoinToString$default;
        }
        return str + "?" + strJoinToString$default;
    }

    @Override // com.paytm.sprint.sdk.network.SprintNetworkDelegateCallback
    public void execute(NetworkRequest request, NetworkCallback callback) {
        CJRCommonNetworkCall.MethodType methodType;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            int i10 = AAnYcst.eszJ2B0a[request.getMethod().ordinal()];
            if (i10 != 1) {
                if (i10 != 2 && i10 != 3 && i10 != 4 && i10 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                methodType = CJRCommonNetworkCall.MethodType.POST;
            } else {
                methodType = CJRCommonNetworkCall.MethodType.GET;
            }
            String strAXYSYCVY = aXYSYCVY(request.getUrl(), request.getQueryParams());
            HashMap map = new HashMap(request.getHeaders());
            if (request.getMethod() != HttpMethod.GET && request.getMethod() != HttpMethod.POST) {
                map.put("X-HTTP-Method-Override", request.getMethod().name());
            }
            CJRCommonNetworkCall.UserFacing userFacingZDWsfFRp = zDWsfFRp(request);
            MY3jR mY3jR = new MY3jR();
            CJRCommonNetworkCallBuilder screenName = new CJRCommonNetworkCallBuilder().setContext(this.eszJ2B0a).setType(methodType).setUrl(strAXYSYCVY).setVerticalId(this.aXYSYCVY).setUserFacing(userFacingZDWsfFRp).setScreenName(this.zDWsfFRp);
            String body = request.getBody();
            if (body == null) {
                body = "";
            }
            screenName.setRequestBody(body).setRequestHeaders(map).setModel(mY3jR).setPaytmCommonApiListener(new RFQ3AA8(callback)).build().performNetworkRequest();
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = "Failed to execute network request";
            }
            callback.onError(new NetworkError(-1, message, e10));
        }
    }

    public final String ivfTYNl(String str) throws UnsupportedEncodingException {
        String strEncode = URLEncoder.encode(str, "UTF-8");
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return strEncode;
    }

    public final CJRCommonNetworkCall.UserFacing zDWsfFRp(NetworkRequest networkRequest) {
        return (networkRequest.getHeaders().containsKey("X-Silent-Request") && Intrinsics.areEqual(networkRequest.getHeaders().get("X-Silent-Request"), "true")) ? CJRCommonNetworkCall.UserFacing.SILENT : this.eLbhX59K;
    }

    public VI3TfJlk(Context context, CJRCommonNetworkCall.VerticalId verticalId, CJRCommonNetworkCall.UserFacing defaultUserFacing, String defaultScreenName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(defaultUserFacing, "defaultUserFacing");
        Intrinsics.checkNotNullParameter(defaultScreenName, "defaultScreenName");
        this.eszJ2B0a = context;
        this.aXYSYCVY = verticalId;
        this.eLbhX59K = defaultUserFacing;
        this.zDWsfFRp = defaultScreenName;
    }
}
