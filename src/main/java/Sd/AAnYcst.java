package Sd;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import easypay.manager.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.impsdatamodel.CJRAddRefundAmount;
import net.one97.paytm.common.entity.impsdatamodel.CJRFetchRefundAccount;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.Bv3FS;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public static AAnYcst uTIfLNK0;
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final Context eszJ2B0a;
    public final String ivfTYNl;
    public final String osx7Pl0E;
    public final String zDWsfFRp;
    public static final MY3jR dUI84 = new MY3jR(null);
    public static final int oZ7qYn = 8;
    public static String rjljd6i = "requestId";
    public static String zPJpxWz = "token";
    public static String qLLw0g = "tokenType";
    public static String q1ORKN = "version";

    /* JADX INFO: renamed from: Sd.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0182AAnYcst implements PaytmCommonApiListener {
        public final /* synthetic */ Sd.MY3jR njNibPNp;

        public C0182AAnYcst(Sd.MY3jR mY3jR) {
            this.njNibPNp = mY3jR;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel ijrPaytmDataModel, NetworkCustomError networkCustomError) {
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            this.njNibPNp.wtGiK9b(networkCustomError);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel dataModel) {
            Intrinsics.checkNotNullParameter(dataModel, "dataModel");
            this.njNibPNp.eszJ2B0a(dataModel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements PaytmCommonApiListener {
        public final /* synthetic */ Sd.MY3jR njNibPNp;

        public LNd998w(Sd.MY3jR mY3jR) {
            this.njNibPNp = mY3jR;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel ijrPaytmDataModel, NetworkCustomError networkCustomError) {
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            this.njNibPNp.wtGiK9b(networkCustomError);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel dataModel) {
            Intrinsics.checkNotNullParameter(dataModel, "dataModel");
            this.njNibPNp.eszJ2B0a(dataModel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst aXYSYCVY(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            AAnYcst aAnYcst = AAnYcst.uTIfLNK0;
            if (aAnYcst != null) {
                return aAnYcst;
            }
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            AAnYcst aAnYcst2 = new AAnYcst(applicationContext);
            AAnYcst.uTIfLNK0 = aAnYcst2;
            return aAnYcst2;
        }

        public final void eszJ2B0a() {
            AAnYcst.uTIfLNK0 = null;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements PaytmCommonApiListener {
        public final /* synthetic */ Sd.MY3jR njNibPNp;

        public RFQ3AA8(Sd.MY3jR mY3jR) {
            this.njNibPNp = mY3jR;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel ijrPaytmDataModel, NetworkCustomError networkCustomError) {
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            this.njNibPNp.wtGiK9b(networkCustomError);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel dataModel) {
            Intrinsics.checkNotNullParameter(dataModel, "dataModel");
            this.njNibPNp.eszJ2B0a(dataModel);
        }
    }

    public AAnYcst(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        this.aXYSYCVY = "fetch_refund_account";
        this.eLbhX59K = "remove_refund_account";
        this.zDWsfFRp = "add_refund_account";
        this.ivfTYNl = "Content-Type";
        this.osx7Pl0E = "application/json";
    }

    public void dUI84(Sd.MY3jR callback, String assetId) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        HashMap map = new HashMap();
        map.put(this.ivfTYNl, this.osx7Pl0E);
        HashMap mapAXYSYCVY = p497q7.LNd998w.aXYSYCVY(map, this.eszJ2B0a);
        String strOsx7Pl0E = Bv3FS.osx7Pl0E(GTMLoader.pGHyP().mO2eijT(this.eLbhX59K), this.eszJ2B0a);
        if (!URLUtil.isValidUrl(strOsx7Pl0E)) {
            Context context = this.eszJ2B0a;
            Lx1jI.iu8f9oI(context, "", context.getResources().getString(R.string.msg_invalid_url));
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ScanNPayPaymentsConstants.HEAD, zDWsfFRp(this.eszJ2B0a));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("assetId", assetId);
            jSONObject2.put("channelId", SDKConstants.APP);
            jSONObject.put(ScanNPayPaymentsConstants.BODY, jSONObject2);
        } catch (JSONException e10) {
            e10.getMessage();
        }
        if (p497q7.LNd998w.dhljW(this.eszJ2B0a)) {
            p601tl.LNd998w.aXYSYCVY(this.eszJ2B0a, strOsx7Pl0E, new LNd998w(callback), mapAXYSYCVY, null, CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new CJRFetchRefundAccount(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.USER_FACING).performNetworkRequest();
        } else {
            Context context2 = this.eszJ2B0a;
            Lx1jI.iu8f9oI(context2, "", context2.getResources().getString(R.string.no_internet));
        }
    }

    public final JSONObject eLbhX59K(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (TextUtils.isEmpty(str6)) {
                jSONObject2.put("accountNumber", str);
                if (!TextUtils.isEmpty(str2)) {
                    jSONObject2.put("ifsc", str2);
                }
                jSONObject2.put(Constants.EVENTS_BANK_NAME, str3);
            } else {
                jSONObject2.put("upiAccountId", str6);
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(SFMiYa.KEY_SIGN_UP_FIRST_NAME, str4);
            jSONObject3.put(SFMiYa.KEY_SIGN_UP_LAST_NAME, str5);
            jSONObject2.put("holderName", jSONObject3);
            jSONObject2.put("channelId", SDKConstants.APP);
            jSONObject2.put("deviceId", Lx1jI.d3penA(this.eszJ2B0a));
            jSONObject.put(ScanNPayPaymentsConstants.HEAD, zDWsfFRp(context));
            jSONObject.put(ScanNPayPaymentsConstants.BODY, jSONObject2);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public void ivfTYNl(Sd.MY3jR callback, String str, String str2, String str3, String str4, String str5) {
        List<String> listSplit;
        Intrinsics.checkNotNullParameter(callback, "callback");
        HashMap map = new HashMap();
        map.put(this.ivfTYNl, this.osx7Pl0E);
        HashMap mapAXYSYCVY = p497q7.LNd998w.aXYSYCVY(map, this.eszJ2B0a);
        String strOsx7Pl0E = Bv3FS.osx7Pl0E(GTMLoader.pGHyP().mO2eijT(this.zDWsfFRp), this.eszJ2B0a);
        if (!URLUtil.isValidUrl(strOsx7Pl0E)) {
            Context context = this.eszJ2B0a;
            Lx1jI.iu8f9oI(context, "", context.getResources().getString(R.string.msg_invalid_url));
            return;
        }
        String[] strArr = (str == null || (listSplit = new Regex(" ").split(str, 2)) == null) ? null : (String[]) listSplit.toArray(new String[0]);
        JSONObject jSONObjectELbhX59K = (strArr == null || strArr.length <= 1) ? eLbhX59K(this.eszJ2B0a, str2, str3, str4, str, "", str5) : eLbhX59K(this.eszJ2B0a, str2, str3, str4, strArr[0], strArr[1], str5);
        if (p497q7.LNd998w.dhljW(this.eszJ2B0a)) {
            p601tl.LNd998w.aXYSYCVY(this.eszJ2B0a, strOsx7Pl0E, new C0182AAnYcst(callback), mapAXYSYCVY, null, CJRCommonNetworkCall.MethodType.POST, jSONObjectELbhX59K.toString(), new CJRAddRefundAmount(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.USER_FACING).performNetworkRequest();
        } else {
            Context context2 = this.eszJ2B0a;
            Lx1jI.iu8f9oI(context2, "", context2.getResources().getString(R.string.no_internet));
        }
    }

    public void osx7Pl0E(Sd.MY3jR callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        HashMap map = new HashMap();
        map.put(this.ivfTYNl, this.osx7Pl0E);
        HashMap mapAXYSYCVY = p497q7.LNd998w.aXYSYCVY(map, this.eszJ2B0a);
        String strOsx7Pl0E = Bv3FS.osx7Pl0E(GTMLoader.pGHyP().mO2eijT(this.aXYSYCVY), this.eszJ2B0a);
        if (!URLUtil.isValidUrl(strOsx7Pl0E)) {
            Context context = this.eszJ2B0a;
            Lx1jI.iu8f9oI(context, "", context.getResources().getString(R.string.msg_invalid_url));
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ScanNPayPaymentsConstants.HEAD, zDWsfFRp(this.eszJ2B0a));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("channelId", SDKConstants.APP);
            jSONObject.put(ScanNPayPaymentsConstants.BODY, jSONObject2);
        } catch (JSONException e10) {
            e10.getMessage();
        }
        if (p497q7.LNd998w.dhljW(this.eszJ2B0a)) {
            p601tl.LNd998w.aXYSYCVY(this.eszJ2B0a, strOsx7Pl0E, new RFQ3AA8(callback), mapAXYSYCVY, null, CJRCommonNetworkCall.MethodType.POST, jSONObject.toString(), new CJRFetchRefundAccount(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.USER_FACING).performNetworkRequest();
        } else {
            Context context2 = this.eszJ2B0a;
            Lx1jI.iu8f9oI(context2, "", context2.getResources().getString(R.string.no_internet));
        }
    }

    public final JSONObject zDWsfFRp(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(rjljd6i, Lx1jI.d3penA(context) + System.currentTimeMillis());
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(jCurrentTimeMillis);
            jSONObject.put("requestTimestamp", sb2.toString());
            jSONObject.put(zPJpxWz, p497q7.LNd998w.d3penA(context));
            String str = qLLw0g;
            String strHdY4U1I = Lx1jI.hdY4U1I();
            Intrinsics.checkNotNullExpressionValue(strHdY4U1I, "getTokenType(...)");
            String upperCase = strHdY4U1I.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            jSONObject.put(str, upperCase);
            jSONObject.put(q1ORKN, "2.0");
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
