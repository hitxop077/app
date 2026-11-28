package p597th;

import Ac.HicDZW;
import android.content.Context;
import android.net.Uri;
import com.paytm.network.ApiRequestPriority;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.NetworkRetryPolicy;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytm.network.utils.GzipUtils;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.CuakH3s9;
import net.one97.paytm.passbook.utility.GTMLoader;
import org.json.JSONException;
import org.json.JSONObject;
import p557s7.Timeouts;
import p557s7.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class RFQ3AA8 {
    public static final MY3jR uTIfLNK0 = new MY3jR(null);
    public static final int uYRSwDm = 8;
    public final String aXYSYCVY;
    public final PaytmCommonApiListener dUI84;
    public final CJRCommonNetworkCall.MethodType eLbhX59K;
    public final Context eszJ2B0a;
    public final String ivfTYNl;
    public final boolean oZ7qYn;
    public final IJRPaytmDataModel osx7Pl0E;
    public final CJRCommonNetworkCallBuilder q1ORKN;
    public final String qLLw0g;
    public final int rjljd6i;
    public final CJRCommonNetworkCall.UserFacing zDWsfFRp;
    public final boolean zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PaytmCommonApiListener {
        public AAnYcst() {
        }

        public static final ArrayList eLbhX59K(RFQ3AA8 rfq3aa8, int i10, NetworkCustomError networkCustomError) {
            return rfq3aa8.zPJpxWz(i10, networkCustomError);
        }

        public static final ArrayList zDWsfFRp(RFQ3AA8 rfq3aa8, IJRPaytmDataModel iJRPaytmDataModel) {
            return rfq3aa8.uYRSwDm(iJRPaytmDataModel);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(final int i10, IJRPaytmDataModel iJRPaytmDataModel, final NetworkCustomError networkCustomError) {
            RFQ3AA8.this.dUI84.handleErrorCode(i10, iJRPaytmDataModel, networkCustomError);
            final RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            rfq3aa8.mTWLV(new Function0() { // from class: th.N1vNRFSd
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RFQ3AA8.AAnYcst.eLbhX59K(rfq3aa8, i10, networkCustomError);
                }
            });
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(final IJRPaytmDataModel iJRPaytmDataModel) {
            RFQ3AA8.this.dUI84.onApiSuccess(iJRPaytmDataModel);
            final RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            rfq3aa8.mTWLV(new Function0() { // from class: th.LNd998w
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RFQ3AA8.AAnYcst.zDWsfFRp(rfq3aa8, iJRPaytmDataModel);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public RFQ3AA8(Context context, String url, CJRCommonNetworkCall.MethodType type, CJRCommonNetworkCall.UserFacing userFacing, String screenName, IJRPaytmDataModel responseModel, PaytmCommonApiListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(userFacing, "userFacing");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.eszJ2B0a = context;
        this.aXYSYCVY = url;
        this.eLbhX59K = type;
        this.zDWsfFRp = userFacing;
        this.ivfTYNl = screenName;
        this.osx7Pl0E = responseModel;
        this.dUI84 = listener;
        GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
        this.oZ7qYn = gTMLoader.eGN7m5();
        this.rjljd6i = gTMLoader.c1pvtY();
        this.zPJpxWz = gTMLoader.kYt7w();
        this.qLLw0g = gTMLoader.ixFdeR();
        this.q1ORKN = new CJRCommonNetworkCallBuilder();
    }

    public final RFQ3AA8 dUI84() {
        this.q1ORKN.enableExtraLogging();
        return this;
    }

    public final void ivfTYNl() {
        Timeouts timeoutsRJCQt16 = XbU7b.eszJ2B0a.rJCQt16(this.aXYSYCVY);
        if (timeoutsRJCQt16 != null) {
            CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder = this.q1ORKN;
            Integer connectTimeout = timeoutsRJCQt16.getConnectTimeout();
            int iIntValue = connectTimeout != null ? connectTimeout.intValue() : 2500;
            Integer writeTimeout = timeoutsRJCQt16.getWriteTimeout();
            int iIntValue2 = writeTimeout != null ? writeTimeout.intValue() : this.rjljd6i;
            Integer readTimeout = timeoutsRJCQt16.getReadTimeout();
            int iIntValue3 = readTimeout != null ? readTimeout.intValue() : this.rjljd6i;
            Integer maxNumRetries = timeoutsRJCQt16.getMaxNumRetries();
            int iIntValue4 = maxNumRetries != null ? maxNumRetries.intValue() : 0;
            Float backoffMultiplier = timeoutsRJCQt16.getBackoffMultiplier();
            cJRCommonNetworkCallBuilder.setRetryPolicy(new NetworkRetryPolicy(iIntValue, iIntValue2, iIntValue3, iIntValue4, backoffMultiplier != null ? backoffMultiplier.floatValue() : 0.0f));
        }
    }

    public final RFQ3AA8 jAM6dcNA(String requestBody) {
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        this.q1ORKN.setRequestBody(requestBody);
        return this;
    }

    public final void mTWLV(Function0 function0) {
        try {
            String path = Uri.parse(this.aXYSYCVY).getPath();
            ArrayList arrayList = (ArrayList) function0.invoke();
            if (arrayList != null) {
                CuakH3s9.eszJ2B0a.eszJ2B0a(this.eszJ2B0a, "api_tracking_pulse", path, arrayList, null, this.ivfTYNl, (64 & 64) != 0 ? BgOcqi.eszJ2B0a.ivfTYNl().value : null);
            }
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
        }
    }

    public final void oZ7qYn() {
        osx7Pl0E().performNetworkRequest();
    }

    public final CJRCommonNetworkCall osx7Pl0E() {
        if (this.oZ7qYn) {
            ivfTYNl();
        }
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = this.q1ORKN.setContext(this.eszJ2B0a).setUrl(this.aXYSYCVY).setType(this.eLbhX59K).setUserFacing(this.zDWsfFRp).setVerticalId(BgOcqi.eszJ2B0a.ivfTYNl()).setScreenName(this.ivfTYNl).setModel(this.osx7Pl0E).setPaytmCommonApiListener(this.zPJpxWz ? qLLw0g() : this.dUI84).setForceReceiveUiThread(false).build();
        Intrinsics.checkNotNullExpressionValue(cJRCommonNetworkCallBuild, "build(...)");
        return cJRCommonNetworkCallBuild;
    }

    public final String q1ORKN() {
        try {
            return Uri.parse(this.aXYSYCVY).getQueryParameter("openSource");
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
            return "";
        }
    }

    public final PaytmCommonApiListener qLLw0g() {
        return new AAnYcst();
    }

    public final RFQ3AA8 rJCQt16(ApiRequestPriority priority) {
        Intrinsics.checkNotNullParameter(priority, "priority");
        this.q1ORKN.setApiRequestPriority(priority);
        return this;
    }

    public final String rjljd6i() {
        String strPerformNetworkRequestWithId = osx7Pl0E().performNetworkRequestWithId();
        Intrinsics.checkNotNullExpressionValue(strPerformNetworkRequestWithId, "performNetworkRequestWithId(...)");
        return strPerformNetworkRequestWithId;
    }

    public final RFQ3AA8 rtsRj(Map headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.q1ORKN.setRequestHeaders(headers);
        return this;
    }

    public final JSONObject uTIfLNK0(NetworkResponse networkResponse) {
        String str;
        byte[] bArr = networkResponse.data;
        if (bArr == null) {
            return null;
        }
        Map<String, String> map = networkResponse.headers;
        if (Intrinsics.areEqual("gzip", map != null ? map.get("Content-Encoding") : null)) {
            Reader readerConvertReader = GzipUtils.convertReader(bArr);
            str = readerConvertReader != null ? GzipUtils.convertString(readerConvertReader) : null;
        } else {
            str = new String(bArr, Charsets.UTF_8);
        }
        if (str != null && !StringsKt.isBlank(str) && StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) str).toString(), "{", false, 2, (Object) null)) {
            try {
                return new JSONObject(str);
            } catch (JSONException e10) {
                HicDZW.zDWsfFRp(e10);
            }
        }
        return null;
    }

    public final ArrayList uYRSwDm(IJRPaytmDataModel iJRPaytmDataModel) {
        JSONObject jSONObjectUTIfLNK0;
        NetworkResponse networkResponse = iJRPaytmDataModel != null ? iJRPaytmDataModel.getNetworkResponse() : null;
        if (networkResponse == null || networkResponse.statusCode != 200 || (jSONObjectUTIfLNK0 = uTIfLNK0(networkResponse)) == null) {
            return null;
        }
        String strOptString = jSONObjectUTIfLNK0.optString("responseCode");
        if (strOptString.length() == 0) {
            strOptString = jSONObjectUTIfLNK0.optString("respCode");
        }
        if (yxejkub(strOptString)) {
            return null;
        }
        return CollectionsKt.arrayListOf(jSONObjectUTIfLNK0.optString("status"), "200", strOptString, q1ORKN());
    }

    public final boolean yxejkub(String str) {
        return str == null || str.length() == 0 || StringsKt.split$default((CharSequence) this.qLLw0g, new String[]{","}, false, 0, 6, (Object) null).contains(str);
    }

    public final ArrayList zPJpxWz(int i10, NetworkCustomError networkCustomError) {
        NetworkCustomError.ErrorType errorType;
        String strName = (networkCustomError == null || (errorType = networkCustomError.mErrorType) == null) ? null : errorType.name();
        if (networkCustomError != null) {
            i10 = networkCustomError.getStatusCode();
        }
        return CollectionsKt.arrayListOf(strName, String.valueOf(i10), null, q1ORKN());
    }
}
