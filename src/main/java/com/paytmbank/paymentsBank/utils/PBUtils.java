package com.paytmbank.paymentsBank.utils;

import G8.AXWzg4r;
import G8.AliKj1I;
import G8.Ctz0A;
import G8.EzDLb;
import G8.FOuNY;
import G8.H8UuVVi;
import G8.RkdvoZ;
import G8.VaiTyLF;
import G8.YcaGN;
import G8.ZIAa4n;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import androidx.biometric.LNd998w;
import com.airbnb.lottie.LottieAnimationView;
import com.google.gson.Gson;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.networkmodule.utils.PBNetworkGzipUtils;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.paymentsBank.utils.PBUtils;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p497q7.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0018\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0005J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fJ<\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u000e\u0010\u0014\u001a\n\u0018\u00010\u0015j\u0004\u0018\u0001`\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u0011J*\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\n2\u000e\u0010\u001d\u001a\n\u0018\u00010\u0015j\u0004\u0018\u0001`\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005H\u0002J<\u0010\u001f\u001a\u00020 2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\u0010!\u001a\u00060\u0015j\u0002`\u00162\b\b\u0002\u0010\"\u001a\u00020\u0011H\u0007JB\u0010#\u001a\u00020 2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\u0010!\u001a\u00060\u0015j\u0002`\u00162\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u0011H\u0002J*\u0010%\u001a\u00020 2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\u0010\u001d\u001a\n\u0018\u00010\u0015j\u0004\u0018\u0001`\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005J&\u0010&\u001a\u00020 2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010'\u001a\u0004\u0018\u00010\u00052\b\u0010(\u001a\u0004\u0018\u00010\u0005H\u0002J+\u0010)\u001a\u0002H*\"\u0004\b\u0000\u0010*2\b\u0010+\u001a\u0004\u0018\u00010\u00012\u000e\u0010,\u001a\n\u0012\u0004\u0012\u0002H*\u0018\u00010-¢\u0006\u0002\u0010.J\u001c\u0010/\u001a\u00020\u00112\b\u0010\t\u001a\u0004\u0018\u00010\n2\n\u00100\u001a\u000601j\u0002`2J\u001a\u00103\u001a\u00020 2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u00104\u001a\u0004\u0018\u000105J(\u00106\u001a\u00020\u00112\b\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\u00100\u001a\n\u0018\u000101j\u0004\u0018\u0001`22\u0006\u00107\u001a\u00020\rJ\u000e\u00108\u001a\u00020 2\u0006\u00109\u001a\u00020:J\u0010\u0010;\u001a\u00020 2\b\u00109\u001a\u0004\u0018\u00010:J\u001a\u0010<\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\u00052\n\u0010>\u001a\u00020?\"\u00020\u0011J\u000e\u0010@\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\u0005J\b\u0010F\u001a\u00020\u0011H\u0007J\u0006\u0010G\u001a\u00020\u0011J\u0010\u0010O\u001a\u00020\u00112\b\u0010P\u001a\u0004\u0018\u00010\u0005J\u000e\u0010Q\u001a\u00020\u00112\u0006\u0010R\u001a\u00020\u0011J\u001e\u0010S\u001a\u00020\u00112\f\u0010T\u001a\b\u0012\u0004\u0012\u00020V0U2\u0006\u0010W\u001a\u00020\u0005H\u0002J\u0018\u0010Z\u001a\u00020\u00052\b\u0010[\u001a\u0004\u0018\u00010\u00052\u0006\u0010\\\u001a\u00020\u0011J\u0010\u0010]\u001a\u00020\u00112\b\u0010^\u001a\u0004\u0018\u00010\u0005J\u0016\u0010_\u001a\u00020 2\u0006\u0010`\u001a\u00020\u00052\u0006\u0010a\u001a\u00020\u0005J\u0016\u0010b\u001a\u00020 2\u0006\u0010`\u001a\u00020\u00052\u0006\u0010a\u001a\u00020\u0005J\u0018\u0010d\u001a\u00020\u00052\u0006\u0010a\u001a\u00020\u00052\u0006\u0010`\u001a\u00020\u0005H\u0002J\u0016\u0010e\u001a\u00020 2\u0006\u0010f\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010g\u001a\u00020\u0011J\u0012\u0010h\u001a\u00020\u00112\n\u0010i\u001a\u00060jj\u0002`kJ\u0010\u0010l\u001a\u00020 2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J8\u0010m\u001a\u00020 2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010a\u001a\u0004\u0018\u00010\u00052\b\u0010n\u001a\u0004\u0018\u00010\u00052\b\u0010o\u001a\u0004\u0018\u00010\u00052\b\u0010p\u001a\u0004\u0018\u00010\u0005J\u001f\u0010q\u001a\u00020\u00052\u0006\u0010r\u001a\u00020\u00052\b\b\u0002\u0010s\u001a\u00020\u0005H\u0000¢\u0006\u0002\btR\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0011\u0010A\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0011\u0010D\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\bD\u0010ER\u000e\u0010H\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0018\u0010L\u001a\n \u0006*\u0004\u0018\u00010M0MX\u0082\u0004¢\u0006\u0004\n\u0002\u0010NR\u001c\u0010X\u001a\u0010\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u00050YX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006u"}, d2 = {"Lcom/paytmbank/paymentsBank/utils/PBUtils;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "getBankIconUrl", "context", "Landroid/content/Context;", "ifsc", "convertDpToPx", "", "dp", "", "handleError", "", "activity", "Landroid/app/Activity;", "customError", "Ljava/lang/Exception;", "Lkotlin/Exception;", "targetClassName", ScanNPayPaymentsConstants.KEY_BUNDLE, "Landroid/os/Bundle;", "isPreProcess", "reportError", "inContext", "inError1", "errorReportingAddress", "showSessionTimeoutAlert", "", "error1", "finishCurrent", "showSessionTimeoutAlertV2", "startForResult", "showReportErrorDialog", "launchContingency", "message", "title", "convertObject", "T", "convertFrom", "convertTo", "Ljava/lang/Class;", "(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;", "handleErrorMessageFromJson", "networkCustomError", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "Lcom/paytmbank/paymentsBank/pblibalias/BankNetworkCustomError;", "casteAndHandleErrorV2", AddMoneyConstants.THIRD_PARTY_ERROR, "", "handleErrorV2", "status", "setAnimation", SFConstants.VIEW, "Lcom/airbnb/lottie/LottieAnimationView;", "stopAnimation", "getCurrAccUrl", "mainUrlParam", "isICA", "", "getAccUrl", "accType", "getAccType", "()Ljava/lang/String;", "isSavingBank", "()Z", "haveBiometricAuthenticationCompatibility", "haveBiometricCompatibilty", "TAG_START", "TAG_END", "TAG_SELF_CLOSING", "HTML_ENTITY", "htmlPattern", "Ljava/util/regex/Pattern;", "Ljava/util/regex/Pattern;", "isHtml", "htmlString", "isOpenWifi", "isWait", "isCapabilityOpen", "networkList", "", "Landroid/net/wifi/ScanResult;", "currentSSID", "PPBL_VERTICAL_NAME_LIST", "Ljava/util/ArrayList;", "checkAndGetCorrectVerticalName", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "isForKYC", "isEmpty", "str", "setEvents", "action", "screenName", "setEventsOnly", "CATEGORY_PPB_ONBOARDING", "getCustomMessage", "changeToolbarColor", "color", "biometricNotRequiredOrCannotEnable", "handleResponse", "model", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/paymentsBank/pblibalias/BankIJRPaytmBankDataModel;", "checkAndDisableScreenRecording", "sendCustomHawkeyeEvent", "flowName", "errorMsg", "CustomMsg", "getJWTAuthToken", "clientId", "bankSecretKey", "getJWTAuthToken$paymentsbank_consumerAppRelease", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PBUtils {
    private static final String CATEGORY_PPB_ONBOARDING = "ppb_onboarding";
    private static final String HTML_ENTITY = "&[a-zA-Z][a-zA-Z0-9]+;";
    private static final String TAG_END = "</\\w+>";
    private static final String TAG_SELF_CLOSING = "<\\w+((\\s+\\w+(\\s*=\\s*(?:\".*?\"|'.*?'|[^'\">\\s]+))?)+\\s*|\\s*)/>";
    private static final String TAG_START = "<\\w+((\\s+\\w+(\\s*=\\s*(?:\".*?\"|'.*?'|[^'\">\\s]+))?)+\\s*|\\s*)>";
    public static final PBUtils INSTANCE = new PBUtils();
    private static final String TAG = PBUtils.class.getSimpleName();
    private static final Pattern htmlPattern = Pattern.compile("(<\\w+((\\s+\\w+(\\s*=\\s*(?:\".*?\"|'.*?'|[^'\">\\s]+))?)+\\s*|\\s*)>.*</\\w+>)|(<\\w+((\\s+\\w+(\\s*=\\s*(?:\".*?\"|'.*?'|[^'\">\\s]+))?)+\\s*|\\s*)/>)|(&[a-zA-Z][a-zA-Z0-9]+;)", 32);
    private static final ArrayList<String> PPBL_VERTICAL_NAME_LIST = new ArrayList<>(Arrays.asList("PB_CASA", "PB_KYC", "PB_WALLET"));

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements EzDLb {
        public final /* synthetic */ Context njNibPNp;

        public AAnYcst(Context context) {
            this.njNibPNp = context;
        }

        @Override // G8.EzDLb
        public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            if (TextUtils.isEmpty(pBNetworkCustomError != null ? pBNetworkCustomError.getMessage() : null)) {
                return;
            }
            if (StringsKt.equals(pBNetworkCustomError != null ? pBNetworkCustomError.getMessage() : null, "503", true)) {
                String string = this.njNibPNp.getResources().getString(YcaGN.contingency_503_message);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = this.njNibPNp.getResources().getString(YcaGN.contingency_503_title);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                Lx1jI.iu8f9oI(this.njNibPNp, string2, string);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements G8.AAnYcst {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ Context njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public MY3jR(Context context, String str, String str2) {
            this.njNibPNp = context;
            this.vo5p9AUA = str;
            this.gmzPK = str2;
        }

        @Override // G8.AAnYcst
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onResponse(PBNetworkDataModel response) {
            Intrinsics.checkNotNullParameter(response, "response");
            if (response instanceof VaiTyLF) {
                VaiTyLF vaiTyLF = (VaiTyLF) response;
                if (!vaiTyLF.getStatus()) {
                    Lx1jI.iu8f9oI(this.njNibPNp, this.vo5p9AUA, this.gmzPK);
                    return;
                }
                Intent intent = new Intent(this.njNibPNp, PaymentsBankHelper.getImplListener().getEmbeddedWebViewActivityClass());
                intent.putExtra("url", vaiTyLF.getUrl());
                intent.putExtra("title", vaiTyLF.getMessage());
                intent.putExtra("From", "Contingency");
                intent.putExtra(SFMiYa.MAINTENANCE, false);
                intent.putExtra(SFMiYa.MAINTAINANCE_ERROR_503, true);
                intent.putExtra("Close", vaiTyLF.getQ7.SFMiYa.CLOSE_ACTION java.lang.String());
                intent.putExtra("alert_title", this.vo5p9AUA);
                intent.putExtra("alert_message", this.gmzPK);
                intent.addFlags(67108864);
                intent.addFlags(268435456);
                this.njNibPNp.startActivity(intent);
                Context context = this.njNibPNp;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                ((Activity) context).finish();
            }
        }
    }

    private PBUtils() {
    }

    private final String getCustomMessage(String screenName, String action) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("action", action);
        } catch (JSONException unused) {
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String getJWTAuthToken$paymentsbank_consumerAppRelease$default(PBUtils pBUtils, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = ZIAa4n.uTIfLNK0().oZ7qYn();
        }
        return pBUtils.getJWTAuthToken$paymentsbank_consumerAppRelease(str, str2);
    }

    @JvmStatic
    public static final boolean haveBiometricAuthenticationCompatibility() {
        if (PaymentsBankHelper.getImplListener().getApplicationContext() == null) {
            return false;
        }
        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        return LNd998w.oZ7qYn(applicationContext).eszJ2B0a() == 0 && FOuNY.rtsRj();
    }

    private final boolean isCapabilityOpen(List<ScanResult> networkList, String currentSSID) {
        for (ScanResult scanResult : networkList) {
            if (!Intrinsics.areEqual(currentSSID, scanResult.SSID)) {
                if (Intrinsics.areEqual(currentSSID, "\"" + scanResult.SSID + "\"")) {
                }
            }
            String str = scanResult.capabilities;
            Intrinsics.checkNotNull(str);
            if (StringsKt.contains$default((CharSequence) str, (CharSequence) "WPA", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "WEP", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "PSK", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str, (CharSequence) "EAP", false, 2, (Object) null)) {
                break;
            }
            return true;
        }
        return false;
    }

    private final void launchContingency(Context context, String message, String title) {
        if (context == null) {
            return;
        }
        String strJAM6dcNA = ZIAa4n.uTIfLNK0().jAM6dcNA();
        if (strJAM6dcNA == null) {
            Lx1jI.iu8f9oI(context, title, message);
            return;
        }
        String strELbhX59K = Lx1jI.eLbhX59K(context, strJAM6dcNA);
        String strELbhX59K2 = VVpVRy.eLbhX59K(context);
        Intrinsics.checkNotNullExpressionValue(strELbhX59K2, "getCartID(...)");
        if (!TextUtils.isEmpty(strELbhX59K2)) {
            strELbhX59K = strELbhX59K + "&cart_id=" + strELbhX59K2;
        }
        HashMap mapOsx7Pl0E = Lx1jI.osx7Pl0E(new HashMap(), context);
        HashMap map = new HashMap();
        map.put("screen_name", "PBUtils");
        RkdvoZ.eszJ2B0a(context.getApplicationContext()).aXYSYCVY(new AXWzg4r(context, strELbhX59K, new MY3jR(context, title, message), new AAnYcst(context), new VaiTyLF(), null, mapOsx7Pl0E, PBCommonNetworkCall.VerticalId.PB_CASA, PBCommonNetworkCall.UserFacing.USER_FACING, map));
    }

    private final boolean reportError(Context inContext, Exception inError1, String errorReportingAddress) {
        String string;
        String string2;
        if (inError1 instanceof PBNetworkCustomError) {
            PBNetworkCustomError pBNetworkCustomError = (PBNetworkCustomError) inError1;
            String message = pBNetworkCustomError.getMessage();
            if (!TextUtils.isEmpty(message) && StringsKt.equals(message, SFMiYa.FAILURE_ERROR, true)) {
                if (pBNetworkCustomError.getAlertTitle() == null || pBNetworkCustomError.getAlertMessage() == null) {
                    return false;
                }
                Lx1jI.iu8f9oI(inContext, pBNetworkCustomError.getAlertTitle(), pBNetworkCustomError.getAlertMessage());
                return true;
            }
            String strValueOf = String.valueOf(Integer.valueOf(pBNetworkCustomError.getStatusCode()));
            if (TextUtils.isEmpty(strValueOf) || !(StringsKt.equals(strValueOf, "499", true) || StringsKt.equals(strValueOf, "502", true) || StringsKt.equals(strValueOf, "503", true) || StringsKt.equals(strValueOf, "504", true))) {
                string = null;
                string2 = null;
            } else {
                string = pBNetworkCustomError.getAlertMessage();
                string2 = pBNetworkCustomError.getAlertTitle();
            }
            if (TextUtils.isEmpty(string2) || TextUtils.isEmpty(string)) {
                if (!TextUtils.isEmpty(strValueOf) && StringsKt.equals(strValueOf, "499", true)) {
                    string = inContext.getResources().getString(YcaGN.message_499);
                    string2 = inContext.getResources().getString(YcaGN.title_499);
                } else if (!TextUtils.isEmpty(strValueOf) && StringsKt.equals(strValueOf, String.valueOf(502), true)) {
                    string = inContext.getResources().getString(YcaGN.message_502);
                    string2 = inContext.getResources().getString(YcaGN.title_502);
                } else if (!TextUtils.isEmpty(strValueOf) && StringsKt.equals(strValueOf, String.valueOf(503), true)) {
                    string = inContext.getResources().getString(YcaGN.message_503);
                    string2 = inContext.getResources().getString(YcaGN.title_503);
                } else if (!TextUtils.isEmpty(strValueOf) && StringsKt.equals(strValueOf, String.valueOf(504), true)) {
                    string = inContext.getResources().getString(YcaGN.message_504);
                    string2 = inContext.getResources().getString(YcaGN.title_504);
                }
            }
            if (!TextUtils.isEmpty(string)) {
                if (TextUtils.isEmpty(strValueOf) || !StringsKt.equals(strValueOf, String.valueOf(503), true)) {
                    showReportErrorDialog(inContext, pBNetworkCustomError, errorReportingAddress);
                    return true;
                }
                launchContingency(inContext, string, string2);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setAnimation$lambda$1(LottieAnimationView lottieAnimationView, Throwable th2) {
        INSTANCE.stopAnimation(lottieAnimationView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showReportErrorDialog$lambda$0(PBNetworkCustomError pBNetworkCustomError, Context context, String str) {
        Lx1jI.mVyDwN(pBNetworkCustomError.getUrl(), pBNetworkCustomError.getMessage(), context, str);
    }

    public static /* synthetic */ void showSessionTimeoutAlert$default(PBUtils pBUtils, Activity activity, String str, Bundle bundle, Exception exc, boolean z10, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            z10 = true;
        }
        pBUtils.showSessionTimeoutAlert(activity, str, bundle, exc, z10);
    }

    private final void showSessionTimeoutAlertV2(Activity activity, String targetClassName, Bundle bundle, Exception error1, boolean finishCurrent, boolean startForResult) {
        if (activity == null || activity.isFinishing() || activity.isDestroyed() || !(error1 instanceof PBNetworkCustomError)) {
            return;
        }
        PaymentsBankHelper.getImplListener().handleSessionTimeOut(activity, targetClassName, bundle, error1, finishCurrent, startForResult);
    }

    public final boolean biometricNotRequiredOrCannotEnable() {
        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        return (Intrinsics.areEqual(BankSharedPrefs.checkBioMetricSettings(applicationContext, PaymentBankConstants.BIOMETRIC_SETTING_NOT_SETTUPED_YET), PaymentBankConstants.BIOMETRIC_SETTING_NOT_SETTUPED_YET) && haveBiometricAuthenticationCompatibility()) ? false : true;
    }

    public final void casteAndHandleErrorV2(Context context, Throwable error) {
        if (error != null) {
            PBNetworkCustomError pBNetworkCustomError = (PBNetworkCustomError) error;
            handleErrorV2(context, pBNetworkCustomError, pBNetworkCustomError.getStatusCode());
        }
    }

    public final void changeToolbarColor(int color, Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Window window = activity.getWindow();
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(color);
    }

    public final void checkAndDisableScreenRecording(Activity activity) {
        Window window;
        if (!StringsKt.equals(PaymentsBankHelper.getImplListener().getBuildConfigBuildType(), "release", true) || activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        window.setFlags(8192, 8192);
    }

    public final String checkAndGetCorrectVerticalName(String verticalId, boolean isForKYC) {
        if (verticalId != null && verticalId.length() != 0) {
            ArrayList<String> arrayList = PPBL_VERTICAL_NAME_LIST;
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = verticalId.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (arrayList.contains(lowerCase)) {
                return verticalId;
            }
        }
        return isForKYC ? "PB_KYC" : "PB_CASA";
    }

    public final int convertDpToPx(Context context, float dp2) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) (dp2 * context.getResources().getDisplayMetrics().density);
    }

    public final <T> T convertObject(Object convertFrom, Class<T> convertTo) {
        Gson gson = new Gson();
        return (T) gson.fromJson(gson.toJson(convertFrom), (Class) convertTo);
    }

    public final String getAccType() {
        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        String bankType = BankSharedPrefs.getBankType(applicationContext);
        return TextUtils.isEmpty(bankType) ? BankSharedPrefs.SOURCE_SAVINGS : bankType;
    }

    public final String getAccUrl(String mainUrlParam) {
        String str;
        Intrinsics.checkNotNullParameter(mainUrlParam, "mainUrlParam");
        String accType = getAccType();
        if (TextUtils.isEmpty(mainUrlParam)) {
            return mainUrlParam;
        }
        if (StringsKt.contains$default((CharSequence) mainUrlParam, (CharSequence) "?", false, 2, (Object) null)) {
            str = "&accountType=" + accType;
        } else {
            str = "?accountType=" + accType;
        }
        return mainUrlParam + str;
    }

    public final String getBankIconUrl(Context context, String ifsc) {
        Intrinsics.checkNotNullParameter(ifsc, "ifsc");
        if (!TextUtils.isEmpty(ifsc)) {
            String strN84TFkA9 = ZIAa4n.eszJ2B0a(context).n84TFkA9();
            String strSubstring = ifsc.substring(0, 4);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            try {
                String string = Uri.parse(strN84TFkA9).buildUpon().appendPath(strSubstring + ".png").build().toString();
                Intrinsics.checkNotNull(string);
                return string;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final String getCurrAccUrl(String mainUrlParam, boolean... isICA) {
        Intrinsics.checkNotNullParameter(mainUrlParam, "mainUrlParam");
        Intrinsics.checkNotNullParameter(isICA, "isICA");
        if (!(isICA.length > 0 ? isICA[0] : Intrinsics.areEqual(getAccType(), BankSharedPrefs.SOURCE_ICA)) || TextUtils.isEmpty(mainUrlParam)) {
            return mainUrlParam;
        }
        String str = mainUrlParam + (StringsKt.contains$default((CharSequence) mainUrlParam, (CharSequence) "?", false, 2, (Object) null) ? "&accType=ICA" : "?accType=ICA");
        return StringsKt.equals(PaymentsBankHelper.getImplListener().getBuildConfigBuildType(), SDKConstants.KEY_STAGING_API, true) ? StringsKt.replace$default(str, "product-ite.paytmbank.com", "veneer-ite.paytmbank.com", false, 4, (Object) null) : StringsKt.replace$default(str, "product.paytmbank.com", "veneer.paytmbank.com", false, 4, (Object) null);
    }

    public final String getJWTAuthToken$paymentsbank_consumerAppRelease(String clientId, String bankSecretKey) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(bankSecretKey, "bankSecretKey");
        HashMap map = new HashMap();
        map.put("typ", "JWT");
        map.put("alg", "HS256");
        HashMap map2 = new HashMap();
        map2.put("client-id", clientId);
        map2.put("iss", "bos");
        String strEszJ2B0a = Ctz0A.eszJ2B0a.eszJ2B0a(map, map2, "", bankSecretKey);
        return strEszJ2B0a != null ? strEszJ2B0a : "";
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00ef  */
    public final boolean handleError(Activity activity, Exception customError, String targetClassName, Bundle bundle, boolean isPreProcess) {
        if (customError == null || activity == null || activity.isFinishing() || !(customError instanceof PBNetworkCustomError)) {
            return false;
        }
        PBNetworkCustomError pBNetworkCustomError = (PBNetworkCustomError) customError;
        if ((pBNetworkCustomError.getMessage() != null && (StringsKt.equals(pBNetworkCustomError.getMessage(), "401", true) || StringsKt.equals(pBNetworkCustomError.getMessage(), "410", true) || StringsKt.equals(pBNetworkCustomError.getMessage(), "403", true))) || pBNetworkCustomError.getStatusCode() == 410 || pBNetworkCustomError.getStatusCode() == 401 || pBNetworkCustomError.getStatusCode() == 403) {
            showSessionTimeoutAlert$default(this, activity, targetClassName, bundle, pBNetworkCustomError, false, 16, null);
            return true;
        }
        String fullUrl = pBNetworkCustomError.getFullUrl();
        Intrinsics.checkNotNullExpressionValue(fullUrl, "getFullUrl(...)");
        if (TextUtils.isEmpty(fullUrl)) {
            String alertTitle = pBNetworkCustomError.getAlertTitle();
            Intrinsics.checkNotNullExpressionValue(alertTitle, "getAlertTitle(...)");
            String alertMessage = pBNetworkCustomError.getAlertMessage();
            Intrinsics.checkNotNullExpressionValue(alertMessage, "getAlertMessage(...)");
            if (TextUtils.isEmpty(alertTitle)) {
                alertTitle = activity.getString(YcaGN.error);
                Intrinsics.checkNotNullExpressionValue(alertTitle, "getString(...)");
            }
            if (TextUtils.isEmpty(alertMessage)) {
                alertMessage = activity.getString(YcaGN.some_went_wrong);
                Intrinsics.checkNotNullExpressionValue(alertMessage, "getString(...)");
            }
            Lx1jI.iu8f9oI(activity, alertTitle, alertMessage);
        } else {
            if (StringsKt.contains$default((CharSequence) fullUrl, (CharSequence) (ZIAa4n.uTIfLNK0().rjljd6i()), false, 2, (Object) null)) {
                reportError(activity, pBNetworkCustomError, SFMiYa.AUTH_ERROR_MAIL);
            } else {
                if (StringsKt.contains$default((CharSequence) fullUrl, (CharSequence) (ZIAa4n.uTIfLNK0().qLLw0g()), false, 2, (Object) null)) {
                    reportError(activity, pBNetworkCustomError, "error.kyc@paytm.com");
                } else {
                    if (StringsKt.contains$default((CharSequence) fullUrl, (CharSequence) (ZIAa4n.uTIfLNK0().zPJpxWz()), false, 2, (Object) null)) {
                        reportError(activity, pBNetworkCustomError, "error.kyc@paytm.com");
                    } else {
                        if (StringsKt.contains$default((CharSequence) fullUrl, (CharSequence) (ZIAa4n.uTIfLNK0().q1ORKN()), false, 2, (Object) null)) {
                            reportError(activity, pBNetworkCustomError, SFMiYa.WALLET_ERROR_MAIL);
                        } else {
                            Lx1jI.iu8f9oI(activity, activity.getString(YcaGN.error), activity.getString(YcaGN.some_went_wrong));
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean handleErrorMessageFromJson(Context context, PBNetworkCustomError networkCustomError) {
        int i10;
        Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
        PBNetworkResponse pBNetworkResponse = networkCustomError.networkResponse;
        if (pBNetworkResponse != null) {
            Intrinsics.checkNotNull(pBNetworkResponse, "null cannot be cast to non-null type com.paytmbank.networkmodule.model.PBNetworkResponse");
        } else {
            pBNetworkResponse = null;
        }
        String str = "";
        if (pBNetworkResponse != null) {
            i10 = pBNetworkResponse.statusCode;
            Map<String, String> map = pBNetworkResponse.headers;
            String str2 = map != null ? map.get("Content-Encoding") : null;
            if (pBNetworkResponse.data != null) {
                if (str2 == null || !Intrinsics.areEqual(str2, "gzip")) {
                    byte[] data = pBNetworkResponse.data;
                    Intrinsics.checkNotNullExpressionValue(data, "data");
                    str = new String(data, Charsets.UTF_8);
                } else {
                    Reader readerConvertReader = PBNetworkGzipUtils.convertReader(pBNetworkResponse.data);
                    if (readerConvertReader != null) {
                        str = PBNetworkGzipUtils.convertString(readerConvertReader);
                    }
                }
            }
        } else {
            i10 = -1;
        }
        if (i10 != 401 && i10 != 403 && i10 != 410 && i10 != 424 && str != null && str.length() != 0) {
            try {
                if (isHtml(str)) {
                    return false;
                }
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("errorMessage")) {
                    String string = jSONObject.getString("errorMessage");
                    if (!TextUtils.isEmpty(string)) {
                        if (context != null) {
                            Lx1jI.iu8f9oI(context, context.getString(YcaGN.error), string);
                        }
                        return true;
                    }
                } else if (jSONObject.has("message")) {
                    String string2 = jSONObject.getString("message");
                    if (!TextUtils.isEmpty(string2)) {
                        if (context != null) {
                            Lx1jI.iu8f9oI(context, context.getString(YcaGN.error), string2);
                        }
                        return true;
                    }
                }
            } catch (JSONException unused) {
            }
        }
        return false;
    }

    public final boolean handleErrorV2(Context context, PBNetworkCustomError networkCustomError, int status) {
        if (status != -1 && networkCustomError != null) {
            if (handleErrorMessageFromJson(context, networkCustomError)) {
                return false;
            }
            return handleError((Activity) context, networkCustomError, null, null, false);
        }
        if (context == null) {
            return true;
        }
        Lx1jI.iu8f9oI(context, context.getString(YcaGN.network_error_heading), context.getString(YcaGN.pb_check_your_network));
        return true;
    }

    public final boolean handleResponse(PBNetworkDataModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model instanceof AliKj1I;
    }

    public final boolean haveBiometricCompatibilty() {
        if (PaymentsBankHelper.getImplListener().getApplicationContext() == null) {
            return false;
        }
        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        return LNd998w.oZ7qYn(applicationContext).eszJ2B0a() != 12 && FOuNY.rtsRj();
    }

    public final boolean isEmpty(String str) {
        return str == null || str.length() == 0;
    }

    public final boolean isHtml(String htmlString) {
        if (htmlString == null || htmlString.length() == 0) {
            return false;
        }
        return htmlPattern.matcher(htmlString).find();
    }

    public final boolean isOpenWifi(boolean isWait) {
        String strNCkWf;
        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
        if (applicationContext != null && (strNCkWf = Lx1jI.nCkWf(applicationContext)) != null && StringsKt.equals(strNCkWf, "WIFI", true)) {
            try {
                Object systemService = applicationContext.getSystemService("wifi");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
                WifiManager wifiManager = (WifiManager) systemService;
                List<ScanResult> scanResults = wifiManager.getScanResults();
                String ssid = wifiManager.getConnectionInfo().getSSID();
                if (scanResults != null && !scanResults.isEmpty()) {
                    Intrinsics.checkNotNull(ssid);
                    return isCapabilityOpen(scanResults, ssid);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        return false;
    }

    public final boolean isSavingBank() {
        return StringsKt.equals(BankSharedPrefs.SOURCE_SAVINGS, getAccType(), true);
    }

    public final void sendCustomHawkeyeEvent(Context context, String screenName, String flowName, String errorMsg, String CustomMsg) {
        if (context != null) {
            PaymentsBankHelper.getImplListener().logHawkEyeEventForRootedDeviceCheck(context, screenName, flowName, errorMsg, CustomMsg);
        }
    }

    public final void setAnimation(final LottieAnimationView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setVisibility(0);
        view.setAnimation("Payments-Loader.json");
        view.setFailureListener(new com.airbnb.lottie.YcaGN() { // from class: L8.AAnYcst
            @Override // com.airbnb.lottie.YcaGN
            public final void onResult(Object obj) {
                PBUtils.setAnimation$lambda$1(view, (Throwable) obj);
            }
        });
        view.setRepeatCount(-1);
        view.playAnimation();
    }

    public final void setEvents(String action, String screenName) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        try {
            Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
            if (applicationContext == null) {
                return;
            }
            PaymentsBankHelper.getImplListener().logHawkEyeEventForRootedDeviceCheck(applicationContext, screenName, "PB_OPEN_SCREEN", "", getCustomMessage(screenName, action));
            H8UuVVi.aXYSYCVY(applicationContext, "PB_OPEN_SCREEN", action, new ArrayList(), "", screenName, PBCommonNetworkCall.VerticalId.PB_CASA.toString());
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void setEventsOnly(String action, String screenName) {
        Context applicationContext;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        try {
            if (ZIAa4n.uTIfLNK0().yxejkub().booleanValue() && (applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext()) != null) {
                PaymentsBankHelper.getImplListener().logHawkEyeEventForRootedDeviceCheck(applicationContext, screenName, "PB_OPEN_SCREEN", "", getCustomMessage(screenName, action));
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void showReportErrorDialog(final Context context, Exception inError1, final String errorReportingAddress) {
        if (context == null || inError1 == null) {
            return;
        }
        final PBNetworkCustomError pBNetworkCustomError = (PBNetworkCustomError) inError1;
        String string = context.getString(YcaGN.error_dialog_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getString(YcaGN.error_dialog_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String strZDWsfFRp = VVpVRy.zDWsfFRp(context);
        Intrinsics.checkNotNullExpressionValue(strZDWsfFRp, "getSSOToken(...)");
        if (!TextUtils.isEmpty(strZDWsfFRp)) {
            String str = "/" + strZDWsfFRp;
            if (StringsKt.contains$default((CharSequence) string2, (CharSequence) str, false, 2, (Object) null)) {
                string2 = StringsKt.replace$default(string2, str, "", false, 4, (Object) null);
            }
        }
        String strReplace$default = string2;
        String strELbhX59K = VVpVRy.eLbhX59K(context);
        Intrinsics.checkNotNullExpressionValue(strELbhX59K, "getCartID(...)");
        if (!TextUtils.isEmpty(strELbhX59K)) {
            String str2 = "/" + strELbhX59K;
            if (StringsKt.contains$default((CharSequence) strReplace$default, (CharSequence) str2, false, 2, (Object) null)) {
                strReplace$default = StringsKt.replace$default(strReplace$default, str2, "", false, 4, (Object) null);
            }
        }
        p497q7.AXWzg4r.oyaOvpOs(context, string, strReplace$default, new q7.AXWzg4r.U080F() { // from class: L8.MY3jR
            @Override // q7.AXWzg4r.U080F
            public final void onDialogDismissed() {
                PBUtils.showReportErrorDialog$lambda$0(pBNetworkCustomError, context, errorReportingAddress);
            }
        });
    }

    public final void showSessionTimeoutAlert(Activity activity, String str, Bundle bundle, Exception error1) {
        Intrinsics.checkNotNullParameter(error1, "error1");
        showSessionTimeoutAlert$default(this, activity, str, bundle, error1, false, 16, null);
    }

    public final void stopAnimation(LottieAnimationView view) {
        if (view == null) {
            return;
        }
        view.cancelAnimation();
        view.setVisibility(8);
    }

    public final void showSessionTimeoutAlert(Activity activity, String targetClassName, Bundle bundle, Exception error1, boolean finishCurrent) {
        Intrinsics.checkNotNullParameter(error1, "error1");
        showSessionTimeoutAlertV2(activity, targetClassName, bundle, error1, finishCurrent, false);
    }
}
