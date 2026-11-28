package net.one97.paytm.nativesdk.Utils;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import androidx.fragment.app.UvR31Td;
import com.google.android.exoplayer2.WRf.SMGb;
import com.google.gson.Gson;
import com.paytmbank.walletnew.utilitycommon.UtilsConstants;
import java.lang.reflect.Field;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.ConvenienceFeeController;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.NetworkHandler.HawkEyeEvent;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.bank_mandate.dataModel.SavedMandateBanksItem;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.CustomVolleyError;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.view.PostPaidTCBottomSheet;
import net.one97.paytm.nativesdk.linkPayments.view.LinkPostTxnActivity;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class SDKUtility {
    private static final String TAG = "SDKUtility";
    public static String mClient = MerchantBL.getMerchantInstance().getAuthentication();

    public static /* synthetic */ void aXYSYCVY(Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) InstrumentActivity.class);
        intent.addFlags(4194304);
        activity.startActivity(intent);
    }

    public static void addAccessAndRefID(PaytmSDKRequestClient.CallbackData callbackData) {
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(SDKConstants.KEY_ACCESS_TOKEN_VALUE, MerchantBL.getMerchantInstance().getAccessToken());
                jSONObject.put(SDKConstants.KEY_REF_ID_VALUE, MerchantBL.getMerchantInstance().getRefId());
                callbackData.setAdditionalInfo(jSONObject);
            } catch (Exception e10) {
                LogUtility.printStackTrace(TAG, e10);
            }
        }
    }

    public static void applyLinkQueryMetadata() {
        String linkQuery = MerchantBL.getMerchantInstance().getLinkQuery();
        if (TextUtils.isEmpty(linkQuery)) {
            return;
        }
        for (String str : linkQuery.split("&")) {
            int iIndexOf = str.indexOf(61);
            if (iIndexOf > 0) {
                String strSubstring = str.substring(0, iIndexOf);
                String strSubstring2 = str.substring(iIndexOf + 1);
                if ("linkDescription".equals(strSubstring) && !TextUtils.isEmpty(strSubstring2) && TextUtils.isEmpty(MerchantBL.getMerchantInstance().getLinkDescription())) {
                    try {
                        MerchantBL.getMerchantInstance().setLinkDescription(URLDecoder.decode(strSubstring2, StandardCharsets.UTF_8.name()));
                    } catch (Exception unused) {
                        MerchantBL.getMerchantInstance().setLinkDescription(strSubstring2);
                    }
                }
            }
        }
    }

    public static void bringPgPageToFront(Context context) {
        if (context instanceof Activity) {
            final Activity activity = (Activity) context;
            if (MerchantBL.getMerchantInstance().isAppInvoke()) {
                activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.nativesdk.Utils.VVpVRy
                    @Override // java.lang.Runnable
                    public final void run() {
                        SDKUtility.aXYSYCVY(activity);
                    }
                });
            }
        }
    }

    public static void callbackHawkeyeEvent(String str) {
        HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, String.valueOf(0), 200, str + SDKConstants.HE_CALLBACK_DONE, SDKConstants.EventType.LocalLog);
    }

    public static void closePGScreen(Context context) {
        if (DirectPaymentBL.getInstance().getDeferredCheckoutCallbackListener() != null) {
            DirectPaymentBL.getInstance().getDeferredCheckoutCallbackListener().finishActivity();
        }
        Intent intent = new Intent("kill");
        intent.putExtra(SDKConstants.SAVE_ACTIVITY, "none");
        aedbszp.MY3jR.aXYSYCVY(context).zDWsfFRp(intent);
    }

    public static void copyToClipBoard(Context context, String str) {
        try {
            ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Copied Text", str));
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    public static /* synthetic */ void eszJ2B0a(PaytmSDKRequestClient.ApiResponseError apiResponseError, Context context, DialogInterface dialogInterface) {
        if (apiResponseError.isShouldClosePG()) {
            closePGScreen(context);
        }
    }

    public static void finishSDK(Context context) {
        if (context != null) {
            Intent intent = new Intent("kill");
            intent.putExtra(SDKConstants.SAVE_ACTIVITY, "none");
            aedbszp.MY3jR.aXYSYCVY(context.getApplicationContext()).zDWsfFRp(intent);
        }
    }

    public static int getCoftCardPopUpNumber(String str) {
        String strBsO5Vo = SharedPreferenceWrapper.getInstance().bsO5Vo(SDKConstants.COFT_CONSENT_NEW_POP_UP_DATA_NEW_CARD, null, false);
        if (strBsO5Vo != null) {
            try {
                JSONObject jSONObject = new JSONObject(strBsO5Vo);
                if (jSONObject.has(str)) {
                    return jSONObject.getInt(str);
                }
            } catch (JSONException e10) {
                LogUtility.printStackTrace(TAG, e10);
            }
        }
        return 0;
    }

    public static String getDebitCreditCardFailureReponse(String str, Context context) {
        String string = context.getResources().getString(R.string.pg_server_communication_failed);
        try {
            return ((CJPayMethodResponse) new Gson().fromJson(str, CJPayMethodResponse.class)).getBody().getResultInfo().getResultMsgRegional();
        } catch (Exception e10) {
            LogUtility.d(TAG, e10.getMessage() != null ? e10.getMessage() : "");
            return string;
        }
    }

    public static int getDefaultTimeout() {
        return SDKConstants.DEFAULT_TIMEOUT;
    }

    public static double getDiffAmount() {
        double walletBalance = PaymentCalcUtils.getWalletBalance();
        double storeCashRedeemPoints = !TextUtils.isEmpty(MerchantBL.getMerchantInstance().getAmount()) ? parseDouble(MerchantBL.getMerchantInstance().getAmount().replace(",", "")) : 0.0d;
        DirectPaymentBL directPaymentBL = DirectPaymentBL.getInstance();
        if (isHybridCase() || (directPaymentBL.isSubsCriptionFlow() && directPaymentBL.getPaymentFlowAvailable().equals("ADDANDPAY") && directPaymentBL.isWalletChecked())) {
            storeCashRedeemPoints -= walletBalance;
        }
        if (directPaymentBL.isPGOverlayFlow()) {
            storeCashRedeemPoints -= directPaymentBL.getStoreCashRedeemPoints();
        }
        return Math.max(0.0d, Math.round(storeCashRedeemPoints * 100.0d) / 100.0d);
    }

    public static String getMaskedNumber(String str) {
        if (str.length() <= 4 || str.length() <= 4) {
            return str;
        }
        return "XX " + str.substring(str.length() - 4);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0030 A[Catch: Exception -> 0x00e2, TryCatch #0 {Exception -> 0x00e2, blocks: (B:8:0x0019, B:10:0x0021, B:45:0x00d9, B:13:0x0030, B:15:0x003b, B:17:0x0041, B:19:0x004c, B:22:0x005e, B:24:0x0068, B:26:0x0077, B:28:0x007d, B:32:0x0086, B:34:0x0090, B:36:0x009a, B:38:0x00a4, B:43:0x00d0, B:39:0x00c0, B:41:0x00c6), top: B:50:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x004c A[Catch: Exception -> 0x00e2, TryCatch #0 {Exception -> 0x00e2, blocks: (B:8:0x0019, B:10:0x0021, B:45:0x00d9, B:13:0x0030, B:15:0x003b, B:17:0x0041, B:19:0x004c, B:22:0x005e, B:24:0x0068, B:26:0x0077, B:28:0x007d, B:32:0x0086, B:34:0x0090, B:36:0x009a, B:38:0x00a4, B:43:0x00d0, B:39:0x00c0, B:41:0x00c6), top: B:50:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0068 A[Catch: Exception -> 0x00e2, TryCatch #0 {Exception -> 0x00e2, blocks: (B:8:0x0019, B:10:0x0021, B:45:0x00d9, B:13:0x0030, B:15:0x003b, B:17:0x0041, B:19:0x004c, B:22:0x005e, B:24:0x0068, B:26:0x0077, B:28:0x007d, B:32:0x0086, B:34:0x0090, B:36:0x009a, B:38:0x00a4, B:43:0x00d0, B:39:0x00c0, B:41:0x00c6), top: B:50:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Code duplicated, block: B:34:0x0090 A[Catch: Exception -> 0x00e2, TryCatch #0 {Exception -> 0x00e2, blocks: (B:8:0x0019, B:10:0x0021, B:45:0x00d9, B:13:0x0030, B:15:0x003b, B:17:0x0041, B:19:0x004c, B:22:0x005e, B:24:0x0068, B:26:0x0077, B:28:0x007d, B:32:0x0086, B:34:0x0090, B:36:0x009a, B:38:0x00a4, B:43:0x00d0, B:39:0x00c0, B:41:0x00c6), top: B:50:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c0 A[Catch: Exception -> 0x00e2, TryCatch #0 {Exception -> 0x00e2, blocks: (B:8:0x0019, B:10:0x0021, B:45:0x00d9, B:13:0x0030, B:15:0x003b, B:17:0x0041, B:19:0x004c, B:22:0x005e, B:24:0x0068, B:26:0x0077, B:28:0x007d, B:32:0x0086, B:34:0x0090, B:36:0x009a, B:38:0x00a4, B:43:0x00d0, B:39:0x00c0, B:41:0x00c6), top: B:50:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c6 A[Catch: Exception -> 0x00e2, TryCatch #0 {Exception -> 0x00e2, blocks: (B:8:0x0019, B:10:0x0021, B:45:0x00d9, B:13:0x0030, B:15:0x003b, B:17:0x0041, B:19:0x004c, B:22:0x005e, B:24:0x0068, B:26:0x0077, B:28:0x007d, B:32:0x0086, B:34:0x0090, B:36:0x009a, B:38:0x00a4, B:43:0x00d0, B:39:0x00c0, B:41:0x00c6), top: B:50:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00cf  */
    public static String getNameInitials(String str) {
        String str2;
        int i10;
        String str3;
        String strValueOf;
        int i11;
        String str4;
        String wordNotStartFromNumericList;
        String strValueOf2 = "";
        if (str == null || str.isEmpty()) {
            return "";
        }
        String strTrim = str.trim();
        String[] strArrSplit = strTrim.split("\\s+");
        int length = strArrSplit.length;
        if (length == 1) {
            try {
                if (!strArrSplit[0].isEmpty()) {
                    strValueOf2 = String.valueOf(strArrSplit[0].charAt(0));
                } else if (length >= 2) {
                    str2 = strArrSplit[0];
                    i10 = length - 1;
                    str3 = strArrSplit[i10];
                    if (!str2.isEmpty() && !str3.isEmpty()) {
                        if (Character.isLetter(str2.charAt(0))) {
                            strValueOf = "".concat(String.valueOf(str2.charAt(0)));
                            i11 = 0;
                        } else {
                            strValueOf = "";
                            i11 = -1;
                        }
                        str4 = strValueOf;
                        if (Character.isLetter(str3.charAt(0))) {
                            strValueOf2 = strValueOf.concat(String.valueOf(str3.charAt(0)));
                            strValueOf = strValueOf2;
                        } else {
                            i10 = -1;
                        }
                        if (!str4.isEmpty() && !strValueOf2.isEmpty()) {
                            strValueOf2 = strValueOf;
                        }
                        wordNotStartFromNumericList = getWordNotStartFromNumericList(strArrSplit, str4, strValueOf2, i11, i10);
                        if (wordNotStartFromNumericList.isEmpty()) {
                            strValueOf = wordNotStartFromNumericList;
                        } else if (!Character.isDigit(str2.charAt(0)) && Character.isDigit(str3.charAt(0))) {
                            strValueOf = str2.charAt(0) + String.valueOf(str3.charAt(0));
                        } else if (strValueOf.isEmpty()) {
                            strValueOf = String.valueOf(str2.charAt(0));
                        }
                        return strValueOf.trim().toUpperCase();
                    }
                }
            } catch (Exception unused) {
                return String.valueOf(strTrim.charAt(0)).trim().toUpperCase();
            }
        } else if (length >= 2) {
            str2 = strArrSplit[0];
            i10 = length - 1;
            str3 = strArrSplit[i10];
            if (!str2.isEmpty()) {
                if (Character.isLetter(str2.charAt(0))) {
                    strValueOf = "".concat(String.valueOf(str2.charAt(0)));
                    i11 = 0;
                } else {
                    strValueOf = "";
                    i11 = -1;
                }
                str4 = strValueOf;
                if (Character.isLetter(str3.charAt(0))) {
                    strValueOf2 = strValueOf.concat(String.valueOf(str3.charAt(0)));
                    strValueOf = strValueOf2;
                } else {
                    i10 = -1;
                }
                if (!str4.isEmpty()) {
                    strValueOf2 = strValueOf;
                }
                wordNotStartFromNumericList = getWordNotStartFromNumericList(strArrSplit, str4, strValueOf2, i11, i10);
                if (wordNotStartFromNumericList.isEmpty()) {
                    strValueOf = wordNotStartFromNumericList;
                } else if (!Character.isDigit(str2.charAt(0))) {
                    if (strValueOf.isEmpty()) {
                        strValueOf = String.valueOf(str2.charAt(0));
                    }
                } else if (strValueOf.isEmpty()) {
                    strValueOf = String.valueOf(str2.charAt(0));
                }
                return strValueOf.trim().toUpperCase();
            }
        }
        return strValueOf2.trim().toUpperCase();
    }

    public static String getRouterBaseUrl() {
        return (DirectPaymentBL.getInstance() == null || DirectPaymentBL.getInstance().getGtmStringValues() == null || !DirectPaymentBL.getInstance().getGtmStringValues().containsKey(SDKConstants.PG_KEY_ROUTER_BASEURL)) ? SDKConstants.PG_ROUTER_BASE_URL : DirectPaymentBL.getInstance().getGtmStringValues().get(SDKConstants.PG_KEY_ROUTER_BASEURL).toString();
    }

    public static String getTitleForSavedMandate(Context context, SavedMandateBanksItem savedMandateBanksItem) {
        return (TextUtils.isEmpty(savedMandateBanksItem.getMaskedAccountNumber()) || savedMandateBanksItem.getMaskedAccountNumber().length() <= 4) ? context.getString(R.string.pg_saved_e_nach_title, savedMandateBanksItem.getChannelName(), savedMandateBanksItem.getMaskedAccountNumber()) : context.getString(R.string.pg_saved_e_nach_title, savedMandateBanksItem.getChannelName(), savedMandateBanksItem.getMaskedAccountNumber().substring(savedMandateBanksItem.getMaskedAccountNumber().length() - 4));
    }

    public static Activity getTopActivity() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objInvoke = cls.getMethod("currentActivityThread", null).invoke(null, null);
            Field declaredField = cls.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            Map map = (Map) declaredField.get(objInvoke);
            if (map == null) {
                return null;
            }
            for (Object obj : map.values()) {
                Class<?> cls2 = obj.getClass();
                Field declaredField2 = cls2.getDeclaredField("paused");
                declaredField2.setAccessible(true);
                if (!declaredField2.getBoolean(obj)) {
                    Field declaredField3 = cls2.getDeclaredField("activity");
                    declaredField3.setAccessible(true);
                    return (Activity) declaredField3.get(obj);
                }
            }
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
        return null;
    }

    public static int getUpiLimitForNonVerifiedMerchants() {
        Integer num = GTMLoader.getInt(SDKConstants.KEY_GTM_UPI_COLLECT_NON_VERIFIED_MERCHANT_LIMIT);
        if (num == null || num.intValue() == 0) {
            num = 2000;
        }
        return num.intValue();
    }

    public static String getWordNotStartFromNumericList(String[] strArr, String str, String str2, int i10, int i11) {
        int length = strArr.length;
        for (int i12 = 0; i12 < length; i12++) {
            if (Character.isLetter(strArr[i12].charAt(0)) && (((i10 == -1 && i11 == -1) || i10 != i11) && i11 != i12 && str.isEmpty())) {
                str = String.valueOf(strArr[i12].charAt(0));
                i10 = i12;
            }
            int i13 = (length - i12) - 1;
            if (Character.isLetter(strArr[i13].charAt(0)) && (((i10 == -1 && i11 == -1) || i10 != i11) && i10 != i13 && str2.isEmpty())) {
                str2 = String.valueOf(strArr[i13].charAt(0));
                i11 = i13;
            }
            if (!str.isEmpty() && !str2.isEmpty()) {
                return str + str2;
            }
        }
        if (str.isEmpty()) {
            return !str2.isEmpty() ? str2 : "";
        }
        return str;
    }

    public static void handleVerticalError(PaytmSDKRequestClient.ApiResponseError apiResponseError, Context context) {
        handleVerticalError(apiResponseError, context, false);
    }

    public static boolean isAddMoneyConvFeeFlow() {
        return DirectPaymentBL.getInstance().isAddMoney() && ConvenienceFeeController.getInstance().isConvenienceFeeEnabled();
    }

    public static void isAddMoneyFlow(String str) {
        if (TextUtils.isEmpty(str) || !str.equalsIgnoreCase("scwpay09224240900570")) {
            return;
        }
        DirectPaymentBL.getInstance().setAddMoney(true);
    }

    public static boolean isAddMoneyPcfFlow() {
        if (DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
            return DirectPaymentBL.getInstance().isAddMoneyPcfEnabled() && PaymentCalcUtils.getFlowTypeWallet().equals("ADDANDPAY") && DirectPaymentBL.getInstance().isPaytmOtpValidated();
        }
        return DirectPaymentBL.getInstance().isAddMoneyPcfEnabled() && PaymentCalcUtils.getFlowTypeWallet().equals("ADDANDPAY");
    }

    public static boolean isAppInvokeFlow() {
        return MerchantBL.getMerchantInstance().isAppInvoke() || MerchantBL.getMerchantInstance().isTransparentAppInvoke();
    }

    public static boolean isAppInvokeRedirectionflow() {
        return (MerchantBL.getMerchantInstance().isAppInvoke() || MerchantBL.getMerchantInstance().ismWebAppInvoke()) && MerchantBL.getMerchantInstance().getSsoToken() == null;
    }

    public static boolean isCoFTConsentSheetLimitReached(String str) {
        String strBsO5Vo = SharedPreferenceWrapper.getInstance().bsO5Vo(SDKConstants.COFT_CONSENT_NEW_POP_UP_DATA_NEW_CARD, null, false);
        Integer num = GTMLoader.getInt(SDKConstants.KEY_GTM_CONSENT_COFT_POP_UP_LIMIT_VALUE);
        if (num == null) {
            num = 2;
        }
        if (strBsO5Vo != null) {
            try {
                JSONObject jSONObject = new JSONObject(strBsO5Vo);
                if (jSONObject.has(str) && jSONObject.getInt(str) >= num.intValue()) {
                    return true;
                }
            } catch (JSONException unused) {
            }
        }
        return false;
    }

    public static boolean isHybridCase() {
        if (DirectPaymentBL.getInstance().isWalletEnabledOnMerchant() && !DirectPaymentBL.getInstance().isWalletAmountSufficientToPay() && (("HYBRID".equalsIgnoreCase(DirectPaymentBL.getInstance().getPaymentFlowAvailable()) || "ADDANDPAY".equalsIgnoreCase(DirectPaymentBL.getInstance().getPaymentFlowAvailable())) && DirectPaymentBL.getInstance().isPaytmWalletChecked())) {
            return (DirectPaymentBL.getInstance().isAddMoneyPcfEnabled() && PaymentCalcUtils.getFlowTypeWallet().equals("ADDANDPAY") && DirectPaymentBL.getInstance().isSubsCriptionFlow() && DirectPaymentBL.getInstance().isPaytmOtpValidated()) || !DirectPaymentBL.getInstance().isSubsCriptionFlow();
        }
        return false;
    }

    public static boolean isLinkPaymentUiFlow() {
        return DirectPaymentBL.getInstance().isLinkPaymentFlow();
    }

    public static boolean isLinkPostScreenFlow(Bundle bundle) {
        return DirectPaymentBL.getInstance().isLinkPaymentFlow() && !DirectPaymentBL.getInstance().isLinkPaymentFromJSCheckout();
    }

    public static boolean isMerchantUpiVerified() {
        if (DirectPaymentBL.getInstance().getCjPayMethodResponse() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() == null) {
            return true;
        }
        return DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().isMerchantUPIVerified();
    }

    public static boolean isOnusAndPcfDisabledAndAddMoneyEnabled() {
        return (isAppInvokeFlow() || DirectPaymentBL.getInstance().getRequestClient() == null || DirectPaymentBL.getInstance().getRequestClient().isConvFeeEnabled() || !isAddMoneyPcfFlow()) ? false : true;
    }

    public static boolean isOnusAndPcfEnabledAndAddMoneyEnabled() {
        return !isAppInvokeFlow() && DirectPaymentBL.getInstance().getRequestClient() != null && DirectPaymentBL.getInstance().getRequestClient().isConvFeeEnabled() && isAddMoneyPcfFlow();
    }

    public static boolean isSubscriptionAmountDeductionInfoApplicable() {
        return MerchantBL.getMerchantInstance().isZeroSubscriptionFlow && !"ADDANDPAY".equals(DirectPaymentBL.getInstance().getSelectedPaymentMode());
    }

    public static boolean isUpiPayMethod(String str) {
        if (str != null) {
            return PayMethodType.UPI_LITE.name().equals(str) || PayMethodType.UPI.name().equals(str);
        }
        return false;
    }

    public static boolean isUpiPushEnabled() {
        return MerchantBL.getMerchantInstance().isTpapUpiFlow();
    }

    public static void logCrashAndException(String str, String str2, Throwable th2) {
        if (PaytmSDK.getCallbackListener() != null) {
            PaytmSDK.getCallbackListener().logCrashAnalytics(str, str2);
            PaytmSDK.getCallbackListener().logException(str, "Paytm Assist MID Null/Empty exception", th2);
        }
    }

    public static void logException(String str, String str2, Throwable th2) {
        if (PaytmSDK.getCallbackListener() != null) {
            PaytmSDK.getCallbackListener().logException(str, str2, th2);
        }
    }

    public static void logHawkEyeEvents(String str, String str2, String str3, int i10, String str4, String str5, Context context) {
        if (PaytmSDK.getCallbackListener() != null) {
            String mid = MerchantBL.getMerchantInstance().getMid();
            if (!TextUtils.isEmpty(str4)) {
                str4 = str4 + " " + MerchantBL.getMerchantInstance().getOrderId() + " " + DirectPaymentBL.getInstance().getRequestId();
            }
            PaytmSDK.getCallbackListener().logHawkEyeEvents(str, str2, str3, i10, mid, str4, str5, context);
        }
    }

    public static String makeVpaSuggestionTagsAccessible(String str) {
        ArrayList arrayList = new ArrayList(Arrays.asList("icici", "ybl", UtilsConstants.HDFC, "sbi", "upi", "apl", "dbs", "idfc", "hsbd", "scb", "pnb", "fbl", "kvb", "cnrb", "sib", "obc", "psb", "db", "ippb", "boi", "kbl", "ok"));
        String string = str;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            String str2 = (String) arrayList.get(i10);
            boolean zContains = string.contains(str2);
            StringBuilder sb2 = new StringBuilder(string);
            if (zContains) {
                int iIndexOf = string.indexOf(str2);
                int i11 = 0;
                for (int i12 = iIndexOf + 1; i12 <= str2.length() + iIndexOf + i11; i12 += 2) {
                    sb2.insert(i12, ' ');
                    i11++;
                }
            }
            string = sb2.toString();
        }
        return string;
    }

    public static void onTransactionDialogDismiss(Context context) {
        if (PaytmSDK.getCallbackListener() != null) {
            PaytmSDK.getCallbackListener().onBackPressedCancelTransaction();
        }
        finishSDK(context);
    }

    public static void openTermsAndConditionBottomSheet(String str, Context context) {
        try {
            PostPaidTCBottomSheet postPaidTCBottomSheet = PostPaidTCBottomSheet.getInstance(str, true);
            UvR31Td uvR31TdRtsRj = ((AppCompatActivity) context).getSupportFragmentManager().rtsRj();
            uvR31TdRtsRj.oZ7qYn("tAndCSheet");
            if (((AppCompatActivity) context).getSupportFragmentManager().ixFdeR()) {
                return;
            }
            postPaidTCBottomSheet.show(uvR31TdRtsRj, (String) null);
            if (isAppInvokeFlow()) {
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParamsBO(SDKConstants.AI_BO_TNC_LOADED, str));
            }
        } catch (IllegalStateException | NullPointerException unused) {
        }
    }

    public static double parseDouble(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0.0d;
        }
        if (str.contains(",")) {
            str = str.replace(",", "");
        }
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException unused) {
            return 0.0d;
        }
    }

    public static int parseInt(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e10) {
            LogUtility.printStackTrace(TAG, e10);
            return 0;
        }
    }

    public static void playSuccessSound(Context context) {
        try {
            MediaPlayer mediaPlayerCreate = MediaPlayer.create(context, R.raw.payment_success);
            if (mediaPlayerCreate != null) {
                if (!mediaPlayerCreate.isPlaying()) {
                    mediaPlayerCreate.start();
                }
                mediaPlayerCreate.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: net.one97.paytm.nativesdk.Utils.SFMiYa
                    @Override // android.media.MediaPlayer.OnCompletionListener
                    public final void onCompletion(MediaPlayer mediaPlayer) {
                        mediaPlayer.release();
                    }
                });
            }
        } catch (Exception e10) {
            LogUtility.e(TAG, e10.getMessage() != null ? e10.getMessage() : "playSuccessSound failed", e10);
        }
    }

    public static String setAmountDeductionInfo(Context context) {
        if (isSubscriptionAmountDeductionInfoApplicable()) {
            return (DirectPaymentBL.getInstance().getCjPayMethodResponse() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo() == null || !DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSubscriptionDetailsInfo().isAutoRefund()) ? setTextFromMerchantConfigMap(SDKConstants.KEY_ACC_VERIFICATION, context.getString(R.string.pg_amount_deduct_verification_text)) : setTextFromMerchantConfigMap(SDKConstants.KEY_ACC_VERIFICATION_AND_REFUND, context.getString(R.string.pg_amount_deduct_refund_verification_text));
        }
        return null;
    }

    public static void setCartType() {
        if (DirectPaymentBL.getInstance().getCjPayMethodResponse() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail().getCardType() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail().getCardType().equals(PayMethodType.CREDIT_CARD.name())) {
            MerchantBL.getMerchantInstance().setCardType("Credit Card");
            return;
        }
        if (DirectPaymentBL.getInstance().getCjPayMethodResponse() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail() == null || DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail().getCardType() == null || !DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getLink().getEdcEmiLinkPaymentDetail().getCardType().equals(PayMethodType.DEBIT_CARD.name())) {
            return;
        }
        MerchantBL.getMerchantInstance().setCardType("Debit Card");
    }

    public static void setCoFTConsentSheetOpenCount(String str) {
        String strBsO5Vo = SharedPreferenceWrapper.getInstance().bsO5Vo(SDKConstants.COFT_CONSENT_NEW_POP_UP_DATA_NEW_CARD, null, false);
        Integer num = GTMLoader.getInt(SDKConstants.KEY_GTM_CONSENT_COFT_POP_UP_LIMIT_VALUE);
        if (num == null) {
            num = 2;
        }
        try {
            JSONObject jSONObject = strBsO5Vo != null ? new JSONObject(strBsO5Vo) : new JSONObject();
            if (jSONObject.has(str)) {
                int i10 = jSONObject.getInt(str);
                if (i10 < num.intValue()) {
                    i10++;
                }
                jSONObject.put(str, i10);
            } else {
                jSONObject.put(str, 1);
            }
            SharedPreferenceWrapper.getInstance().wtGiK9b(SDKConstants.COFT_CONSENT_NEW_POP_UP_DATA_NEW_CARD, jSONObject.toString(), false);
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    public static void setPgServer(String str) {
        if (str.contains("preprod")) {
            NativeSdkGtmLoader.setPreProdUrl(str);
            return;
        }
        if (str.contains("securegw-stage")) {
            NativeSdkGtmLoader.setMiniAppStagingUrl(str);
            return;
        }
        if (str.contains("dev2")) {
            NativeSdkGtmLoader.setDevUrl(str);
            return;
        }
        if (str.equalsIgnoreCase("https://securegw.paytm.in/theia") || str.equalsIgnoreCase("https://securegw-online.paytm.in/theia") || str.equalsIgnoreCase("https://router.paytm.in/theia") || str.equalsIgnoreCase("https://secure.paytmpayments.com/theia")) {
            NativeSdkGtmLoader.setProdUrl(str);
        } else {
            NativeSdkGtmLoader.setStagingUrl(str);
        }
    }

    public static String setRecurringBillAmountText(String str, String str2) {
        new HashMap();
        HashMap<String, String> merchantStaticConfigInfo = MerchantBL.getMerchantInstance().getMerchantStaticConfigInfo();
        return (merchantStaticConfigInfo == null || !merchantStaticConfigInfo.containsKey(str) || merchantStaticConfigInfo.get(str) == null) ? str2 : merchantStaticConfigInfo.get(str).concat(ku.XbU7b.ANY_MARKER);
    }

    public static String setTextFromMerchantConfigMap(String str, String str2) {
        new HashMap();
        HashMap<String, String> merchantStaticConfigInfo = MerchantBL.getMerchantInstance().getMerchantStaticConfigInfo();
        return (merchantStaticConfigInfo == null || !merchantStaticConfigInfo.containsKey(str) || merchantStaticConfigInfo.get(str) == null) ? str2 : merchantStaticConfigInfo.get(str);
    }

    public static boolean shouldHideLinkPaymentAmountTitle() {
        return isLinkPaymentUiFlow();
    }

    public static String wordInAString(String str, String str2) {
        boolean zContains = str.contains(str2);
        StringBuilder sb2 = new StringBuilder(str);
        if (zContains) {
            int iIndexOf = sb2.indexOf(str2);
            int i10 = 0;
            for (int i11 = iIndexOf + 1; i11 < str2.length() + iIndexOf + i10; i11 += 2) {
                sb2.insert(i11, '-');
                i10++;
            }
        }
        return sb2.toString();
    }

    public static void handleVerticalError(final PaytmSDKRequestClient.ApiResponseError apiResponseError, final Context context, boolean z10) {
        if (apiResponseError == null) {
            DialogUtility.showDialog(context, z10 ? context.getString(R.string.pg_fetch_pcf_failure_error_msg) : context.getString(R.string.pg_generic_checkout_error_msg), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.Utils.SDKUtility.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i10) {
                    Context context2 = context;
                    if (!(context2 instanceof Activity) || ((Activity) context2).isFinishing() || dialogInterface == null) {
                        return;
                    }
                    dialogInterface.dismiss();
                }
            });
            return;
        }
        new CustomVolleyError();
        int statusCode = apiResponseError.getStatusCode();
        if (401 == statusCode || 410 == statusCode || 403 == statusCode || 1006 == statusCode) {
            if (PaytmSDK.getCallbackListener() != null) {
                PaytmSDK.getCallbackListener().onTransactionCancel(SMGb.bSk);
            }
            if (context != null) {
                Intent intent = new Intent("kill");
                intent.putExtra(SDKConstants.SAVE_ACTIVITY, "none");
                aedbszp.MY3jR.aXYSYCVY(context.getApplicationContext()).zDWsfFRp(intent);
                return;
            }
            return;
        }
        if (apiResponseError.isClosePgWithoutError()) {
            closePGScreen(context);
            return;
        }
        String errorMsg = apiResponseError.getErrorMsg();
        String errorTitle = apiResponseError.getErrorTitle();
        if (TextUtils.isEmpty(errorMsg) || "-1".equalsIgnoreCase(errorMsg) || "F".equalsIgnoreCase(errorMsg)) {
            errorMsg = context.getString(R.string.pg_generic_checkout_error_msg);
        }
        if (TextUtils.isEmpty(errorTitle)) {
            errorTitle = context.getString(R.string.pg_network_error_title);
        }
        DialogUtility.showDialog(context, errorTitle, errorMsg, new DialogInterface.OnClickListener() { // from class: net.one97.paytm.nativesdk.Utils.SDKUtility.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                Context context2 = context;
                if ((context2 instanceof Activity) && !((Activity) context2).isFinishing() && dialogInterface != null) {
                    dialogInterface.dismiss();
                }
                if (apiResponseError.isShouldClosePG()) {
                    SDKUtility.closePGScreen(context);
                }
            }
        }, new DialogInterface.OnDismissListener() { // from class: net.one97.paytm.nativesdk.Utils.Bv3FS
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                SDKUtility.eszJ2B0a(apiResponseError, context, dialogInterface);
            }
        });
    }

    public static void openLinkPostPaymentActivity(Activity activity, Bundle bundle) {
        try {
            Intent intent = new Intent(activity, (Class<?>) LinkPostTxnActivity.class);
            JSONObject jSONObject = new JSONObject(bundle.getString("response"));
            if (jSONObject.has(p524r4.HicDZW.KEY_PHONE)) {
                intent.putExtra(ScanNPayPaymentsConstants.KEY_PHONE_NO, jSONObject.getString(p524r4.HicDZW.KEY_PHONE));
            }
            if (jSONObject.has("MERCHANT_NAME")) {
                intent.putExtra("name", MerchantBL.getMerchantInstance().getMerchantName());
            }
            if (jSONObject.has(SDKConstants.AI_TXN_AMOUNT)) {
                String string = jSONObject.getString(SDKConstants.AI_TXN_AMOUNT);
                if (ConvenienceFeeController.getInstance().isConvenienceFeeEnabled()) {
                    string = String.valueOf(AmountFormatUtils.parseDouble(string) + ConvenienceFeeController.getInstance().getCurrentConvFee());
                }
                intent.putExtra("amount", string);
            }
            if (jSONObject.has("comment")) {
                intent.putExtra("comment", jSONObject.getString("comment"));
            }
            if (jSONObject.has("ORDER_ID")) {
                intent.putExtra("order_id", jSONObject.getString("ORDER_ID"));
            }
            if (jSONObject.has("MID")) {
                intent.putExtra(SDKConstants.MID, jSONObject.getString("MID"));
            }
            if (jSONObject.has("merchantLogo")) {
                intent.putExtra("merchant_logo", jSONObject.getString("name"));
            }
            intent.putExtra("isLinkBasedPayment", true);
            intent.putExtra("isFromChat", false);
            intent.putExtra(YXAkFhvmrjl.PniqkLVpkkRYFeC, true);
            intent.putExtra(ScanNPayPaymentsConstants.KEY_PAY_RESPONSE, jSONObject.toString());
            activity.startActivity(intent);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }
}
