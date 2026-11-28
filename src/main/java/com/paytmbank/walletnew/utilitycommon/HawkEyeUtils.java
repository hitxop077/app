package com.paytmbank.walletnew.utilitycommon;

import com.google.gson.Gson;
import com.paytmbank.walletnew.passbook.utility.PassbookAppUtils;
import com.paytmbank.walletnew.walletlanding.model.HawkEyeFlowName;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JN\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u00052&\u0010$\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010%j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u0001`&2\b\u0010'\u001a\u0004\u0018\u00010\u00052\b\u0010(\u001a\u0004\u0018\u00010\u0005H\u0007J0\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u00052\b\u0010$\u001a\u0004\u0018\u00010)2\b\u0010'\u001a\u0004\u0018\u00010\u00052\b\u0010(\u001a\u0004\u0018\u00010\u0005H\u0007J^\u0010*\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u00052&\u0010$\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010%j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u0001`&2\b\u0010'\u001a\u0004\u0018\u00010\u00052\b\u0010(\u001a\u0004\u0018\u00010\u00052\u0006\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/paytmbank/walletnew/utilitycommon/HawkEyeUtils;", "", "<init>", "()V", "FLOW_NAME", "", "VERTICAL_NAME", "SCREEN_NAME", "ERROR_MSG", PassbookAppUtils.TYPE_URL, "FILE_NAME", "FUNCTION_NAME", CJRQRScanResultModel.KEY_ORIGIN, "LINE_NUMBER", "ERROR_CODE", "STATUS_CODE", "FLOW_TYPE", "FLOW_DATA", "FLOW_DATA_TYPE", "SEND_SILENT_HAWK_EYE", "SEND_HAWK_EYE_WITH_ALERT", "FLOW_NAME_HANDLE_LEGACY_SUB_WALLET", "FLOW_NAME_HANDLE_NEW_SUB_WALLET", "SHOW_LIMIT_ERROR_FLOW_NAME", "APPLY_PROMO_FLOW_NAME", "SHOW_LIMIT_ERROR_SCREEN_NAME", "WALLET_BALANCE", "CREATE_SUBSCRIPTION_V2", "CHECK_WALLET_LIMIT", "SF_WALLET_LANDING", "WALLET_INTEROP_SCREEN_NAME", "SHOW_WALLET_KYC_INSTRUMENT_CACHE", "FLOW_NAME_HANDLE_GOOGLE_PLAY_REQUEST", HawkEyeUtils.SEND_SILENT_HAWK_EYE, "", "screenName", "flowName", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", HawkEyeUtils.ERROR_MSG, "url", "Lcom/paytmbank/walletnew/walletlanding/model/HawkEyeFlowName;", HawkEyeUtils.SEND_HAWK_EYE_WITH_ALERT, "title", "message", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HawkEyeUtils {
    public static final String APPLY_PROMO_FLOW_NAME = "apply_promo_verify_api_call";
    public static final String CHECK_WALLET_LIMIT = "checkWalletLimit";
    public static final String CREATE_SUBSCRIPTION_V2 = "createSubscriptionV2";
    public static final String ERROR_CODE = "errorCode";
    private static final String ERROR_MSG = "errorMsg";
    public static final String FILE_NAME = "fileName";
    public static final String FLOW_DATA = "flowData";
    public static final String FLOW_DATA_TYPE = "flowDataType";
    private static final String FLOW_NAME = "flowName";
    public static final String FLOW_NAME_HANDLE_GOOGLE_PLAY_REQUEST = "handleGooglePlayRequest";
    public static final String FLOW_NAME_HANDLE_LEGACY_SUB_WALLET = "handleLegacySubWalletDeepLink";
    public static final String FLOW_NAME_HANDLE_NEW_SUB_WALLET = "handleNewSubWalletDeepLink";
    public static final String FLOW_TYPE = "flowType";
    public static final String FUNCTION_NAME = "functionName";
    public static final HawkEyeUtils INSTANCE = new HawkEyeUtils();
    public static final String LINE_NUMBER = "lineNumber";
    public static final String ORIGIN = "origin";
    public static final String SCREEN_NAME = "screenName";
    private static final String SEND_HAWK_EYE_WITH_ALERT = "sendHawkEyeWithAlertEvent";
    private static final String SEND_SILENT_HAWK_EYE = "sendSilentHawkEyeEvent";
    public static final String SF_WALLET_LANDING = "sf_wallet_landing";
    public static final String SHOW_LIMIT_ERROR_FLOW_NAME = "limit_error_dialog_after_verify_api_call";
    public static final String SHOW_LIMIT_ERROR_SCREEN_NAME = "CRJAddMoneyHelper & showLimitError() method";
    public static final String SHOW_WALLET_KYC_INSTRUMENT_CACHE = "show_wallet_kyc_instrument_cache";
    public static final String STATUS_CODE = "statusCode";
    public static final String URL = "url";
    private static final String VERTICAL_NAME = "verticalName";
    public static final String WALLET_BALANCE = "getWalletBalance";
    public static final String WALLET_INTEROP_SCREEN_NAME = "wallet_interop_screen";

    private HawkEyeUtils() {
    }

    @JvmStatic
    public static final void sendHawkEyeWithAlertEvent(String screenName, HashMap<String, String> flowName, String errorMsg, String url, String title, String message) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        boolean booleanValueFromGTM = companion.getAddMoneyListener().getBooleanValueFromGTM(AddMoneyGTMConstants.AM_DISABLE_HAWK_EYE_WITH_ALERT, false);
        String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_VERTICAL_NAME, "PB_WALLET");
        if (booleanValueFromGTM) {
            return;
        }
        try {
            HashMap<String, String> map = new HashMap<>();
            if (flowName != null && !flowName.isEmpty()) {
                map.put("flowName", new Gson().toJson(flowName));
            }
            map.put("verticalName", stringfromGTM);
            if (screenName == null) {
                screenName = "";
            }
            map.put("screenName", screenName);
            if (errorMsg == null) {
                errorMsg = "";
            }
            map.put(ERROR_MSG, errorMsg);
            if (url == null) {
                url = "";
            }
            map.put("url", url);
            companion.getAddMoneyListener().sendHawkEyeWithAlertEvent(map, title, message);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @JvmStatic
    public static final void sendSilentHawkEyeEvent(String screenName, HashMap<String, String> flowName, String errorMsg, String url) {
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        if (companion.getAddMoneyListener().getBooleanValueFromGTM(AddMoneyGTMConstants.AM_DISABLE_SILENT_HAWK_EYE, false)) {
            return;
        }
        try {
            HashMap<String, String> map = new HashMap<>();
            if (flowName != null && !flowName.isEmpty()) {
                map.put("flowName", new Gson().toJson(flowName));
            }
            map.put("verticalName", "PB_WALLET");
            if (screenName == null) {
                screenName = "";
            }
            map.put("screenName", screenName);
            if (errorMsg == null) {
                errorMsg = "";
            }
            map.put(ERROR_MSG, errorMsg);
            if (url == null) {
                url = "";
            }
            map.put("url", url);
            companion.getAddMoneyListener().sendSilentHawkEyeEvent(map);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @JvmStatic
    public static final void sendSilentHawkEyeEvent(String screenName, HawkEyeFlowName flowName, String errorMsg, String url) {
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        if (companion.getAddMoneyListener().getBooleanValueFromGTM(AddMoneyGTMConstants.AM_DISABLE_SILENT_HAWK_EYE, false)) {
            return;
        }
        try {
            HashMap<String, String> map = new HashMap<>();
            if (flowName != null) {
                map.put("flowName", new Gson().toJson(flowName));
            }
            map.put("verticalName", "PB_WALLET");
            if (screenName == null) {
                screenName = "";
            }
            map.put("screenName", screenName);
            if (errorMsg == null) {
                errorMsg = "";
            }
            map.put(ERROR_MSG, errorMsg);
            if (url == null) {
                url = "";
            }
            map.put("url", url);
            companion.getAddMoneyListener().sendSilentHawkEyeEvent(map);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }
}
