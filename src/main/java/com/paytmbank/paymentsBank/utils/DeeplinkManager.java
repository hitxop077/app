package com.paytmbank.paymentsBank.utils;

import G8.ItX6BnZf;
import android.content.Context;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b/\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001OB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0007\u001a\u00020\u0005H\u0007J \u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fJ \u0010\r\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\fJ(\u0010\u000f\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\fJ\u0018\u0010\u0017\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u0005J\u0018\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005J\u0010\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0018\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\u001a\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u001c\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\u001e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0014R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006P"}, d2 = {"Lcom/paytmbank/paymentsBank/utils/DeeplinkManager;", "", "<init>", "()V", "VERTICAL_BANK", "", "bypass_deeplink", "deeplinkSchemaName", "getAddPanDeeplink", "callbackUrl", "vertical", "isForm60", "", "getAddAadhaarDeeplink", "isDbtConsent", "getUpgradeKycDeeplink", "isAadhaarOtp", "isNonAadhaar", "bankLandingPage", "getBankLandingPage", "()Ljava/lang/String;", "upgradeCersaiDeeplink", "getUpgradeCersaiDeeplink", "getMinKycDeeplink", "moneyTransferDeeplink", "getMoneyTransferDeeplink", "savingsAccountPassbookDeeplink", "getSavingsAccountPassbookDeeplink", "nearByUpgradeAccDeeplink", "getNearByUpgradeAccDeeplink", "permanentBlockDeepLink", "getPermanentBlockDeepLink", "isDeeplinkValid", "Lcom/paytmbank/paymentsBank/utils/DeeplinkManager$DeeplinkData;", "requestedDeeplink", "list", "checkVersion", "versionStr", "ADD_MONEY_DEEPLINK", "PPB_BASE_ACC_OPEN_DEEPLINK", "PPB_SAVINGS_ACC", "PPB_SAVINGS_ACC_INFO", "PPB_ADD_MONEY_BANK", "PPB_SET_PASSCODE", "PPB_ENTER_PASSCODE", "PPB_CLICKED_FORGOT_PASSCODE", "PPB_CHANGE_PASSCODE", "PPB_ACTIVATE_PDC_DEEPLINK", "PPB_MANAGE_DEBIT_DEEPLINK", "PPB_NACH_MANDATE_DEEPLINK", "PPB_FORGOT_ATM_PIN_DEEPLINK", "PPB_ALTER_NOMINEE", "PPB_BANK_ACCOUNT_OPENED_DEEPLINK", "PPB_BANK_ACCOUNT_REQUESTED_DEEPLINK", "PPB_FD_LANDING", "PPB_PAN_CARD_DEEPLINK", "PPB_AADHAR_CARD_DEEPLINK", "PPB_UPGRADE_KYC_DEEPLINK", "PPB_REDEEM_FD_DEEPLIN", "PPB_OPEN_INTEREST_PREOJECTION_DEEPLINK", "PPB_FD_INTEREST_CERTIFICATE", "PPB_FD_TDS_CERT", "PPB_FORM_15", "PPB_REDEEM_FD_WITHOUT_AMOUNT", "PPB_FD_INTEREST_TABLE", "PPB_FD_BENEFITS", "PPB_FD_PASSBOOK", "PPB_ACTIVE_FD", "PPB_FD_BALANCE", "PPB_AUTOMATIC_PAYMENTS", "PPB_CB_MAIN_MENU", "DEEPLINK_BLOCK_ATM_PERAMANENT", "DEEPLINK_REQUEST_AGAIN_ATM", "DEEPLINK_CHANGE_ATM_PIN", "DEEPLINK_SAVING_ACCOUNT_PASSBOOK", "DEEPLINK_FD_CREATE", "DEEPLINK_CIF_CREATE", "DEEPLINK_OPEN_ICA_ACCOUNT", "PPB_BNK_CHANGE_PASSCODE", "DeeplinkData", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeeplinkManager {
    public static final String ADD_MONEY_DEEPLINK = "paytmmp://payment_bank?featuretype=bank_landing&open_screen=add_money";
    public static final String DEEPLINK_BLOCK_ATM_PERAMANENT = "paytmmp://payment_bank?featuretype=block_card";
    public static final String DEEPLINK_CHANGE_ATM_PIN = "paytmmp://payment_bank?featuretype=change_atm_pin";
    public static final String DEEPLINK_CIF_CREATE = "paytmmp://payment_bank?featuretype=create_cif";
    public static final String DEEPLINK_FD_CREATE = "paytmmp://payment_bank?featuretype=create_fd";
    public static final String DEEPLINK_OPEN_ICA_ACCOUNT = "paytmmp://payment_bank?featuretype=open_ica";
    public static final String DEEPLINK_REQUEST_AGAIN_ATM = "paytmmp://payment_bank?featuretype=retry_request_atm";
    public static final String DEEPLINK_SAVING_ACCOUNT_PASSBOOK = "paytmmp://payment_bank?featuretype=savings_account_passbook_tab";
    public static final DeeplinkManager INSTANCE = new DeeplinkManager();
    public static final String PPB_AADHAR_CARD_DEEPLINK = "paytmmp://payment_bank?featuretype=add_aadhar_card";
    public static final String PPB_ACTIVATE_PDC_DEEPLINK = "paytmmp://payment_bank?featuretype=activate_pdc";
    public static final String PPB_ACTIVE_FD = "paytmmp://payment_bank?featuretype=fixed_deposit";
    public static final String PPB_ADD_MONEY_BANK = "paytmmp://payment_bank?featuretype=add_money_bank";
    public static final String PPB_ALTER_NOMINEE = "paytmmp://payment_bank?featuretype=alter_nominee";
    public static final String PPB_AUTOMATIC_PAYMENTS = "paytmmp://payment_bank?featuretype=automatic_payments";
    public static final String PPB_BANK_ACCOUNT_OPENED_DEEPLINK = "paytmmp://payment_bank?featuretype=bank_acc_opened";
    public static final String PPB_BANK_ACCOUNT_REQUESTED_DEEPLINK = "paytmmp://payment_bank?featuretype=bank_acc_requeseted";
    public static final String PPB_BASE_ACC_OPEN_DEEPLINK = "paytmmp://payment_bank?featuretype=open_acc_base";
    public static final String PPB_BNK_CHANGE_PASSCODE = "paytmmp://payment_bank?featuretype=bnk_change_passcode";
    public static final String PPB_CB_MAIN_MENU = "paytmmp://payment_bank?featuretype=cheque_book";
    public static final String PPB_CHANGE_PASSCODE = "paytmmp://payment_bank?featuretype=change_passcode";
    public static final String PPB_CLICKED_FORGOT_PASSCODE = "paytmmp://payment_bank?featuretype=fgt_passcode";
    public static final String PPB_ENTER_PASSCODE = "paytmmp://payment_bank?featuretype=enter_passcode";
    public static final String PPB_FD_BALANCE = "paytmmp://payment_bank?featuretype=fixed_deposit";
    public static final String PPB_FD_BENEFITS = "paytmmp://payment_bank?featuretype=fd_benefits";
    public static final String PPB_FD_INTEREST_CERTIFICATE = "paytmmp://payment_bank?featuretype=fd_interest_certificate";
    public static final String PPB_FD_INTEREST_TABLE = "paytmmp://payment_bank?featuretype=fd_interest_table";
    public static final String PPB_FD_LANDING = "paytmmp://payment_bank?featuretype=bank_landing&open_screen=fixed_deposit";
    public static final String PPB_FD_PASSBOOK = "paytmmp://payment_bank?featuretype=fd_passbook";
    public static final String PPB_FD_TDS_CERT = "paytmmp://payment_bank?featuretype=fd_tds_certificate";
    public static final String PPB_FORGOT_ATM_PIN_DEEPLINK = "paytmmp://payment_bank?featuretype=forgot_atm_pin";
    public static final String PPB_FORM_15 = "paytmmp://payment_bank?featuretype=fd_form_15";
    public static final String PPB_MANAGE_DEBIT_DEEPLINK = "paytmmp://payment_bank?featuretype=manage_debit";
    public static final String PPB_NACH_MANDATE_DEEPLINK = "paytmmp://payment_bank?featuretype=nach_mandate";
    public static final String PPB_OPEN_INTEREST_PREOJECTION_DEEPLINK = "paytmmp://payment_bank?featuretype=fd_projection&fd_id=";
    public static final String PPB_PAN_CARD_DEEPLINK = "paytmmp://payment_bank?featuretype=add_pan_card";
    public static final String PPB_REDEEM_FD_DEEPLIN = "paytmmp://payment_bank?featuretype=redeem_fd&amount_to_redeem=";
    public static final String PPB_REDEEM_FD_WITHOUT_AMOUNT = "paytmmp://payment_bank?featuretype=fd_break";
    public static final String PPB_SAVINGS_ACC = "paytmmp://payment_bank?featuretype=savings_acc";
    public static final String PPB_SAVINGS_ACC_INFO = "paytmmp://payment_bank?featuretype=savings_acc_info";
    public static final String PPB_SET_PASSCODE = "paytmmp://payment_bank?featuretype=set_passcode";
    public static final String PPB_UPGRADE_KYC_DEEPLINK = "paytmmp://payment_bank?featuretype=upgrade_kyc";
    public static final String VERTICAL_BANK = "bank";
    private static final String bypass_deeplink = "[\n   {\n      \"exact\":true,\n      \"deeplink\":\"paytmpb://payment_bank?featuretype=bank_landing\",\n      \"action_type\":\"webpage\",\n      \"action\":\"https://paytmbank.com/\",\n      \"version\":\"=#8.5.0\",\n      \"deeplinkSubString\":\"paytmpb://payment_bank?featuretype=bank_landing\"\n   }\n]";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lcom/paytmbank/paymentsBank/utils/DeeplinkManager$DeeplinkData;", "", "<init>", "()V", "actionType", "", "getActionType", "()Ljava/lang/String;", "setActionType", "(Ljava/lang/String;)V", "action", "getAction", "setAction", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DeeplinkData {
        private String action;
        private String actionType;

        public final String getAction() {
            return this.action;
        }

        public final String getActionType() {
            return this.actionType;
        }

        public final void setAction(String str) {
            this.action = str;
        }

        public final void setActionType(String str) {
            this.actionType = str;
        }
    }

    private DeeplinkManager() {
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:31:0x00f5  */
    private final boolean checkVersion(String versionStr) {
        boolean z10;
        if (!TextUtils.isEmpty(versionStr)) {
            String[] strArr = (String[]) StringsKt.split$default((CharSequence) versionStr, new String[]{"#"}, false, 0, 6, (Object) null).toArray(new String[0]);
            String[] strArr2 = (String[]) StringsKt.split$default((CharSequence) strArr[1], new String[]{"\\."}, false, 0, 6, (Object) null).toArray(new String[0]);
            if (Lx1jI.aNB31q(PaymentsBankHelper.getImplListener().getApplicationContext()) != null) {
                Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
                Intrinsics.checkNotNull(applicationContext);
                String strANB31q = Lx1jI.aNB31q(applicationContext);
                Intrinsics.checkNotNullExpressionValue(strANB31q, "getAppVersionName(...)");
                List listSplit$default = StringsKt.split$default((CharSequence) strANB31q, new String[]{"\\."}, false, 0, 6, (Object) null);
                if (Intrinsics.areEqual(strArr[0], SFMiYa.EQUAL_TO) && !Intrinsics.areEqual(strArr[1], Lx1jI.aNB31q(PaymentsBankHelper.getImplListener().getApplicationContext()))) {
                    return false;
                }
                int iMin = Math.min(strArr2.length, listSplit$default.size());
                boolean z11 = true;
                for (int i10 = 0; i10 < iMin; i10++) {
                    String str = strArr[0];
                    if (Intrinsics.areEqual(str, ">")) {
                        if (Integer.parseInt((String) listSplit$default.get(i10)) > Integer.parseInt(strArr2[i10])) {
                            z11 = true;
                        } else if (Integer.parseInt((String) listSplit$default.get(i10)) < Integer.parseInt(strArr2[i10])) {
                            z10 = true;
                            z11 = false;
                        } else {
                            z11 = false;
                        }
                        z10 = z11;
                    } else if (Intrinsics.areEqual(str, "<")) {
                        if (Integer.parseInt((String) listSplit$default.get(i10)) < Integer.parseInt(strArr2[i10])) {
                            z11 = true;
                        } else if (Integer.parseInt((String) listSplit$default.get(i10)) > Integer.parseInt(strArr2[i10])) {
                            z10 = true;
                            z11 = false;
                        } else {
                            z11 = false;
                        }
                        z10 = z11;
                    } else {
                        z10 = true;
                    }
                    if (z10) {
                        break;
                    }
                }
                return z11;
            }
        }
        return true;
    }

    @JvmStatic
    public static final String deeplinkSchemaName() {
        return ItX6BnZf.eszJ2B0a.aXYSYCVY();
    }

    public final String getAddAadhaarDeeplink(String callbackUrl, String vertical, boolean isDbtConsent) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        return deeplinkSchemaName() + "add_aadhaar?call_back_url=" + URLEncoder.encode(callbackUrl, "UTF-8") + "&vertical=" + vertical + "&dbt_consent=" + isDbtConsent;
    }

    public final String getAddPanDeeplink(String callbackUrl, String vertical, boolean isForm60) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        return deeplinkSchemaName() + "add_pan?call_back_url=" + URLEncoder.encode(callbackUrl, "UTF-8") + "&vertical=" + vertical + "&form_60=" + isForm60;
    }

    public final String getBankLandingPage() {
        return deeplinkSchemaName() + "payment_bank?featuretype=bank_landing";
    }

    public final String getMinKycDeeplink(String callbackUrl, String vertical) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        return deeplinkSchemaName() + "min_kyc?call_back_url=" + URLEncoder.encode(callbackUrl, "UTF-8") + "&vertical=" + vertical;
    }

    public final String getMoneyTransferDeeplink() {
        return deeplinkSchemaName() + "cash_wallet?featuretype=money_transfer";
    }

    public final String getNearByUpgradeAccDeeplink() {
        return deeplinkSchemaName() + "nearby?tab=2";
    }

    public final String getPermanentBlockDeepLink() {
        return deeplinkSchemaName() + "permanentblock";
    }

    public final String getSavingsAccountPassbookDeeplink() {
        return deeplinkSchemaName() + "cash_wallet?featuretype=cash_ledger&tab=savings";
    }

    public final String getUpgradeCersaiDeeplink() {
        return deeplinkSchemaName() + "edit_cersai";
    }

    public final String getUpgradeKycDeeplink(String callbackUrl, String vertical, boolean isAadhaarOtp, boolean isNonAadhaar) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        return deeplinkSchemaName() + "upgrade_wallet?call_back_url=" + URLEncoder.encode(callbackUrl, "UTF-8") + "&vertical=" + vertical + "&aadhaar_otp=" + isAadhaarOtp + "&non_aadhaar=" + isNonAadhaar;
    }

    public final DeeplinkData isDeeplinkValid(String requestedDeeplink, String list) {
        JSONObject jSONObject;
        String strOptString;
        String strOptString2;
        Intrinsics.checkNotNullParameter(requestedDeeplink, "requestedDeeplink");
        Intrinsics.checkNotNullParameter(list, "list");
        if (!TextUtils.isEmpty(list)) {
            try {
                JSONArray jSONArray = new JSONArray(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(new Regex("\\\\r\\\\n").replace(list, ""), "\"{", "{", false, 4, (Object) null), "}\",", "},", false, 4, (Object) null), "}\"", "}", false, 4, (Object) null));
                int length = jSONArray.length();
                int i10 = 0;
                while (true) {
                    if (i10 < length) {
                        jSONObject = jSONArray.getJSONObject(i10);
                        boolean zOptBoolean = jSONObject.optBoolean("exact", false);
                        String strOptString3 = jSONObject.optString("deeplink", "-1#");
                        String strOptString4 = jSONObject.optString("deeplinkSubString", "-1#");
                        strOptString = jSONObject.optString("action", "");
                        strOptString2 = jSONObject.optString("action_type", "");
                        if (zOptBoolean && Intrinsics.areEqual(strOptString3, requestedDeeplink)) {
                            break;
                        }
                        if (!zOptBoolean) {
                            Intrinsics.checkNotNull(strOptString4);
                            if (!StringsKt.contains$default((CharSequence) requestedDeeplink, (CharSequence) strOptString4, false, 2, (Object) null)) {
                                Intrinsics.checkNotNull(strOptString3);
                                if (StringsKt.contains$default((CharSequence) requestedDeeplink, (CharSequence) strOptString3, false, 2, (Object) null)) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        i10++;
                    }
                    e.getMessage();
                    return null;
                }
                if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
                    return null;
                }
                String strOptString5 = jSONObject.optString("version", "");
                Intrinsics.checkNotNull(strOptString5);
                try {
                    if (!checkVersion(strOptString5)) {
                        return null;
                    }
                    DeeplinkData deeplinkData = new DeeplinkData();
                    deeplinkData.setAction(strOptString);
                    deeplinkData.setActionType(strOptString2);
                    return deeplinkData;
                } catch (JSONException e10) {
                    e = e10;
                }
            } catch (JSONException e11) {
                e = e11;
            }
            e.getMessage();
            return null;
        }
        return null;
    }
}
